package railwaybookingsystem;

import java.io*;
import java.util.*;

public class RailwayBookingSystem {

    static ArrayList<Train> trainList = new ArrayList<>();
    static scanner scanner = new scanner(system.in);
    
    public static void main(String[] args) {
        loadTrainData();
        while(true)
        {
            System.out.println("\n== SRI LANKA RAILWAY TICKETING ");
            System.out.println("1.View Train Schedule \n2. Make a booking \n3. view Bookings \n4.Exit");
            System.out.println("Enter Choice : ");
            int choice = scanner.nextInt();
            
            switch(choice)
            {
                case 1:
                    displaySchedule();
                    break;
                case 2:
                    makeBooking();
                    break;
                case 3: 
                    readBooking();
                    break;
                case 4:
                    system.out.println("Saving and Exiting....");
                    saveTrainData();
                    system.exit(0);
                default :
                    system.out.println("Invalid Option");
                    
            }
        }
        // TODO code application logic here
        
    }
    
    
    public static void loadTrainData(){
        try{
            File file = new File("trains.txt");
            if(!file.exists()) file.createNewFile(); //create if missing
            
            BufferReader br= new BufferedReader (new FileReader(file));
            string line;
            while((line=br.readline()) != null){
                string[] data = line.split(","); //split by comma
                Train t= new Train(data[0], data[1],data[2],Integer.parseInt(data[3]), Integer.parseInt(data[4]));
                trainList.add(t);
            }
            br.close();
        }catch(IOException e){
            system.out.println("error loading trains : " + e.getMessage());
        }
    }
    
    
    public static void displayschedule(){
        system.out.println("\n---TRAIN SCHEDULE---");
        for(train t : trainList){
            system.out.println(t.toString());
        }
    }
    
    public static void makeBooking(){
        displaySchedule();
        System.out.println("\nEnter Train ID to book (T001) :");
        string tID = scanner.nextline();
        
        Train selectedTrain=null;
        for(train t : trainList) {
            if(t.getTrainID().equalsIgnorecase(tID)){
                selectedTrain= t;
                break;
            }
        }
        
        if(selectedTrain==null){
            system.out.println("Train ID Not Found");
            return;
        }
        
        System.out.println("Enter Customer NIC");
        String nic = scanner.nextline();
        system.out.println("Enter Name");
        String nic = scanner.nextline();
        System.out.println("Enter Phone");
        String nic = scanner.nextline();
        System.out.println("Enter Seats(Max 4) : ");
        String nic = scanner.nextInt();
        
        if (seats >4){
            system.out.println("Error : Cannot book more than 4 seats.");
            return;
        }
        if(seats> selectedTrain.getAvailableSeats()){
            system.out.println("Error: Not enough Seats Available.");
            return;
        }
        selectedTrain.bookseats(seats);
        Booking newbooking = new Booking(tID, nic, name, phone, seats);
        saveBookingTofile(newBooking);
        saveTrainData();
        
        system.out.println("Booking confirmed Successfully!");
    }
    
    public static void saveBookingToFile(booking b) {
        
    }
    
    
    
}
