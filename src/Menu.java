import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.*;

public class Menu {
    Data data = Data.getInstance();
    FilePath filePath = new FilePath();
    Color color = new Color();
    Error error = new Error();
    Message message = new Message();
    ExistRecordsNum existRecordsNum = new ExistRecordsNum();
    RandomAccessFile flightsFile = new RandomAccessFile(filePath.getFlightsFileAddress(), "rw");
    RandomAccessFile usersFile = new RandomAccessFile(filePath.getUsersFileAddress(), "rw");

    public Menu() throws IOException {
        menu1();
    }

    /**
     * first Menu
     */
    public void menu1() throws IOException {
        while (true) {
            System.out.printf("\n%70s", message.welcome);
            System.out.println("\n");
            System.out.printf("%30s%30s%30s", color.textGreen + "1-Sign Up", "2-Login", "3-Exit" + color.textReset);
            System.out.println("\n");
            System.out.println(color.textCyan + "Please Select An Option : " + color.textReset);

            Scanner input = new Scanner(System.in);
            String number = input.nextLine();
            number = checkInput(number);

            if (number.equals("1") || (number.equals("Sign Up"))) {
                signUp();
            } else if (number.equals("2") || (number.equals("Login"))) {
                logIn();
            } else if (number.equals("3") || (number.equals("Exit")))
                exit();
            else
                System.out.println(error.invalidInputError);
        }
    }

    /**
     * Second menu
     */
    public void menu2(String userName) throws IOException {
        while (true) {
            System.out.printf("\n%70s", message.welcome);
            System.out.println("\n");
            System.out.printf("%s%s%s%s", color.textGreen +
                    "1-Show list of all flights\n",
                    "2-Search flights\n",
                    "3-Show your flights you have purchased\n",
                    "4_Logout\n" + color.textReset);
            System.out.println("\n");
            System.out.println(color.textCyan + "Please select An option number : " + color.textReset);

            Scanner inputMenu = new Scanner(System.in);
            String number = inputMenu.nextLine();
            number = checkInput(number);

            switch (number) {
                case "1":
                    showAllFlightExist();
                    break;
                case "2":
                    searchFlight(userName);
                    break;
                case "3":
                    showPurchasedFlights(userName);
                    break;
                case "4":
                    Menu menu = new Menu();

                    break;
                default:
                    System.err.println(error.invalidInputError);
                    continue;
            }
        }
    }

    /**
     * A function that takes your username and if there is no username
     * in data it also takes your password and creates your account.
     */
    public void signUp() throws IOException {
        User user = new User();
        boolean check = false;
        System.out.println(color.boldIHCyan + "UserName : " + color.textReset);
        Scanner in = new Scanner(System.in);

        String inputUser = in.nextLine();
        inputUser = checkInput(inputUser);
        inputUser = data.fixString(inputUser);

        if (inputUser.equals("")) {
            System.out.println(error.fixString);
            return;
        }

        user.setUserName(inputUser);

        check = checkUserNotExist(inputUser);

        if (!check) {
            System.out.println(color.boldIHCyan + "Password : " + color.textReset);
            String inputPassword = in.nextLine();
            in.reset();

            inputPassword = data.fixString(inputPassword);
            if (inputPassword.equals("")) {
                System.out.println(error.fixString);
                return;
            }

            user.setPassword(inputPassword);

            writeUserName(user);
            checkUserCreated(inputUser);
        } else
            return;

    }

    /**
     * A function that takes your username and password and logs you into your account.
     */
    public void logIn() throws IOException {
        boolean check;
        System.out.println(color.boldIHCyan + "Please Enter Your UserName : " + color.textReset);
        Scanner in = new Scanner(System.in);

        String inputUser = in.nextLine();
        inputUser = checkInput(inputUser);

        inputUser = data.fixString(inputUser);
        check = checkUserExist(inputUser);
        if (!check)
            return;

        else {
            in.reset();
            System.out.println(color.boldIHCyan + "Please Enter Your Password : " + color.textReset);
            String inputPassword = in.nextLine();
            inputPassword = data.fixString(inputPassword);
            check = checkPassword(inputPassword, inputUser);
            if (!check)
                return;
            else {
                System.out.println(message.loginWelcome + inputUser.trim() + color.textReset);
                menu2(inputUser);
            }
        }
    }

