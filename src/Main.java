import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        CsvParser parser = new CsvParser();
        JsonWriter writer = new JsonWriter();

        // 1. Чтение
        List<User> users = parser.parse("src/resources/list_users.csv");


        List<User> activeUsers = users.stream()
                .filter(User::isActive)
                .collect(Collectors.toList());

        // 3. Запись
        writer.write(activeUsers, "src/resources/active_users.json");

        System.out.println("Готово! Обработано: " + activeUsers.size());

    }

}
