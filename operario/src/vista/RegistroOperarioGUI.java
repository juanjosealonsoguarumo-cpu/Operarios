package vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.IOperarioController;
import modelo.Operario;

public class RegistroOperarioGUI extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	// Campos de entrada — globales para leerlos en actionPerformed
	private JTextField txtDocumento;
	private JTextField txtNombre;
	private JTextField txtSueldo;
	private JTextField txtAntiguedad;

	// Etiquetas de salida
	private JLabel lblSueldoNuevo;
	private JLabel lblAumento;
	private JLabel lblMensaje;

	// Botones — globales para que getSource() los reconozca en actionPerformed
	private JButton btnRegistrar;
	private JButton btnConsultar;
	private JButton btnActualizar;
	private JButton btnEliminar;
	private JButton btnListar;
	private JButton btnLimpiar;

	// Dependencia MVC inyectada por constructor (SOLID: DIP)
	private final IOperarioController controlador;

	/**
	 * Create the frame.
	 */
	public RegistroOperarioGUI(IOperarioController controlador) {
		this.controlador = controlador;

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		// ── Panel NORTE: campos de entrada ──
		JPanel panelNorte = new JPanel(new GridLayout(4, 2, 5, 5));
		contentPane.add(panelNorte, BorderLayout.NORTH);

		panelNorte.add(new JLabel("Documento:"));
		txtDocumento = new JTextField();
		panelNorte.add(txtDocumento);

		panelNorte.add(new JLabel("Nombre:"));
		txtNombre = new JTextField();
		panelNorte.add(txtNombre);

		panelNorte.add(new JLabel("Sueldo actual:"));
		txtSueldo = new JTextField();
		panelNorte.add(txtSueldo);

		panelNorte.add(new JLabel("Antiguedad (anios):"));
		txtAntiguedad = new JTextField();
		panelNorte.add(txtAntiguedad);

		//Panel CENTRO: resultados
		JPanel panelCentro = new JPanel(new GridLayout(3, 2, 5, 5));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		panelCentro.add(new JLabel("Porcentaje de aumento:"));
		lblAumento = new JLabel("");
		panelCentro.add(lblAumento);

		panelCentro.add(new JLabel("Sueldo a pagar:"));
		lblSueldoNuevo = new JLabel("");
		panelCentro.add(lblSueldoNuevo);

		panelCentro.add(new JLabel("Estado:"));
		lblMensaje = new JLabel(" ");
		panelCentro.add(lblMensaje);

		// ── Panel SUR: botones ──
		JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.CENTER));
		contentPane.add(panelSur, BorderLayout.SOUTH);

		btnRegistrar= new JButton("Registrar");
		btnConsultar= new JButton("Consultar");
		btnActualizar= new JButton("Actualizar");
		btnEliminar= new JButton("Eliminar");
		btnListar= new JButton("Ver Lista");
		btnLimpiar= new JButton("Limpiar");

		btnRegistrar.addActionListener(this);
		btnConsultar.addActionListener(this);
		btnActualizar.addActionListener(this);
		btnEliminar.addActionListener(this);
		btnListar.addActionListener(this);
		btnLimpiar.addActionListener(this);

		panelSur.add(btnRegistrar);
		panelSur.add(btnConsultar);
		panelSur.add(btnActualizar);
		panelSur.add(btnEliminar);
		panelSur.add(btnListar);
		panelSur.add(btnLimpiar);

		setTitle("Gestion de Operarios");
		setLocationRelativeTo(null);
	}

	// ==========================================================================
	// GESTION DE EVENTOS
	// getSource() identifica que boton fue presionado
	// ==========================================================================
	@Override
	public void actionPerformed(ActionEvent e) {
		Object fuente = e.getSource();
		if(fuente == btnRegistrar)  registrarOperario();
			else if (fuente == btnConsultar)  consultarOperario();
				else if (fuente == btnActualizar) actualizarOperario();
					else if (fuente == btnEliminar)   eliminarOperario();
						else if (fuente == btnListar)     listarOperarios();
							else if (fuente == btnLimpiar)    limpiarFormulario();
	}

	// ==========================================================================
	// METODOS DE ACCION — la vista solo lee, valida y delega al controlador
	// ==========================================================================

	private void registrarOperario() {
		String doc       = txtDocumento .getText();
		String nombre    = txtNombre    .getText();
		String sueldoStr = txtSueldo    .getText();
		String antiguStr = txtAntiguedad.getText();

		if (!ValidadorCampos.validarDocumento(doc,"Documento",this)) return;
		if (!ValidadorCampos.validarSoloTexto(nombre,"Nombre",this)) return;
		if (!ValidadorCampos.validarDecimal(sueldoStr, "Sueldo",this)) return;
		if (!ValidadorCampos.validarEnteroPositivo(antiguStr, "Antiguedad",  this)) return;

		double sueldo = Double.parseDouble(sueldoStr.trim());
		int antiguedad = Integer.parseInt (antiguStr .trim());

		Operario resultado = controlador.registrar(doc.trim(), nombre.trim(), sueldo, antiguedad);

		if (resultado == null) {
			JOptionPane.showMessageDialog(this,
				"El documento " + doc.trim() + " ya esta registrado.\n"
			  + "Use Actualizar para modificar sus datos.",
				"Operario duplicado", JOptionPane.WARNING_MESSAGE);
		} else {
			mostrarResultado(resultado);
			lblMensaje.setText("Operario registrado correctamente.");
		}
	}

	private void consultarOperario() {
		String doc = txtDocumento.getText();
		if (!ValidadorCampos.validarDocumento(doc, "Documento", this)) return;

		Operario op = controlador.consultar(doc.trim());

		if (op == null) {
			JOptionPane.showMessageDialog(this,
				"No se encontro operario con documento: " + doc.trim(),
				"No encontrado", JOptionPane.INFORMATION_MESSAGE);
			limpiarResultado();
		} else {
			pintarFormulario(op);
			lblMensaje.setText("Operario encontrado.");
		}
	}

	private void actualizarOperario() {
		String doc       = txtDocumento .getText();
		String nombre    = txtNombre    .getText();
		String sueldoStr = txtSueldo    .getText();
		String antiguStr = txtAntiguedad.getText();

		if (!ValidadorCampos.validarDocumento(doc,"Documento",this)) return;
		if (!ValidadorCampos.validarSoloTexto(nombre,"Nombre",this)) return;
		if (!ValidadorCampos.validarDecimal(sueldoStr, "Sueldo",      this)) return;
		if (!ValidadorCampos.validarEnteroPositivo(antiguStr, "Antiguedad",  this)) return;

		double sueldo= Double.parseDouble(sueldoStr.trim());
		int antiguedad = Integer.parseInt  (antiguStr .trim());

		Operario resultado = controlador.actualizar(doc.trim(), nombre.trim(), sueldo, antiguedad);

		if (resultado == null) {
			JOptionPane.showMessageDialog(this,
				"No existe operario con documento: " + doc.trim(),
				"No encontrado", JOptionPane.WARNING_MESSAGE);
		} else {
			mostrarResultado(resultado);
			lblMensaje.setText("Operario actualizado correctamente.");
		}
	}

	private void eliminarOperario() {
		String doc = txtDocumento.getText();
		if (!ValidadorCampos.validarDocumento(doc, "Documento", this)) return;

		int confirm = JOptionPane.showConfirmDialog(this,
			"Desea eliminar al operario con documento: " + doc.trim() + "?",
			"Confirmar eliminacion",
			JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

		if (confirm != JOptionPane.YES_OPTION) return;

		boolean eliminado = controlador.eliminar(doc.trim());

		if (!eliminado) {
			JOptionPane.showMessageDialog(this,
				"No existe operario con documento: " + doc.trim(),
				"No encontrado", JOptionPane.INFORMATION_MESSAGE);
		} else {
			limpiarFormulario();
			lblMensaje.setText("Operario eliminado.");
		}
	}

	private void listarOperarios() {
		ListaOperariosDialog dialogo = new ListaOperariosDialog(this, controlador.listarTodos());
		dialogo.setVisible(true);
	}

	private void limpiarFormulario() {
		txtDocumento .setText("");
		txtNombre    .setText("");
		txtSueldo    .setText("");
		txtAntiguedad.setText("");
		limpiarResultado();
		txtDocumento.requestFocus();
	}

	// ==========================================================================
	// AUXILIARES DE VISTA
	// ==========================================================================

	/** Mapeo inverso: objeto -> formulario (video 8) */
	private void pintarFormulario(Operario op) {
		txtDocumento .setText(op.getDocumento());
		txtNombre    .setText(op.getNombre());
		txtSueldo    .setText(String.valueOf(op.getSueldoActual()));
		txtAntiguedad.setText(String.valueOf(op.getAntiguedad()));
		mostrarResultado(op);
	}

	/** Muestra sueldoNuevo y aumento en las etiquetas de salida (video 7) */
	private void mostrarResultado(Operario op) {
		lblAumento    .setText(op.getAumento() + "%");
		lblSueldoNuevo.setText("" + op.getSueldoNuevo());
	}

	private void limpiarResultado() {
		lblAumento    .setText("");
		lblSueldoNuevo.setText("");
		lblMensaje    .setText("");
	}
}