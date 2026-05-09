package Dessine;


public class Poubelle{
public  public static void drawHexagon(double cx, double cy, double r) {
    //fillHexagon(cx, cy, r);
    for (int i = 0; i < 6; i++) {

        double angle1 = Math.toRadians(i * 60);
        double x1 = cx + r * Math.cos(angle1);
        double y1 = cy + r * Math.sin(angle1);

        double angle2 = Math.toRadians((i + 1) * 60);
        double x2 = cx + r * Math.cos(angle2);
        double y2 = cy + r * Math.sin(angle2);

        Line l=new Line(x1, y1, x2, y2);
        l.draw();

        Ellipse e= new Ellipse(cx, cy, r,r);
        e.setColor(Color.LIGHT_GRAY);
        e.fill();
        }
    
    } 

     //public static void fillHexagon(double cx, double cy, double r) {

    //for (double y = -r; y <= r; y += 1) {

       // double width = r * Math.sqrt(1 - (y*y)/(r*r));

       // Line l1 = new Line(cx - width, cy + y, cx + width, cy + y);
       // l1.setColor(Color.LIGHT_GRAY);
       // l1.draw();
}