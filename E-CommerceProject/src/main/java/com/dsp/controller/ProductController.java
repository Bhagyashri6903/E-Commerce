package com.dsp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dsp.entities.Product;
import com.dsp.service.ProductService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/productinfo")
public class ProductController {

	@Autowired
	ProductService service;

	@PostMapping("/addproduct")
	public String insertData(@RequestBody Product pt) {
		String msg = service.insertData(pt);
		return msg;
	}

	@DeleteMapping("/deletebyid/{p_id}")
	public String deleteData(@PathVariable int p_id) {
		String msg = service.deleteData(p_id);
		return msg;
	}

	@PutMapping("/updatebyid/{p_id}")
	public String updateData(@RequestBody Product pt, @PathVariable int p_id) {
		String msg = service.updateData(pt, p_id);
		return msg;
	}

	@GetMapping("/getsingleproduct")
	public Product getSingleData(@RequestParam int p_id) {
		Product pt = service.getSingleData(p_id);
		return pt;
	}

	@GetMapping("/GetAllRecord")
	public List<Product> getSingleData() {
		List<Product> list = service.getAllRecord();
		return list;
	}
}