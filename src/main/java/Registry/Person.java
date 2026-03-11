package Registry;

import java.time.LocalDate;
import java.time.Period;

abstract public class Person {
    protected String name;
    protected Department department;

    protected LocalDate birthDate;

    public Person(String name, Department department, LocalDate birthDate){
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Помилка: Ім'я не може бути порожнім!");
        }
        this.name = name;
        this.department = department;
        this.birthDate = birthDate;
    }

    public int getAge() {
        if (birthDate == null) return 0;
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Department getDepartment(){
        return department;
    }

    public Faculty getFaculty(){
        if (this.department != null){
            return this.department.getFaculty();
        }
        return null;
    }

    public University getUniversity() {
        if (this.getFaculty() != null) {
            return this.getFaculty().getUniversity();
        }
        return null;
    }

    public String getName() {
        return name;
    }
}
