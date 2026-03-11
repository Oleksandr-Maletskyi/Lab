package Registry;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class UniversityLogicTest {

    // Перевіряємо, чи правильно створюється студент із коректними даними
    @Test
    void testValidStudentCreation() {
        University uni = new University("Національний Університет");
        Faculty fac = new Faculty("Факультет ІТ", uni);
        Department dept = new Department("Кафедра інженерії ПЗ", fac);

        Student student = new Student("Олександр Малецький", dept, 2, 5, LocalDate.of(2000, 1, 1));

        assertEquals("Олександр Малецький", student.getName());
        assertEquals(2, student.getCourse());
        assertEquals(5, student.getGroup());
    }

    // Перевіряємо, чи спрацьовує ваш захист від неправильного курсу
    @Test
    void testInvalidCourseThrowsException() {
        University uni = new University("Універ");
        Faculty fac = new Faculty("Фак", uni);
        Department dept = new Department("Каф", fac);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Student("Тестовий Студент", dept, 5, 2, LocalDate.of(2000, 1, 1)); // 5-й курс - це помилка
        });

        // Перевіряємо, чи містить помилка правильний текст
        assertTrue(exception.getMessage().contains("Курс має бути від 1 до 4"));
    }

    // Перевіряємо захист від неправильної групи
    @Test
    void testInvalidGroupThrowsException() {
        University uni = new University("Універ");
        Faculty fac = new Faculty("Фак", uni);
        Department dept = new Department("Каф", fac);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Student("Тестовий Студент", dept, 1, 7, LocalDate.of(2000, 1, 1)); // 7-ма група - це помилка
        });

        assertTrue(exception.getMessage().contains("Група має бути від 1 до 6"));
    }

    // Перевіряємо отримання університету через кафедру
    @Test
    void testDelegateMethods() {
        University uni = new University("НаУКМА");
        Faculty fac = new Faculty("Факультет інформатики", uni);
        Department dept = new Department("Кафедра мережевих технологій", fac);
        Student student = new Student("Іван Іванов", dept, 1, 1, LocalDate.of(2000, 1, 1));

        assertEquals("НаУКМА", student.getUniversity().getName());
        assertEquals("Факультет інформатики", student.getFaculty().getName());
    }

    // Перевіряємо, чи правильно студент додається до списку кафедри
    @Test
    void testAddStudentToDepartment() {
        University uni = new University("Універ");
        Faculty fac = new Faculty("Фак", uni);
        Department dept = new Department("Каф", fac);
        Student student = new Student("Анна", dept, 3, 3, LocalDate.of(2000, 1, 1));

        dept.addStudent(student);

        assertEquals(1, dept.getStudents().size());
        assertTrue(dept.getStudents().contains(student));
    }
}
