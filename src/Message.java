public class Message {
    Color color = new Color();
    public final String addFlight = color.boldTextBlack + color.backgroundGreen + "Your flight successfully added to list of your flight" + color.textReset;
    public final String cancelPurchase = color.boldTextBlack + color.backgroundRed + "Your purchase canceled" + color.textReset;
    public final String welcome = color.textBlue + "Welcome To Air-Iran Site" + color.textReset;
    public final String flightInfo = color.textBlue + "Pls enter your flight info to check if any flight exist.\n" + color.textReset;
    public final String addUser = color.boldTextBlack + color.backgroundGreen + "Your account is created successfully." + color.textReset;
    public final String loginWelcome = "\n\n\n\n" + color.boldTextBlack + color.backgroundYellow + "Welcome back ";
    public final String ensureExit = color.boldTextBlack + color.backgroundCyan + "Are you sure to exit the app?!" + color.textReset;
}
