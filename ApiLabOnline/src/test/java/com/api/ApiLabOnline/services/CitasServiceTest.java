package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.CitasRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class CitasServiceTest {

	@Mock
	private CitasRepository citasRepository;

	@InjectMocks
	private CitasService citasService;

	@Test
	void allDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(citasRepository.all()).thenReturn(expected);
		assertSame(expected, citasService.all());
	}

	@Test
	void listDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(citasRepository.list(10, 5)).thenReturn(expected);
		assertSame(expected, citasService.list(10, 5));
	}

	@Test
	void listByDoctoridDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(citasRepository.listByDoctorid(7L)).thenReturn(expected);
		assertSame(expected, citasService.listByDoctorid(7L));
	}

	@Test
	void getByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(citasRepository.findById(3L)).thenReturn(expected);
		assertSame(expected, citasService.getById(3L));
	}

	@Test
	void saveInsertsWhenNoCitaid() {
		JsonObject expected = new JsonObject();
		when(citasRepository.save("{\"paciente\":\"x\"}")).thenReturn(expected);
		assertSame(expected, citasService.save("{\"paciente\":\"x\"}"));
		verify(citasRepository).save("{\"paciente\":\"x\"}");
	}

	@Test
	void saveUpdatesWhenCitaidPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"citaid\":9}";
		when(citasRepository.update(json)).thenReturn(expected);
		assertSame(expected, citasService.save(json));
		verify(citasRepository).update(json);
	}
}
