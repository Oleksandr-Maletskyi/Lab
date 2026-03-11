package Registry;

import java.time.LocalDate;

class Teacher extends Person {
    private String subject;

    public Teacher(String name, Department department, String subject, LocalDate birthDate) {
        super(name, department, birthDate);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "Викладач: " + name + " | Вік: " + getAge() + " | Предмет: " + subject;
    }
}
