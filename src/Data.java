import java.io.IOException;
import java.io.RandomAccessFile;

public class Data {
    FilePath filePath = new FilePath();
    private final int userSize = 1400;
    private final int flightSize = 68;

    private static Data data;

    static {
        try {
            data = new Data();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Data() throws IOException {
        FlightGenerator flightGenerator = new FlightGenerator();
        Flight[] flights = new Flight[20];

        flights = flightGenerator.rand(flights);

        writeFlightsInFile(flights);
    }

    public static Data getInstance() {
        return data;
    }

    public int getUserSize() {
        return userSize;
    }

    public int getFlightSize() {
        return flightSize;
    }

    /**
     * A function that will write a Record(s) from the flight file.
     */
    public void writeFlightsInFile(Flight[] flights) throws IOException {
        RandomAccessFile allFlightsFile = new RandomAccessFile(filePath.getFlightsFileAddress(), "rw");

        allFlightsFile.seek(0);

        for (int i = 0; i < 20; i++) {
            allFlightsFile.writeInt(flights[i].getFlightId());
            allFlightsFile.writeChars(fixString(flights[i].getFlightOrigin()));
            allFlightsFile.writeChars(fixString(flights[i].getFlightDestination()));
            allFlightsFile.writeChars(fixString(flights[i].getFlightDay()));
            allFlightsFile.writeInt(flights[i].getFlightTime());
        }
    }

    /**
     * A function that will return fix a length of field.
     */
    public String fixString(String input) {
        String fix = "";

        if (input.length() > 10)
            return fix;
        else {
            fix = input;
            for (int i = input.length(); i < 10; i++)
                fix += " ";
        }
        return fix;
    }
}
