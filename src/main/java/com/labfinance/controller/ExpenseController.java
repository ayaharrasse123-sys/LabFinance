package com.labfinance.controller;

import com.labfinance.model.Expense;
import com.labfinance.model.Project;
import com.labfinance.service.ExpenseService;
import com.labfinance.service.ProjectService;

import jakarta.inject.Named;
import jakarta.inject.Inject;
import jakarta.faces.view.ViewScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.annotation.PostConstruct;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ExpenseController implements Serializable {

    @Inject
    private ExpenseService expenseService;

    @Inject
    private ProjectService projectService;

    private List<Expense> expenses;
    private List<Project> projects;
    private Expense selectedExpense;
    private Long projectId;

    @PostConstruct
    public void init() {
        refresh();
        prepareNew();
    }

    public void refresh() {
        expenses = expenseService.findAll();
        projects = projectService.findAll();
    }

    public void prepareNew() {
        selectedExpense = new Expense();
        projectId = null;
    }

    public void save() {
        try {
            Project project = projectService.findById(projectId);

            if (project == null) {
                throw new IllegalArgumentException("Invalid project");
            }

            selectedExpense.setProject(project);
            expenseService.create(selectedExpense);

            refresh();
            prepareNew();

            message(FacesMessage.SEVERITY_INFO,
                    "Expense registered successfully");

        } catch (Exception e) {
            FacesContext.getCurrentInstance().validationFailed();

            message(FacesMessage.SEVERITY_ERROR,
                    "Unable to register expense");
        }
    }

    public void delete(Long id) {
        try {
            expenseService.delete(id);
            refresh();

            message(FacesMessage.SEVERITY_INFO,
                    "Expense deleted successfully");

        } catch (Exception e) {
            message(FacesMessage.SEVERITY_ERROR,
                    "Unable to delete expense");
        }
    }

    private void message(FacesMessage.Severity severity,
                         String text) {
        FacesContext.getCurrentInstance().addMessage(
            null, new FacesMessage(severity, text, null)
        );
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public Expense getSelectedExpense() {
        return selectedExpense;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
}
