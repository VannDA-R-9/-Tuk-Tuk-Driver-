package Tuk_TukDriver;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;
public class Main {
    static ArrayList<Driver> drivers = new ArrayList<>();
    static ArrayList<Tripe> tripes = new ArrayList<>();
    static ArrayList<Daily> dailys = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ///==================== Driver====================
        drivers.add(new Driver(1, "Thearite", "88125897", "2V.8976", "2023-02-7"));
        drivers.add(new Driver(2, "Dudu", "34567234", "34B.8907", "2022-01-12"));
        /// ===================== Tripe=======================
        tripes.add(new Tripe(1, 2, "Bong kok", "RUPP", 12.45, 10, 0, "2012-12-5"));
        tripes.add(new Tripe(2, 23, "KonDal", "Vot Phom", 20.45, 0, 23, "2023-07-05"));
        tripes.add(new Tripe(3, 2, "Bong kok", "RUPP", 7.8, 20, 0, "2012-12-5"));
        tripes.add(new Tripe(4, 23, "KonDal", "Vot Phom", 10.45, 0, 25, "2023-07-05"));
        /// ==================== Daily ==============
        dailys.add(new Daily(1, 23, 2, 1, "2012-12-03"));
        dailys.add(new Daily(2, 12, 3, 2, "2020-07-07"));
        dailys.add(new Daily(1, 23, 1, 1.5, "2012-12-03"));
        dailys.add(new Daily(2, 12, 1.5, 0.5, "2020-07-07"));

