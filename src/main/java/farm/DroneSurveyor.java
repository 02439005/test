package farm;

import java.awt.*;

public class DroneSurveyor extends FarmEntity {

    public DroneSurveyor(String id, String name) {
        super(id, name);
    }

    @Override
    public void draw(Graphics g) {
        if (position == null) return;

        int x = position.x;
        int y = position.y;
        int size = 16;

        int[] xs = { x, x - size, x + size };
        int[] ys = { y - size, y + size, y + size };

        g.setColor(Color.RED);
        g.fillPolygon(xs, ys, 3);

        g.setColor(Color.BLACK);
        g.drawPolygon(xs, ys, 3);
        g.drawString(name, x - size, y - size - 5);
    }
}
