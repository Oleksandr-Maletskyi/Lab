package Service;

import Domain.*;
import Repository.DataLoader;
import Repository.FileStorage;
import UI.*;
import Exception.AccessDeniedException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;

import static Domain.Role.*;
import static UI.Validator.*;
import static UI.Validator.readValidAccount;

public class Main {
    private static final Logger logger = LogManager.getLogger();

    static void main() {
        Scanner scanner = new Scanner(System.in);
        //University myUni = new DataLoader().myUni();
        University myUni = FileStorage.load()
                .orElseGet(() -> new University("Могила", "НаУКМА", "Київ", "Борисоглібська"));

        Thread autosaveThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(60000);

                    FileStorage.save(myUni);
                    logger.info("Фонове автозбереження виконано.");

                } catch (InterruptedException e) {
                    logger.warn("Потік автозбереження було перервано.");
                    break;
                }
            }
        });
        autosaveThread.setDaemon(true);
        autosaveThread.start();

        while(true) {
            Account currentAccount = readValidAccount(scanner, myUni);
            logger.info("Авторизувався користувач: {}", currentAccount);
            System.out.println("DigiUni");

            while (true) {
                int choice = 0;
                if (currentAccount.getRole().equals(USER)) choice = readValidInt(scanner, "1. Звіти \n0. Повернутися в меню \nОберіть дію вводячи відповідне значення в консоль: ", 0, 1);
                else if (currentAccount.getRole().equals(MANAGER)) choice = readValidInt(scanner, "1. Звіти \n2. Дії над студентом \n3. Дії над викладачам  \n4. Дії над кафедрою \n5. Дії над факультетом \n6. Зберегти дані \n0. Повернутися в меню \nОберіть дію вводячи відповідне значення в консоль: ", 0, 6);
                else if (currentAccount.getRole().equals(ADMIN)) choice = readValidInt(scanner, "1. Звіти \n2. Дії над студентом \n3. Дії над викладачам  \n4. Дії над кафедрою \n5. Дії над факультетом \n6. Зберегти дані \n7. Дії над акаунтами \n0. Повернутися в меню \nОберіть дію вводячи відповідне значення в консоль: ", 0, 7);

                if (choice == 0){
                    FileStorage.save(myUni);
                    logger.info("Закінчив роботу користувач: {}", currentAccount);
                    break;
                }

                try {
                    switch (choice) {
                        case 1:
                            if (!SecurityManager.hasAccess(ReportSearchUI.class, currentAccount))
                                throw new AccessDeniedException("Доступ заборонено до Звітів.");
                            ReportSearchUI.UI(myUni, currentAccount.getRole());
                            break;

                        case 2:
                            if (!SecurityManager.hasAccess(StudentServiceUI.class, currentAccount))
                                throw new AccessDeniedException("Доступ заборонено: потрібні права рівня MANAGER для роботи зі студентами.");
                            StudentServiceUI.UI(myUni);
                            break;

                        case 3:
                            if (!SecurityManager.hasAccess(TeacherServiceUI.class, currentAccount))
                                throw new AccessDeniedException("Доступ заборонено: потрібні права рівня MANAGER для роботи з викладачами.");
                            TeacherServiceUI.UI(myUni);
                            break;

                        case 4:
                            if (!SecurityManager.hasAccess(DepartmentServiceUI.class, currentAccount))
                                throw new AccessDeniedException("Доступ заборонено для роботи з кафедрами.");
                            DepartmentServiceUI.UI(myUni);
                            break;

                        case 5:
                            if (!SecurityManager.hasAccess(FacultyServiceUI.class, currentAccount))
                                throw new AccessDeniedException("Доступ заборонено для роботи з факультетами.");
                            FacultyServiceUI.UI(myUni);
                            break;

                        case 6:
                            FileStorage.save(myUni);
                            break;

                        case 7:
                            if (!SecurityManager.hasAccess(AccountServiceUI.class, currentAccount))
                                throw new AccessDeniedException("Доступ заборонено: керувати акаунтами може лише ADMIN.");
                            AccountServiceUI.UI(myUni);
                            break;
                        default:
                            break;
                    }
                } catch (AccessDeniedException e) {

                    System.out.println(e.getMessage());
                    logger.warn("Спроба несанкціонованого доступу. Користувач: {}. Причина: {}", currentAccount.getLogin(), e.getMessage());
                }
            }
        }
    }
}
    //Дописати хоч даталоудер, ліпше ІО зробити звіти додати оптіонал, кастомні помилки, логування, тести і далі по списку.
    //Дописати логування для АкаунтСервіса warn, дописати логування для Репорт і Серч, зробити логування в файл, дописати антоації, серіалізацію і збереження також 20 тестів, використати рекорд чи сілд, дописати в звіти звіт з акаунтами логін пароль тільк для адміна.
