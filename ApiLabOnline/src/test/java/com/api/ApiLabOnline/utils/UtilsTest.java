package com.api.ApiLabOnline.utils;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Timestamp;

import org.junit.jupiter.api.Test;

class UtilsTest {

	@Test
	void getFechaActualIsNotNull() {
		String fecha = Utils.getFechaActual();
		assertNotNull(fecha);
	}

	@Test
	void getFechaActualMatchesExpectedPattern() {
		String fecha = Utils.getFechaActual();
		// SimpleDateFormat("yyyy-MM-dd HH:mm:dd") -> "####-##-## ##:##:##"
		assertTrue(fecha.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}"),
				"Unexpected date format: " + fecha);
	}

	@Test
	void getFechaReturnsCurrentTimestamp() {
		long before = System.currentTimeMillis();
		Timestamp fecha = Utils.getFecha();
		long after = System.currentTimeMillis();
		assertNotNull(fecha);
		assertTrue(fecha.getTime() >= before && fecha.getTime() <= after,
				"Timestamp not within expected range");
	}
}
