package SWING;

import javax.swing.*;
import java.awt.*;

public class List {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Simple People List");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setPreferredSize(new Dimension(600, 600));

            People[] people = new People[]{
                    new People("Arlo", null),
                    new People("Cosmo", null),
                    new People("Elmo", null),
                    new People("Hugo", null),
                    new People("Jethro", null),
                    new People("Lazlo", null),
                    new People("Milo", null),
                    new People("Nemo", null)
            };






            // 左边：JList 只显示名字（因为 People.toString() 返回 name）
            JList<People> peopleList = new JList<>(people);
            peopleList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            peopleList.setLayoutOrientation(JList.VERTICAL);
            peopleList.setVisibleRowCount(5);

            JScrollPane scrollPane = new JScrollPane(peopleList);
            JPanel leftPanel = new JPanel(new BorderLayout());
            leftPanel.add(scrollPane, BorderLayout.NORTH);
            mainPanel.add(leftPanel, BorderLayout.WEST);
// ===== 5. 中间“画面区”用 CardLayout =====
            CardLayout cardLayout = new CardLayout();
            JPanel displayPanel = new JPanel(cardLayout);







// 为每个 People 创建一张卡片
            for (People p : people) {
                displayPanel.add(p.createDisplayPanel(400, 250), p.getName());
            }

// 默认选中第一个人并显示对应画面
            peopleList.setSelectedIndex(0);
            cardLayout.show(displayPanel, people[0].getName());

// 把画面区放到中间
            mainPanel.add(displayPanel, BorderLayout.CENTER);

// ===== 6. 选择不同的人时，切换到对应的 People 卡片 =====
            peopleList.addListSelectionListener(e -> {
                People selected = peopleList.getSelectedValue();
                if (selected != null) {
                    cardLayout.show(displayPanel, selected.getName());
                }
            });






            // ===== 7. 显示窗口 =====
            frame.setContentPane(mainPanel);
            frame.pack();                      // 使用 600x600 的 preferredSize
            frame.setLocationRelativeTo(null); // 居中
            frame.setVisible(true);
        });
    }
}