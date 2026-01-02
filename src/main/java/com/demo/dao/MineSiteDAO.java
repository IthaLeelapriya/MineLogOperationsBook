package com.demo.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.demo.entity.MineSite;
import com.demo.util.HibernateUtil;

public class MineSiteDAO {

    public void save(MineSite mineSite) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(mineSite);

        tx.commit();
        session.close();
    }

    public MineSite getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        MineSite ms = session.get(MineSite.class, id);
        session.close();
        return ms;
    }

    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        MineSite ms = session.get(MineSite.class, id);
        if (ms != null) {
            session.remove(ms);
        }

        tx.commit();
        session.close();
    }
}