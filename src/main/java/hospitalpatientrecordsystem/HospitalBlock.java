/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalpatientrecordsystem;

/**
 *
 * @author ISSER TECH
 */
public class HospitalBlock {
    private String blockName;
    private int floorNumber;
    private String speciality;

    public HospitalBlock(String blockName, int floorNumber, String speciality) {
        this.blockName = blockName;
        this.floorNumber = floorNumber;
        this.speciality = speciality;
    }

   public String getBlockName() {
        return blockName;
    }

    public String getSpeciality() {
        return speciality;
    }

    @Override
    public String toString() {
        return "Block: " + blockName + " | Floor: " + floorNumber + " | Speciality: " + speciality;
    }
} 