import java.io.IOException;
import java.io.RandomAccessFile;

public class FlightGenerator {

    private final int numOfFlights = 20;

    public FlightGenerator() {
    }

    /**
     * A function that creates a random list of 20 flights.
     */
    public Flight[] rand(Flight[] flights) throws IOException {
        FilePath filePath = new FilePath();
        RandomAccessFile usersFile = new RandomAccessFile(filePath.getUsersFileAddress(), "rw");
        flights = new Flight[this.numOfFlights];
        boolean exist;

        String[] cities = {"Shiraz", "Tehran", "Yazd", "Mashhad", "Esfahan", "Qom"};
        String[] days = {"Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday"};
        int[] time = {8, 10, 12, 14, 16, 18};

        for (int index = 0; index < this.numOfFlights; index++) {
            Flight f1 = new Flight();
            f1.setFlightOrigin(cities[((int) (Math.random() * 6))]);
            do {
                f1.setFlightDestination(cities[((int) (Math.random() * 6))]);
            } while (f1.getFlightDestination().equals(f1.getFlightOrigin()));
            f1.setFlightDay(days[((int) (Math.random() * 6))]);
            f1.setFlightTime(time[((int) (Math.random() * 6))]);
            f1.setFlightId(3000 + ((int) (Math.random() * 100)));

            exist = checkFlightNotExistInFlightArray(flights, f1);

            if (exist) {
                index--;
                continue;
            }
            exist = checkFlightNotPurchased(f1);
            if (exist) {
                index--;
                continue;
            } else
                flights[index] = f1;
        }

        return flights;
    }

    /**
     * A function that will read a field from the user file.
     */
    public String readFieldUser(RandomAccessFile usersFile, int position) throws IOException {
        usersFile.seek(position);
        String field = "";

        for (int i = 0; i < 10; i++)
            field += usersFile.readChar();

        return field;
    }

    /**
     * The function that checks the flight that is currently built is not the same as the flights that are already built in flights list.
     */
    public boolean checkFlightNotExistInFlightArray(Flight[] flights, Flight flight) {
        boolean exist = false;

        for (int i = 0; i < flights.length; i++) {
            if (flights[i] != null) {
                if ((flights[i].getFlightOrigin().equals(flight.getFlightOrigin()) && flights[i].getFlightDestination().equals(flight.getFlightDestination()) && flights[i].getFlightDay().equals(flight.getFlightDay()) && flights[i].getFlightTime() == (flight.getFlightTime())) || flights[i].getFlightId() == flight.getFlightId()) {
                    exist = true;
                    break;
                }
            }
        }
        return exist;
    }

    /**
     * The function that checks the flight that is currently built is not the same as the flights that are users purchased in user flight purchased list.
     */
    public boolean checkFlightNotPurchased(Flight f1) throws IOException {
        FilePath filePath = new FilePath();
        boolean exist = false;
        RandomAccessFile usersFile = new RandomAccessFile(filePath.getUsersFileAddress(), "rw");

        for (int i = 0; i < usersFile.length() / 1400; i++) {
            Flight flight = new Flight();
            usersFile.seek(((long) 1400 * i) + 40);
            for (int j = 0; j < 20; j++) {
                flight.setFlightId(usersFile.readInt());
                flight.setFlightOrigin(readFieldUser(usersFile, (1400 * i) + 44).trim());
                flight.setFlightDestination(readFieldUser(usersFile, (1400 * i) + 64).trim());
                flight.setFlightDay(readFieldUser(usersFile, (1400 * i) + 84).trim());
                flight.setFlightTime(usersFile.readInt());
                if ((flight.getFlightOrigin().equals(f1.getFlightOrigin()) && flight.getFlightDestination().equals(f1.getFlightDestination()) && flight.getFlightDay().equals(f1.getFlightDay()) && flight.getFlightTime() == (f1.getFlightTime())) || flight.getFlightId() == f1.getFlightId()) {
                    exist = true;
                    break;
                }
            }
        }
        return exist;
    }
}
