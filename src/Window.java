import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Window extends JFrame {
    private int width;
    private int height;
    private Grid grid;

    Window(int width, int height , Grid grid) {
        this.grid = grid;

        this.width = width;
        this.height = height;
        this.setTitle("Fenetrer de jeu ");
        this.setSize(width, height);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        this.setResizable(false);
    }


    public int getWidth() {
        return width;
    }
    public int getHeight() {
        return height;
    }
    public Grid getGrid() {
        return grid;

    }

}
