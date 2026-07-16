package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.ClientesService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class ClientesControllerTest {

	@Mock
	private ClientesService clientesService;

	@InjectMocks
	private ClientesController clientesController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		data.add("a");
		when(clientesService.all()).thenReturn(data);
		assertEquals(gson.toJson(data), clientesController.getAll());
	}

	@Test
	void getListSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(clientesService.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), clientesController.getList(10, 0));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		data.addProperty("clienteid", 1);
		when(clientesService.findById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), clientesController.getById(1L));
	}

	@Test
	void getByLikeSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(clientesService.findByLike("ana")).thenReturn(data);
		assertEquals(gson.toJson(data), clientesController.getByLike("ana"));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(clientesService.save("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), clientesController.saveUpdate("{}"));
	}
}
