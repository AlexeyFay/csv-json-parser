
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;


public class JsonWriter {
    public void write(List<User> users, String filePath) {
        try (PrintWriter writer = new PrintWriter(filePath)) {
            writer.println("[");
            for (int i = 0; i < users.size(); i++) {
                User user = users.get(i);
                writer.println("  {");
                writer.println("    \"id\": " + user.id() + ",");
                writer.println("    \"name\": \"" + user.name() + "\",");
                writer.println("    \"email\": \"" + user.email() + "\",");
                writer.println("    \"age\": " + user.age());
                writer.println("  }" + (i < users.size() - 1 ? "," : ""));
            }
            writer.println("]");
        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи файла", e);
        }
    }

}
