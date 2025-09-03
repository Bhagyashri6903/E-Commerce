package com.dsp.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.dsp.entities.Product;

import jakarta.persistence.Query;

@Repository
public class ProductDAO {

	@Autowired
	SessionFactory factory;

	public String insertData(Product pt) {

		Session session = null;
		Transaction tx = null;
		String msg = null;

		try {
			session = factory.openSession();
			tx = session.beginTransaction();
			session.persist(pt);
			tx.commit();
			msg = "Data is inserted!";
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
		} finally {
			if (session != null) {
				session.close();
			}
		}

		return msg;
	}

	public String deleteData(int p_id) {

		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		Product pr = ss.get(Product.class, p_id);
		ss.remove(pr);

		tr.commit();
		ss.close();

		return "Data is deleted!";
	}

	public String updateData(Product pt, int p_id) {

		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		Product pr = ss.get(Product.class, p_id);
		
		pr.setName(pt.getName());

		ss.merge(pr);

		tr.commit();
		ss.close();

		return "Data is updated!";
	}

	public Product getSingleData(int p_id) {

		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "from Product where p_id=:p_id";

		Query query = ss.createQuery(hqlQuery, Product.class);
		query.setParameter("p_id", p_id);
		Product pt = (Product) query.getSingleResult();

		tr.commit();
		ss.close();

		return pt;
	}

	public List<Product> getAllRecord() {

		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "from Product";

		Query query = ss.createQuery(hqlQuery, Product.class);
		List<Product> list = query.getResultList();

		tr.commit();
		ss.close();

		return list;
	}

}