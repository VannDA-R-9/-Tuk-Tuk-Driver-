package Tuk_TukDriver;

public class Tripe {
    private int idrow;
    private int driver_id;
    private String date;
    private String start_location;
    private String end_location;
    private double distance_km;
    private double fare_amount;
    private double paid_via;
    private double total;
    public Tripe(int idrow,int driver_id,String start_location, String end_location,double distance_km,double fare_amount,double paid_via,String date) {
        this.idrow = idrow;
        this.driver_id = driver_id;
        this.date = date;
        this.start_location = start_location;
        this.end_location = end_location;
        this.distance_km = distance_km;
        this.fare_amount = fare_amount;
        this.paid_via = paid_via;
    }
    // diseplay
    public double getTotal() {
        return total;
    }
    public void displaytripe(){
        System.out.println("||"+idrow+". ID Driver: "+driver_id+" / Start location: "+start_location+" / End location: "+end_location+" / Distance(km): "+distance_km+"km"+" / Pay by money($): "+fare_amount+"$"+" / Pay by app: "+paid_via+"$"+" / Date:"+date+"||");
    }
    //get all in formetion
    public int getIduser() {
        return idrow;
    }
    public int getDriver_id() {
        return driver_id;
    }

    public String getStart_location() {
        return start_location;
    }
    public String getEnd_location() {
        return end_location;
    }
    public double getDistance_km() {
        return distance_km;
    }
    public double getFare_amount() {
        return fare_amount;
    }
    public double getPaid_via() {
        return paid_via;
    }
    public String getDate() {
        return date;
    }
    // set all in formeetion
    public void setIdrow(int idrow) {
        this.idrow = idrow;
    }
    public void setDriver_id(int driver_id) {
        this.driver_id = driver_id;
    }
    public void setStart_location(String start_location) {
        this.start_location = start_location;
    }
    public void setEnd_location(String end_location) {
        this.end_location = end_location;
    }
    public void setDistance_km(double distance_km) {
        this.distance_km = distance_km;
    }
    public void setFare_amount(double fare_amount) {
        this.fare_amount = fare_amount;
    }
    public void setPaid_via(double paid_via) {
        this.paid_via = paid_via;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public void setTotal(double total) {
        this.total = total;
    }

}
