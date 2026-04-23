package Service;

import Domain.Account;
import Domain.Role;
import UI.AccountServiceUI;
import UI.ReportSearchUI;
import UI.StudentServiceUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SecurityManagerTest {

    private Account admin;
    private Account manager;
    private Account user;

    @BeforeEach
    void setUp() {
        admin = new Account("admin_log", "pass", Role.ADMIN);
        manager = new Account("man_log", "pass", Role.MANAGER);
        user = new Account("user_log", "pass", Role.USER);
    }

    @Test
    void testAdminHasAccessToAccountService() {
        assertTrue(SecurityManager.hasAccess(AccountServiceUI.class, admin));
    }

    @Test
    void testManagerDeniedAccessToAccountService() {
        assertFalse(SecurityManager.hasAccess(AccountServiceUI.class, manager));
    }

    @Test
    void testManagerHasAccessToStudentService() {
        assertTrue(SecurityManager.hasAccess(StudentServiceUI.class, manager));
    }

    @Test
    void testUserDeniedAccessToStudentService() {
        assertFalse(SecurityManager.hasAccess(StudentServiceUI.class, user));
    }

    @Test
    void testAllRolesHaveAccessToReports() {
        assertTrue(SecurityManager.hasAccess(ReportSearchUI.class, admin));
        assertTrue(SecurityManager.hasAccess(ReportSearchUI.class, manager));
        assertTrue(SecurityManager.hasAccess(ReportSearchUI.class, user));
    }
}
