package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.TipoestudiosRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class TipoestudiosServiceTest {

	@Mock
	private TipoestudiosRepository tipoestudiosRepository;

	@InjectMocks
	private TipoestudiosService tipoestudiosService;

	@Test
	void allDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(tipoestudiosRepository.all()).thenReturn(expected);
		assertSame(expected, tipoestudiosService.all());
	}

	@Test
	void listDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(tipoestudiosRepository.list(10, 0)).thenReturn(expected);
		assertSame(expected, tipoestudiosService.list(10, 0));
	}

	@Test
	void findByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(tipoestudiosRepository.findById(1L)).thenReturn(expected);
		assertSame(expected, tipoestudiosService.findById(1L));
	}

	@Test
	void saveDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(tipoestudiosRepository.save("{}")).thenReturn(expected);
		assertSame(expected, tipoestudiosService.save("{}"));
	}
}
