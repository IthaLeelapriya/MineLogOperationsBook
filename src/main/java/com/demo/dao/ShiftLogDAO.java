package com.demo.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.demo.entity.ShiftLog;
import com.demo.util.HibernateUtil;

public class ShiftLogDAO {

    public void save(ShiftLog shiftLog) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(shiftLog);

        tx.commit();
        session.close();
    }

    public ShiftLog getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        ShiftLog sl = session.get(ShiftLog.class, id);
        session.close();
        return sl;
    }
}