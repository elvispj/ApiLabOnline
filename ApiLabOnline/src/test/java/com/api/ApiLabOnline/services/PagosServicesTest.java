package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.PagosRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class PagosServicesTest {

	@Mock
	private PagosRepository pagosRepository;

	@Mock
	private MovimientosCajaService movimientosCajaService;

	@Mock
	private PagoDetalleServices pagoDetalleServices;

	@InjectMocks
	private PagosServices pagosServices;

	@Test
	void getAllDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(pagosRepository.getAll()).thenReturn(expected);
		assertSame(expected, pagosServices.getAll());
	}

	@Test
	void listDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(pagosRepository.list(10, 0)).thenReturn(expected);
		assertSame(expected, pagosServices.list(10, 0));
	}

	@Test
	void getByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(pagosRepository.findById(1L)).thenReturn(expected);
		assertSame(expected, pagosServices.getById(1L));
	}

	@Test
	void deleteDelegatesToRepository() {
		when(pagosRepository.deleteById(2L)).thenReturn(1);
		assertEquals(1, pagosServices.delete(2L));
	}

	@Test
	void getPagoByOrdenIdReturnsNullWhenNoPago() {
		when(pagosRepository.getPagoByOrdenId(1L)).thenReturn(null);
		assertNull(pagosServices.getPagoByOrdenId(1L));
	}

	@Test
	void getPagoByOrdenIdAttachesPagodetalle() {
		JsonObject pago = new JsonObject();
		pago.addProperty("pagoid", 8L);
		when(pagosRepository.getPagoByOrdenId(1L)).thenReturn(pago);
		JsonArray detalle = new JsonArray();
		when(pagoDetalleServices.findByPagoId(8L)).thenReturn(detalle);

		JsonObject result = pagosServices.getPagoByOrdenId(1L);

		assertTrue(result.has("pagodetalle"));
		assertSame(detalle, result.get("pagodetalle"));
	}

	@Test
	void saveOrUpdateReturnsNullWhenNoDetalle() {
		assertNull(pagosServices.saveOrUpdate("{\"pagodetalle\":[]}"));
	}

	@Test
	void saveOrUpdateInsertsWhenNoPagoid() {
		JsonObject saved = new JsonObject();
		saved.addProperty("pagoid", 7);
		when(pagosRepository.save(anyString())).thenReturn(saved);
		JsonObject movimiento = new JsonObject();
		movimiento.addProperty("movimientoid", 3);
		when(movimientosCajaService.save(anyString())).thenReturn(movimiento);

		JsonObject result = pagosServices.saveOrUpdate(
				"{\"pagodetalle\":[{\"movimientoscaja\":{\"monto\":10}}]}");

		assertEquals(7, result.get("pagoid").getAsInt());
		verify(pagosRepository).save(anyString());
		verify(pagoDetalleServices).save(anyString());
	}

	@Test
	void saveOrUpdateUpdatesWhenPagoidPresent() {
		JsonObject saved = new JsonObject();
		saved.addProperty("pagoid", 2);
		when(pagosRepository.update(anyString())).thenReturn(saved);
		JsonObject movimiento = new JsonObject();
		movimiento.addProperty("movimientoid", 3);
		when(movimientosCajaService.save(anyString())).thenReturn(movimiento);

		JsonObject result = pagosServices.saveOrUpdate(
				"{\"pagoid\":2,\"pagodetalle\":[{\"movimientoscaja\":{\"monto\":10}}]}");

		assertEquals(2, result.get("pagoid").getAsInt());
		verify(pagosRepository).update(anyString());
	}
}
