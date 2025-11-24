package Lion;

import java.awt.*;

public class Drone {
    private String name;
    private int frequencyMHz;
    private int gpsTagId;
    private Point position;

    public Drone(String name, int frequencyMHz, int gpsTagId) {
        this.name = name;
        this.frequencyMHz = frequencyMHz;
        this.gpsTagId = gpsTagId;
        this.position = new Point();
    }
    public String getName() {return name;}
    public int getFrequencyMHz() {return frequencyMHz;}
    public int getGpsTagId() {return gpsTagId;}
    public Point getPosition() {return position;}




    public void updatePosition() {
        try {
            Point p = LocationSystem.getCoords(gpsTagId);
            if (p != null) {
                position = p;
            }
        } catch (Exception e) {
            System.out.println("Drone location error");
        }
    }





    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        int x = position.x - 3;
        int y = position.y - 3;
        g.fillRect(x, y, 6, 6); // Draw a red circle to represent the drone

        g.setColor(Color.BLACK);
        g.drawString("Drone: " + name + ", Freq: " + frequencyMHz + "MHz", position.x + 5, position.y+5);
    }

}
