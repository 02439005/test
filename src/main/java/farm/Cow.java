package farm;

import java.awt.*;

public class Cow extends FarmEntity {

    public Cow(String id, String name) {
        super(id, name);
    }

    @Override
    public void draw(Graphics g) {
        if (position == null) return;

        int x = position.x;
        int y = position.y;
        int r = 12; // 圆的半径

        g.setColor(Color.BLUE);
        g.fillOval(x - r, y - r, 2 * r, 2 * r);

        g.setColor(Color.BLACK);
        g.drawString(name, x - r, y - 2 * r);
    }
}
