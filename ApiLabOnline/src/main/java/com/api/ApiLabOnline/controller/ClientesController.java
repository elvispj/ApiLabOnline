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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.ApiLabOnline.services.ClientesService;

@RestController
@RequestMapping(path="api/v1/clientes")
public class ClientesController {
	@Autowired
	private ClientesService clientesService;
	
	private Logger log = LogManager.getLogger(ClientesController.class);
	
	@GetMapping("/all/")
	public String getAll(){
		log.info("get all");
		return JsonUtils.toJson(clientesService.all());
	}
	
	@GetMapping("/list/")
	public String getList(@RequestParam("limit") int limit,@RequestParam("offset") int offset){
		log.info("Si llego all limit["+limit+"] offset["+offset+"]");
		return JsonUtils.toJson(clientesService.list(limit, offset));
	}
	
	@GetMapping("/search/{clienteid}")
	public String getById(@PathVariable("clienteid") Long clienteid){
		log.info("Search ById "+clienteid);
		return JsonUtils.toJson(clientesService.findById(clienteid));
	}
	
	@GetMapping("/searchByLike/{parametro}")
	public String getByLike(@PathVariable("parametro") String parametro){
		log.info("Search ByLike "+parametro);
		return JsonUtils.toJson(clientesService.findByLike(parametro));
	}
	
	@PostMapping("/save")
	public String saveUpdate(@RequestBody String jsonCliente){
		log.info("Save "+jsonCliente);
		return JsonUtils.toJson(clientesService.save(jsonCliente));
	}

}
