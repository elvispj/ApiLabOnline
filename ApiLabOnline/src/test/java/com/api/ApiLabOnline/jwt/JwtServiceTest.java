package com.api.ApiLabOnline.jwt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.api.ApiLabOnline.entity.Usuario;

class JwtServiceTest {

	private JwtService jwtService;
	private Usuario usuario;

	@BeforeEach
	void setUp() {
		jwtService = new JwtService();
		usuario = Usuario.builder()
				.usuarioid(1)
				.usuariocorreo("user@example.com")
				.usuarionombre("Test")
				.build();
	}

	@Test
	void getTokenReturnsNonEmptyToken() {
		String token = jwtService.getToken(usuario);
		assertNotNull(token);
		assertFalse(token.isEmpty());
		// A JWT is composed of three dot-separated sections.
		assertEquals(3, token.split("\\.").length);
	}

	@Test
	void getRefreshTokenReturnsNonEmptyToken() {
		String token = jwtService.getRefreshToken(usuario);
		assertNotNull(token);
		assertEquals(3, token.split("\\.").length);
	}

	@Test
	void getUserNameFromTokenMatchesSubject() {
		String token = jwtService.getToken(usuario);
		assertEquals("user@example.com", jwtService.getUserNameFromToken(token));
	}

	@Test
	void isTokenValidReturnsTrueForMatchingUser() {
		String token = jwtService.getToken(usuario);
		assertTrue(jwtService.isTokenValid(token, "user@example.com"));
	}

	@Test
	void isTokenValidReturnsFalseForDifferentUser() {
		String token = jwtService.getToken(usuario);
		assertFalse(jwtService.isTokenValid(token, "other@example.com"));
	}

	@Test
	void isTokenRefreshValidReturnsTrueForMatchingUser() {
		String token = jwtService.getRefreshToken(usuario);
		assertTrue(jwtService.isTokenRefreshValid(token, "user@example.com"));
	}

	@Test
	void isTokenRefreshValidReturnsFalseForDifferentUser() {
		String token = jwtService.getRefreshToken(usuario);
		assertFalse(jwtService.isTokenRefreshValid(token, "other@example.com"));
	}
}
