package main.livre;

import javax.swing.JPanel;

import main.MainFrame;
import net.proteanit.sql.DbUtils;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;

public class LivrePanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField codeL;
	private JTextField auteurL;
	private JTextField titreL;
	private JTextField categorieL;
	private JTextField annPubL;
	private JTextField quantiteL;
	private JTable table;

	/**
	 * Create the panel.
	 */
	public LivrePanel(MainFrame mainFrame) {
		Connection connection = mainFrame.getConnection() ;
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Gestion des Livres");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(106, 10, 553, 25);
		add(lblNewLabel);
		
		JLabel codeLbl = new JLabel("Code");
		codeLbl.setFont(new Font("Tahoma", Font.PLAIN, 20));
		codeLbl.setBounds(33, 88, 92, 25);
		add(codeLbl);
		
		JLabel titreLbl = new JLabel("Titre");
		titreLbl.setFont(new Font("Tahoma", Font.PLAIN, 20));
		titreLbl.setBounds(33, 135, 92, 25);
		add(titreLbl);
		
		JLabel auteurLbl = new JLabel("auteur");
		auteurLbl.setFont(new Font("Tahoma", Font.PLAIN, 20));
		auteurLbl.setBounds(33, 187, 92, 25);
		add(auteurLbl);
		
		JLabel categorieLbl = new JLabel("Catégorie");
		categorieLbl.setFont(new Font("Tahoma", Font.PLAIN, 20));
		categorieLbl.setBounds(344, 88, 120, 25);
		add(categorieLbl);
		
		JLabel annPubLbl = new JLabel("Année de publication");
		annPubLbl.setFont(new Font("Tahoma", Font.PLAIN, 20));
		annPubLbl.setBounds(344, 135, 197, 25);
		add(annPubLbl);
		
		JLabel quantiteLbl = new JLabel("Quantité");
		quantiteLbl.setFont(new Font("Tahoma", Font.PLAIN, 20));
		quantiteLbl.setBounds(346, 187, 92, 25);
		add(quantiteLbl);
		
		codeL = new JTextField();
		codeL.setBounds(106, 88, 209, 25);
		add(codeL);
		codeL.setColumns(10);
		
		auteurL = new JTextField();
		auteurL.setColumns(10);
		auteurL.setBounds(106, 187, 209, 25);
		add(auteurL);
		
		titreL = new JTextField();
		titreL.setColumns(10);
		titreL.setBounds(107, 135, 209, 25);
		add(titreL);
		
		categorieL = new JTextField();
		categorieL.setColumns(10);
		categorieL.setBounds(552, 88, 209, 25);
		add(categorieL);
		
		annPubL = new JTextField();
		annPubL.setColumns(10);
		annPubL.setBounds(551, 135, 209, 25);
		add(annPubL);
		
		quantiteL = new JTextField();
		quantiteL.setColumns(10);
		quantiteL.setBounds(552, 187, 209, 25);
		add(quantiteL);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(33, 298, 728, 292);
		add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		afficherTousLesLivres(connection);
		
		table.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        int selectedRow = table.getSelectedRow();
		        if (selectedRow >= 0) {
		            codeL.setText(table.getValueAt(selectedRow, 0).toString());
		            titreL.setText(table.getValueAt(selectedRow, 1).toString());
		            auteurL.setText(table.getValueAt(selectedRow, 2).toString());
		            categorieL.setText(table.getValueAt(selectedRow, 3).toString());
		            
		            Object annee = table.getValueAt(selectedRow, 4);
		            annPubL.setText(annee != null ? annee.toString() : "");
		            
		            Object quantite = table.getValueAt(selectedRow, 5);
		            quantiteL.setText(quantite != null ? quantite.toString() : "");
		        }
		    }
		});
		
		JButton ajoutBtn = new JButton("Ajouter");
		ajoutBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String titre = titreL.getText();
					String code = codeL.getText();
					String categorie = categorieL.getText();
					String annPub = annPubL.getText();
					String quantite = quantiteL.getText();
					String auteur = auteurL.getText();

					String sql = "INSERT INTO Livre (Code_Livre, Titre, Auteur, Categorie, Annee_Publication, Quantite_Disponible) VALUES (?, ?, ?, ?, ?, ?)";

					PreparedStatement ps = connection.prepareStatement(sql);

					ps.setString(1, code);
					ps.setString(2, titre);
					ps.setString(3, auteur);
					ps.setString(4, categorie);

					// Si année est vide = NULL
					if (annPub.isEmpty()) {
						ps.setNull(5, Types.INTEGER);
					} else {
						ps.setInt(5, Integer.parseInt(annPub));
					}

					// Si quantité est vide = NULL
					if (quantite.isEmpty()) {
						ps.setNull(6, Types.INTEGER);
					} else {
						ps.setInt(6, Integer.parseInt(quantite));
					}

					int result = ps.executeUpdate();

					if (result > 0) {
						JOptionPane.showMessageDialog(mainFrame.getFrame(), "Livre ajouté avec succès !", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
						afficherTousLesLivres(connection);
						titreL.setText("");
						codeL.setText("");
						categorieL.setText("");
						annPubL.setText("");
						quantiteL.setText("");
						auteurL.setText("");
					} 

				} catch (Exception e1) {
					e1.printStackTrace();
					JOptionPane.showMessageDialog(mainFrame.getFrame(), "Erreur : " + e1.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		ajoutBtn.setBounds(32, 239, 106, 38);
		add(ajoutBtn);
		
		JButton AfficheAll = new JButton("Afficher tout");
		AfficheAll.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				afficherTousLesLivres(connection);
			}
		});
		AfficheAll.setBounds(655, 239, 106, 38);
		add(AfficheAll);
		
		JButton modifierLvr = new JButton("Modifier");
		modifierLvr.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String code = codeL.getText();
			    if (code.isEmpty()) {
			        JOptionPane.showMessageDialog(mainFrame.getFrame(), "Entrez le code du livre à modifier !");
			        return;
			    }

			    try {
			        String titre = titreL.getText();
			        String auteur = auteurL.getText();
			        String categorie = categorieL.getText();
			        String annPub = annPubL.getText();
			        String quantite = quantiteL.getText();

			        String sql = "UPDATE Livre SET Titre = ?, Auteur = ?, Categorie = ?, Annee_Publication = ?, Quantite_Disponible = ? WHERE Code_Livre = ?";
			        PreparedStatement ps = connection.prepareStatement(sql);

			        ps.setString(1, titre);
			        ps.setString(2, auteur);
			        ps.setString(3, categorie);
			        ps.setInt(4, annPub.isEmpty() ? 0 : Integer.parseInt(annPub));
			        ps.setInt(5, quantite.isEmpty() ? 0 : Integer.parseInt(quantite));
			        ps.setString(6, code);

			        int result = ps.executeUpdate();

			        if (result > 0) {
			            JOptionPane.showMessageDialog(mainFrame.getFrame(), "Livre modifié !");
			            afficherTousLesLivres(connection);
			        } else {
			            JOptionPane.showMessageDialog(mainFrame.getFrame(), "Aucun livre trouvé avec ce code !");
			        }

			        ps.close();
			    } catch (Exception ex) {
			        ex.printStackTrace();
			        JOptionPane.showMessageDialog(mainFrame.getFrame(), "Erreur : " + ex.getMessage());
			    }
			}
		});
		modifierLvr.setBounds(180, 239, 106, 38);
		add(modifierLvr);
		
		JButton btnNewButton = new JButton("Rechercher");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
			        String titre = titreL.getText();
			        String auteur = auteurL.getText();
			        String categorie = categorieL.getText();
			        String code = codeL.getText();

			        String sql = "SELECT * FROM Livre WHERE Titre LIKE ? AND Auteur LIKE ? AND Categorie LIKE ? AND CODE_livre LIKE ?";
			        PreparedStatement ps = connection.prepareStatement(sql);

			        ps.setString(1, "%" + titre + "%");
			        ps.setString(2, "%" + auteur + "%");
			        ps.setString(3, "%" + categorie + "%");
			        ps.setString(4, code != "" ? code : "%");

			        ResultSet rs = ps.executeQuery();
			        table.setModel(DbUtils.resultSetToTableModel(rs));

			        rs.close();
			        ps.close();

			    } catch (Exception ex) {
			        ex.printStackTrace();
			        JOptionPane.showMessageDialog(mainFrame.getFrame(), "Erreur : " + ex.getMessage());
			    }
			}
		});
		btnNewButton.setBounds(345, 239, 106, 38);
		add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Supprimer");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String code = codeL.getText();
			    if (code.isEmpty()) {
			        JOptionPane.showMessageDialog(mainFrame.getFrame(), "Veuillez entrer le code du livre à supprimer !", 
			                                    "Champ vide", JOptionPane.WARNING_MESSAGE);
			        return;
			    }

			    // Ajout de la confirmation
			    int confirmation = JOptionPane.showConfirmDialog(
			    	mainFrame.getFrame(), 
			        "Êtes-vous sûr de vouloir supprimer le livre avec le code " + code + " ?", 
			        "Confirmation de suppression", 
			        JOptionPane.YES_NO_OPTION,
			        JOptionPane.WARNING_MESSAGE);

			    if (confirmation == JOptionPane.YES_OPTION) {
			        try {
			            String sql = "DELETE FROM Livre WHERE Code_Livre = ?";
			            PreparedStatement ps = connection.prepareStatement(sql);
			            ps.setString(1, code);
			            int result = ps.executeUpdate();

			            if (result > 0) {
			                JOptionPane.showMessageDialog(mainFrame.getFrame(), 
			                    "Livre supprimé avec succès !", 
			                    "Succès", 
			                    JOptionPane.INFORMATION_MESSAGE);
			                afficherTousLesLivres(connection);
			                
			                // Vider les champs après suppression
			                codeL.setText("");
			                titreL.setText("");
			                auteurL.setText("");
			                categorieL.setText("");
			                annPubL.setText("");
			                quantiteL.setText("");
			            } else {
			                JOptionPane.showMessageDialog(mainFrame.getFrame(), 
			                    "Aucun livre trouvé avec le code " + code, 
			                    "Non trouvé", 
			                    JOptionPane.WARNING_MESSAGE);
			            }

			            ps.close();
			        } catch (SQLException ex) {
			            ex.printStackTrace();
			            JOptionPane.showMessageDialog(mainFrame.getFrame(), 
			                "Erreur lors de la suppression : " + ex.getMessage(), 
			                "Erreur", 
			                JOptionPane.ERROR_MESSAGE);
			        }
			    }
			}
		});
		btnNewButton_1.setBounds(499, 239, 106, 38);
		add(btnNewButton_1);
		
		JButton prcBtn = new JButton("Précedent");
		prcBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainFrame.showPanel("Menu");
			}
		});
		prcBtn.setFont(new Font("Tahoma", Font.PLAIN, 14));
		prcBtn.setBounds(661, 10, 113, 25);
		add(prcBtn);
		
		
		

	}
	private void afficherTousLesLivres(Connection connection) {
	    try {
	        String sql = "SELECT * FROM Livre";
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        table.setModel(DbUtils.resultSetToTableModel(rs)); //

	        rs.close();
	        ps.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null, "Erreur lors de l'affichage : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
	    }
	}
}
