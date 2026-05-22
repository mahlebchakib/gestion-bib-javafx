package main.emprunt;

import javax.swing.JPanel;

import main.MainFrame;
import net.proteanit.sql.DbUtils;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;

public class EmpruntPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField numEmp;
	private JTextField numEtud;
	private JTextField codeLiv;
	private JTextField deure;
	private JTable table;
	private JTextField numEmptRet;
	/**
	 * Create the panel.
	 */
	public EmpruntPanel(MainFrame mainFrame) {
		Connection connection = mainFrame.getConnection() ;
		setLayout(null);
		
		JButton prrcBtn = new JButton("Précedant");
		prrcBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		prrcBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainFrame.showPanel("Menu");
			}
		});
		
		prrcBtn.setBounds(658, 11, 113, 28);
		add(prrcBtn);
		
		JLabel lblNewLabel = new JLabel("Gestion des Emprunts");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(108, 7, 547, 33);
		add(lblNewLabel);
		
		JLabel numEmLbl = new JLabel("Numéro Emprunt");
		numEmLbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		numEmLbl.setBounds(45, 73, 140, 28);
		add(numEmLbl);
		
		JLabel NumEtuLbl = new JLabel("Numéro Etudiant");
		NumEtuLbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		NumEtuLbl.setBounds(45, 111, 140, 28);
		add(NumEtuLbl);
		
		JLabel CodeLivLbl = new JLabel("Code Livre");
		CodeLivLbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		CodeLivLbl.setBounds(418, 111, 83, 28);
		add(CodeLivLbl);
		
		JLabel DureLbl = new JLabel("Durée");
		DureLbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		DureLbl.setBounds(418, 73, 62, 28);
		add(DureLbl);
		
		numEmp = new JTextField();
		numEmp.setBounds(188, 75, 186, 26);
		add(numEmp);
		numEmp.setColumns(10);
		
		numEtud = new JTextField();
		numEtud.setColumns(10);
		numEtud.setBounds(188, 111, 186, 26);
		add(numEtud);
		
		codeLiv = new JTextField();
		codeLiv.setColumns(10);
		codeLiv.setBounds(511, 115, 186, 26);
		add(codeLiv);
		
		deure = new JTextField();
		deure.setColumns(10);
		deure.setBounds(511, 77, 186, 26);
		add(deure);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 298, 761, 292);
		add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.PLAIN, 14));
		scrollPane.setViewportView(table);
		
		JButton ajoutBtn = new JButton("Enregistrer emprunt");
		ajoutBtn.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            // Vérifier la quantité disponible
            String checkQuery = "SELECT quantite_disponible FROM Livre WHERE code_livre = ?";
            PreparedStatement checkPst = connection.prepareStatement(checkQuery);
            checkPst.setString(1, codeLiv.getText());
            ResultSet rs = checkPst.executeQuery();

            if (rs.next()) {
                int quantite = rs.getInt("quantite_disponible");
                if (quantite > 0) {
                    // Si la quantité est suffisante, enregistrer l'emprunt
                    String datePrv = LocalDate.now().plusDays(Integer.parseInt(deure.getText())).toString();
                    String query = "INSERT INTO Emprunt (Num_Emprunt, Num_Etudiant, Code_Livre, date_retour_prevue) "
                            + "VALUES (?, ?, ?, TO_DATE(?, 'YYYY-MM-DD'))";
                    PreparedStatement pst = connection.prepareStatement(query);
                    pst.setString(1, numEmp.getText());
                    pst.setString(2, numEtud.getText());
                    pst.setString(3, codeLiv.getText());
                    pst.setString(4, datePrv);
                    pst.executeUpdate();
                    pst.close();

                    // Mettre à jour la quantité du livre
                    String updateQuery = "UPDATE Livre SET quantite_disponible = quantite_disponible - 1 WHERE code_livre = ?";
                    PreparedStatement updatePst = connection.prepareStatement(updateQuery);
                    updatePst.setString(1, codeLiv.getText());
                    updatePst.executeUpdate();
                    updatePst.close();

                    JOptionPane.showMessageDialog(mainFrame.getFrame(), "Emprunt enregistré !");
                    afficherTousLesEmprunts(connection);
                } else {
                    JOptionPane.showMessageDialog(mainFrame.getFrame(), "Quantité insuffisante pour ce livre !");
                }
            } else {
                JOptionPane.showMessageDialog(mainFrame.getFrame(), "Livre introuvable !");
            }

            rs.close();
            checkPst.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame.getFrame(), "Erreur : " + ex.getMessage());
        }
    }
});
		ajoutBtn.setBounds(324, 149, 177, 33);
		add(ajoutBtn);
		
		JButton enrgRet = new JButton("Enregistrer retour");
		enrgRet.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
    	String numEmp = numEmptRet.getText() ;
        try {
            String query = "UPDATE Emprunt SET Date_Retour_Effective = SYSDATE, Statut = 'Rendu' WHERE Num_Emprunt = ? AND statut <> 'Rendu'";
            PreparedStatement pst = connection.prepareStatement(query);
            pst.setString(1, numEmp);

            int rows = pst.executeUpdate();
            pst.close();

            if (rows > 0) {
                // Incrémenter la quantité du livre
                String updateQuery = "UPDATE Livre SET quantite_disponible = quantite_disponible + 1 WHERE code_livre = (SELECT Code_Livre FROM Emprunt WHERE Num_Emprunt = ?)";
                PreparedStatement updatePst = connection.prepareStatement(updateQuery);
                updatePst.setString(1, numEmp);
                updatePst.executeUpdate();
                updatePst.close();

                JOptionPane.showMessageDialog(mainFrame.getFrame(), "Retour enregistré !");
            } else {
                JOptionPane.showMessageDialog(mainFrame.getFrame(), "Emprunt introuvable ou déjà rendu !");
            }

            afficherTousLesEmprunts(connection);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame.getFrame(), "Erreur : " + ex.getMessage());
        }
    }
});
		enrgRet.setBounds(398, 220, 158, 33);
		add(enrgRet);
		
		JButton ajoutBtn_1_3 = new JButton("Afficher tout");
		ajoutBtn_1_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				afficherTousLesEmprunts(connection);
			}
		});
		ajoutBtn_1_3.setBounds(664, 264, 107, 33);
		add(ajoutBtn_1_3);
		
		JLabel numEmLbl_2 = new JLabel("Numéro Emprunt");
		numEmLbl_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		numEmLbl_2.setBounds(45, 220, 140, 28);
		add(numEmLbl_2);
		
		numEmptRet = new JTextField();
		numEmptRet.setColumns(10);
		numEmptRet.setBounds(188, 220, 186, 31);
		add(numEmptRet);
		afficherTousLesEmprunts(connection);

	}
	

	private void afficherTousLesEmprunts(Connection connection) {
	    try {
	    	// verifie dabord les dates
            String sql = "UPDATE Emprunt SET statut = 'En retard' WHERE statut = 'En cours' AND date_retour_prevue < SYSDATE";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.executeUpdate();
            ps.close();
            
            // afficher la table de tous les emprunts
	        sql = "SELECT num_emprunt , num_etudiant , code_Livre , date_emprunt , date_retour_prevue as Retour_prevue , date_retour_effective as Retour_effective , statut  FROM Emprunt";
	        PreparedStatement ps2 = connection.prepareStatement(sql);
	        ResultSet rs = ps2.executeQuery();

	        table.setModel(DbUtils.resultSetToTableModel(rs)); 

	        rs.close();
	        ps2.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null, "Erreur lors de l'affichage : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
	    }
	}
	
	public void mettreAJourStatutsRetard(Connection connection) {
	    try {
	        // Requête SQL : met à jour les statuts
	        String sql = "UPDATE Emprunt " +
	                     "SET statut = 'En retard' " +
	                     "WHERE statut = 'En cours' AND date_emprunt_prevu < CURRENT_DATE";

	        PreparedStatement ps = connection.prepareStatement(sql);
	        int lignesModifiees = ps.executeUpdate();
	        ps.close();

	        System.out.println(lignesModifiees + " emprunt(s) mis à jour vers 'En retard'.");
	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null, "Erreur lors de la mise à jour des statuts : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
	    }
	}
	

}
