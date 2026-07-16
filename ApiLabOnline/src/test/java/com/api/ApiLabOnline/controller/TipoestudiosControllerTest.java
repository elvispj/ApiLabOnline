package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.TipoestudiosService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class TipoestudiosControllerTest {

	@Mock
	private TipoestudiosService tipoestudiosService;

	@InjectMocks
	private TipoestudiosController tipoestudiosController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(tipoestudiosService.all()).thenReturn(data);
		assertEquals(gson.toJson(data), tipoestudiosController.getAll());
	}

	@Test
	void getListSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(tipoestudiosService.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), tipoestudiosController.getList(10, 0));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(tipoestudiosService.findById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), tipoestudiosController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(tipoestudiosService.save("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), tipoestudiosController.saveUpdate("{}"));
	}
}
