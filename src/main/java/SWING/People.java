package SWING;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class People {

    private String name;
    private String pictureUrl;  // 可以是 http 网络图片地址，也可以为 null / ""

    public People(String name, String pictureUrl) {
        this.name = name;
        this.pictureUrl = pictureUrl;
    }

    public String getName() {
        return name;
    }

    public String getPictureUrl() {
        return pictureUrl;
    }

    @Override
    public String toString() {
        return name;
    }

    /**
     * 创建一个用于显示此 People 的 JPanel：
     * - 如果 pictureUrl 有效，则显示 图片 + 姓名
     * - 如果 pictureUrl 为空或加载失败，则只显示 姓名文字
     */
    public JPanel createDisplayPanel(int imgWidth, int imgHeight) {
        // JLabel 负责显示文字和可选的图片
        JLabel label = new JLabel(name, SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 20));

        // 如果有图片地址，就尝试从网络加载图片
        if (pictureUrl != null && !pictureUrl.isBlank()) {
            try {
                URL url = new URL(pictureUrl);
                ImageIcon icon = new ImageIcon(url);

                // 可选：缩放一下图片让它不要太大
                if (imgWidth > 0 && imgHeight > 0) {
                    Image scaled = icon.getImage()
                            .getScaledInstance(imgWidth, imgHeight, Image.SCALE_SMOOTH);
                    icon = new ImageIcon(scaled);
                }

                label.setIcon(icon);
                // 文字在图片下面
                label.setHorizontalTextPosition(SwingConstants.CENTER);
                label.setVerticalTextPosition(SwingConstants.BOTTOM);

            } catch (Exception e) {
                System.out.println("图片加载失败: " + pictureUrl);
                // 加载失败就只显示文字，不崩溃
            }
        }

        // 用一个 JPanel 把 label 包起来，方便以后扩展
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }
}
