package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.PacientesRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class PacientesServiceTest {

	@Mock
	private PacientesRepository pacientesRepository;

	@InjectMocks
	private PacientesService pacientesService;

	@Test
	void allDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(pacientesRepository.getAll()).thenReturn(expected);
		assertSame(expected, pacientesService.all());
	}

	@Test
	void listDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(pacientesRepository.list(10, 0)).thenReturn(expected);
		assertSame(expected, pacientesService.list(10, 0));
	}

	@Test
	void listByDoctoridDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(pacientesRepository.listByDoctorid(2L)).thenReturn(expected);
		assertSame(expected, pacientesService.listByDoctorid(2L));
	}

	@Test
	void findByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(pacientesRepository.findById(1L)).thenReturn(expected);
		assertSame(expected, pacientesService.findById(1L));
	}

	@Test
	void saveInsertsWhenNoPacienteid() {
		JsonObject expected = new JsonObject();
		when(pacientesRepository.save("{}")).thenReturn(expected);
		assertSame(expected, pacientesService.save("{}"));
		verify(pacientesRepository).save("{}");
	}

	@Test
	void saveUpdatesWhenPacienteidPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"pacienteid\":6}";
		when(pacientesRepository.update(json)).thenReturn(expected);
		assertSame(expected, pacientesService.save(json));
		verify(pacientesRepository).update(json);
	}
}
