package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.PagosDetalleRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class PagoDetalleServicesTest {

	@Mock
	private PagosDetalleRepository pagodetalleRepository;

	@Mock
	private MovimientosCajaService movimientosCajaService;

	@InjectMocks
	private PagoDetalleServices pagoDetalleServices;

	@Test
	void findByPagoIdAttachesMovimientosCajaToEachDetail() {
		JsonArray detalles = new JsonArray();
		JsonObject detalle = new JsonObject();
		detalle.addProperty("movimientocajaid", 5L);
		detalles.add(detalle);
		when(pagodetalleRepository.findByPagoId(1L)).thenReturn(detalles);

		JsonObject movimiento = new JsonObject();
		movimiento.addProperty("movimientoid", 5);
		when(movimientosCajaService.findById(5L)).thenReturn(movimiento);

		JsonArray result = pagoDetalleServices.findByPagoId(1L);

		assertTrue(result.get(0).getAsJsonObject().has("movimientoscaja"));
		assertSame(movimiento, result.get(0).getAsJsonObject().get("movimientoscaja"));
	}

	@Test
	void saveDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(pagodetalleRepository.save("{}")).thenReturn(expected);
		assertSame(expected, pagoDetalleServices.save("{}"));
	}
}
