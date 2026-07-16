package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.MovimientosCajaRepository;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class MovimientosCajaServiceTest {

	@Mock
	private MovimientosCajaRepository movimientosCajaRepository;

	@InjectMocks
	private MovimientosCajaService movimientosCajaService;

	@Test
	void saveDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(movimientosCajaRepository.save("{}")).thenReturn(expected);
		assertSame(expected, movimientosCajaService.save("{}"));
	}

	@Test
	void findByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(movimientosCajaRepository.findById(1L)).thenReturn(expected);
		assertSame(expected, movimientosCajaService.findById(1L));
	}
}
