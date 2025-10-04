/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalpatientrecordsystem;

/**
 *
 * @author ISSER TECH
 */
public class Main {
    public static void main(String[] args) {
        // Create Hospital
        Hospital hospital = new Hospital("Green Valley Hospital", 500, "New York");

        // Create Blocks
        HospitalBlock cardioBlock = new HospitalBlock("A", 1, "Cardiology");
        HospitalBlock pediatricBlock = new HospitalBlock("B", 2, "Pediatrics");
        HospitalBlock emergencyBlock = new HospitalBlock("E", 0, "Emergency");

        hospital.addBlock(cardioBlock);
        hospital.addBlock(pediatricBlock);
        hospital.addBlock(emergencyBlock);

        System.out.println(hospital.displayBlocksInfo());
        hospital.displayBlocksInfo();
        
        System.out.println(" \n-----,Patient Details -----");

        // Create Patients
        Patient inpatient = new Inpatient("Alice Smith", 50, "Female", cardioBlock, "A101", "2025-05-01", 300.0, 3);
        Patient outpatient = new Outpatient("Bob Johnson", 35, "Male", pediatricBlock, "2025-05-02", 120.0);
        Patient emergencyPatient = new EmergencyPatient("Chris Lee", 27, "Male", emergencyBlock, "High", 700.0);

        Patient[] patients = {inpatient, outpatient, emergencyPatient};
        for (Patient p : patients) {
            p.displayInfo();
            System.out.println("Bill: $" + p.calculateBill());
            System.out.println();
        }
    }
}