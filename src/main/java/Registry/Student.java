package Registry;

import java.time.LocalDate;

public class Student extends Person{

    private int course;
    private int group;

    public Student(String name, Department department, int course, int group, LocalDate birthDate) {
        super(name, department, birthDate);
        setCourse(course);
        setGroup(group);
    }

    public void setCourse(int course){
        if (course < 1 || course > 4){
            throw new IllegalArgumentException("Помилка! Курс має бути від 1 до 4. Ви ввели: " + course);
        }
        this.course = course;
    }

    public void setGroup(int group){
        if (group < 1 || group > 6){
            throw new IllegalArgumentException("Помилка! Група має бути від 1 до 6. Ви ввели: " + group);
        }
        this.group = group;
    }

    public int getCourse() {
        return course;
    }

    public int getGroup() {
        return group;
    }

    @Override
    public String toString() {
        // Ми можемо викликати getAge(), бо успадкували його від Person!
        return "Студент: " + name + " | Вік: " + getAge() + " | Курс: " + course + " | Група: " + group;
    }
}
