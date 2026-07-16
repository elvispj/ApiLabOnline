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

import com.api.ApiLabOnline.repository.ProveedoresRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class ProveedoresServicesTest {

	@Mock
	private ProveedoresRepository proveedoresRepository;

	@InjectMocks
	private ProveedoresServices proveedoresServices;

	@Test
	void getAllDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(proveedoresRepository.getAll()).thenReturn(expected);
		assertSame(expected, proveedoresServices.getAll());
	}

	@Test
	void listDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(proveedoresRepository.list(10, 0)).thenReturn(expected);
		assertSame(expected, proveedoresServices.list(10, 0));
	}

	@Test
	void getByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(proveedoresRepository.findById(1L)).thenReturn(expected);
		assertSame(expected, proveedoresServices.getById(1L));
	}

	@Test
	void saveOrUpdateInsertsWhenNoProveedorid() {
		JsonObject expected = new JsonObject();
		when(proveedoresRepository.save("{}")).thenReturn(expected);
		assertSame(expected, proveedoresServices.saveOrUpdate("{}"));
		verify(proveedoresRepository).save("{}");
	}

	@Test
	void saveOrUpdateUpdatesWhenProveedoridPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"proveedorid\":4}";
		when(proveedoresRepository.update(json)).thenReturn(expected);
		assertSame(expected, proveedoresServices.saveOrUpdate(json));
		verify(proveedoresRepository).update(json);
	}

	@Test
	void deleteDelegatesToRepository() {
		when(proveedoresRepository.deleteById(2L)).thenReturn(1);
		assertEquals(1, proveedoresServices.delete(2L));
	}
}
