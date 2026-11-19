package VIsta;

import Modelo.TipoEmpleado;

import javax.swing.*;
import java.awt.event.*;

public class
Registro extends JDialog {
    private JPanel contentPane;
    private JButton buttAceptar;
    private JButton buttSalir;
    private JButton buttListar;
    private JTextField txfRut;
    private JTextField txfNombre;
    private JRadioButton supervisorRadioButton;
    private JComboBox depCombo;
    private JRadioButton operarioRadioButton;
    private JRadioButton tecnicoRadioButton;

    public Registro() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttAceptar);

        buttAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        buttSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
        buttAceptar.addActionListener(e -> onOK());
        depCombo.addItem("Seleccione:");
        depCombo.addItem("Informática");
        depCombo.addItem("Obras");
        depCombo.addItem("Administración");
    }

    private void onOK() {
        String rut = txfRut.getText();
        String nombre = txfNombre.getText();
        TipoEmpleado tipo;

        if(operarioRadioButton.isSelected()) {
            tipo = TipoEmpleado.OPERATIVO;
        } else if(supervisorRadioButton.isSelected()) {
            tipo = TipoEmpleado.SUPERVISOR;
        } else if(tecnicoRadioButton.isSelected()){
            tipo = TipoEmpleado.TECNICO;
        }

        String dpt = (String) depCombo.getSelectedItem();
        dispose();
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        Registro dialog = new Registro();
        dialog.pack();
        dialog.setSize(400,300);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
        System.exit(0);
    }
}
