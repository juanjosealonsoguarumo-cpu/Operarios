package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.util.Collection;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import modelo.Operario;

public class ListaOperariosDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();

	// Tabla de operarios
	private JTable            tablaOperarios;
	private DefaultTableModel modeloTabla;

	// Botones
	private JButton okButton;
	private JButton cancelButton;

	/**
	 * Create the dialog.
	 */
	public ListaOperariosDialog(Frame owner, Collection<Operario> operarios) {
		super(owner, "Lista de Operarios", true);

		setBounds(100, 100, 650, 350);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		// Tabla dentro del contentPanel
		String[] columnas = {
			"Documento", "Nombre", "Sueldo Actual",
			"Antiguedad", "Aumento %", "Sueldo a Pagar"
		};
		modeloTabla = new DefaultTableModel(columnas, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int row, int col) {
				return false;
			}
		};
		tablaOperarios = new JTable(modeloTabla);
		JScrollPane scroll = new JScrollPane(tablaOperarios);
		contentPanel.add(scroll, BorderLayout.CENTER);

		// Cargar datos
		cargarDatos(operarios);

		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				okButton = new JButton("OK");
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
				okButton.addActionListener(e -> dispose());
			}
			{
				cancelButton = new JButton("Cancel");
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
				cancelButton.addActionListener(e -> dispose());
			}
		}

		setLocationRelativeTo(owner);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
	}

	private void cargarDatos(Collection<Operario> operarios) {
		modeloTabla.setRowCount(0);
		if (operarios == null || operarios.isEmpty()) return;
		for (Operario op : operarios) {
			modeloTabla.addRow(new Object[]{
				op.getDocumento(),
				op.getNombre(),
				op.getSueldoActual(),
				op.getAntiguedad(),
				op.getAumento() + "%",
				op.getSueldoNuevo()
			});
		}
	}
}
