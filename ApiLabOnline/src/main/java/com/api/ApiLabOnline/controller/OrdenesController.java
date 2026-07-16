package com.api.ApiLabOnline.controller;

import com.api.ApiLabOnline.utils.JsonUtils;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.ApiLabOnline.services.OrdenesService;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@RestController
@RequestMapping(path="api/v1/ordenes")
@CrossOrigin("*")
public class OrdenesController {
	@Autowired
	private OrdenesService ordenesService;
	
	@PostMapping("/list")
	public String getAllPDataTable(){
		JsonObject response = new JsonObject();
		JsonArray list = ordenesService.listOrdenes(10, 1);
		response.addProperty("data", (list!=null ? list.toString() : "[]"));
		response.addProperty("totalRecords", (list!=null ? list.size() : 0));
		response.addProperty("filteredRecords", "");
		return JsonUtils.toJson(response);
	}
	
	@GetMapping("/list")
	public String getAll(){
		return JsonUtils.toJson(ordenesService.listOrdenes(10000, 1));
	}
	
	@GetMapping("/search/{ordenid}")
	public String getById(@PathVariable("ordenid") Long ordenid){
		return JsonUtils.toJson(ordenesService.findById(ordenid));
	}
	
	@PostMapping("/save")
	public String saveUpdate(@RequestBody String jsonOrden){
		return JsonUtils.toJson(ordenesService.save(jsonOrden));
	}
}
