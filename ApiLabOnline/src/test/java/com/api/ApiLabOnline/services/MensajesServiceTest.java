package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.MensajesRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class MensajesServiceTest {

	@Mock
	private MensajesRepository mensajesRepository;

	@InjectMocks
	private MensajesService mensajesService;

	@Test
	void getMensajetiposDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(mensajesRepository.getMensajetipos()).thenReturn(expected);
		assertSame(expected, mensajesService.getMensajetipos());
	}

	@Test
	void listByClienteidDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(mensajesRepository.listByClienteid(1L)).thenReturn(expected);
		assertSame(expected, mensajesService.listByClienteid(1L));
	}

	@Test
	void listByDoctoridDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(mensajesRepository.listByDoctorid(2L)).thenReturn(expected);
		assertSame(expected, mensajesService.listByDoctorid(2L));
	}

	@Test
	void getByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(mensajesRepository.findById(3L)).thenReturn(expected);
		assertSame(expected, mensajesService.getById(3L));
	}

	@Test
	void saveInsertsWhenNoMensajeid() {
		JsonObject expected = new JsonObject();
		when(mensajesRepository.save("{}")).thenReturn(expected);
		assertSame(expected, mensajesService.save("{}"));
		verify(mensajesRepository).save("{}");
	}

	@Test
	void saveUpdatesWhenMensajeidPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"mensajeid\":7}";
		when(mensajesRepository.update(json)).thenReturn(expected);
		assertSame(expected, mensajesService.save(json));
		verify(mensajesRepository).update(json);
	}
}
