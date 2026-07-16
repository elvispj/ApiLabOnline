package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.TipoProductosServices;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class TipoProductosControllerTest {

	@Mock
	private TipoProductosServices tipoProductosServices;

	@InjectMocks
	private TipoProductosController tipoProductosController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(tipoProductosServices.getAll()).thenReturn(data);
		assertEquals(gson.toJson(data), tipoProductosController.getAll());
	}

	@Test
	void listSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(tipoProductosServices.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), tipoProductosController.list(10, 0));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(tipoProductosServices.getById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), tipoProductosController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(tipoProductosServices.saveOrUpdate("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), tipoProductosController.saveUpdate("{}"));
	}

	@Test
	void deleteDelegatesToService() {
		tipoProductosController.delete(2L);
		verify(tipoProductosServices).delete(2L);
	}
}
