package dataAccess;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Serialization {
    public static void saveObject(Object obj, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(obj);
            System.out.println("Saved successfully in: " + filePath);
        } catch (IOException e) {
            System.out.println("Error while saving: " + e.getMessage());
        }

    }

    public static Object loadObject(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("File does not exist: " + filePath);
            return null;
        } else {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
                Object obj = ois.readObject();
                System.out.println("Loaded successfully from: " + filePath);
                return obj;
            } catch (ClassNotFoundException | IOException e) {
                System.out.println("Error while loading: " + ((Exception)e).getMessage());
                return null;
            }
        }
    }
}
