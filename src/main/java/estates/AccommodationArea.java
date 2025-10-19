package estates;

public class AccommodationArea {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3];

    public AccommodationArea(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        if (occupants - n >= 0) {
            occupants -= n;
        } else {
            System.out.println("Error: Occupants cannot go below zero!");
        }
    }

    public void switchLightOn(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3) {
            lights[lightNum - 1] = true;
            System.out.println("Light " + lightNum + " switched ON in " + name);
        } else {
            System.out.println("Invalid light number! Choose 1–3.");
        }
    }

    public void switchLightOff(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3) {
            lights[lightNum - 1] = false;
            System.out.println("Light " + lightNum + " switched OFF in " + name);
        } else {
            System.out.println("Invalid light number! Choose 1–3.");
        }
    }

    public void reportStatus() {
        System.out.println("\n---- " + name + " STATUS ----");
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < lights.length; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
        System.out.println("-----------------------------\n");
    }
}

