package com.labfinance.controller;

import com.labfinance.model.Project;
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
public class ProjectController implements Serializable {

    @Inject
    private ProjectService projectService;

    private List<Project> projects;
    private Project selectedProject;

    @PostConstruct
    public void init() {
        refresh();
        selectedProject = new Project();
    }

    public void refresh() {
        projects = projectService.findAll();
    }

    public void prepareNew() {
        selectedProject = new Project();
    }

    public void edit(Long id) {
        selectedProject = projectService.findById(id);
    }

    public void save() {
        try {
            if (selectedProject.getId() == null) {
                projectService.create(selectedProject);
            } else {
                projectService.update(selectedProject);
            }

            refresh();
            selectedProject = new Project();

            message(FacesMessage.SEVERITY_INFO,
                    "Project saved successfully");

        } catch (Exception e) {
            FacesContext.getCurrentInstance().validationFailed();
            message(FacesMessage.SEVERITY_ERROR,
                    "Unable to save project. Check your input.");
        }
    }

    public void delete(Long id) {
        try {
            projectService.delete(id);
            refresh();

            message(FacesMessage.SEVERITY_INFO,
                    "Project deleted successfully");

        } catch (Exception e) {
            message(FacesMessage.SEVERITY_ERROR,
                    "Unable to delete project. It may contain expenses.");
        }
    }

    private void message(FacesMessage.Severity severity,
                         String text) {
        FacesContext.getCurrentInstance().addMessage(
            null, new FacesMessage(severity, text, null)
        );
    }

    public List<Project> getProjects() {
        return projects;
    }

    public Project getSelectedProject() {
        return selectedProject;
    }

    public void setSelectedProject(Project selectedProject) {
        this.selectedProject = selectedProject;
    }
}
