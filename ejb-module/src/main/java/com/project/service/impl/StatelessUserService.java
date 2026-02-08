package com.project.service.impl;

import com.project.model.User;
import com.project.service.UserServiceRemote;
import com.project.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import javax.ejb.Stateless;

@Stateless
public class StatelessUserService implements UserServiceRemote {

    @Override
    public User getUserByName(String username) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        User user = session.get(User.class, username);
        session.close();
        return user;
    }

    @Override
    public void updateUser(User user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(user);
        tx.commit();
        session.close();
    }
}
