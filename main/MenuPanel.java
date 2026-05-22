package main;

import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MenuPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public MenuPanel(MainFrame mainFrame) {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Menu");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("SansSerif", Font.BOLD, 35));
		lblNewLabel.setBounds(10, 24, 780, 58);
		add(lblNewLabel);
		
		JButton gestionLvr = new JButton("Gestion des livres");
		gestionLvr.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainFrame.showPanel("Livre");
			}
		});
		gestionLvr.setFont(new Font("Tahoma", Font.PLAIN, 25));
		gestionLvr.setBounds(246, 147, 304, 45);
		add(gestionLvr);
		
		JButton gestionEtud = new JButton("Gestion des etudiants");
		gestionEtud.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainFrame.showPanel("Etudiant");
			}
		});
		gestionEtud.setFont(new Font("Tahoma", Font.PLAIN, 25));
		gestionEtud.setBounds(246, 257, 304, 45);
		add(gestionEtud);
		
		JButton btnGestionEmprunts = new JButton("Gestion des emprunts");
		btnGestionEmprunts.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainFrame.showPanel("Emprunt");
			}
		});
		btnGestionEmprunts.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnGestionEmprunts.setBounds(246, 360, 304, 45);
		add(btnGestionEmprunts);
		
	}
}
