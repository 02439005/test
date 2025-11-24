package Lion;

import java.awt.*;

public class Keeper {
    private String name;
    private String phoneNumber;
    private int gpsTageId;
    private Point position;

    public Keeper(String name, String phoneNumber, int gpsTageId) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.gpsTageId = gpsTageId;
        this.position = new Point();
    }

    public String getName() {return name;}
    public String getPhoneNumber() {return phoneNumber;}
    public int getGpsTageId() {return gpsTageId;}
    public Point getPosition() {return position;}





    public void updatePosition() {
        try {
            Point p = LocationSystem.getCoords(gpsTageId);
            if (p != null) {
                position = p;
            }
        } catch (Exception e) {
            System.out.println("Keeper location error");
        }
    }





    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        int x = position.x - 2;
        int y = position.y - 2;
        g.fillOval(x, y, 4, 4); // Draw a blue square to represent the keeper

        g.setColor(Color.BLACK);
        g.drawString("Keeper: " + name + ", Phone: " + phoneNumber, position.x + 5, position.y);
    }

}
