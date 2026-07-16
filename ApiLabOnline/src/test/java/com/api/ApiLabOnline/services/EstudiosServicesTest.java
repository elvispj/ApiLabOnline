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

import com.api.ApiLabOnline.repository.EstudiosRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class EstudiosServicesTest {

	@Mock
	private EstudiosRepository studentRepository;

	@InjectMocks
	private EstudiosServices estudiosServices;

	@Test
	void getAllDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(studentRepository.getAll()).thenReturn(expected);
		assertSame(expected, estudiosServices.getAll());
	}

	@Test
	void listEstudiosDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(studentRepository.listEstudios(5, 5)).thenReturn(expected);
		assertSame(expected, estudiosServices.listEstudios(5, 5));
	}

	@Test
	void getEstudioDelegatesToRepository() {
		JsonObject expected = new JsonObject();
		when(studentRepository.findById(6L)).thenReturn(expected);
		assertSame(expected, estudiosServices.getEstudio(6L));
	}

	@Test
	void saveOrUpdateInsertsWhenNoEstudioid() {
		JsonObject expected = new JsonObject();
		when(studentRepository.save("{}")).thenReturn(expected);
		assertSame(expected, estudiosServices.saveOrUpdate("{}"));
		verify(studentRepository).save("{}");
	}

	@Test
	void saveOrUpdateUpdatesWhenEstudioidPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"estudioid\":1}";
		when(studentRepository.update(json)).thenReturn(expected);
		assertSame(expected, estudiosServices.saveOrUpdate(json));
		verify(studentRepository).update(json);
	}

	@Test
	void deleteDelegatesToRepository() {
		when(studentRepository.deleteById(2L)).thenReturn(3);
		assertEquals(3, estudiosServices.delete(2L));
	}
}