    /**
     * A function for which takes the input entered by you and removes
     * the extra spaces at the beginning and end of the string.
     */
    public String checkInput(String input) {
        String validInput = "";
        int beg = 0;
        int end = 0;

        for (int i = 0; i < input.length(); i++)
            if (input.charAt(i) != ' ') {
                beg = i;
                break;
            }

        for (int j = input.length() - 1; j >= 0; j--) {
            if (input.charAt(j) != ' ') {
                end = j + 1;
                break;
            }
        }

        validInput = input.substring(beg, end);

        return validInput;
    }

    /**
     * A function that shows all the flights on the file.
     */
    public void showAllFlightExist() throws IOException {
        Flight flight = new Flight();

        System.out.printf("%-20s %-20s %-20s %-20s %-20s", color.boldTextYellow + "Flight-Id", "Flight-Origin", "Flight-Destination", "Flight-Day", "Flight-Time" + color.textReset);
        System.out.println("");

        for (int i = 0; i < 20; i++) {
            flight = readRecordFlight(flightsFile, i);
            System.out.println(flight);
        }
        while (true) {
            System.out.println(color.textGreen + color.backgroundBlack + "Press enter to back to the menu." + color.textReset);
            Scanner in = new Scanner(System.in);
            if (in.nextLine() != null)
                break;
        }
    }

    public void searchFlight(String userName) throws IOException {
        System.out.printf("\n%70s", message.flightInfo);
        System.out.println(color.boldTextYellow + "Flight-Origin : " + color.textReset);
        Scanner in = new Scanner(System.in);

        String input = in.nextLine();
        input = checkInput(input);

        ArrayList<Integer> recordsNum = new ArrayList<>();
        for (int i = 0; i < 20; i++)
            recordsNum.add(i, i);

        existRecordsNum = findOriginFlight(input, recordsNum);

        if (!existRecordsNum.getExist()) {
            System.out.println(error.flightError);
            return;
        }

        System.out.println(color.boldTextYellow + "Flight-Destination : " + color.textReset);
        input = in.nextLine();
        input = checkInput(input);

        recordsNum = existRecordsNum.getRecordsNum();
        existRecordsNum = findDestinationFlight(input, recordsNum);

        if (!existRecordsNum.getExist()) {
            System.out.println(error.flightError);
            return;
        }

        System.out.println(color.boldTextYellow + "Flight-Day : " + color.textReset);
        input = in.nextLine();
        input = checkInput(input);

        recordsNum = existRecordsNum.getRecordsNum();
        existRecordsNum = findDayFlight(input, recordsNum);

        if (!existRecordsNum.getExist()) {
            System.out.println(error.flightError);
            return;
        }

        System.out.println(color.boldTextYellow + "Flight-Time : " + color.textReset);
        input = in.nextLine();
        input = checkInput(input);

        recordsNum = existRecordsNum.getRecordsNum();
        existRecordsNum = findTimeFlight(Integer.parseInt(input), recordsNum);

        if (!existRecordsNum.getExist()) {
            System.out.println(error.flightError);
            return;
        }

        recordsNum = existRecordsNum.getRecordsNum();
        checkPurchase(recordsNum.get(0), userName);
        return;
    }

    /**
     * A function that checks if you want to buy the flight
     * and adds it to the shopping list if you want to buy.
     */
    public void checkPurchase(int recordNum, String userName) throws IOException {
        while (true) {
            Flight flight = new Flight();

            System.out.println(color.textBlack + color.backgroundYellow + "To continue buy a flight, enter 1 to cancel the purchase enter 2." + color.textReset);
            Scanner in = new Scanner(System.in);
            boolean exist = false;
            String number = in.nextLine();
            number = checkInput(number);

            if (number.equals("1")) {
                flight = readRecordFlight(flightsFile, recordNum);
                exist = checkPurchasedExist(userName, flight);

                if (!exist) {
                    for (int i = 0; i < usersFile.length() / data.getUserSize(); i++) {

                        if (readFieldUser(usersFile, data.getUserSize() * i).equals(userName)) {

                            for (int j = 0; j < 20; j++) {

                                usersFile.seek(((long) data.getUserSize() * i) + ((long) j * data.getFlightSize()) + 40);

                                if (usersFile.readInt() == 0) {
                                    usersFile.seek(((long) data.getUserSize() * i) + ((long) j * data.getFlightSize()) + 40);
                                    usersFile.writeInt(flight.getFlightId());
                                    usersFile.writeChars(data.fixString(flight.getFlightOrigin()));
                                    usersFile.writeChars(data.fixString(flight.getFlightDestination()));
                                    usersFile.writeChars(data.fixString(flight.getFlightDay()));
                                    usersFile.writeInt(flight.getFlightTime());
                                    break;
                                }
                            }
                        }
                    }
                    System.out.println(message.addFlight);
                    break;
                } else {
                    System.out.println(error.purchasedExist);
                    break;
                }

            } else if (number.equals("2")) {
                System.out.println(message.cancelPurchase);
                break;
            } else {
                System.err.println(error.invalidInputError);
                continue;
            }
        }
    }

