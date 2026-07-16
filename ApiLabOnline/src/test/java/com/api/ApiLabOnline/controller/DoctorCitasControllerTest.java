package com.api.ApiLabOnline.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.services.CitasService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class DoctorCitasControllerTest {

	@Mock
	private CitasService citasService;

	@InjectMocks
	private DoctorCitasController doctorCitasController;

	private final Gson gson = new Gson();

	@Test
	void getAllSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(citasService.all()).thenReturn(data);
		assertEquals(gson.toJson(data), doctorCitasController.getAll());
	}

	@Test
	void getListSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(citasService.list(10, 0)).thenReturn(data);
		assertEquals(gson.toJson(data), doctorCitasController.getList(10, 0));
	}

	@Test
	void getByDoctoridSerializesServiceResult() {
		JsonArray data = new JsonArray();
		when(citasService.listByDoctorid(2L)).thenReturn(data);
		assertEquals(gson.toJson(data), doctorCitasController.getByDoctorid(2L));
	}

	@Test
	void getByIdSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(citasService.getById(1L)).thenReturn(data);
		assertEquals(gson.toJson(data), doctorCitasController.getById(1L));
	}

	@Test
	void saveUpdateSerializesServiceResult() {
		JsonObject data = new JsonObject();
		when(citasService.save("{}")).thenReturn(data);
		assertEquals(gson.toJson(data), doctorCitasController.saveUpdate("{}"));
	}
}
