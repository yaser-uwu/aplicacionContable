package contable;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] paramArrayOfString) {
        SwingUtilities.invokeLater(Main::mostrar);
    }

    public static void mostrar() {
        JFrame jFrame = new JFrame("Aplicacion de Facturacion Contable");
        jFrame.setDefaultCloseOperation(3);
        JPanel jPanel1 = new JPanel(new BorderLayout(12, 12));
        jPanel1.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        JPanel jPanel2 = new JPanel(new GridLayout(3, 2, 8, 8));
        JTextField jTextField1 = new JTextField("Monitor");
        JTextField jTextField2 = new JTextField("125.00");
        JTextField jTextField3 = new JTextField("4");
        jPanel2.add(new JLabel("Producto"));
        jPanel2.add(jTextField1);
        jPanel2.add(new JLabel("Precio unitario ($)"));
        jPanel2.add(jTextField2);
        jPanel2.add(new JLabel("Cantidad"));
        jPanel2.add(jTextField3);
        JTextArea jTextArea = new JTextArea(7, 30);
        jTextArea.setEditable(false);
        jTextArea.setFont(new Font("Monospaced", 0, 14));
        JButton jButton1 = new JButton("Calcular factura");
        JButton jButton2 = new JButton("Limpiar");
        JButton jButton3 = new JButton("Salir");
        jButton1.addActionListener(paramActionEvent -> {
            try {
                if (jTextField1.getText().trim().isEmpty())
                    throw new IllegalArgumentException("Ingrese el producto.");
                Factura factura = (new Calculadora()).calcular(new BigDecimal(jTextField2.getText().trim().replace(',', '.')), Integer.parseInt(jTextField3.getText().trim()));
                jTextArea.setText("Subtotal:       $" + factura.subtotal + "\nDescuento:      $" + factura.descuento + "\nBase imponible: $" + factura.baseImponible + "\nIVA (15%):      $" + factura.iva + "\nTotal:          $" + factura.total);
            } catch (IllegalArgumentException illegalArgumentException) {
                jTextArea.setText("");
                JOptionPane.showMessageDialog(jFrame, "Verifique los datos ingresados.", "Error", 0);
            }
        });
        jButton2.addActionListener(paramActionEvent -> {
            jTextField1.setText("");
            jTextField2.setText("");
            jTextField3.setText("");
            jTextArea.setText("");
        });
        jButton3.addActionListener(paramActionEvent -> jFrame.dispose());
        JPanel jPanel3 = new JPanel();
        jPanel3.add(jButton1);
        jPanel3.add(jButton2);
        jPanel3.add(jButton3);
        jPanel1.add(jPanel2, "North");
        jPanel1.add(new JScrollPane(jTextArea), "Center");
        jPanel1.add(jPanel3, "South");
        jFrame.setContentPane(jPanel1);
        jFrame.pack();
        jFrame.setLocationRelativeTo(null);
        jFrame.setVisible(true);
    }
}
