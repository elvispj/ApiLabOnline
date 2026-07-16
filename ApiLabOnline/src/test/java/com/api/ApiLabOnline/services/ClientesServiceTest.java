package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.ClientesRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class ClientesServiceTest {

	@Mock
	private ClientesRepository clientesRepository;

	@InjectMocks
	private ClientesService clientesService;

	@Test
	void allDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(clientesRepository.all()).thenReturn(expected);
		assertSame(expected, clientesService.all());
	}

	@Test
	void listDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(clientesRepository.list(2, 1)).thenReturn(expected);
		assertSame(expected, clientesService.list(2, 1));
	}

	@Test
	void findByIdDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(clientesRepository.findById(4L)).thenReturn(expected);
		assertSame(expected, clientesService.findById(4L));
	}

	@Test
	void findByLikeDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(clientesRepository.findByLike("ana")).thenReturn(expected);
		assertSame(expected, clientesService.findByLike("ana"));
	}

	@Test
	void saveInsertsWhenNoClienteid() {
		JsonObject expected = new JsonObject();
		when(clientesRepository.save("{}")).thenReturn(expected);
		assertSame(expected, clientesService.save("{}"));
		verify(clientesRepository).save("{}");
	}

	@Test
	void saveUpdatesWhenClienteidPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"clienteid\":5}";
		when(clientesRepository.update(json)).thenReturn(expected);
		assertSame(expected, clientesService.save(json));
		verify(clientesRepository).update(json);
	}
}
