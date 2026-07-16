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

import com.api.ApiLabOnline.repository.ComprasRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class ComprasServicesTest {

	@Mock
	private ComprasRepository comprasRepository;

	@InjectMocks
	private ComprasServices comprasServices;

	@Test
	void getAllDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(comprasRepository.getAll()).thenReturn(expected);
		assertSame(expected, comprasServices.getAll());
	}

	@Test
	void getComprasProovedorDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(comprasRepository.getComprasProveedor()).thenReturn(expected);
		assertSame(expected, comprasServices.getComprasProovedor());
	}

	@Test
	void listDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(comprasRepository.list(10, 0)).thenReturn(expected);
		assertSame(expected, comprasServices.list(10, 0));
	}

	@Test
	void getByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(comprasRepository.findById(1L)).thenReturn(expected);
		assertSame(expected, comprasServices.getById(1L));
	}

	@Test
	void saveOrUpdateInsertsWhenNoCompraid() {
		JsonObject expected = new JsonObject();
		when(comprasRepository.save("{}")).thenReturn(expected);
		assertSame(expected, comprasServices.saveOrUpdate("{}"));
		verify(comprasRepository).save("{}");
	}

	@Test
	void saveOrUpdateUpdatesWhenCompraidPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"compraid\":2}";
		when(comprasRepository.update(json)).thenReturn(expected);
		assertSame(expected, comprasServices.saveOrUpdate(json));
		verify(comprasRepository).update(json);
	}

	@Test
	void deleteDelegatesToRepository() {
		when(comprasRepository.deleteById(8L)).thenReturn(1);
		assertEquals(1, comprasServices.delete(8L));
	}
}
