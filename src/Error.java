public class Error {
    Color color = new Color();
    public final String invalidInputError = color.boldTextBlack + color.backgroundRed + "Please select an valid option!!!" + color.textReset;
    public final String randomError = color.boldTextBlack + color.backgroundRed + "Something went wrong pls try again!!!" + color.textReset;
    public final String userError = color.boldTextBlack + color.backgroundRed + "Your userName does not exist!!!" + color.textReset;
    public final String passwordError = color.boldTextBlack + color.backgroundRed + "Incorrect password!!!" + color.textReset;
    public final String flightError = color.boldTextBlack + color.backgroundRed + "There are no flights with these specifications!!!" + color.textReset;
    public final String userErrorExist = color.boldTextBlack + color.backgroundRed + "Your userName already exist!!!" + color.textReset;
    public final String purchasedFlights = color.boldTextBlack + color.backgroundRed + "No flight added yet!!!" + color.textReset;
    public final String purchasedExist = color.boldTextBlack + color.backgroundRed + "This flight is already exist in your flights purchased list!!!" + color.textReset;
    public final String exit = color.boldTextBlack + color.backgroundRed + "Pls choose yes or no!!!" + color.textReset;
    public final String fixString = color.boldTextBlack + color.backgroundRed + "Your maximum username or password characters must be 10 characters!!!" + color.textReset;
}
