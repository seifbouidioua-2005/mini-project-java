/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalpatientrecordsystem;

/**
 *
 * @author ISSER TECH
 */
public class Outpatient extends Patient {
    private String appointmentDate;
    private double consultationFee;

    public Outpatient(String name, int age, String gender, HospitalBlock location, 
                      String appointmentDate, double consultationFee) {
        super(name, age, gender, location);
        this.appointmentDate = appointmentDate;
        this.consultationFee = consultationFee;
    }

    @Override
    public void displayInfo() {
        System.out.println("Outpatient: " + name + ", Appointment Date: " + appointmentDate);
    }

    @Override
    public double calculateBill() {
        return consultationFee;
    }
}