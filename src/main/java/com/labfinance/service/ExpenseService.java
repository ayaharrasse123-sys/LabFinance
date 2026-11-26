package com.labfinance.service;

import com.labfinance.model.Expense;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
@Transactional
public class ExpenseService {

    @PersistenceContext(unitName = "LabFinancePU")
    private EntityManager em;

    public List<Expense> findAll() {
        return em.createQuery(
            "SELECT e FROM Expense e ORDER BY e.expenseDate DESC",
            Expense.class
        ).getResultList();
    }

    public List<Expense> findByProject(Long projectId) {
        return em.createQuery(
            "SELECT e FROM Expense e WHERE e.project.id = :id",
            Expense.class
        ).setParameter("id", projectId).getResultList();
    }

    public void create(Expense expense) {
        if (expense.getAmount() == null ||
            expense.getAmount().signum() <= 0) {
            throw new IllegalArgumentException(
                "Expense amount must be positive"
            );
        }

        em.persist(expense);
    }

    public void delete(Long id) {
        Expense expense = em.find(Expense.class, id);
        if (expense != null) {
            em.remove(expense);
        }
    }

    public BigDecimal getTotalExpenses(Long projectId) {
        return em.createQuery(
            "SELECT SUM(e.amount) FROM Expense e WHERE e.project.id = :id",
            BigDecimal.class
        ).setParameter("id", projectId)
         .getResultList()
         .stream()
         .filter(value -> value != null)
         .findFirst()
         .orElse(BigDecimal.ZERO);
    }

    public BigDecimal getTotalExpenses() {
        BigDecimal total = em.createQuery(
            "SELECT SUM(e.amount) FROM Expense e",
            BigDecimal.class
        ).getSingleResult();

        return total == null ? BigDecimal.ZERO : total;
    }
}
