package com.api.ApiLabOnline.utils;

import java.util.Collection;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/**
 * Shared helpers around Gson (de)serialization and JsonArray building.
 * Centralizes the {@code new Gson()} / manual {@code JsonArray} population
 * patterns that were duplicated across controllers, services and repositories.
 */
public final class JsonUtils {

	private static final Gson GSON = new Gson();

	private JsonUtils() {
	}

	public static Gson gson() {
		return GSON;
	}

	public static String toJson(Object src) {
		return GSON.toJson(src);
	}

	public static <T> T fromJson(String json, Class<T> classOfT) {
		return GSON.fromJson(json, classOfT);
	}

	public static JsonArray toJsonArray(Collection<JsonObject> rows) {
		JsonArray array = new JsonArray();
		addAll(array, rows);
		return array;
	}

	public static void addAll(JsonArray target, Collection<JsonObject> rows) {
		if (rows == null) {
			return;
		}
		for (JsonObject row : rows) {
			target.add(row);
		}
	}
}
