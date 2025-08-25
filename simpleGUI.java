import javax.swing.*;
import java.awt.*;


public class simpleGUI extends JFrame {
   private static final int width=700;
   private static final int height=500; 

    public simpleGUI() {
        setTitle("ventana 1");
        setSize(width, height);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setLayout(new GridLayout());
        agregarContenido();
        setVisible(true);
    }

      public void agregarContenido(){
        JLabel etiqueta1 = new JLabel("hola mundo");
        add(etiqueta1);
      }

     public static void main(String[] args) throws Exception {
        System.out.println("inicio de programa ");
    

     new simpleGUI();
    }  
}