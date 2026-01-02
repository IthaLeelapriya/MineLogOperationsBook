package com.demo.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.demo.entity.EquipmentUsage;
import com.demo.util.HibernateUtil;

public class EquipmentUsageDAO {

    public void save(EquipmentUsage eu) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(eu);

        tx.commit();
        session.close();
    }

    public EquipmentUsage getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        EquipmentUsage eu = session.get(EquipmentUsage.class, id);
        session.close();
        return eu;
    }
}