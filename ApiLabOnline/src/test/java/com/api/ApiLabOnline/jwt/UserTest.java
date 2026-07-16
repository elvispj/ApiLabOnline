package com.api.ApiLabOnline.jwt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;

class UserTest {

	private User user;

	@BeforeEach
	void setUp() {
		user = User.builder()
				.id(1)
				.username("john")
				.password("secret")
				.role(Role.ADMIN)
				.build();
	}

	@Test
	void getAuthoritiesReflectsRole() {
		List<String> authorities = user.getAuthorities().stream()
				.map(GrantedAuthority::getAuthority)
				.collect(java.util.stream.Collectors.toList());
		assertEquals(1, authorities.size());
		assertEquals("ADMIN", authorities.get(0));
	}

	@Test
	void getUsernameAndPasswordReturnStoredValues() {
		assertEquals("john", user.getUsername());
		assertEquals("secret", user.getPassword());
	}

	@Test
	void accountStatusFlagsAreTrue() {
		assertTrue(user.isAccountNonExpired());
		assertTrue(user.isAccountNonLocked());
		assertTrue(user.isCredentialsNonExpired());
		assertTrue(user.isEnabled());
	}
}