    /**
     * A function that checks to make sure your account is created or not.
     */
    public void checkUserCreated(String inputUser) throws IOException {
        boolean exist = false;

        for (int i = 0; i < usersFile.length() / data.getUserSize(); i++) {
            if (readFieldUser(usersFile, data.getUserSize() * i).equals(inputUser))
                exist = true;
        }
        if (exist)
            System.out.println(message.addUser);
        else
            System.out.println(error.randomError);
    }

    /**
     * A function that checks that this user name does not exist with this name.
     */
    public boolean checkUserExist(String inputUser) throws IOException {
        boolean exist = false;

        for (int i = 0; i < usersFile.length() / data.getUserSize(); i++) {
            if (readFieldUser(usersFile, data.getUserSize() * i).equals(inputUser))
                exist = true;
        }
        if (!exist)
            System.out.println(error.userError);
        return exist;
    }

    /**
     * A function that checks whether your account password is correct when logging in to your account.
     */
    public boolean checkPassword(String inputPassword, String userName) throws IOException {
        boolean exist = false;

        for (int i = 0; i < usersFile.length() / data.getUserSize(); i++) {
            if (readFieldUser(usersFile, data.getUserSize() * i).equals(userName)) {
                if (readFieldUser(usersFile, data.getUserSize() * i + 20).equals(inputPassword))
                    exist = true;
            }
        }

        if (!exist)
            System.out.println(error.passwordError);
        return exist;
    }

    /**
     * A function that checks if your account already exists when creating an account.
     */
    public boolean checkUserNotExist(String inputUser) throws IOException {
        boolean exist = false;
        String userName = "";

        for (int i = 0; i < usersFile.length() / data.getUserSize(); i++) {
            userName = readFieldUser(usersFile, i * data.getUserSize());
            if (userName.equals(inputUser))
                exist = true;
        }
        if (exist)
            System.out.println(error.userErrorExist);
        return exist;
    }

    /**
     * A function that shows all purchased flights.
     */
    public void showPurchasedFlights(String userName) throws IOException {
        boolean exist = false;
        Flight flight = new Flight();
        int num = 0;

        for (int i = 0; i < usersFile.length() / data.getUserSize(); i++) {
            if (readFieldUser(usersFile, data.getUserSize() * i).equals(userName)) {
                for (int j = 0; j < 20; j++) {
                    usersFile.seek(((long) data.getUserSize() * i) + ((long) j * data.getFlightSize()) + 40);
                    if (usersFile.readInt() != 0) {
                        usersFile.seek(((long) data.getUserSize() * i) + ((long) j * data.getFlightSize()) + 40);
                        if (num == 0) {
                            System.out.printf("%-20s %-20s %-20s %-20s %-20s", color.boldTextYellow + "Flight-Id", "Flight-Origin", "Flight-Destination", "Flight-Day", "Flight-Time" + color.textReset);
                            System.out.println("");
                        }
                        flight.setFlightId(usersFile.readInt());
                        flight.setFlightOrigin(readFieldUser(usersFile, (data.getUserSize() * i) + (j * data.getFlightSize()) + 44).trim());
                        flight.setFlightDestination(readFieldUser(usersFile, (data.getUserSize() * i) + (j * data.getFlightSize()) + 64).trim());
                        flight.setFlightDay(readFieldUser(usersFile, (data.getUserSize() * i) + (j * data.getFlightSize()) + 84).trim());
                        flight.setFlightTime(usersFile.readInt());
                        System.out.println(flight);
                        num++;
                        exist = true;
                    } else
                        break;
                }
            }
        }
        if (!exist) {
            System.out.println(error.purchasedFlights);
            return;
        }

        while (true) {
            System.out.println(color.textGreen + color.backgroundBlack + "Press enter to back to the menu." + color.textReset);
            Scanner in = new Scanner(System.in);
            String input = in.nextLine();
            if (in != null)
                break;
        }
    }

