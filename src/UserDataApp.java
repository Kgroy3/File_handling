import java.io.*;

public class UserDataApp {
    public static void main(String[] args) {
        try {
            File file = new File("users.txt");
            if (!file.exists()) {
                file.createNewFile();
            }

            BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
            writer.write("Name: Mohan");
            writer.newLine();
            writer.write("Email: mohan@gmail.com");
            writer.newLine();
            writer.write("Phone: 1234567890");
            writer.newLine();
            writer.write("------------------");
            writer.newLine();
            writer.close();

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
