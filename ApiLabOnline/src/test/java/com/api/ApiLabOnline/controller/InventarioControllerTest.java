package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.InventarioServices;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class InventarioControllerTest {

	@Mock
	private InventarioServices inventarioServices;

	@InjectMocks
	private InventarioController inventarioController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(inventarioServices.getAll()).thenReturn(data);
		assertEquals(gson.toJson(data), inventarioController.getAll());
	}

	@Test
	void getAllTipoProductoSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(inventarioServices.getAllTipoProducto()).thenReturn(data);
		assertEquals(gson.toJson(data), inventarioController.getAllTipoProducto());
	}

	@Test
	void listSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(inventarioServices.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), inventarioController.list(10, 0));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(inventarioServices.getById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), inventarioController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(inventarioServices.saveOrUpdate("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), inventarioController.saveUpdate("{}"));
	}

	@Test
	void deleteDelegatesToService() {
		inventarioController.delete(2L);
		verify(inventarioServices).delete(2L);
	}
}
