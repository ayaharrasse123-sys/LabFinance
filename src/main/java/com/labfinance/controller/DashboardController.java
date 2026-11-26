package com.labfinance.controller;

import com.labfinance.model.Project;
import com.labfinance.service.ProjectService;
import com.labfinance.service.ExpenseService;

import jakarta.inject.Named;
import jakarta.inject.Inject;
import jakarta.enterprise.context.RequestScoped;
import jakarta.annotation.PostConstruct;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Named
@RequestScoped
public class DashboardController {

    @Inject
    private ProjectService projectService;

    @Inject
    private ExpenseService expenseService;

    private List<Project> projects;
    private BigDecimal totalBudget;
    private BigDecimal totalExpenses;

    private Map<Long, BigDecimal> spending =
        new HashMap<>();

    @PostConstruct
    public void init() {

        projects = projectService.findAll();

        totalBudget = projects.stream()
            .map(Project::getBudget)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        totalExpenses = expenseService.getTotalExpenses();

        for (Project p : projects) {
            spending.put(
                p.getId(),
                expenseService.getTotalExpenses(p.getId())
            );
        }
    }

    public List<Project> getProjects() {
        return projects;
    }

    public BigDecimal getTotalBudget() {
        return totalBudget;
    }

    public BigDecimal getTotalExpenses() {
        return totalExpenses;
    }

    public BigDecimal getRemainingBudget() {
        return com.labfinance.util.BudgetCalculator.remaining(totalBudget, totalExpenses);
    }

    public int getProjectCount() {
        return projects.size();
    }

    public BigDecimal getProjectExpenses(Long id) {
        return spending.getOrDefault(id, BigDecimal.ZERO);
    }

    public BigDecimal getProjectRemaining(Project p) {
        return p.getBudget().subtract(
            getProjectExpenses(p.getId())
        );
    }

    private double percentage(BigDecimal spent, BigDecimal budget) {
        return com.labfinance.util.BudgetCalculator.utilization(budget, spent);
    }

    public double getUtilization() {
        return percentage(totalExpenses, totalBudget);
    }

    public double getProjectUtilization(Project p) {
        return percentage(
            getProjectExpenses(p.getId()),
            p.getBudget()
        );
    }

    public int getProgress(Project p) {
        return (int) Math.min(
            100, getProjectUtilization(p)
        );
    }

    public String getStatus(Project p) {
        return com.labfinance.util.BudgetCalculator.status(
            p.getBudget(), getProjectExpenses(p.getId()));
    }

    public String getSeverity(Project p) {

        if (getProjectRemaining(p).signum() < 0)
            return "danger";

        double usage = getProjectUtilization(p);

        if (usage >= 100) return "danger";
        if (usage >= 80) return "warn";

        return "success";
    }

    public long getAlertCount() {
        return projects.stream()
            .filter(p -> getProjectUtilization(p) >= 80
                || getProjectRemaining(p).signum() < 0)
            .count();
    }
}

