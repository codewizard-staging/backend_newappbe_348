package com.app.newappbe.repository;

import com.app.newappbe.model.Items;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;


@Component
public class ItemsRepository extends SimpleJpaRepository<Items, String> {
    private final EntityManager em;
    public ItemsRepository(EntityManager em) {
        super(Items.class, em);
        this.em = em;
    }
    @Override
    public List<Items> findAll() {
        return em.createNativeQuery("Select * from \"newappbe_554\".\"Items\"", Items.class).getResultList();
    }
}