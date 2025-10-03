package nl.novi.matthieu.techiteasy.models;

public class Television {

    private static int counter = 1;

    private int id;
    private String brand;
    private String model;
    private float price;

    public Television(String brand, String model, float price) {
        this.id = counter++;
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public int getId() {
        return this.id;
    }
    // no setter for id because it is auto generated

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public float getPrice() {
        return this.price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}
