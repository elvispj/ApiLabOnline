package com.api.ApiLabOnline.controller;

import com.api.ApiLabOnline.utils.JsonUtils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.ApiLabOnline.services.MensajesService;
import com.google.gson.JsonObject;

@RestController
@RequestMapping(path="api/v1/mensajes")
public class MensajesController {
	@Autowired
	private MensajesService mensajesService;
	
	private Logger log = LogManager.getLogger(MensajesController.class);
	
	@GetMapping("/listMensajetipos/")
	public String getMensajetipos(){
		log.info("get listMensajetipos");
		return JsonUtils.toJson(mensajesService.getMensajetipos());
	}
	
	@GetMapping("/listByClienteid/{clienteid}")
	public String getByClienteid(@PathVariable("clienteid") Long clienteid){
		log.info("Search getByDoctorid "+clienteid);
		return JsonUtils.toJson(mensajesService.listByClienteid(clienteid));
	}
	
	@GetMapping("/listByDoctorid/{doctorid}")
	public String getByDoctorid(@PathVariable("doctorid") Long doctorid){
		log.info("Search getByDoctorid "+doctorid);
		return JsonUtils.toJson(mensajesService.listByDoctorid(doctorid));
	}
	
	@GetMapping("/search/{mensajeid}")
	public String getById(@PathVariable("mensajeid") Long mensajeid){
		log.info("Search ById "+mensajeid);
		JsonObject orden =mensajesService.getById(mensajeid);
		return JsonUtils.toJson(orden);
	}
	
	@PostMapping("/save")
	public String saveUpdate(@RequestBody String jsonMensaje){
		log.info("Save "+jsonMensaje);
		return JsonUtils.toJson(mensajesService.save(jsonMensaje));
	}

}
