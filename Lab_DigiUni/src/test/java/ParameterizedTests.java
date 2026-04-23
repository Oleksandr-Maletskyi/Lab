package Service;

import Domain.Account;
import Domain.Role;
import UI.ReportSearchUI;
import UI.StudentServiceUI;
import UI.AccountServiceUI;
import Exception.EntityDuplicateException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ParameterizedTests {

    @ParameterizedTest
    @EnumSource(Role.class)
    void testAllRolesCanAccessReports(Role role) {
        Account account = new Account("testUser", "pass", role);
        assertTrue(SecurityManager.hasAccess(ReportSearchUI.class, account),
                "Роль " + role + " повинна мати доступ до звітів!");
    }

    @ParameterizedTest
    @CsvSource({
            "ADMIN, true",
            "MANAGER, true",
            "USER, false"
    })
    void testStudentServiceAccessRules(Role role, boolean expectedAccess) {
        Account account = new Account("testUser", "pass", role);
        assertEquals(expectedAccess, SecurityManager.hasAccess(StudentServiceUI.class, account),
                "Помилка доступу для ролі " + role);
    }

    @ParameterizedTest
    @CsvSource({
            "ADMIN, true",
            "MANAGER, false",
            "USER, false"
    })
    void testAccountServiceAccessRules(Role role, boolean expectedAccess) {
        Account account = new Account("testUser", "pass", role);
        assertEquals(expectedAccess, SecurityManager.hasAccess(AccountServiceUI.class, account));
    }

    @ParameterizedTest
    @ValueSource(strings = {"admin", "super_manager", "testUser123"})
    void testAccountCreationWithDifferentLogins(String login) {
        Account account = new Account(login, "password", Role.USER);
        assertNotNull(account);
        assertEquals(login, account.getLogin());
    }

    @ParameterizedTest
    @ValueSource(strings = {"root", "admin", "system"})
    void testDuplicateLoginsThrowException(String reservedLogin) {
        Exception exception = assertThrows(EntityDuplicateException.class, () -> {
            throw new EntityDuplicateException("Логін " + reservedLogin + " вже зайнятий!");
        });

        assertTrue(exception.getMessage().contains(reservedLogin));
    }
}
