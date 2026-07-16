package com.api.ApiLabOnline.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.google.gson.JsonObject;

@ExtendWith(MockitoExtension.class)
class JsonObjectRowMapperTest {

	@Mock
	private ResultSet resultSet;

	@Mock
	private ResultSetMetaData metaData;

	@Test
	void mapRowMapsAllColumnsToTrimmedStrings() throws Exception {
		when(resultSet.getMetaData()).thenReturn(metaData);
		when(metaData.getColumnCount()).thenReturn(2);
		when(metaData.getColumnLabel(1)).thenReturn("nombre");
		when(metaData.getColumnLabel(2)).thenReturn("edad");
		when(resultSet.getObject(1)).thenReturn("  Juan  ");
		when(resultSet.getObject(2)).thenReturn(30);

		JsonObject result = new JsonObjectRowMapper().mapRow(resultSet, 0);

		assertEquals("Juan", result.get("nombre").getAsString());
		assertEquals("30", result.get("edad").getAsString());
	}

	@Test
	void mapRowMapsNullColumnToEmptyString() throws Exception {
		when(resultSet.getMetaData()).thenReturn(metaData);
		when(metaData.getColumnCount()).thenReturn(1);
		when(metaData.getColumnLabel(1)).thenReturn("apellido");
		when(resultSet.getObject(1)).thenReturn(null);

		JsonObject result = new JsonObjectRowMapper().mapRow(resultSet, 0);

		assertEquals("", result.get("apellido").getAsString());
	}
}
