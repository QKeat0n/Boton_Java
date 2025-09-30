package Ejercicio_Boton;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Boton{
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Mi primera ventana");
        ventana.setSize(300, 200);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        JButton boton = new JButton("Haz clic");
        panel.add(boton);
        ventana.add(panel);
        ventana.setVisible(true);
    }
}
