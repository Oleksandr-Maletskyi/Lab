package Registry;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private String name;
    private Faculty faculty;
    private List<Teacher> teachers;
    private List<Student> students;

    public Department(String name, Faculty faculty){
        this.name = name;
        this.faculty = faculty;
        this.teachers = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public List<Student> getStudents() {
        return students;
    }

    public String getName() {
        return name;
    }
}
