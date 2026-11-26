package com.labfinance.controller;

import jakarta.inject.Named;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.ServletException;

@Named
@RequestScoped
public class AuthController {

    public String logout() throws ServletException {

        FacesContext context =
            FacesContext.getCurrentInstance();

        HttpServletRequest request =
            (HttpServletRequest)
            context.getExternalContext().getRequest();

        request.logout();

        context.getExternalContext().invalidateSession();

        return "/index.xhtml?faces-redirect=true";
    }
}