        int manu = 0;
        while (manu != -1) {
            System.out.println("1. Driver");
            System.out.println("2. Tripe");
            System.out.println("3. Daily Expenses");
            System.out.println("-1. Exite the program");
            System.out.print("Choice: ");
            manu = sc.nextInt();
            switch (manu) {
                case 1:
                    int manudriver = 0;
                    while (manudriver != -1) {
                        System.out.println("1. Creat the new driver");
                        System.out.println("2. Display list drivers");
                        System.out.println("3. Update new information driver");
                        System.out.println("4. Delete information driver");
                        System.out.println("-1. Exit the program");
                        System.out.print("Choice: ");
                        manudriver = sc.nextInt();
                        switch (manudriver) {
                            case 1:
                                int id;
                                String numberphone;
                                String name;
                                String vehicle_plate;
                                String date;
                                System.out.print("Enter the id: ");
                                id = sc.nextInt();
                                System.out.print("Enter the Name: ");
                                name = sc.next();
                                System.out.print("Enter the phone number: ");
                                numberphone = sc.next();
                                System.out.print("Enter the Vehicle license plate: ");
                                vehicle_plate = sc.next();
                                System.out.print("Enter the Date(YYYY-MM-DD): ");
                                date = sc.next();
                                create(id, name, numberphone, vehicle_plate, date);
                                break;
                            case 2:
                                Display();
                                break;
                            case 3:
                                update();
                                break;
                            case 4:
                                break;
                            case -1:
                                System.out.println("Thank you for using our program (:");
                                break;
                            default:
                                System.out.println("You can input only numbers 1-4");
                        }
                    }
                    break;
                case 2:
                    int manutravel = 0;
                    while (manutravel != -1) {
                        System.out.println("1. Creat the trip");
                        System.out.println("2. Read the trip");
                        System.out.println("3. Update new information trip");
                        System.out.println("4. Delete information trip");
                        System.out.println("5. Total need money today: ");
                        System.out.println("-1. Exit the program");
                        System.out.print("Choice: ");
                        manutravel = sc.nextInt();
                        switch (manutravel) {
                            case 1:
                                int driver_id;
                                int iduser;
                                String start_location;
                                String end_location;
                                double distance_km;
                                double fare_amount;
                                double paid_via;
                                String date;
                                System.out.print("Enter ID Row: ");
                                iduser = sc.nextInt();
                                System.out.print("Enter ID Driver: ");
                                driver_id = sc.nextInt();
                                System.out.print("Enter Start Location: ");
                                start_location = sc.next();
                                System.out.print("Enter End Location: ");
                                end_location = sc.next();
                                System.out.print("Enter Distance Km : ");
                                distance_km = sc.nextDouble();
                                System.out.print("Enter Fare Amount($,if no Enter 0 ) : ");
                                fare_amount = sc.nextDouble();
                                System.out.print("Enter Paid Via($,if no Enter 0 ) : ");
                                paid_via = sc.nextDouble();
                                System.out.print("Enter Date(YYYY-MM-DD): ");
                                date = sc.next();
                                createtripe(iduser, driver_id, start_location, end_location, distance_km, fare_amount, paid_via, date);
                                break;
                            case 2:
                                Displaytripe();
                                break;
                            case 3:
                                Updatetripe();
                                break;
                            case 4:
                                int iddelete = 0;
                                String y_n;
                                System.out.print("Enter your id : ");
                                iddelete = sc.nextInt();
                                for (Tripe tripe : tripes) {
                                    if (tripe.getDriver_id() == iddelete) {
                                        tripe.displaytripe();
                                        System.out.print("You want to delete this Tripe(y/n):");
                                        y_n = sc.next();
                                        deletetripe(y_n, iddelete);
                                    }
                                }
                                break;
                            case 5:
                                int id_driver;
                                double total = 0;
                                System.out.print("Enter your Driver id : ");
                                id_driver = sc.nextInt();
                                for (Tripe tripe : tripes) {
                                    if (tripe.getDriver_id() == id_driver) {
                                        total += tripe.getFare_amount() + tripe.getPaid_via();
                                    }
                                }
                                System.out.println("This is the total money you get : " + total + "$");
                                break;
                            case -1:
                                System.out.println("Thank you for using our program (:");
                                break;
                            default:
                                System.out.println("You can input only numbers 1-4");
                                break;
                        }
                    }
                case 3:
                    int manudaily = 0;
                    while (manudaily != -1) {
                        System.out.println("1. Creat the deily expenses");
                        System.out.println("2. Read the daily");
                        System.out.println("3. Update new information daily");
                        System.out.println("4. Delete information daily");
                        System.out.println("5. Total need money today: ");
                        System.out.println("-1. Exit the program");
                        System.out.print("Choice: ");
                        manudaily = sc.nextInt();
                        switch (manudaily) {
                            case 1:
                                int id;
                                int driver_id;
                                double fuel_cost;
                                double other_cost;
                                String date;
                                System.out.print("Enter ID Row : ");
                                id = sc.nextInt();
                                System.out.print("Enter Driver Id : ");
                                driver_id = sc.nextInt();
                                System.out.print("Enter Fuel Cost(L) : ");
                                fuel_cost = sc.nextDouble();
                                System.out.print("Enter Other Cost($) : ");
                                other_cost = sc.nextDouble();
                                System.out.print("Enter Date(YYYY-MM-DD) : ");
                                date = sc.next();
                                createDaily(id, driver_id, fuel_cost, other_cost, date);
                                break;
                            case 2:
                                displayDailies();
                                break;
                            case 3:
                                UpdateDaily();
                                break;
                            case 4:
                                int isrow;
                                String y_n;
                                System.out.print("Enter ID Row you want to delete : ");
                                isrow = sc.nextInt();
                                for (Daily daily : dailys) {
                                    if (daily.getId() == isrow) {
                                        daily.displayDaily();
                                    }
                                }
                                System.out.println("You want to delete this daily row(y/n):");
                                y_n = sc.next();
                                deleteDaily(y_n, isrow);
                                break;
                            case 5:
                                String y_ntotal;
                                System.out.print("The driver us app(y/n): ");
                                y_ntotal = sc.next();
                                totaldaily(y_ntotal);
                            case -1:
                                System.out.println("Thank you for using our program (:");
                                break;
                            default:
                                System.out.println("You can input only numbers 1-5");
                        }
                    }
                    break;
                case -1:
                    System.out.println("Thank you (:");
                    break;
                default:
                    System.out.println("You can input manu anly 1-3");
                    break;

            }
        }
    }

    //============== methode for driver================
    static void Display() {
        System.out.println("||===============================================================================================================||");
        for (Driver driver : drivers) {
            driver.display();
            System.out.println("||===============================================================================================================||");

        }
    }

    static void create(int id, String name, String phonenumber, String vehicle_plate, String Udate_at) {
        drivers.add(new Driver(id, name, phonenumber, vehicle_plate, Udate_at));
    }

    static void update() {
        int manu = 0;
        int iduser;
        System.out.print("Please input ID that you want to update: ");
        iduser = sc.nextInt();
        System.out.println("||===============================================================================================================||");
        for (Driver driver : drivers) {
            if (driver.getId() == iduser) {
                driver.display();
            }
        }
        System.out.println("||===============================================================================================================||");
        while (manu != -1) {
            System.out.println("1.You want to update Name");
            System.out.println("2.You want to update phone number");
            System.out.println("3.You want to update vehicle plate");
            System.out.println("4.You want to update date");
            System.out.println("-1. Exit the program");
            System.out.print("Choice: ");
            manu = sc.nextInt();
            switch (manu) {
                case 1:
                    String newname;
                    System.out.print("Enter new name: ");
                    newname = sc.next();
                    for (Driver driver : drivers) {
                        if (driver.getId() == iduser) {
                            driver.setmame(newname);
                        }
                    }
                    break;
                case 2:
                    String newnumberphone;
                    System.out.print("Enter new Phone number: ");
                    newnumberphone = sc.next();
                    for (Driver driver : drivers) {
                        if (driver.getId() == iduser) {
                            driver.setPhonenumber(newnumberphone);
                        }
                    }
                    break;
                case 3:
                    String newvehicle_plate;
                    System.out.print("Enter new Vehicle plate: ");
                    newvehicle_plate = sc.next();
                    for (Driver driver : drivers) {
                        if (driver.getId() == iduser) {
                            driver.setvehicle_plate(newvehicle_plate);
                        }
                    }
                    break;
                case 4:
                    String newdate;
                    System.out.print("Enter new Date(YYYY-MM-DD): ");
                    newdate = sc.next();
                    for (Driver driver : drivers) {
                        if (driver.getId() == iduser) {
                            driver.setUdate_at(newdate);
                        }
                    }
                    break;
                case -1:
                    System.out.println("Thank you for using our program (:");
                    break;
                default:
                    System.out.println("You can input only numbers 1-4");
                    break;
            }
        }
    }

    static void delete(String y_n, int id) {
        Iterator<Driver> iterator = drivers.iterator();
        while (iterator.hasNext()) {
            Driver driver = iterator.next();
            if (driver.getId() == id && y_n.equals("y")) {
                iterator.remove();
            }
        }

    }

    //===============methode for Tripe================
    static void Displaytripe() {
        System.out.println("||=========================================================================================================================================================================||");
        for (Tripe tripe : tripes) {
            tripe.displaytripe();
            System.out.println("||=========================================================================================================================================================================||");

        }
    }

    static void createtripe(int iduser, int driver_id, String start_location, String end_location, double distance_km, double fare_amount, double paid_via, String date) {
        tripes.add(new Tripe(iduser, driver_id, start_location, end_location, distance_km, fare_amount, paid_via, date));
    }

    static void Updatetripe() {
        int iduser;
        System.out.print("Please input ID that you want to update: ");
        iduser = sc.nextInt();
        System.out.println("||======================================================================================================================================================================||");
        for (Tripe tripe : tripes) {
            if (tripe.getIduser() == iduser) {
                tripe.displaytripe();
            }
        }
        System.out.println("||======================================================================================================================================================================||");
        int manu = 0;
        while (manu != -1) {
            System.out.println("1.You want to update Driver ID : ");
            System.out.println("2.You want to update Start location : ");
            System.out.println("3.You want to update End location : ");
            System.out.println("4.You want to update Distance : ");
            System.out.println("5.You want to update fare amount : ");
            System.out.println("6.You want to update paid via : ");
            System.out.println("7.You want to update date : ");
            System.out.println("-1.Exit the program : ");
            System.out.print("Choice: ");
            manu = sc.nextInt();
            switch (manu) {
                case 1:
                    int newdriverid;
                    System.out.print("Enter new Driver ID: ");
                    newdriverid = sc.nextInt();
                    for (Tripe tripe : tripes) {
                        if (tripe.getIduser() == iduser) {
                            tripe.setDriver_id(newdriverid);
                        }
                    }
                    break;
                case 2:
                    String new_startlocation;
                    System.out.print("Enter new Start location: ");
                    new_startlocation = sc.next();
                    for (Tripe tripe : tripes) {
                        if (tripe.getIduser() == iduser) {
                            tripe.setStart_location(new_startlocation);
                        }
                    }
                    break;
                case 3:
                    String new_endlocation;
                    System.out.print("Enter new End location: ");
                    new_endlocation = sc.next();
                    for (Tripe tripe : tripes) {
                        if (tripe.getIduser() == iduser) {
                            tripe.setEnd_location(new_endlocation);
                        }
                    }
                    break;
                case 4:
                    double new_distance;
                    System.out.print("Enter new Distance (km): ");
                    new_distance = sc.nextDouble();
                    for (Tripe tripe : tripes) {
                        if (tripe.getIduser() == iduser) {
                            tripe.setDistance_km(new_distance);
                        }
                    }
                    break;
                case 5:
                    double new_fare_amount;
                    System.out.print("Enter new fare amount: ");
                    new_fare_amount = sc.nextDouble();
                    for (Tripe tripe : tripes) {
                        if (tripe.getIduser() == iduser) {
                            tripe.setFare_amount(new_fare_amount);
                        }
                    }
                    break;
                case 6:
                    double new_paid_via;
                    System.out.print("Enter new paid via: ");
                    new_paid_via = sc.nextDouble();
                    for (Tripe tripe : tripes) {
                        if (tripe.getIduser() == iduser) {
                            tripe.setPaid_via(new_paid_via);
                        }
                    }
                    break;
                case 7:
                    String new_date;
                    System.out.print("Enter new date: ");
                    new_date = sc.next();
                    for (Tripe tripe : tripes) {
                        if (tripe.getIduser() == iduser) {
                            tripe.setDate(new_date);
                        }
                    }
                    break;
                case -1:
                    System.out.println("Thank you for using our program (:");
                    break;
                default:
                    System.out.println("You can input only numbers 1-6");
                    break;
            }
        }
    }

    static void deletetripe(String y_n, int iddelete){
        for (Tripe tripe : tripes) {
            if (tripe.getIduser() == iddelete) {
                if (y_n.equals("y")) {
                    tripes.remove(iddelete-1);
                } else {
                    System.out.println("Thank you for using our program (:");
                }
            }
        }

    }

    // ===============methode for Daily Expenses====================
    static void createDaily(int id, int driverid, double fuel_cost, double other_cost, String date) {
        dailys.add(new Daily(id, driverid, fuel_cost, other_cost, date));
    }

    static void displayDailies() {
        for (Daily daily : dailys) {
            daily.displayDaily();
        }
    }

    static void UpdateDaily() {
        int manu = 0;
        int idrow;
        System.out.print("Enter  ID Row : ");
        idrow = sc.nextInt();
        for (Daily daily : dailys) {
            if (daily.getId() == idrow) {
                daily.displayDaily();
            }
        }
        while (manu != -1) {
            System.out.println("1. You want to update Id Driver : ");
            System.out.println("2. You want to update fuel cost : ");
            System.out.println("3. You want to update other cost : ");
            System.out.println("4. You want to update date : ");
            System.out.println("-1 Exit the program (:  ");
            System.out.print("Enter your choice: ");
            manu = sc.nextInt();
            switch (manu) {
                case 1:
                    int Driver_id;
                    System.out.print("Enter new Driver ID: ");
                    Driver_id = sc.nextInt();
                    for (Daily daily : dailys) {
                        if (daily.getId() == idrow) {
                            daily.setDriverId(Driver_id);
                        }

                    }
                    break;
                case 2:
                    int Fuel_cost;
                    System.out.print("Enter new Fuel cost: ");
                    Fuel_cost = sc.nextInt();
                    for (Daily daily : dailys) {
                        if (daily.getId() == idrow) {
                            daily.setFuel_cost(Fuel_cost);
                        }
                    }
                    break;
                case 3:
                    int other_cost;
                    System.out.print("Enter new Other cost: ");
                    other_cost = sc.nextInt();
                    for (Daily daily : dailys) {
                        if (daily.getId() == idrow) {
                            daily.setOther_cost(other_cost);
                        }
                    }
                    break;
                case 4:
                    String date;
                    System.out.print("Enter new Date : ");
                    date = sc.next();
                    for (Daily daily : dailys) {
                        if (daily.getId() == idrow) {
                            daily.setDate(date);
                        }
                    }
                    break;
                case -1:
                    System.out.println("Thank you for using our program (:");
                    break;
                default:
                    System.out.println("You can input only numbers 1-4");
            }
        }
    }

    static void deleteDaily(String y_n, int id) {
        for (Daily daily : dailys) {
            if (daily.getId() == id) {
                if (y_n.equals("y")) {
                    dailys.remove(id-1);
                } else {
                    System.out.println("Thank you for using our program (:");
                }
            }
        }
    }

    static void totaldaily(String y_ntotal) {
//        if(y_ntotal.equals("y")){
//            String nameapp;
//            System.out.print("Your app name: ");
//            nameapp=sc.next();
//            double totalmoney=0;
//            for(Tripe tripe :tripes){
//                totalmoney += tripe.getPaid_via()+ tripe.getFare_amount();
//            }
//            double total_fuel=0;
//            double total_money_pay=0;
//            for(Daily daily:dailys) {
//                total_money_pay += daily.getFuel_cost() + daily.getOther_cost();
//                total_fuel += daily.getFuel_cost();
//            }
//            double Total;
//            Total= (totalmoney-total_fuel*(1.5)-total_money_pay)*15/100;
//            System.out.println("Your total cost is : "+Total);
//        }else{
//            double totalmoney=0;
//            for(Tripe tripe :tripes){
//                totalmoney += tripe.getPaid_via()+ tripe.getFare_amount();
//            }
//            double total_fuel=0;
//            double total_money_pay=0;
//            for(Daily daily:dailys) {
//                total_money_pay += daily.getFuel_cost() + daily.getOther_cost();
//                total_fuel += daily.getFuel_cost();
//            }
//            double Total;
//            Total= (totalmoney-total_fuel*(1.5)-total_money_pay);
//            System.out.println("Your total cost is : "+Total+"$");
//        }
        String nameapp;
        int iddriver;
        System.out.print("Your app name: ");
        nameapp = sc.next();
        System.out.println("Enter your id Driver : ");
        iddriver = sc.nextInt();
        double totalmoney = 0;
        for (Tripe tripe : tripes) {
            if (tripe.getDriver_id() == iddriver) {
                totalmoney += tripe.getPaid_via() + tripe.getFare_amount();
            }
        }
        double total_fuel = 0;
        double total_money_pay = 0;
        for (Daily daily : dailys) {
            if (daily.getDriverId() == iddriver) {
                total_money_pay += daily.getFuel_cost() + daily.getOther_cost();
                total_fuel += daily.getFuel_cost();
            }
        }
        double Total=0;
        for (Daily daily : dailys) {
            if (y_ntotal.equals("y")) {
                if (daily.getDriverId() == iddriver) {
                    Total = (totalmoney - total_fuel * (1.5) - total_money_pay) * 15 / 100;
                }
            } else {
                if (daily.getDriverId() == iddriver) {
                    Total = totalmoney - total_fuel * (1.5) - total_money_pay;
                    }
            }
        }System.out.println("Your total cost is : " + Total+" $");
    }
    }