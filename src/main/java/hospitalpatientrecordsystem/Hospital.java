/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalpatientrecordsystem;

/**
 *
 * @author ISSER TECH
 */
import java.util.ArrayList;

public class Hospital {
    private String name;
    private int maxPatients;
    private String state;
    private ArrayList<HospitalBlock> blocks;

    public Hospital(String name, int maxPatients, String state) {
        this.name = name;
        this.maxPatients = maxPatients;
        this.state = state;
        this.blocks = new ArrayList<>();
    }

    public String getHospitalInfo() {
        return "Hospital: " + name + "\nLocation: " + state + "\nMax Patients: " + maxPatients;
    }

    public void displayBlocksInfo() {
        System.out.println("Hospital Blocks:");
        for (HospitalBlock block : blocks) {
            System.out.println(block);
        }
    }
}