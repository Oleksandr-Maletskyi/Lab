package Registry;

import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private University university;

    private List<Department> departments;

    public Faculty(String name, University university){
        this.name = name;
        this.university = university;
        this.departments = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public University getUniversity(){
        return university;
    }

    public List<Department> getDepartments(){
        return departments;
    }
}
