package railwaybookingsystem;

public class Booking {
    string bookingID;
    string trianID;
    string customerNIC;
    string customerName;
    string contact;
    int seatsBooked;

    public Booking(string bookingID, string trianID, string customerNIC, string customerName, string contact, int seatsBooked) {
        this.bookingID = bookingID;
        this.trianID = trianID;
        this.customerNIC = customerNIC;
        this.customerName = customerName;
        this.contact = contact;
        this.seatsBooked = seatsBooked;
    }
    
    public string toFileFormat() {
        return trainID + "," + customerNIC + "," + customerName + "," + contact + "," seatsBooked;
    }
    
    @override
    public string toString(){
        return "train " + trainID "| Name: " + customerName + " | NIC: " + customerNIC + " | Seats: " + seatsBooked;
    }
}
