package Registry;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {

    // Створення тестових акаунтів (Менеджер та Користувач)
    public static List<Account> loadAccounts() {
        List<Account> accounts = new ArrayList<>();

        // Акаунт менеджера (має повний доступ до CRUD)
        accounts.add(new Account("admin", "admin123", Role.MANAGER));

        // Акаунт звичайного користувача (має доступ лише до пошуку)
        accounts.add(new Account("user", "user123", Role.USER));

        return accounts;
    }

    // Наповнення бази університету
    public static University loadUniversityData() {

        University naukma = new University("НаУКМА");

        Faculty fi = new Faculty("Факультет інформатики", naukma);
        naukma.addFaculty(fi); // додаємо в список

        Department netDept = new Department("Кафедра мережевих технологій", fi);
        fi.addDepartment(netDept); // додаємо в список

        Student student1 = new Student("Малецький Олександр Вікторович", netDept, 1, 5, LocalDate.of(2008, 9, 1));
        netDept.addStudent(student1);

        Teacher teacher1 = new Teacher("Хтось Хтось Хтось", netDept, "Програмування", LocalDate.of(1995, 5, 15));
        netDept.addTeacher(teacher1);

        return naukma;
    }
}
