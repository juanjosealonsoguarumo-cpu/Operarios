package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class ValidadorCampos extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();

	// Etiqueta donde se muestra el mensaje de error
	private JLabel lblMensaje;

	// Botones
	private JButton okButton;
	private JButton cancelButton;

	/**
	 * Create the dialog.
	 */
	public ValidadorCampos() {
		setBounds(100, 100, 450, 200);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		lblMensaje = new JLabel("Mensaje de error.");
		contentPanel.add(lblMensaje, BorderLayout.CENTER);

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

		setTitle("Dato invalido");
		setModal(true);
		setResizable(false);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
	}

	// ==========================================================================
	// METODOS ESTATICOS DE VALIDACION
	// Cada uno valida un tipo de dato y abre este JDialog si hay error.
	// ==========================================================================

	public static boolean validarNoVacio(String valor, String nombre, java.awt.Component padre) {
		if (valor == null || valor.trim().isEmpty()) {
			mostrarError(padre,
				"<html>El campo <b>" + nombre + "</b> es obligatorio.<br>"
			  + "No puede dejarse vacio.</html>");
			return false;
		}
		return true;
	}

	/** Solo digitos — usado para Documento */
	public static boolean validarDocumento(String valor, String nombre, java.awt.Component padre) {
		if (!validarNoVacio(valor, nombre, padre)) return false;
		if (!valor.trim().matches("\\d+")) {
			mostrarError(padre,
				"<html>El campo <b>" + nombre + "</b> solo acepta numeros.<br>"
			  + "Valor ingresado: <b>" + valor + "</b><br>"
			  + "No se permiten letras ni caracteres especiales.</html>");
			return false;
		}
		return true;
	}

	/** Solo letras, sin digitos — usado para Nombre */
	public static boolean validarSoloTexto(String valor, String nombre, java.awt.Component padre) {
		if (!validarNoVacio(valor, nombre, padre)) return false;
		if (valor.trim().matches(".*\\d.*")) {
			mostrarError(padre,
				"<html>El campo <b>" + nombre + "</b> no puede contener numeros.<br>"
			  + "Valor ingresado: <b>" + valor + "</b><br>"
			  + "Solo se permiten letras y espacios.</html>");
			return false;
		}
		return true;
	}

	/** Decimal positivo — usado para Sueldo */
	public static boolean validarDecimal(String valor, String nombre, java.awt.Component padre) {
		if (!validarNoVacio(valor, nombre, padre)) return false;
		try {
			double num = Double.parseDouble(valor.trim());
			if (num < 0) {
				mostrarError(padre,
					"<html>El campo <b>" + nombre + "</b> no puede ser negativo.<br>"
				  + "Ingrese un valor mayor o igual a 0.</html>");
				return false;
			}
			return true;
		} catch (NumberFormatException e) {
			mostrarError(padre,
				"<html>El campo <b>" + nombre + "</b> solo acepta valores numericos.<br>"
			  + "Valor ingresado: <b>" + valor + "</b><br>"
			  + "No se permiten letras. Use punto (.) como decimal.</html>");
			return false;
		}
	}

	/** Entero positivo mayor a 0 — usado para Antiguedad */
	public static boolean validarEnteroPositivo(String valor, String nombre, java.awt.Component padre) {
		if (!validarNoVacio(valor, nombre, padre)) return false;
		try {
			int num = Integer.parseInt(valor.trim());
			if (num <= 0) {
				mostrarError(padre,
					"<html>El campo <b>" + nombre + "</b> debe ser mayor a 0.<br>"
				  + "Ingrese un numero entero positivo.</html>");
				return false;
			}
			return true;
		} catch (NumberFormatException e) {
			mostrarError(padre,
				"<html>El campo <b>" + nombre + "</b> solo acepta numeros enteros.<br>"
			  + "Valor ingresado: <b>" + valor + "</b><br>"
			  + "No se permiten letras ni decimales.</html>");
			return false;
		}
	}

	// ==========================================================================
	// METODO INTERNO — crea la instancia y muestra el JDialog con el error
	// ==========================================================================

	private static void mostrarError(java.awt.Component padre, String mensaje) {
		java.awt.Frame frame = null;
		if (padre instanceof java.awt.Frame) {
			frame = (java.awt.Frame) padre;
		} else if (padre != null) {
			frame = (java.awt.Frame) javax.swing.SwingUtilities
					.getAncestorOfClass(java.awt.Frame.class, padre);
		}
		ValidadorCampos dialogo = new ValidadorCampos();
		if (frame != null) dialogo.setLocationRelativeTo(frame);
		dialogo.lblMensaje.setText(mensaje);
		dialogo.setVisible(true);
	}
}
