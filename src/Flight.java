public class Flight {
    private String flightOrigin;
    private String flightDestination;
    private String flightDay;
    private int flightTime;
    private int flightId;

    public Flight() {
    }

    public void setFlightOrigin(String flightOrigin) {
        this.flightOrigin = flightOrigin;
    }

    public void setFlightDestination(String flightDestination) {
        this.flightDestination = flightDestination;
    }

    public void setFlightDay(String flightDay) {
        this.flightDay = flightDay;
    }

    public void setFlightTime(int flightTime) {
        this.flightTime = flightTime;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    public String getFlightOrigin() {
        return flightOrigin;
    }

    public String getFlightDestination() {
        return flightDestination;
    }

    public int getFlightId() {
        return flightId;
    }

    public String getFlightDay() {
        return flightDay;
    }

    public int getFlightTime() {
        return flightTime;
    }

    @Override
    public String toString() {
        Color color = new Color();
        return String.format(color.textBlack + "%-13d %-27s %-27s %-27s %-20s", this.flightId, color.textCyan + this.flightOrigin, color.textCyan + this.flightDestination, color.textMagenta + this.flightDay, color.textBlack + this.flightTime);
    }
}
