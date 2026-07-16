package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.ClientesRepository;
import com.api.ApiLabOnline.repository.OrdenesRepository;
import com.api.ApiLabOnline.repository.OrdenesdetalleRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class OrdenesServiceTest {

	@Mock
	private OrdenesRepository ordenesRepository;

	@Mock
	private OrdenesdetalleRepository ordenedetalleRepository;

	@Mock
	private ClientesRepository clientesRepository;

	@InjectMocks
	private OrdenesService ordenesService;

	@Test
	void listOrdenesDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(ordenesRepository.listOrdenes(10, 0)).thenReturn(expected);
		assertSame(expected, ordenesService.listOrdenes(10, 0));
	}

	@Test
	void findByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(ordenesRepository.findById(1L)).thenReturn(expected);
		assertSame(expected, ordenesService.findById(1L));
	}

	@Test
	void deleteByIdDelegatesToRepository() {
		when(ordenesRepository.deleteById(4L)).thenReturn(1);
		assertEquals(1, ordenesService.deleteById(4L));
	}

	@Test
	void saveUpdatesWhenOrdenidPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"ordenid\":2}";
		when(ordenesRepository.update(json)).thenReturn(expected);
		assertSame(expected, ordenesService.save(json));
		verify(ordenesRepository).update(json);
		verifyNoInteractions(clientesRepository, ordenedetalleRepository);
	}

	@Test
	void saveWithExistingClientPersistsOrderAndDetails() {
		JsonObject saved = new JsonObject();
		saved.addProperty("ordenid", 10);
		JsonArray detalle = new JsonArray();
		JsonObject item = new JsonObject();
		item.addProperty("estudioid", 1);
		detalle.add(item);
		saved.add("ordenesdetalle", detalle);
		when(ordenesRepository.save(anyString())).thenReturn(saved);

		JsonObject result = ordenesService.save("{\"clienteid\":5}");

		assertEquals(10, result.get("ordenid").getAsInt());
		verify(ordenedetalleRepository).save(anyString());
		verifyNoInteractions(clientesRepository);
	}

	@Test
	void saveReturnsNullWhenNoOrderDetails() {
		JsonObject saved = new JsonObject();
		saved.addProperty("ordenid", 10);
		saved.add("ordenesdetalle", new JsonArray());
		when(ordenesRepository.save(anyString())).thenReturn(saved);

		assertNull(ordenesService.save("{\"clienteid\":5}"));
	}

	@Test
	void saveCreatesClientWhenClienteidMissing() {
		JsonObject cliente = new JsonObject();
		cliente.addProperty("clienteid", 99);
		when(clientesRepository.save(anyString())).thenReturn(cliente);
		JsonObject saved = new JsonObject();
		saved.addProperty("ordenid", 10);
		saved.add("ordenesdetalle", new JsonArray());
		when(ordenesRepository.save(anyString())).thenReturn(saved);

		assertNull(ordenesService.save("{\"cliente\":{\"nombre\":\"Ana\"}}"));
		verify(clientesRepository).save(anyString());
	}
}
