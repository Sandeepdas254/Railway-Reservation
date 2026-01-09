 package railway;

public class Train {
    private String trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private int totalSeats;
    private int availableSeats;
    private double ticketPrice;

    public Train(String trainNumber, String trainName, String source, String destination,
                 int totalSeats, double ticketPrice) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.ticketPrice = ticketPrice;
    }

    public synchronized void bookSeat() throws Exception {
        if (availableSeats <= 0) throw new Exception("No seats available");
        availableSeats--;
    }

    public synchronized void cancelSeat() {
        if (availableSeats < totalSeats) availableSeats++;
    }

    // getters
    public String getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getAvailableSeats() { return availableSeats; }
    public double getTicketPrice() { return ticketPrice; }

    public void displayTrainInfo() {
        System.out.printf("%s | %s | %s -> %s | Seats: %d%n",
            trainNumber, trainName, source, destination, availableSeats);
    }
}
