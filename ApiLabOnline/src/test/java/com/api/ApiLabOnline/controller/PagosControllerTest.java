package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.PagosServices;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class PagosControllerTest {

	@Mock
	private PagosServices pagosServices;

	@InjectMocks
	private PagosController pagosController;

	private final Gson gson = new Gson();

	@Test
	void getAllReturnsToString() {
		JsonArray data = new JsonArray();
		data.add("p");
		when(pagosServices.getAll()).thenReturn(data);
		assertEquals(data.toString(), pagosController.getAll());
	}

	@Test
	void listSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(pagosServices.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), pagosController.list(10, 0));
	}

	@Test
	void getPagoByOrdenIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(pagosServices.getPagoByOrdenId(2L)).thenReturn(data);
		assertEquals(gson.toJson(data), pagosController.getPagoByOrdenId(2L));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(pagosServices.getById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), pagosController.getById(1L));
	}

	@Test
	void saveUpdateReturnsInputAndDelegates() {
		assertEquals("{\"pagoid\":1}", pagosController.saveUpdate("{\"pagoid\":1}"));
		verify(pagosServices).saveOrUpdate("{\"pagoid\":1}");
	}

	@Test
	void deleteDelegatesToService() {
		pagosController.delete(3L);
		verify(pagosServices).delete(3L);
	}
}
