package com.example.b2ss13.repository;

import com.example.b2ss13.model.Medicine;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import javax.transaction.Transactional;
import java.util.List;

@Repository
@Transactional
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Medicine", Medicine.class).list();
    }

    public void save(Medicine medicine) {
        sessionFactory.getCurrentSession().saveOrUpdate(medicine);
    }
}