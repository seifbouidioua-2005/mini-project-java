/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalpatientrecordsystem;

/**
 *
 * @author ISSER TECH
 */
public class EmergencyPatient extends Patient {
    private String severityLevel;
    private double emergencyTreatmentCost;

    public EmergencyPatient(String name, int age, String gender, HospitalBlock location, 
                            String severityLevel, double emergencyTreatmentCost) {
        super(name, age, gender, location);
        this.severityLevel = severityLevel;
        this.emergencyTreatmentCost = emergencyTreatmentCost;
    }

    @Override
    public void displayInfo() {
        System.out.println("Emergency Patient: " + name + ", Severity Level: " + severityLevel);
    }

    @Override
    public double calculateBill() {
        return emergencyTreatmentCost;
    }
}
