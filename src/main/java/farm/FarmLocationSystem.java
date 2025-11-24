package farm;

import java.awt.*;
import java.util.Random;

/**
 * 模拟的位置信息系统：
 * - 在 800x600 范围内随机给出一个坐标
 * - 偶尔返回 null 或抛出异常，方便你测试代码鲁棒性
 */
public class FarmLocationSystem {

    private static final Random random = new Random();

    public static Point getPosition(String id) {
        int r = random.nextInt(100);
        if (r < 5) {
            // 5% 概率返回 null
            return null;
        }
        if (r >= 5 && r < 8) {
            // 3% 概率抛异常
            throw new RuntimeException("Location system error for id: " + id);
        }
        int x = 50 + random.nextInt(700);
        int y = 50 + random.nextInt(500);
        return new Point(x, y);
    }
}
