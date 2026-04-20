package Tuk_TukDriver;
public class Daily {
    private int Id;
    private int driverId;
    private double fuel_cost;
    private double other_cost;
    private String date;
    private double money;
    public Daily(int Id, int driverId, double fuel_cost, double other_cost, String date){
        this.Id = Id;
        this.driverId = driverId;
        this.fuel_cost = fuel_cost;
        this.other_cost = other_cost;
        this.date = date;
    }
    public void displayDaily(){
        System.out.println(Id+". Driver Id: "+driverId+", Fuel cost: "+fuel_cost+"L , Other cost: "+other_cost+"$ , date: "+date);
    }
    // =============get all in formetion=====================
    public int getId() {
        return Id;
    }
    public int getDriverId() {
        return driverId;
    }
    public double getFuel_cost() {
        return fuel_cost;
    }
    public double getOther_cost() {
        return other_cost;
    }
    public String getDate() {
        return date;
    }
    //================ set all in formetion=======
    public void setId(int Id) {
        this.Id = Id;
    }
    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }
    public void setFuel_cost(double fuel_cost) {
        this.fuel_cost = fuel_cost;
    }
    public void setOther_cost(double other_cost) {
        this.other_cost = other_cost;
    }
    public void setDate(String date) {
        this.date = date;
    }
}
