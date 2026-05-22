package com.ipl.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.sql.ordering.antlr.Factory;

import com.ipl.entity.Player;

public class InsertPlayer {
     public static void main(String args[]) {
    	    
    	 
    	 //configuration
    	 
    	 Configuration cfg = new Configuration();
    	 cfg.configure();
    	 
    	 //annotation
    	 cfg.addAnnotatedClass(Player.class);
    	 
    	 //create session
    	 
    	 SessionFactory factory = cfg.buildSessionFactory();
    	 
     //open session
    	 
    	 Session session = factory.openSession();
    	 
    	 //Transaction
    	 
    	 Transaction tx = session.beginTransaction();
    	 
    	 Player p1 = new Player(7, "Dhoni", "csk",12000);
    	 
    	 
    	 //save
    	 session.save(p1);
    	 
    	 //commit
    	 tx.commit();
    	 
    	 
    	 System.out.println(" player Inserted sucessfully");
    	 
    	 session.close();
    	 
    	 factory.close();
    	 
    	 
    	 
    	 
    	 
    	 
     }
}
