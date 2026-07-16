package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.MensajesService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class MensajesControllerTest {

	@Mock
	private MensajesService mensajesService;

	@InjectMocks
	private MensajesController mensajesController;

	private final Gson gson = new Gson();

	@Test
	void getMensajetiposSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(mensajesService.getMensajetipos()).thenReturn(data);
		assertEquals(gson.toJson(data), mensajesController.getMensajetipos());
	}

	@Test
	void getByClienteidSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(mensajesService.listByClienteid(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), mensajesController.getByClienteid(1L));
	}

	@Test
	void getByDoctoridSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(mensajesService.listByDoctorid(2L)).thenReturn(data);
		assertEquals(gson.toJson(data), mensajesController.getByDoctorid(2L));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(mensajesService.getById(3L)).thenReturn(data);
		assertEquals(gson.toJson(data), mensajesController.getById(3L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(mensajesService.save("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), mensajesController.saveUpdate("{}"));
	}
}
