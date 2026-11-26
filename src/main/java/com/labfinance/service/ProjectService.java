package com.labfinance.service;

import com.labfinance.model.Project;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
@Transactional
public class ProjectService {

    @PersistenceContext(unitName = "LabFinancePU")
    private EntityManager em;

    public List<Project> findAll() {
        return em.createQuery(
            "SELECT p FROM Project p ORDER BY p.id",
            Project.class
        ).getResultList();
    }

    public Project findById(Long id) {
        return em.find(Project.class, id);
    }

    public void create(Project project) {
        em.persist(project);
    }

    public Project update(Project project) {
        return em.merge(project);
    }

    public void delete(Long id) {
        Project project = em.find(Project.class, id);
        if (project != null) {
            em.remove(project);
        }
    }
}
