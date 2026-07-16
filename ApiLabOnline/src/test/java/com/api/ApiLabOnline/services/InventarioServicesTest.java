package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.InventarioRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class InventarioServicesTest {

	@Mock
	private InventarioRepository inventarioRepository;

	@InjectMocks
	private InventarioServices inventarioServices;

	@Test
	void getAllDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(inventarioRepository.getAll()).thenReturn(expected);
		assertSame(expected, inventarioServices.getAll());
	}

	@Test
	void getAllTipoProductoDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(inventarioRepository.getAllTipoProducto()).thenReturn(expected);
		assertSame(expected, inventarioServices.getAllTipoProducto());
	}

	@Test
	void listDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(inventarioRepository.list(10, 0)).thenReturn(expected);
		assertSame(expected, inventarioServices.list(10, 0));
	}

	@Test
	void getByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(inventarioRepository.findById(1L)).thenReturn(expected);
		assertSame(expected, inventarioServices.getById(1L));
	}

	@Test
	void saveOrUpdateInsertsWhenNoInventarioid() {
		JsonObject expected = new JsonObject();
		when(inventarioRepository.save("{}")).thenReturn(expected);
		assertSame(expected, inventarioServices.saveOrUpdate("{}"));
		verify(inventarioRepository).save("{}");
	}

	@Test
	void saveOrUpdateUpdatesWhenInventarioidPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"inventarioid\":1}";
		when(inventarioRepository.update(json)).thenReturn(expected);
		assertSame(expected, inventarioServices.saveOrUpdate(json));
		verify(inventarioRepository).update(json);
	}

	@Test
	void deleteDelegatesToRepository() {
		when(inventarioRepository.deleteById(2L)).thenReturn(1);
		assertEquals(1, inventarioServices.delete(2L));
	}
}
