package main.etudiant;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import main.MainFrame;
import net.proteanit.sql.DbUtils;



public class EtudiantPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	
	private JTextField num_etud;
	private JTextField Nom;
	private JTextField Prenom;
	private JTextField tel;
	private JTextField email;
    private JTable tabletu;
    private Statement statement ;
    
	public EtudiantPanel(MainFrame mainFrame) {
		Connection connection = mainFrame.getConnection() ;
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Gestion des \u00E9tudiants :");
		lblNewLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
		lblNewLabel.setBounds(10, 11, 238, 38);
		add(lblNewLabel);
		
		num_etud = new JTextField();
		num_etud.setBounds(198, 76, 195, 29);
		add(num_etud);
		num_etud.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Numéro de l'etudiant :");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1.setBounds(20, 74, 171, 29);
		add(lblNewLabel_1);
		
		Nom = new JTextField();
		Nom.setColumns(10);
		Nom.setBounds(198, 124, 195, 29);
		add(Nom);
		
		JLabel lblNewLabel_1_1 = new JLabel("Nom :");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_1.setBounds(20, 123, 88, 29);
		add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Prenom :");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_2.setBounds(20, 175, 88, 29);
		add(lblNewLabel_1_2);
		
		Prenom = new JTextField();
		Prenom.setColumns(10);
		Prenom.setBounds(198, 176, 195, 29);
		add(Prenom);
		
		JLabel lblNewLabel_1_2_1 = new JLabel("Télephone :");
		lblNewLabel_1_2_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_2_1.setBounds(426, 74, 88, 29);
		add(lblNewLabel_1_2_1);
		
		tel = new JTextField();
		tel.setColumns(10);
		tel.setBounds(520, 76, 195, 29);
		add(tel);
		
		/* on va ecrire le code pour que le boutton confirmer fonctionne a l'interieure de actionPerformed */
		
		JButton ConfirmeBtn = new JButton("Ajouter");
		ConfirmeBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
          //System.out.println("Vous avez cliqu� sur confirmer !");
          
          String num_etu=num_etud.getText();
          String nom=Nom.getText();
          String prenom=Prenom.getText();
          String telephone=tel.getText();
          String mail=email.getText();

         // System.out.println(Mat+"--"+nom+"--"+prenom+"--"+section);
         String requete="insert into etudiant values("+num_etu+",'"+nom+"','"+prenom+"','"+mail+"','"+telephone+"')";

         try {
			statement=connection.createStatement();
			statement.execute(requete);
			
			num_etud.setText("");
			Nom.setText("");
			Prenom.setText("");
			tel.setText("");
			email.setText("");
			
			
			JOptionPane.showMessageDialog(ConfirmeBtn, "Etudiant inséré ! Vous pouvez insérer un autre ");
			
			
		} catch (SQLException e1) {
			
			e1.printStackTrace();
		}
         
         
         
         
				
			}
		});
		ConfirmeBtn.setFont(new Font("Tahoma", Font.PLAIN, 13));
		ConfirmeBtn.setBounds(20, 234, 121, 44);
		add(ConfirmeBtn);
		
		JButton btnRetour = new JButton("precedant");
		btnRetour.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainFrame.showPanel("Menu");
			}
		});
		btnRetour.setFont(new Font("Tahoma", Font.PLAIN, 13));
		
		
		btnRetour.setBounds(667, 10, 109, 29);
		add(btnRetour);
		
		email = new JTextField();
		email.setBounds(520, 124, 195, 29);
		add(email);
		email.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Email :");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_2.setBounds(426, 126, 71, 22);
		add(lblNewLabel_2);
		
		JButton afficher_etudiant = new JButton("Afficher tout");
		afficher_etudiant.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String requete="select * from etudiant";
				
				try {
					statement=connection.createStatement();
					ResultSet res= statement.executeQuery(requete);
					    
					   tabletu.setModel(DbUtils.resultSetToTableModel(res));
					
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
				
				
				
				
			}
		});
		afficher_etudiant.setFont(new Font("Tahoma", Font.PLAIN, 13));
		afficher_etudiant.setBounds(645, 234, 131, 44);
		add(afficher_etudiant);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 304, 755, 264);
		add(scrollPane);
		
		JScrollPane tableE = new JScrollPane();
		scrollPane.setViewportView(tableE);
		
		tabletu = new JTable();
		tabletu.setForeground(new Color(0, 0, 0));
		tabletu.setFont(new Font("Tahoma", Font.BOLD, 11));
		tableE.setViewportView(tabletu);
		
		tabletu.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        int selectedRow = tabletu.getSelectedRow();
		        if (selectedRow >= 0) {
		            num_etud.setText(tabletu.getValueAt(selectedRow, 0).toString());
		            Nom.setText(tabletu.getValueAt(selectedRow, 1).toString());
		            Prenom.setText(tabletu.getValueAt(selectedRow, 2).toString());
		            
		            
		            Object tele = tabletu.getValueAt(selectedRow, 4);
		            tel.setText(tele != null ? tele.toString() : "");
		            
		            Object mail = tabletu.getValueAt(selectedRow, 3);
		            email.setText(mail != null ? mail.toString() : "");
		        }
		    }
		});
		
		JButton btnModifier = new JButton("Modifier");
		btnModifier.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 /*String num_etu=num_etud.getText();
		          String nom=Nom.getText();
		          String prenom=Prenom.getText();
		          String telephone=tel.getText();
		          String mail=email.getText();
           
		          String requete="update etudiant set nom ="+nom+", prenom="+prenom+", telephone="+telephone+", email="+mail*/
				
				try {

				    // Requ�te de modification
				    String sql = "UPDATE etudiant SET nom = ?, prenom = ?, telephone = ?, email = ? WHERE num_etudiant = ?";

				    PreparedStatement ps = connection.prepareStatement(sql);
				    ps.setString(1, Nom.getText());
				    ps.setString(2, Prenom.getText());
				    ps.setString(3, tel.getText());
				    ps.setString(4, email.getText());
				    ps.setString(5, num_etud.getText()); 

				    int rowsUpdated = ps.executeUpdate();
				    
				    if (rowsUpdated > 0) {
				        JOptionPane.showMessageDialog(null, "étudiant modifié avec succés !");
				    } else {
				        JOptionPane.showMessageDialog(null, "Aucun étudiant trouvé avec ce numéro.");
				    }

				    

				} catch (Exception ex) {
				    ex.printStackTrace();
				    JOptionPane.showMessageDialog(null, "Erreur lors de la modification !");
				}	
			}
			
			
			
			
		});
		btnModifier.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnModifier.setBounds(171, 234, 121, 44);
		add(btnModifier);
		
		JButton btnSupprimer = new JButton("Supprimer");
		btnSupprimer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				try {

				    // Requ�te de suppression
				    String sql = "DELETE FROM etudiant WHERE num_etudiant = ?";

				    PreparedStatement ps = connection.prepareStatement(sql);
				    ps.setString(1,num_etud.getText());

				    int rowsDeleted = ps.executeUpdate();

				    if (rowsDeleted > 0) {
				        JOptionPane.showMessageDialog(null, "étudiant supprimé avec succés ! Supprimez un autre");
				        
				        // Optionnel : vider les champs apr�s suppression
				        Nom.setText("");
				        Prenom.setText("");
				        tel.setText("");
				        email.setText("");
				        num_etud.setText("");
				    } else {
				        JOptionPane.showMessageDialog(null, "Aucun étudiant trouvé avec ce numéro.");
				    }


				} catch (Exception ex) {
				    ex.printStackTrace();
				    JOptionPane.showMessageDialog(null, "Erreur lors de la suppression !");
				}
				
				
				
				
				
			}
		});
		
		btnSupprimer.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnSupprimer.setBounds(327, 234, 121, 44);
		add(btnSupprimer);
		
		JButton btnRechercher = new JButton("Rechercher");
		btnRechercher.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
			        String code = num_etud.getText();

			        String sql = "SELECT * FROM Etudiant WHERE num_etudiant = "+ code;
			        PreparedStatement ps = connection.prepareStatement(sql);

			        ResultSet rs = ps.executeQuery();
			        tabletu.setModel(DbUtils.resultSetToTableModel(rs));

			        rs.close();
			        ps.close();

			    } catch (Exception ex) {
			        ex.printStackTrace();
			        JOptionPane.showMessageDialog(mainFrame.getFrame(), "Erreur : " + ex.getMessage());
			    }
			}
		});
		btnRechercher.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnRechercher.setBounds(485, 234, 121, 44);
		add(btnRechercher);
		
	}
	

}
