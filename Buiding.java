package Lab_4.buiding_project;
class Building {
    public int floors;
    public double area;
    public int occupants;
    public void areaPerPerson() {
        if (occupants > 0) {
            double result = area / occupants;
            System.out.println("Area per person: " + result + " sq units");
        } else {
            System.out.println("No occupants to calculate area per person.");
        }
    }
}
 class Main {
    public static void main(String[] args) {
        Building house = new Building();
        house.floors = 2;
        house.area = 1200.0;
        house.occupants = 6;
        Building office = new Building();
        office.floors = 5;
        office.area = 5000.0;
        office.occupants = 25;
        System.out.println("House:");
        house.areaPerPerson();
        System.out.println("Office:");
        office.areaPerPerson();
    }
}