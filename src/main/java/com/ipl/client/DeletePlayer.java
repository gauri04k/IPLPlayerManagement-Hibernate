package com.ipl.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.ipl.entity.Player;

public class DeletePlayer {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();

        cfg.configure();

        cfg.addAnnotatedClass(Player.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Player p = session.get(Player.class, 7);

        session.delete(p);

        tx.commit();

        System.out.println("Player Deleted Successfully");

        session.close();
        factory.close();
    }
}