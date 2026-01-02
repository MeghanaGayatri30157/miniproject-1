package com.mining.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mining.entity.MineSite;
import com.mining.util.HibernateUtil;

public class MineSiteDAO {

    public void save(MineSite mine) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(mine);

        tx.commit();
        session.close();
    }

    public MineSite getById(int mineId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        MineSite mine = session.get(MineSite.class, mineId);
        session.close();
        return mine;
    }

    public void update(MineSite mine) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(mine);

        tx.commit();
        session.close();
    }

    public void delete(int mineId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        MineSite mine = session.get(MineSite.class, mineId);
        if (mine != null) {
            session.delete(mine);
        }

        tx.commit();
        session.close();
    }
}
