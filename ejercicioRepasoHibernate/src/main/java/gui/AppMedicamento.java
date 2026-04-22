package gui;

import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;



import dao.MedicamentoDAO;
import model.Medicamento;

public class AppMedicamento {

	private JFrame frame;
	private DefaultTableModel model;
	private JTextField textFieldId;
	private JTextField textFieldNombre;
	private JTextField textFieldFecha;

	MedicamentoDAO medicamentoDAO = new MedicamentoDAO();
	Medicamento m = null;
	private List<Medicamento> med;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppMedicamento window = new AppMedicamento();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public AppMedicamento() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	private void mostrarTodo() {
	/*	med = medicamentoDAO.selectAllMedicamentos();
		model.setRowCount(0);
		
		for (int i = 0; i < med.size(); i++) {
			model.addRow(new Object[] { med.get(i).getId(), med.get(i).getNombre(), med.get(i).getFecha(),
					med.get(i).getFormato() });
		}
		*/
	}
	
	
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 452, 461);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		textFieldId = new JTextField();
		textFieldId.setEnabled(false);
		textFieldId.setBounds(22, 195, 114, 21);
		frame.getContentPane().add(textFieldId);

		textFieldFecha = new JTextField();
		textFieldFecha.setBounds(22, 240, 114, 21);
		frame.getContentPane().add(textFieldFecha);

		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(22, 287, 114, 21);
		frame.getContentPane().add(textFieldNombre);

		model = new DefaultTableModel();
		model.addColumn("ID");
		model.addColumn("Nombre");
		model.addColumn("Fecha");
		model.addColumn("Formato");


		JTable table = new JTable(model);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(22, 0, 282, 171);
		frame.getContentPane().add(scrollPane);

		JComboBox comboBoxFormato = new JComboBox();
		comboBoxFormato.setModel(new DefaultComboBoxModel(new String[] { "pastillas", "jarabe", "pomada" }));
		comboBoxFormato.setBounds(22, 333, 114, 26);
		frame.getContentPane().add(comboBoxFormato);

		JCheckBox checkBoxStock = new JCheckBox("Stock");
		checkBoxStock.setBounds(22, 383, 114, 25);
		frame.getContentPane().add(checkBoxStock);

		table.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				int i = table.getSelectedRow();
				textFieldId.setText(model.getValueAt(i, 0).toString());
				textFieldNombre.setText(model.getValueAt(i, 1).toString());
				textFieldFecha.setText(model.getValueAt(i, 2).toString());
				comboBoxFormato.setSelectedItem(model.getValueAt(i, 3).toString());
				

			}
		});
	

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(153, 192, 100, 27);
		frame.getContentPane().add(btnGuardar);

		btnGuardar.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
			
					if (textFieldNombre.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "introduce el nombre del medicamento");
					} else if (textFieldFecha.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "introduce la fecha de caducidad del medicamento");
			//			 } else if (!textFieldFecha.getText().matches("[A-Z]{3}2{1}[567]{1}")) {
			//		 JOptionPane.showMessageDialog(null, "el formato de fecha es MAR27");
					} else {
			
						m = new Medicamento(textFieldNombre.getText(), textFieldFecha.getText(),(String) comboBoxFormato.getSelectedItem());
						medicamentoDAO.insertMedicamento(m);
						
						mostrarTodo();

					
					
					}

			
			}
		});
		
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (textFieldId.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "selecciona un medicamento de la tabla");
				} else if (textFieldNombre.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "introduce el nombre del medicamento");
				} else if (textFieldFecha.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "introduce la fecha de caducidad del medicamento");
				//	} else if (!textFieldFecha.getText().matches("[A-Z]{3}2{1}[567]")) {
				//	JOptionPane.showMessageDialog(null, "el formato de fecha es MAR27");
				} else {
					
					m = medicamentoDAO.selectMedicamentoById(Integer.parseInt(textFieldId.getText()));
					m.setNombre(textFieldNombre.getText());
					m.setFecha(textFieldFecha.getText());
					m.setFormato((String) comboBoxFormato.getSelectedItem());
				
					medicamentoDAO.updateMedicamento(m);
					
					mostrarTodo();
					
				}
			}
		});
		btnActualizar.setBounds(165, 296, 105, 27);
		frame.getContentPane().add(btnActualizar);
	
		mostrarTodo();
		
		
	}

}