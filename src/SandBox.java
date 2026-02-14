import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class SandBox  extends MouseAdapter{
    private  Window window;
    private boolean dragging;
    private int currentBrush ;
    public SandBox(Window window) {
        this.window = window;

    }


    public void paintCase (MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        if (x >= 0  && x <= window.getWidth()  && y >= 0 && y <= window.getHeight()) {
            window.getGrid().getGrid().getCase(x,y) ;
        }

    }



    @Override
    public void mousePressed(MouseEvent e) {
        this.dragging = true;
    }






    public static void main(String[] args) {

    }
}
