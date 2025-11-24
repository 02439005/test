package Lion;

import java.awt.*;

public class Lion {
    private String name;
    private int age;
    private int gpsTagId;
    private Point position;

    public Lion(String name, int age, int gpsTagId) {
        this.name = name;
        this.age = age;
        this.gpsTagId = gpsTagId;
        this.position = new Point(0,0);
    }




    public Point getPosition() {return position;}
    public String getName() {return name;}
    public int getAge() {return age;}
    public int getGpsTagId() {return gpsTagId;}

    public void updatePosition() {  //去问 LocationSystem 要一次新的坐标，如果拿到了，就更新当前对象的
        try {
            Point p = LocationSystem.getCoords(gpsTagId);
            if (p != null) { //正常情况：从 LocationSystem 用 gpsTagId 拿坐标 → 更新 position。，
                position = p;
            }
        } catch (Exception e) { //出现异常：不更新，只在控制台打印一句 "Lion location error: xxx"。
            System.out.println("Lion location error");
        }
    }




    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        int x = position.x - 3; // 把对象的坐标向左、向上各移动 3 像素，让圆点以目标位置为中心。
        int y = position.y - 3;
        g.fillOval(position.x, position.y, 6, 6); //画一个实心圆（oval），圆心大概在 position.x, position.y
        //宽度 = 6 像素 高度 = 6 像素,6×6的黄色圆点

        g.setColor(Color.BLACK);
        g.drawString("name" + name + "age" + age, position.x + 5, position.y); //
    }


}
