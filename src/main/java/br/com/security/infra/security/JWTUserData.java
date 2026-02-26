package br.com.security.infra.security;

import lombok.Builder;

@Builder
public record JWTUserData(String userId, String login) {
}
