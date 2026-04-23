package Exception;

import Domain.Department;
import Domain.Teacher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionsTest {

    @Test
    void testEntityDuplicateExceptionMessage() {
        String errorMessage = "Цей логін вже зайнятий!";
        EntityDuplicateException exception = assertThrows(EntityDuplicateException.class, () -> {
            throw new EntityDuplicateException(errorMessage);
        });

        assertEquals(errorMessage, exception.getMessage());
    }

    @Test
    void testAccessDeniedExceptionMessage() {
        String errorMessage = "Доступ заборонено: потрібні права рівня MANAGER.";
        AccessDeniedException exception = assertThrows(AccessDeniedException.class, () -> {
            throw new AccessDeniedException(errorMessage);
        });

        assertEquals(errorMessage, exception.getMessage());
    }

    @Test
    void testTeacherDontHavePermissionExceptionMessage() {
        String errorMessage = "Завідувачем може стати лише викладач цієї кафедри";
        TeacherDontHavePermissionException exception = assertThrows(TeacherDontHavePermissionException.class, () -> {
            throw new TeacherDontHavePermissionException(errorMessage);
        });

        assertEquals(errorMessage, exception.getMessage());
    }

    @Test
    void testTeacherDepartmentValidationLogic() {
        Department dept1 = new Department(1L, "Кафедра чогось", null, 1, 101);
        Department dept2 = new Department(2L,"Кафдера якась", null, 3, 303);

        Teacher teacher = new Teacher();
        teacher.setDepartment(dept2);

        Exception exception = assertThrows(TeacherDontHavePermissionException.class, () -> {
            if (!teacher.getDepartment().equals(dept1)) {
                throw new TeacherDontHavePermissionException("Wrong department");
            }
        });

        assertEquals("Wrong department", exception.getMessage());
    }
}