    /**
     * A function that checks when adding a flight to the flight list
     * to see if the flight already exists in your flight list.
     */
    public boolean checkPurchasedExist(String userName, Flight flight) throws IOException {
        boolean exist = false;

        for (int i = 0; i < usersFile.length() / data.getUserSize(); i++) {
            if (readFieldUser(usersFile, data.getUserSize() * i).equals(userName)) {
                for (int j = 0; j < 20; j++) {
                    usersFile.seek(((long) data.getUserSize() * i) + ((long) j * data.getFlightSize()) + 40);
                    if (usersFile.readInt() == flight.getFlightId())
                        exist = true;
                }
            }
        }
        return exist;
    }

    /**
     * A function to check for sure to exit the program.
     */
    public void exit() {
        while (true) {

            System.out.println(message.ensureExit);
            System.out.printf("%-20s%-20s", color.textGreen + "1-Yes", "2-No" + color.textReset);
            System.out.println("");

            Scanner input = new Scanner(System.in);
            String exitChoose = input.nextLine();
            exitChoose = checkInput(exitChoose);

            if (exitChoose.equals("1") || exitChoose.equals("Yes"))
                System.exit(0);

            else if (exitChoose.equals("2") || exitChoose.equals("No"))
                break;

            else {
                System.out.println(error.exit);
                continue;
            }
        }
    }

    /**
     * A function that will read a field from the flight file.
     */
    public String readFieldFlight(RandomAccessFile flightsFile, int position) throws IOException {
        flightsFile.seek(position);
        String field = "";

        for (int i = 0; i < 10; i++)
            field += flightsFile.readChar();

        return field;
    }

    /**
     * A function that will read a Record(Fields) from the flight file.
     */
    public Flight readRecordFlight(RandomAccessFile flightsFile, int recordNumber) throws IOException {
        Flight flight = new Flight();

        flightsFile.seek((long) recordNumber * data.getFlightSize());

        flight.setFlightId(flightsFile.readInt());
        flight.setFlightOrigin(checkInput(readFieldFlight(flightsFile, (recordNumber) * data.getFlightSize() + 4)));
        flight.setFlightDestination(checkInput(readFieldFlight(flightsFile, (recordNumber) * data.getFlightSize() + 24)));
        flight.setFlightDay(checkInput(readFieldFlight(flightsFile, (recordNumber) * data.getFlightSize() + 44)));
        flight.setFlightTime(flightsFile.readInt());

        return flight;
    }

    /**
     * A function that has two inputs, including record numbers and flight origins.
     * This function looks at the number of records you entered in the input and finds flights with this origin and returns its record number you entered.
     * Also, if it does not find a flight, it will return a false boolean, and if it does, it will return true boolean.
     */
    public ExistRecordsNum findOriginFlight(String origin, ArrayList<Integer> recordsNum) throws IOException {
        Flight flight = new Flight();
        ExistRecordsNum existRecordsNum = new ExistRecordsNum();
        ArrayList<Integer> recordsNumExist = new ArrayList<>();
        int num = 0;

        for (int i = 0; i < recordsNum.size(); i++) {
            flight = readRecordFlight(flightsFile, recordsNum.get(i));
            if (flight.getFlightOrigin().equals(origin)) {
                if (num == 0) {
                    System.out.printf("%-20s %-20s %-20s %-20s %-20s", color.boldTextYellow + "Flight-Id", "Flight-Origin", "Flight-Destination", "Flight-Day", "Flight-Time" + color.textReset);
                    System.out.println("");
                }
                existRecordsNum.setExist(true);
                System.out.println(flight);
                recordsNumExist.add(num, recordsNum.get(i));
                num++;
            }
        }
        existRecordsNum.setRecordsNum(recordsNumExist);
        return existRecordsNum;
    }

