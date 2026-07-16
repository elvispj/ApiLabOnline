package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.ProveedoresServices;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class ProveedoresControllerTest {

	@Mock
	private ProveedoresServices proveedoresServices;

	@InjectMocks
	private ProveedoresController proveedoresController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(proveedoresServices.getAll()).thenReturn(data);
		assertEquals(gson.toJson(data), proveedoresController.getAll());
	}

	@Test
	void listSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(proveedoresServices.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), proveedoresController.list(10, 0));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(proveedoresServices.getById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), proveedoresController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(proveedoresServices.saveOrUpdate("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), proveedoresController.saveUpdate("{}"));
	}

	@Test
	void deleteDelegatesToService() {
		proveedoresController.delete(4L);
		verify(proveedoresServices).delete(4L);
	}
}
