package farm;

import java.awt.*;

public class RobotFeeder extends FarmEntity {

    public RobotFeeder(String id, String name) {
        super(id, name);
    }

    @Override
    public void draw(Graphics g) {
        if (position == null) return;

        int x = position.x;
        int y = position.y;
        int w = 24;
        int h = 16;

        g.setColor(Color.GREEN);
        g.fillRect(x - w / 2, y - h / 2, w, h);

        g.setColor(Color.BLACK);
        g.drawRect(x - w / 2, y - h / 2, w, h);
        g.drawString(name, x - w / 2, y - h / 2 - 5);
    }
}
