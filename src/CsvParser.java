import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class CsvParser {
    public List<User> parse(String filePath){
        try(var lines  = Files.lines(Paths.get(filePath))){
         return lines.skip(1)
                 .map(this::lineToUser)
                 .filter(Objects::nonNull)
                 .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private User lineToUser(String line) {
        String[] columns = line.split(",");
        if (columns.length < 5) return null;


        String email = columns[2].trim();


        if (!isValidEmail(email)) {
            return null;
        }
        return new User(

                Integer.parseInt(columns[0].trim()),
                columns[1].trim(),
                email,
                Integer.parseInt(columns[3].trim()),
                Boolean.parseBoolean(columns[4].trim())
        );

    }
    private boolean isValidEmail(String email) {
        return email != null &&
                email.contains("@") &&
                email.contains(".");
    }


}
