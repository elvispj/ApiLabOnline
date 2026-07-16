package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.entity.Perfil;
import com.api.ApiLabOnline.repository.PerfilRepository;

@ExtendWith(MockitoExtension.class)
class PerfilServicesTest {

	@Mock
	private PerfilRepository perfilRepository;

	@InjectMocks
	private PerfilServices perfilServices;

	@Test
	void findByPerfilidDelegatesToRepository() {
		Perfil perfil = Perfil.builder().perfilid(1).perfilnombre("ADMIN").build();
		when(perfilRepository.findByPerfilid(1)).thenReturn(perfil);
		assertSame(perfil, perfilServices.findByPerfilid(1));
	}
}
