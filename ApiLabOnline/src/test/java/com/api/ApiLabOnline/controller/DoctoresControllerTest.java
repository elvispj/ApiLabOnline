package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.DoctoresService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class DoctoresControllerTest {

	@Mock
	private DoctoresService doctoresService;

	@InjectMocks
	private DoctoresController doctoresController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(doctoresService.all()).thenReturn(data);
		assertEquals(gson.toJson(data), doctoresController.getAll());
	}

	@Test
	void getListSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(doctoresService.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), doctoresController.getList(10, 0));
	}

	@Test
	void getByUsuarioidSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(doctoresService.findByUsuarioId(2L)).thenReturn(data);
		assertEquals(gson.toJson(data), doctoresController.getByUsuarioid(2L));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(doctoresService.findById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), doctoresController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(doctoresService.save("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), doctoresController.saveUpdate("{}"));
	}
}
