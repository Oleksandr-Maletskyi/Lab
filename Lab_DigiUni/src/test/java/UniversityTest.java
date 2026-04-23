package Domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UniversityTest {

    private University university;

    @BeforeEach
    void setUp() {
        university = new University("Могила", "НаУКМА", "Київ", "Борисоглібська");
    }

    @Test
    void testUniversityInitialization() {
        assertNotNull(university.getAccountsMap());
        assertEquals("НаУКМА", university.getShortName());
    }

    @Test
    void testAddAccountToMap() {
        Account acc = new Account("testLogin", "123", Role.USER);
        university.getAccountsMap().put(acc.getLogin(), acc);

        assertTrue(university.getAccountsMap().containsKey("testLogin"));
        assertEquals(acc, university.getAccountsMap().get("testLogin"));
    }

    @Test
    void testRemoveAccountFromMap() {
        Account acc = new Account("deleteMe", "123", Role.USER);
        university.getAccountsMap().put(acc.getLogin(), acc);
        university.getAccountsMap().remove("deleteMe");

        assertFalse(university.getAccountsMap().containsKey("deleteMe"));
    }

    @Test
    void testGenerateUniqueStudentId() {
        long id1 = university.getNextStudentId();
        long id2 = university.getNextStudentId();

        assertNotEquals(id1, id2);
        assertTrue(id2 > id1);
    }

    @Test
    void testAccountDataUpdate() {
        Account acc = new Account("log", "pass", Role.USER);
        acc.setPassword("newPass");
        acc.setRole(Role.MANAGER);

        assertEquals("newPass", acc.getPassword());
        assertEquals(Role.MANAGER, acc.getRole());
    }
}
