package com.dsp.service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dsp.dao.ProductDAO;
import com.dsp.entities.Product;

@Service
public class ProductService {

	@Autowired
	ProductDAO dao;

	public String insertData(Product pt) {
		String msg = dao.insertData(pt);
		if (Objects.isNull(msg)) {
			msg = "Data is not Inserted.";
		}
		return msg;
	}

	public String deleteData(int p_id) {
		String msg = dao.deleteData(p_id);
		return msg;
	}

	public String updateData(Product pt, int p_id) {
		String msg = dao.updateData(pt, p_id);
		return msg;
	}

	public Product getSingleData(int p_id) {
		Product pt = dao.getSingleData(p_id);
		return pt;
	}

	public List<Product> getAllRecord() {
		List<Product> list = dao.getAllRecord();
		return list;
	}

}