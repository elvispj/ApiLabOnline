package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.User;

import com.api.ApiLabOnline.entity.Perfil;
import com.api.ApiLabOnline.entity.Usuario;
import com.api.ApiLabOnline.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class UsuarioServicesTest {

	@Mock
	private UsuarioRepository usuarioRepository;

	@Mock
	private PerfilServices perfilRepository;

	@InjectMocks
	private UsuarioServices usuarioServices;

	@Test
	void getUserReturnsNullWhenUsuarioNotFound() {
		when(usuarioRepository.findByUsuariocorreo("x@y.com")).thenReturn(null);
		assertNull(usuarioServices.getUser("x@y.com"));
	}

	@Test
	void getUserBuildsUserDetailsWithPerfilAuthority() {
		Usuario usuario = Usuario.builder()
				.usuarioid(1)
				.perfilid(2)
				.usuariocorreo("user@example.com")
				.usuariopwd("secret")
				.usuarioactivo(true)
				.build();
		when(usuarioRepository.findByUsuariocorreo("user@example.com")).thenReturn(usuario);
		Perfil perfil = Perfil.builder().perfilid(2).perfilnombre("ADMIN").build();
		when(perfilRepository.findByPerfilid(2)).thenReturn(perfil);

		User user = usuarioServices.getUser("user@example.com");

		assertEquals("user@example.com", user.getUsername());
		assertTrue(user.getAuthorities().stream()
				.anyMatch(a -> a.getAuthority().equals("ADMIN")));
	}

	@Test
	void findByUsuariocorreoDelegatesToRepository() {
		Usuario usuario = Usuario.builder().usuarioid(1).build();
		when(usuarioRepository.findByUsuariocorreo("a@b.com")).thenReturn(usuario);
		assertSame(usuario, usuarioServices.findByUsuariocorreo("a@b.com"));
	}

	@Test
	void findByUsuarioidDelegatesToRepository() {
		Usuario usuario = Usuario.builder().usuarioid(5).build();
		when(usuarioRepository.findByUsuarioid(5)).thenReturn(usuario);
		assertSame(usuario, usuarioServices.findByUsuarioid(5));
	}

	@Test
	void saveDelegatesToRepository() {
		Usuario usuario = Usuario.builder().usuarioid(1).build();
		when(usuarioRepository.save(usuario)).thenReturn(usuario);
		assertSame(usuario, usuarioServices.save(usuario));
	}
}
