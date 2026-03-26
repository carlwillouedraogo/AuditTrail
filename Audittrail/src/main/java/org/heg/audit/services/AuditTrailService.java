package org.heg.audit.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.heg.audit.entity.Audit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuditTrailService {

    @PersistenceContext
    EntityManager em;

    @Transactional
    public void addAuditEvent(Audit audit) {
        em.persist(audit);
    }

    public List<Audit> getAudit(){
        TypedQuery<Audit> audit = em.createQuery("SELECT a FROM Audit a",Audit.class).setMaxResults(10);
        return audit.getResultList();
    }

}
