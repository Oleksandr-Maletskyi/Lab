package Registry;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ЗАВАНТАЖЕННЯ ДАНИХ
        System.out.println("Завантаження бази даних...");
        List<Account> accounts = DataLoader.loadAccounts();
        University university = DataLoader.loadUniversityData();

        // АВТОРИЗАЦІЯ
        System.out.println("\n=== СИСТЕМА УПРАВЛІННЯ УНІВЕРСИТЕТОМ ===");
        System.out.print("Введіть логін: ");
        String inputLogin = scanner.nextLine();

        System.out.print("Введіть пароль: ");
        String inputPassword = scanner.nextLine();

        Account currentUser = null;
        for (Account acc : accounts) {
            if (acc.getLogin().equals(inputLogin) && acc.getPassword().equals(inputPassword)) {
                currentUser = acc;
                break;
            }
        }

        if (currentUser == null) {
            System.out.println("Помилка: Невірний логін або пароль. Доступ заборонено!");
            return;
        }

        System.out.println("\nВітаємо, " + currentUser.getLogin() + "!");

        // ГОЛОВНЕ МЕНЮ
        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n--- ГОЛОВНЕ МЕНЮ ---");
            System.out.println("1. Знайти студента (ПІБ / Курс / Група)");
            System.out.println("2. Звіт: Усі студенти");

            if (currentUser.getRole() == Role.MANAGER) {
                System.out.println("3. [Менеджер] Додати нового студента (Create)");
                System.out.println("4. [Менеджер] Оновити дані студента (Update)");
                System.out.println("5. [Менеджер] Видалити студента (Delete)");
            }

            System.out.println("0. Вихід");
            System.out.print("Оберіть дію: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            // Актуальний список усіх студентів для пошуку та перевірок
            List<Student> allStudents = getAllStudents(university);

            switch (choice) {
                case 1: // РОЗШИРЕНИЙ ПОШУК
                    System.out.println("Шукати за: 1 - ПІБ, 2 - Курсом, 3 - Групою");
                    int searchType = scanner.nextInt();
                    scanner.nextLine();

                    boolean found = false;

                    if (searchType == 1) {
                        System.out.print("Введіть ім'я (або частину): ");
                        String searchName = scanner.nextLine().toLowerCase();
                        for (Student s : allStudents) {
                            if (s.getName().toLowerCase().contains(searchName)) {
                                System.out.println("Знайдено: " + s.toString() + " | Кафедра: " + s.getDepartment().getName());
                                found = true;
                            }
                        }
                    } else if (searchType == 2) {
                        System.out.print("Введіть курс (1-4): ");
                        int searchCourse = scanner.nextInt();
                        for (Student s : allStudents) {
                            if (s.getCourse() == searchCourse) {
                                System.out.println("Знайдено: " + s.toString());
                                found = true;
                            }
                        }
                    } else if (searchType == 3) {
                        System.out.print("Введіть групу (1-6): ");
                        int searchGroup = scanner.nextInt();
                        for (Student s : allStudents) {
                            if (s.getGroup() == searchGroup) {
                                System.out.println("Знайдено: " + s.toString());
                                found = true;
                            }
                        }
                    }
                    if (!found) System.out.println("Студентів за цим критерієм не знайдено.");
                    break;

                case 2: // ЗВІТ
                    System.out.println("\n--- СПИСОК УСІХ СТУДЕНТІВ ---");
                    for (Student s : allStudents) {
                        System.out.println(s.getName() + " (" + s.getCourse() + " курс, " + s.getGroup() + " група, " + s.getAge() + " вік)");
                    }
                    System.out.println("Загальна кількість: " + allStudents.size());
                    break;

                case 3: // ДОДАВАННЯ
                    if (currentUser.getRole() != Role.MANAGER) { System.out.println("Немає доступу!"); break; }

                    System.out.print("Введіть ПІБ нового студента: ");
                    String newName = scanner.nextLine();
                    System.out.print("Введіть курс (1-4): ");
                    int newCourse = scanner.nextInt();
                    System.out.print("Введіть групу (1-6): ");
                    int newGroup = scanner.nextInt();
                    scanner.nextLine();


                    System.out.println("Введіть рік народження (наприклад, 2005):");
                    int year = Integer.parseInt(scanner.nextLine());
                    System.out.println("Введіть місяць народження (1-12):");
                    int month = Integer.parseInt(scanner.nextLine());
                    System.out.println("Введіть день народження (1-31):");
                    int day = Integer.parseInt(scanner.nextLine());

                    LocalDate newDate = LocalDate.of(year, month, day);


                    // Додає студента на першу ж кафедру в університеті
                    Department firstDept = university.getFaculties().get(0).getDepartments().get(0);

                    try {
                        Student newStudent = new Student(newName, firstDept, newCourse, newGroup, newDate);
                        firstDept.addStudent(newStudent);
                        System.out.println("Успіх! Студента додано на кафедру: " + firstDept.getName());
                    } catch (IllegalArgumentException e) {
                        System.out.println("ПОМИЛКА СТВОРЕННЯ: " + e.getMessage());
                    }
                    break;

                case 4: // ОНОВЛЕННЯ ДАНИХ
                    if (currentUser.getRole() != Role.MANAGER) { System.out.println("Немає доступу!"); break; }

                    System.out.print("Введіть точне ПІБ студента для оновлення: ");
                    String exactNameToUpdate = scanner.nextLine();
                    Student studentToUpdate = null;

                    for (Student s : allStudents) {
                        if (s.getName().equals(exactNameToUpdate)) { studentToUpdate = s; break; }
                    }

                    if (studentToUpdate != null) {
                        System.out.println("Що хочете змінити? 1 - Лише курс, 2 - Лише групу, 3 - І курс, і групу");
                        int updChoice = scanner.nextInt();

                        try {
                            if (updChoice == 1 || updChoice == 3) {
                                System.out.print("Введіть новий курс: ");
                                studentToUpdate.setCourse(scanner.nextInt());
                            }
                            if (updChoice == 2 || updChoice == 3) {
                                System.out.print("Введіть нову групу: ");
                                studentToUpdate.setGroup(scanner.nextInt());
                            }
                            System.out.println("Дані студента успішно оновлено!");
                        } catch (IllegalArgumentException e) {
                            System.out.println("ПОМИЛКА ОНОВЛЕННЯ: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Студента з таким ПІБ не знайдено.");
                    }
                    break;

                case 5: // ВИДАЛЕННЯ
                    if (currentUser.getRole() != Role.MANAGER) { System.out.println("Немає доступу!"); break; }

                    System.out.print("Введіть точне ПІБ студента для ВІДРАХУВАННЯ: ");
                    String exactNameToDelete = scanner.nextLine();
                    Student studentToDelete = null;

                    for (Student s : allStudents) {
                        if (s.getName().equals(exactNameToDelete)) { studentToDelete = s; break; }
                    }

                    if (studentToDelete != null) {
                        // Знаходимо кафедру студента і видаляємо його зі списку
                        studentToDelete.getDepartment().getStudents().remove(studentToDelete);
                        System.out.println("Студента " + studentToDelete.getName() + " успішно відраховано!");
                    } else {
                        System.out.println("Студента з таким ПІБ не знайдено.");
                    }
                    break;

                case 0: // ВИХІД
                    System.out.println("Роботу завершено. До побачення!");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Невідома команда!");
            }
        }
        scanner.close();
    }

    // Проходить по всіх факультетах і кафедрах, збираючи студентів, тут є лямбди.
    private static List<Student> getAllStudents(University uni) {
        return uni.getFaculties().stream()
                .flatMap(faculty -> faculty.getDepartments().stream())
                .flatMap(department -> department.getStudents().stream())
                .toList(); // Збираємо результат назад у List
    }
}