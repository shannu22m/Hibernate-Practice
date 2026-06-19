package com.example.productdemo;

import java.util.*;
import org.hibernate.*;

public class ProductDAO {
	
	private static SessionFactory sessionFactory;
	
	public ProductDAO() {
		sessionFactory=Utility.getSessionFactory();
	}
	private Session getSession() {
		return sessionFactory.openSession();
	}
	
	public void save(Product p) {
		Session session=getSession();
		Transaction tx=session.beginTransaction();
		session.persist(p);
		tx.commit();
		session.close();
	}
	
	public void find(int id) {
		Session session = getSession();
		Product product = session.find(Product.class, id);
		if(product!=null)
		System.out.println(product);
		else
		System.out.println("Product Not Found");
		session.close();
	}
	public void findAll() {
		Session session=getSession();
		List<Product> products = session.createQuery("FROM Product",Product.class).list();
		products.forEach(p->{
			System.out.println(p);
		});
		session.close();
	}
	
	public void update(Product p) {
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		session.merge(p);
 		tx.commit();
		session.close();
	}
	
	public void delete(int id) {
		Session session=getSession();
		Transaction tx =session.beginTransaction();
		Product product= session.find(Product.class, id);
		if(product!=null) {
			session.remove(product);
		}
		tx.commit();
		session.close();
	}		
}
