package com.ipl.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.ipl.entity.Player;

public class FetchPlayer {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();

        cfg.configure();

        cfg.addAnnotatedClass(Player.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();

        Player p = session.get(Player.class, 7);

        System.out.println(p);

        session.close();
        factory.close();
    }
}