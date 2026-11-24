package vista;

import controlador.ControlCursos;
import excepciones.CursoException;
import modelo.Area;
import modelo.Curso;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VentanaCursos extends JDialog {
    private JPanel contentPane;
    private JComboBox<Area> cmbArea;
    private DefaultListModel<Curso> modeloLista;
    private JList<Curso> lista;
    private JTextField tfAlumno;
    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JLabel lblEstado;

    private JButton btnInscribir;
    private JButton btnGuardar;
    private JButton btnCargar;
    private JButton btnExportar;
    private JButton btnImportar;
    private JButton buttonOK;
    private JButton buttonCancel;

    public VentanaCursos() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        modeloLista = new DefaultListModel<>();
        lista.setModel(modeloLista);

        modeloTabla = new DefaultTableModel(new Object[]{"Código", "Nombre", "Área", "Cupos", "Libres"}, 0);
        tabla.setModel(modeloTabla);

        for (Area area : Area.values()) {
            cmbArea.addItem(area);
        }

        buttonOK.addActionListener(e -> onOK());
        buttonCancel.addActionListener(e -> onCancel());

        cmbArea.addActionListener(e -> actualizaVista());
        btnInscribir.addActionListener(e -> inscribe());
        btnGuardar.addActionListener(e -> guarda());
        btnCargar.addActionListener(e -> carga());
        btnExportar.addActionListener(e -> exporta());
        btnImportar.addActionListener(e -> importa());

        lista.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Curso seleccionado = lista.getSelectedValue();
                muestraDetalle(seleccionado != null ? seleccionado.getCodigo() : "");
            }
        });

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        contentPane.registerKeyboardAction(
                e -> onCancel(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT
        );

        actualizaVista();
    }

    private void actualizaVista() {
        modeloLista.clear();
        Area area = (Area) cmbArea.getSelectedItem();
        if (area != null) {
            for (Curso c : ControlCursos.getInstance().listaCursos(area)) {
                modeloLista.addElement(c);
            }
        }

        modeloTabla.setRowCount(0);
        for (Curso c : ControlCursos.getInstance().listaTodos()) {
            modeloTabla.addRow(new Object[]{
                    c.getCodigo(),
                    c.getNombre(),
                    c.getArea(),
                    c.getCupos(),
                    c.getCuposLibres()
            });
        }
    }

    private void inscribe() {
        Curso c = lista.getSelectedValue();
        String alumno = tfAlumno.getText().trim();

        if (c == null) {
            lblEstado.setText("Seleccione un curso de la lista.");
            return;
        }
        if (alumno.isEmpty()) {
            lblEstado.setText("Ingrese el nombre del alumno.");
            return;
        }

        try {
            ControlCursos.getInstance().inscribe(c.getCodigo(), alumno);
            tfAlumno.setText("");
            actualizaVista();
            lblEstado.setText("Alumno inscrito con éxito.");
        } catch (CursoException e) {
            lblEstado.setText(e.getMessage());
        }
    }

    private void muestraDetalle(String codigo) {
        ControlCursos.getInstance().buscaCurso(codigo).ifPresentOrElse(
                c -> lblEstado.setText("Cupos libres: " + c.getCuposLibres()),
                () -> lblEstado.setText("Curso no encontrado")
        );
    }

    private void guarda() {
        try {
            ControlCursos.getInstance().guardaObjeta("cursos.dat");
            lblEstado.setText("Cursos guardados correctamente.");
        } catch (CursoException e) {
            lblEstado.setText(e.getMessage());
        }
    }

    private void carga() {
        try {
            ControlCursos.getInstance().cargaObjetos("cursos.dat");
            actualizaVista();
            lblEstado.setText("Cursos cargados correctamente.");
        } catch (CursoException e) {
            lblEstado.setText(e.getMessage());
        }
    }

    private void exporta() {
        try {
            ControlCursos.getInstance().exportaTexto("cursos.txt");
            lblEstado.setText("Cursos exportados a texto correctamente.");
        } catch (CursoException e) {
            lblEstado.setText(e.getMessage());
        }
    }

    private void importa() {
        try {
            ControlCursos.getInstance().importaTexto("cursos.txt");
            actualizaVista();
            lblEstado.setText("Cursos importados desde texto correctamente.");
        } catch (CursoException e) {
            lblEstado.setText(e.getMessage());
        }
    }

    private void onOK() {
        dispose();
    }

    private void onCancel() {
        dispose();
    }
}