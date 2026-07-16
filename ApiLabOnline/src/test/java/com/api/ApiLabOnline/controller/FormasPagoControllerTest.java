package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.FormasPagoServices;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class FormasPagoControllerTest {

	@Mock
	private FormasPagoServices formasPagoServices;

	@InjectMocks
	private FormasPagoController formasPagoController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(formasPagoServices.getAll()).thenReturn(data);
		assertEquals(gson.toJson(data), formasPagoController.getAll());
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(formasPagoServices.getById("1")).thenReturn(data);
		assertEquals(gson.toJson(data), formasPagoController.getById("1"));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(formasPagoServices.saveOrUpdate("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), formasPagoController.saveUpdate("{}"));
	}

	@Test
	void deleteDelegatesToService() {
		formasPagoController.delete(2L);
		verify(formasPagoServices).delete(2L);
	}
}
