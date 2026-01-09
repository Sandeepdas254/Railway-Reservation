package railway;

import java.util.Random;

public class Ticket {
    private static int idCounter = 1000;
    private int ticketId;
    private String pnr;
    private Train train;
    private Passenger passenger;
    private String bookingDate;
    private int seatNumber;
    private String status; // CONFIRMED or CANCELLED

    public Ticket(Train train, Passenger passenger, String bookingDate, int seatNumber) {
        this.ticketId = ++idCounter;
        this.train = train;
        this.passenger = passenger;
        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.status = "CONFIRMED";
        this.pnr = generatePNR();
    }

    private String generatePNR() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        sb.append(train.getTrainNumber().substring(0, Math.min(3, train.getTrainNumber().length())));
        for (int i = 0; i < 5; i++) sb.append(chars.charAt(r.nextInt(chars.length())));
        return sb.toString();
    }

    public double calculateRefund() {
        // Simple refund: 50% of ticket price
        return train.getTicketPrice() * 0.5;
    }

    // getters and setters
    public String getPnr() { return pnr; }
    public Train getTrain() { return train; }
    public Passenger getPassenger() { return passenger; }
    public String getStatus() { return status; }
    public void setStatus(String s) { status = s; }

    public void displayTicket() {
        System.out.println("----- TICKET -----");
        System.out.println("PNR: " + pnr);
        passenger.displayPassengerInfo();
        System.out.println("Train: " + train.getTrainName() + " (" + train.getTrainNumber() + ")");
        System.out.println("From: " + train.getSource() + " To: " + train.getDestination());
        System.out.println("Seat#: " + seatNumber + " | Status: " + status);
        System.out.println("------------------");
    }
}
