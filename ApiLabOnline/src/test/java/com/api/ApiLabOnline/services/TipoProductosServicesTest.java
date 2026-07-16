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

import com.api.ApiLabOnline.repository.TipoProductosRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class TipoProductosServicesTest {

	@Mock
	private TipoProductosRepository tipoProductosRepository;

	@InjectMocks
	private TipoProductosServices tipoProductosServices;

	@Test
	void getAllDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(tipoProductosRepository.getAll()).thenReturn(expected);
		assertSame(expected, tipoProductosServices.getAll());
	}

	@Test
	void listDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(tipoProductosRepository.list(10, 0)).thenReturn(expected);
		assertSame(expected, tipoProductosServices.list(10, 0));
	}

	@Test
	void getByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(tipoProductosRepository.findById(1L)).thenReturn(expected);
		assertSame(expected, tipoProductosServices.getById(1L));
	}

	@Test
	void saveOrUpdateInsertsWhenNoTipoproductoid() {
		JsonObject expected = new JsonObject();
		when(tipoProductosRepository.save("{}")).thenReturn(expected);
		assertSame(expected, tipoProductosServices.saveOrUpdate("{}"));
		verify(tipoProductosRepository).save("{}");
	}

	@Test
	void saveOrUpdateUpdatesWhenTipoproductoidPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"tipoproductoid\":1}";
		when(tipoProductosRepository.update(json)).thenReturn(expected);
		assertSame(expected, tipoProductosServices.saveOrUpdate(json));
		verify(tipoProductosRepository).update(json);
	}

	@Test
	void deleteDelegatesToRepository() {
		when(tipoProductosRepository.deleteById(3L)).thenReturn(1);
		assertEquals(1, tipoProductosServices.delete(3L));
	}
}
