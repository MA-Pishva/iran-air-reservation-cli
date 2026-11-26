import java.nio.file.Path;
import java.nio.file.Paths;

public class FilePath {
    private final Path basePath = Paths.get(".").normalize().toAbsolutePath();
    private final String flightsFileAddress = basePath.resolve("All-Flights.txt").toString();
    private final String usersFileAddress = basePath.resolve("All-Users.txt").toString();

    public FilePath() {
    }

    public String getFlightsFileAddress() {
        return flightsFileAddress;
    }

    public String getUsersFileAddress() {
        return usersFileAddress;
    }
}