    /**
     * A function that has two inputs, including record numbers and flight destination.
     * This function looks at the number of records you entered in the input and finds flights with this destination and returns its record number you entered.
     * Also, if it does not find a flight, it will return a false boolean, and if it does, it will return true boolean.
     */
    public ExistRecordsNum findDestinationFlight(String destination, ArrayList<Integer> recordsNum) throws IOException {
        Flight flight = new Flight();
        ExistRecordsNum existRecordsNum = new ExistRecordsNum();
        ArrayList<Integer> recordsNumExist = new ArrayList<>();
        int num = 0;

        for (int i = 0; i < recordsNum.size(); i++) {
            flight = readRecordFlight(flightsFile, recordsNum.get(i));
            if (flight.getFlightDestination().equals(destination)) {
                if (num == 0) {
                    System.out.printf("%-20s %-20s %-20s %-20s %-20s", color.boldTextYellow + "Flight-Id", "Flight-Origin", "Flight-Destination", "Flight-Day", "Flight-Time" + color.textReset);
                    System.out.println("");
                }
                existRecordsNum.setExist(true);
                System.out.println(flight);
                recordsNumExist.add(num, recordsNum.get(i));
                num++;
            }
        }
        existRecordsNum.setRecordsNum(recordsNumExist);
        return existRecordsNum;
    }

    /**
     * A function that has two inputs, including record numbers and flight day.
     * This function looks at the number of records you entered in the input and finds flights with this day and returns its record number you entered.
     * Also, if it does not find a flight, it will return a false boolean, and if it does, it will return true boolean.
     */
    public ExistRecordsNum findDayFlight(String day, ArrayList<Integer> recordsNum) throws IOException {
        Flight flight = new Flight();
        ExistRecordsNum existRecordsNum = new ExistRecordsNum();
        ArrayList<Integer> recordsNumExist = new ArrayList<>();
        int num = 0;

        for (int i = 0; i < recordsNum.size(); i++) {
            flight = readRecordFlight(flightsFile, recordsNum.get(i));
            if (flight.getFlightDay().equals(day)) {
                if (num == 0) {
                    System.out.printf("%-20s %-20s %-20s %-20s %-20s", color.boldTextYellow + "Flight-Id", "Flight-Origin", "Flight-Destination", "Flight-Day", "Flight-Time" + color.textReset);
                    System.out.println("");
                }
                existRecordsNum.setExist(true);
                System.out.println(flight);
                recordsNumExist.add(num, recordsNum.get(i));
                num++;
            }
        }
        existRecordsNum.setRecordsNum(recordsNumExist);
        return existRecordsNum;
    }

    /**
     * A function that has two inputs, including record numbers and flight time.
     * This function looks at the number of records you entered in the input and finds flights with this time and returns its record number you entered.
     * Also, if it does not find a flight, it will return a false boolean, and if it does, it will return true boolean.
     */
    public ExistRecordsNum findTimeFlight(int time, ArrayList<Integer> recordsNum) throws IOException {
        Flight flight = new Flight();
        ExistRecordsNum existRecordsNum = new ExistRecordsNum();
        ArrayList<Integer> recordsNumExist = new ArrayList<>();
        int num = 0;

        for (int i = 0; i < recordsNum.size(); i++) {
            flight = readRecordFlight(flightsFile, recordsNum.get(i));
            if (flight.getFlightTime() == time) {
                if (num == 0) {
                    System.out.printf("%-20s %-20s %-20s %-20s %-20s", color.boldTextYellow + "Flight-Id", "Flight-Origin", "Flight-Destination", "Flight-Day", "Flight-Time" + color.textReset);
                    System.out.println("");
                }
                existRecordsNum.setExist(true);
                System.out.println(flight);
                recordsNumExist.add(num, recordsNum.get(i));
                num++;
            }
        }
        existRecordsNum.setRecordsNum(recordsNumExist);
        return existRecordsNum;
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
     * A function that will write a Record(s) to the user file.
     */
    public void writeUserName(User user) throws IOException {
        usersFile.seek(usersFile.length());

        usersFile.writeChars(data.fixString(user.getUserName()));
        usersFile.writeChars(data.fixString(user.getPassword()));
        for (int i = 0; i < user.getFlightArray().length; i++) {
            if (user.getFlightArray()[i] == null) {
                usersFile.writeInt(0);
                usersFile.writeChars("          ");
                usersFile.writeChars("          ");
                usersFile.writeChars("          ");
                usersFile.writeInt(0);
            } else {
                usersFile.writeInt(user.getFlightArray()[i].getFlightId());
                usersFile.writeChars(data.fixString(user.getFlightArray()[i].getFlightOrigin()));
                usersFile.writeChars(data.fixString(user.getFlightArray()[i].getFlightDestination()));
                usersFile.writeChars(data.fixString(user.getFlightArray()[i].getFlightDay()));
                usersFile.writeInt(user.getFlightArray()[i].getFlightTime());
            }
        }
    }
}
