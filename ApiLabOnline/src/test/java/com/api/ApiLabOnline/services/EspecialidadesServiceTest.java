package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.EspecialidadesRepository;
import com.google.gson.JsonArray;

@ExtendWith(MockitoExtension.class)
class EspecialidadesServiceTest {

	@Mock
	private EspecialidadesRepository especialidadesRepository;

	@InjectMocks
	private EspecialidadesService especialidadesService;

	@Test
	void listByDoctoridDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(especialidadesRepository.listByDoctorid(11L)).thenReturn(expected);
		assertSame(expected, especialidadesService.listByDoctorid(11L));
	}
}
