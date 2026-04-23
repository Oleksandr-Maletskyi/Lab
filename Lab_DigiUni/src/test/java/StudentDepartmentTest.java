package Domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class StudentDepartmentTest {

    private Department department;
    private Student student;

    @BeforeEach
    void setUp() {
        department = new Department(1L, "Кафедра чогось", null, 1, 101);
        student = new Student(1L, "Малецький", "Олександр", "Іванович",
                LocalDate.of(2005, 5, 5), "email@test", 123456,
                department, 2, 1, 2022, Form.BUDGET, State.STUDYING);
    }

    @Test
    void testAddStudentToDepartment() {
        department.getStudents().add(student);
        assertTrue(department.getStudents().contains(student));
        assertEquals(1, department.getStudents().size());
    }

    @Test
    void testRemoveStudentFromDepartment() {
        department.getStudents().add(student);
        department.getStudents().remove(student);
        assertFalse(department.getStudents().contains(student));
        assertEquals(0, department.getStudents().size());
    }

    @Test
    void testStudentRetainsCorrectDepartmentReference() {
        assertEquals(department, student.getDepartment());
    }

    @Test
    void testStudentDataUpdate() {
        // Імітація атомарного оновлення (блок synchronized, який ми робили)
        student.setName("Олексій");
        student.setCourse(3);
        student.setState(State.ACADEMICLEAVE);

        assertEquals("Олексій", student.getName());
        assertEquals(3, student.getCourse());
        assertEquals(State.ACADEMICLEAVE, student.getState());
    }

    @Test
    void testChangeDepartmentLogic() {
        Department newDept = new Department(2L,"Кафдера якась", null, 3, 303);

        // Імітуємо логіку переведення студента
        Department oldDept = student.getDepartment();
        oldDept.getStudents().remove(student);
        student.setDepartment(newDept);
        newDept.getStudents().add(student);

        assertEquals(newDept, student.getDepartment());
        assertTrue(newDept.getStudents().contains(student));
        assertFalse(oldDept.getStudents().contains(student));
    }

    @Test
    void testDepartmentDataUpdate() {
        department.setName("Комп'ютерних наук");
        department.setKorpus(5);

        assertEquals("Комп'ютерних наук", department.getName());
        assertEquals(5, department.getKorpus());
    }
}
