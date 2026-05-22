package main;

import java.awt.EventQueue;
import java.sql.*;


import javax.swing.JFrame;
import javax.swing.JPanel;

import main.emprunt.*;
import main.etudiant.EtudiantPanel;
import main.livre.*;

import java.awt.BorderLayout;
import java.awt.CardLayout;

public class MainFrame {

	private JFrame frame;
	private JPanel mainPanel;  // Panel principal avec CardLayout
    private CardLayout cardLayout ;
	private Connection connection ;
	private Statement statement ;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame window = new MainFrame();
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
	public MainFrame() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		try {
			//chargement de friver ojdbc pour se connecter a une bdd oracle		
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			// configurer le lien vers la bdd oravle avec touts les informations necessaires dela connexion a la bdd
			connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "projet", "bdd");
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		frame = new JFrame("Application Bibliothèque");
        frame.setBounds(100, 100, 800, 645);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null); // Centrer la fenêtre sur l'écran
		frame.setResizable(false) ;
        
        // Initialisation du CardLayout
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Ajout des différents panels
        mainPanel.add(new MenuPanel(this), "Menu");
        mainPanel.add(new LivrePanel(this), "Livre");
		mainPanel.add(new EmpruntPanel(this), "Emprunt");
		mainPanel.add(new EtudiantPanel(this),"Etudiant");

        
        frame.getContentPane().add(mainPanel, BorderLayout.CENTER);
        
        // Afficher le menu principal au démarrage
        showPanel("Menu");
    }
    
    // Méthode pour changer de panel
    public void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }
    public Connection getConnection() {
    	return connection ;
    }
    public Statement getStatment() {
    	return statement ;
    }
    public JFrame getFrame() {
    	return frame ;
    }

}
