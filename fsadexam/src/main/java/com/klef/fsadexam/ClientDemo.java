package com.klef.fsadexam;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

 public static void main(String[] args) {

  SessionFactory factory =
  new Configuration()
   .configure()
   .addAnnotatedClass(Department.class)
   .buildSessionFactory();

  Session session = factory.openSession();

  Transaction tx = session.beginTransaction();

  Department d1 = new Department(
   "Computer Science",
   "Handles programming subjects",
    "12-03-2026",
   "Active"
  );
  Department d2 = new Department(
		   "ECE",
		   "Handles programming subjects",
		    "12-03-2026",
		   "Active"
		  );
  session.save(d1);
  session.save(d2);

  tx.commit();
  Transaction tx2 = session.beginTransaction();

  Department dep = session.get(Department.class, 1);

  session.delete(dep);

 tx2.commit();


  session.close();
  factory.close();
 }
}