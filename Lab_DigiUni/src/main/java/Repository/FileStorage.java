package Repository;

import Domain.University;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.util.Optional;

public class FileStorage {
    private static final Logger logger = LogManager.getLogger();
    private static final String FILE_NAME = "university_data.dat";

    public static synchronized void save(University university) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(university);
            logger.info("Дані успішно збережено у файл.");
        } catch (IOException e) {
            System.out.println("Помилка збереження файлу: " + e.getMessage());
            logger.error("Помилка збереження файлу", e);
        }
    }

    public static Optional<University> load() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("Файл збереження не знайдено. Створено новий чистий Університет.");
            logger.warn("Файл збереження не знайдено. Створено новий чистий Університет.");
            return Optional.empty();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            University loadedUni = (University) ois.readObject();
            System.out.println("Дані успішно завантажено з файлу!");
            logger.info("Дані успішно завантажено з файлу!");

            return Optional.of(loadedUni);

        } catch (Exception e) {
            System.out.println("Файл збереження не знайдено або пошкоджено. Створено новий чистий Університет.");
            logger.warn("Файл збереження пошкоджено або сталася помилка читання. Створено новий чистий Університет.", e);
            return Optional.empty();
        }
    }
}
