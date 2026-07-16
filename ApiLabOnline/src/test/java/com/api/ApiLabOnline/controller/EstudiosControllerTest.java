package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.EstudiosServices;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class EstudiosControllerTest {

	@Mock
	private EstudiosServices estudiosServices;

	@InjectMocks
	private EstudiosController estudiosController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(estudiosServices.getAll()).thenReturn(data);
		assertEquals(gson.toJson(data), estudiosController.getAll());
	}

	@Test
	void listEstudiosSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(estudiosServices.listEstudios(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), estudiosController.listEstudios(10, 0));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(estudiosServices.getEstudio(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), estudiosController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(estudiosServices.saveOrUpdate("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), estudiosController.saveUpdate("{}"));
	}

	@Test
	void deleteDelegatesToService() {
		estudiosController.delete(5L);
		verify(estudiosServices).delete(5L);
	}
}
