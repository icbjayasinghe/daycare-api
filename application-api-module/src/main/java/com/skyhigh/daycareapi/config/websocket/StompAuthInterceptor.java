package com.skyhigh.daycareapi.config.websocket;

import org.jspecify.annotations.Nullable;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessagingException;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StompAuthInterceptor implements ChannelInterceptor {

    private final JwtDecoder jwtDecoder;

    public StompAuthInterceptor(JwtDecoder jwtDecoder) {
        this.jwtDecoder = jwtDecoder;
    }

    @Override
    public @Nullable Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor =
                MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
        if (accessor == null || accessor.getCommand() == null) return message;

        switch (accessor.getCommand()) {
            case CONNECT, STOMP -> {
                String header = accessor.getFirstNativeHeader("Authorization");
                if (header == null || !header.startsWith("Bearer ")) {
                    throw new MessagingException("Missing token");
                }
                Jwt jwt = jwtDecoder.decode(header.substring(7));
                accessor.setUser(new JwtAuthenticationToken(
                        jwt, List.of(), jwt.getClaimAsString("email")));
            }
            case SUBSCRIBE -> {
                if (accessor.getUser() == null
                        || !"/user/queue/notifications".equals(accessor.getDestination())) {
                    throw new MessagingException("Subscription not allowed");
                }
            }
            case SEND -> throw new MessagingException("Clients cannot send");
            default -> { }
        }

        return message;
    }
}
