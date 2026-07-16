package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.OrdenesService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class OrdenesControllerTest {

	@Mock
	private OrdenesService ordenesService;

	@InjectMocks
	private OrdenesController ordenesController;

	private final Gson gson = new Gson();

	@Test
	void getAllPDataTableWrapsListInDataTablePayload() {
		JsonArray list = new JsonArray();
		list.add("orden");
		when(ordenesService.listOrdenes(10, 1)).thenReturn(list);

		JsonObject expected = new JsonObject();
		expected.addProperty("data", list.toString());
		expected.addProperty("totalRecords", list.size());
		expected.addProperty("filteredRecords", "");

		assertEquals(gson.toJson(expected), ordenesController.getAllPDataTable());
	}

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(ordenesService.listOrdenes(10000, 1)).thenReturn(data);
		assertEquals(gson.toJson(data), ordenesController.getAll());
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(ordenesService.findById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), ordenesController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(ordenesService.save("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), ordenesController.saveUpdate("{}"));
	}
}
