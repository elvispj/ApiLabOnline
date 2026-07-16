package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.ComprasServices;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class ComprasControllerTest {

	@Mock
	private ComprasServices comprasServices;

	@InjectMocks
	private ComprasController comprasController;

	private final Gson gson = new Gson();

	@Test
	void getAllReturnsListToString() {
		JsonArray data = new JsonArray();
		data.add("c");
		when(comprasServices.getAll()).thenReturn(data);
		assertEquals(data.toString(), comprasController.getAll());
	}

	@Test
	void allComprasReturnsToString() {
		JsonArray data = new JsonArray();
		when(comprasServices.getComprasProovedor()).thenReturn(data);
		assertEquals(data.toString(), comprasController.allCompras());
	}

	@Test
	void listSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(comprasServices.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), comprasController.list(10, 0));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(comprasServices.getById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), comprasController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(comprasServices.saveOrUpdate("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), comprasController.saveUpdate("{}"));
	}

	@Test
	void deleteDelegatesToService() {
		comprasController.delete(3L);
		verify(comprasServices).delete(3L);
	}
}
