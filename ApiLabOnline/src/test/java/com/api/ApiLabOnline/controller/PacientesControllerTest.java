package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.PacientesService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class PacientesControllerTest {

	@Mock
	private PacientesService pacientesService;

	@InjectMocks
	private PacientesController pacientesController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(pacientesService.all()).thenReturn(data);
		assertEquals(gson.toJson(data), pacientesController.getAll());
	}

	@Test
	void getListSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(pacientesService.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), pacientesController.getList(10, 0));
	}

	@Test
	void getByDoctoridSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(pacientesService.listByDoctorid(2L)).thenReturn(data);
		assertEquals(gson.toJson(data), pacientesController.getByDoctorid(2L));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(pacientesService.findById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), pacientesController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(pacientesService.save("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), pacientesController.saveUpdate("{}"));
	}
}
