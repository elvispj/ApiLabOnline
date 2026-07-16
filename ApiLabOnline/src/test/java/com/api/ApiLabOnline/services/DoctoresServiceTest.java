package com.api.ApiLabOnline.services;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.api.ApiLabOnline.repository.DoctoresRepository;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class DoctoresServiceTest {

	@Mock
	private DoctoresRepository doctoresRepository;

	@Mock
	private EspecialidadesService especialidadesService;

	@InjectMocks
	private DoctoresService doctoresService;

	@Test
	void allDelegatesToRepository() {
		JsonArray expected = new JsonArray();
		when(doctoresRepository.all()).thenReturn(expected);
		assertSame(expected, doctoresService.all());
	}

	@Test
	void findByUsuarioIdReturnsNullWhenNoDoctor() {
		when(doctoresRepository.findByUsuarioId(1L)).thenReturn(null);
		assertNull(doctoresService.findByUsuarioId(1L));
		verifyNoInteractions(especialidadesService);
	}

	@Test
	void findByUsuarioIdAttachesEspecialidades() {
		JsonObject doctor = new JsonObject();
		doctor.addProperty("doctorid", 42L);
		when(doctoresRepository.findByUsuarioId(1L)).thenReturn(doctor);
		JsonArray especialidades = new JsonArray();
		especialidades.add("cardio");
		when(especialidadesService.listByDoctorid(42L)).thenReturn(especialidades);

		JsonObject result = doctoresService.findByUsuarioId(1L);

		assertTrue(result.has("especialidades"));
		assertSame(especialidades, result.get("especialidades"));
	}

	@Test
	void saveInsertsWhenNoDoctorid() {
		JsonObject expected = new JsonObject();
		when(doctoresRepository.save("{}")).thenReturn(expected);
		assertSame(expected, doctoresService.save("{}"));
		verify(doctoresRepository).save("{}");
	}

	@Test
	void saveUpdatesWhenDoctoridPresent() {
		JsonObject expected = new JsonObject();
		String json = "{\"doctorid\":3}";
		when(doctoresRepository.update(json)).thenReturn(expected);
		assertSame(expected, doctoresService.save(json));
		verify(doctoresRepository).update(json);
	}
}
