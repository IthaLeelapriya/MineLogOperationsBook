package com.demo.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.demo.entity.Equipment;
import com.demo.util.HibernateUtil;

public class EquipmentDAO {

    public void save(Equipment equipment) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(equipment);

        tx.commit();
        session.close();
    }

    public Equipment getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Equipment eq = session.get(Equipment.class, id);
        session.close();
        return eq;
    }
}