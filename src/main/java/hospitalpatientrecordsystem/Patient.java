/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalpatientrecordsystem;

/**
 *
 * @author ISSER TECH
 */
public abstract class Patient {
    protected String name;
    protected int age;
    protected String gender;
    protected HospitalBlock location;

    public Patient(String name, int age, String gender, HospitalBlock location) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.location = location;
    }

    public abstract void displayInfo();
    public abstract double calculateBill();
}