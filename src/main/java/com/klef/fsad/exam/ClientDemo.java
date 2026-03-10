package com.klef.fsad.exam;

import java.util.List;
import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
 public static void main(String args[])
 {
  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();
  Session s = sf.openSession();

  Transaction tx = s.beginTransaction();

  // Insert Records
  Invoice i1 = new Invoice("Invoice 1", new Date(), "Pending");
  Invoice i2 = new Invoice("Invoice 2", new Date(), "Success");

  s.persist(i1);
  s.persist(i2);

  tx.commit();

  // HQL Query to View All Records
  String hql = "from Invoice";

  Query<Invoice> q = s.createQuery(hql, Invoice.class);

  List<Invoice> list = q.getResultList();

  for(Invoice invo : list)
  {
   System.out.println(invo.getId()+" "+invo.getName()+" "+invo.getDate()+" "+invo.getStatus());
  }

  s.close();
 }
}