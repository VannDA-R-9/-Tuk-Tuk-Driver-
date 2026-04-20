package Tuk_TukDriver;
public class Driver {
    private int idrow;
    private String phonenumber;
    private String Name;
    private String vehicle_plate;
    private String Udate_at;
    public Driver( int id,String Name,String phonenumber, String vehicle_plate, String Udate_at) {
        this.phonenumber = phonenumber;
        this.Name = Name;
        this.vehicle_plate = vehicle_plate;
        this.Udate_at = Udate_at;
        this.idrow = id;
    }
    //  display all Array list
    public void display(){
        System.out.println("||"+idrow+". Name: "+Name +", NumberPhone: "+phonenumber+", Vehicle license plate: "+vehicle_plate+", Date: "+Udate_at);
    }
    /// get the all informetion
    public int getId() {
        return idrow;
    }
    public String getPhonenumber() {
        return phonenumber;
    }

    public String getname() {
        return Name;
    }

    public String getvehicle_plate() {
        return vehicle_plate;
    }

    public String getUdate_at() {
        return Udate_at;
    }

    /// set all the infortion
    public void setId(int id) {
        this.idrow = id;
    }
    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }
    public void setmame(String Name) {
        this.Name = Name;
    }
    public void setvehicle_plate(String vehicle_plate) {
        this.vehicle_plate = vehicle_plate;
    }
    public void setUdate_at(String Udate_at) {
        this.Udate_at = Udate_at;
    }
}


