public class Material {
    private String name;
    private double quantity;
    private double carbonFactor;

    public Material(String name, double quantity, double carbonFactor) {
        this.name = name;
        this.quantity = quantity;
        this.carbonFactor = carbonFactor;
    }

    public double calculateCO2() {
        return quantity * carbonFactor;
    }
    @Override
    public String toString() {
        return name + " – " + quantity + " tons – " + carbonFactor + " kgCO₂/ton – Total: " + calculateCO2() + " kg CO₂";
    }
}
