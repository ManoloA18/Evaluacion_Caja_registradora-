
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.FlowLayout;

public class Caja_Registradora extends JFrame {

    private JComboBox<Integer> cbDenominacion;
    private JTextField txtExistencia;
    private JTextField txtValorDevolver;
    private JButton btnActualizar;
    private JButton btnDevolver;
    private JTable tabla;

    int[] denominaciones = { 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50 };
    int[] existencias = new int[10];

    public Caja_Registradora() {

        setTitle("Caja registradora");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        cbDenominacion = new JComboBox<>();
        for (int d : denominaciones) {
            cbDenominacion.addItem(d);
        }

        txtExistencia = new JTextField(5);
        txtValorDevolver = new JTextField(8);

        btnActualizar = new JButton("Actualizar Existencia");
        btnDevolver = new JButton("Devolver");

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("Cantidad");
        modelo.addColumn("Presentacion");
        modelo.addColumn("Denominacion");

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new java.awt.Dimension(450, 120));

        add(new JLabel("Denominacion"));
        add(cbDenominacion);
        add(btnActualizar);
        add(txtExistencia);

        add(new JLabel("Valor a Devolver"));
        add(txtValorDevolver);
        add(btnDevolver);
        add(scroll);

        btnActualizar.addActionListener(e -> {
            if (txtExistencia.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese la existencia.");
                return;
            }

            int cantidad;
            try {
                cantidad = Integer.parseInt(txtExistencia.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La existencia debe ser un numero entero.");
                return;
            }

            if (cantidad < 0) {
                JOptionPane.showMessageDialog(this, "La existencia no puede ser negativa.");
                return;
            }

            int denom = (int) cbDenominacion.getSelectedItem();

            for (int i = 0; i < denominaciones.length; i++) {
                if (denominaciones[i] == denom) {
                    existencias[i] = cantidad;
                }
            }

            JOptionPane.showMessageDialog(this,
                    "Existencia de $" + denom + " actualizada a " + cantidad + " unidades.");
            txtExistencia.setText("");
        });

        btnDevolver.addActionListener(e -> {
            if (txtValorDevolver.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el valor que quiere devolver.");
                return;
            }

            int valor;
            try {
                valor = Integer.parseInt(txtValorDevolver.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El valor a devolver debe ser un número entero.");
                return;
            }

            if (valor <= 0) {
                JOptionPane.showMessageDialog(this, "El valor a devolver debe ser mayor a cero.");
                return;
            }

            int[] existenciasCopia = new int[existencias.length];
            for (int i = 0; i < existencias.length; i++) {
                existenciasCopia[i] = existencias[i];
            }
            int restante = valor;
            int[] usados = new int[denominaciones.length];
            for (int i = 0; i < denominaciones.length; i++) {
                while (restante >= denominaciones[i] && existencias[i] > 0) {
                    restante -= denominaciones[i];
                    existencias[i]--;
                    usados[i]++;
                }
            }
            if (restante > 0) {
                for (int i = 0; i < existencias.length; i++) {
                    existencias[i] = existenciasCopia[i];
                }
                JOptionPane.showMessageDialog(this, "No hay suficiente dinero para devolver $" + valor);
                return;
            }

            modelo.addRow(new Object[] { "Devolucion de $" + valor, "", "" });
            for (int i = 0; i < denominaciones.length; i++) {
                if (usados[i] > 0) {
                    String tipo = denominaciones[i] >= 1000 ? "Billete" : "Moneda";
                    modelo.addRow(new Object[] { usados[i], tipo, denominaciones[i] });
                }
            }
        });
    }

    public static void main(String[] args) {
        new Caja_Registradora().setVisible(true);
    }
}