package Registry;

import java.util.ArrayList;
import java.util.List;

public class University {
    private String name;

    private List<Faculty> faculties;

    public University(String name) {
        this.name = name;
        this.faculties = new ArrayList<>(); // Ініціалізуємо порожній список
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public String getName() {
        return name;
    }
    public List<Faculty> getFaculties(){
        return faculties;
    }
}
