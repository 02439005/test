package farm;

import java.awt.*;

public abstract class FarmEntity {

    protected String id;
    protected String name;
    protected Point position; // 当前坐标，可以为 null

    public FarmEntity(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Point getPosition() {
        return position;
    }

    /**
     * 统一从 FarmLocationSystem 获取坐标
     * 注意要处理 null 和异常
     */
    public void updatePosition() {
        try {
            Point p = FarmLocationSystem.getPosition(id);
            // 可能返回 null
            this.position = p;
        } catch (Exception e) {
            // 出错时不更新位置，也可以选择置为 null
            this.position = null;
        }
    }

    /**
     * 让每个子类自己决定怎么画
     */
    public abstract void draw(Graphics g);
}
