
package railwaybookingsystem;


public class Train {
    private string trainID;
    private string route;
    private string time;
    private int totalseats;
    private int availableSeats;

    public Train(string id, string r, string t, int total, int available) {
        this.trainID = trainID;
        this.route = route;
        this.time = time;
        this.totalseats = totalseats;
        this.availableSeats = availableSeats;
    }

    public string getTrainID() {
        return trainID;
    }

    public string getRoute() {
        return route;
    }

    public string getTime() {
        return time;
    }

    public int getTotalseats() {
        return totalseats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
    
    public void bookseats (int number){
        this.availableSeats = this.availableSeats - number;
    }
    
    public void cancelseats(int number){
        this.availableSeats + number;
    }
    
    @override
    public string toString(){
        return trainID + " | " + time + "| seats : "+ availableSeats;
    }
    
    public string toFileFormat(){
        return trainiD + "," + route + "," + time + "," + totalseats + "," + availableSeats;
    }
    
}
