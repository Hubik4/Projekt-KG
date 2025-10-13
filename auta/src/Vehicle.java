public class Vehicle {
    private String marka;
    private String model;
    private int rok;

    public Vehicle (String marka, String model, int rok){
        this.marka = marka;
        this.model = model;
        this.rok = rok;
    }
    public void displayInfo() {
        System.out.println(rok + " " + marka + " " + model);
    }
}