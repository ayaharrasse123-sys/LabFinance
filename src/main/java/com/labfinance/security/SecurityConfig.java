package com.labfinance.security;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.authentication.mechanism.http.FormAuthenticationMechanismDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.LoginToContinue;
import jakarta.security.enterprise.identitystore.DatabaseIdentityStoreDefinition;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;

@ApplicationScoped
@DatabaseIdentityStoreDefinition(
    dataSourceLookup = "jdbc/LabFinanceDS",
    callerQuery = "SELECT password_hash FROM users WHERE email = ? AND password_hash IS NOT NULL",
    groupsQuery = "SELECT role FROM users WHERE email = ?",
    hashAlgorithm = Pbkdf2PasswordHash.class
)
@FormAuthenticationMechanismDefinition(
    loginToContinue = @LoginToContinue(
        loginPage = "/login.xhtml",
        errorPage = "/login-error.xhtml",
        useForwardToLogin = false
    )
)
public class SecurityConfig {
}
