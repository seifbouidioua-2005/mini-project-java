/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalpatientrecordsystem;

/**
 *
 * @author ISSER TECH
 */
public class Inpatient extends Patient {
    private String roomNumber;
    private String admissionDate;
    private double dailyCharge;
    private int numberOfDaysAdmitted;

    public Inpatient(String name, int age, String gender, HospitalBlock location, 
                     String roomNumber, String admissionDate, double dailyCharge, int numberOfDaysAdmitted) {
        super(name, age, gender, location);
        this.roomNumber = roomNumber;
        this.admissionDate = admissionDate;
        this.dailyCharge = dailyCharge;
        this.numberOfDaysAdmitted = numberOfDaysAdmitted;
    }

    @Override
    public void displayInfo() {
        System.out.println("Inpatient: " + name + ", Room: " + roomNumber);
    }

    @Override
    public double calculateBill() {
        return dailyCharge * numberOfDaysAdmitted;
    }
}