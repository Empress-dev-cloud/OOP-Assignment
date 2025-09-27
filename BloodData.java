package Assignments;

public class BloodData {

        private String bloodType;
    private String rhFactor;

    
    public BloodData() {
        bloodType = "O";
        rhFactor = "+";
    }

    
    public BloodData(String bt, String rh) {
        bloodType = bt;
        rhFactor = rh;
    }

    
    public void display() {
        System.out.println(bloodType + rhFactor + " is added to the blood bank.");
    }
}
