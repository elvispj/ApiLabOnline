package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.FormasPagoRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class FormasPagoServicesTest {

	@Mock
	private FormasPagoRepository formasPagoRepository;

	@InjectMocks
	private FormasPagoServices formasPagoServices;

	@Test
	void getAllDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(formasPagoRepository.getAll()).thenReturn(expected);
		assertSame(expected, formasPagoServices.getAll());
	}

	@Test
	void getByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(formasPagoRepository.getById("1")).thenReturn(expected);
		assertSame(expected, formasPagoServices.getById("1"));
	}

	@Test
	void saveOrUpdateDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(formasPagoRepository.saveOrUpdate("{}")).thenReturn(expected);
		assertSame(expected, formasPagoServices.saveOrUpdate("{}"));
	}

	@Test
	void deleteDelegatesToRepository() {
		formasPagoServices.delete(3L);
		verify(formasPagoRepository).delete(3L);
	}
}
