import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import java.awt.Color;

public class Application extends JFrame {

	private JPanel contentPane;
	private final ButtonGroup buttonGroup = new ButtonGroup();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Application frame = new Application();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Application() {
		setTitle("Tin Pham");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 783, 464);
		contentPane = new JPanel();
		contentPane.setBackground(Color.LIGHT_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JRadioButton rdbtnCercle = new JRadioButton("Cercle");
		rdbtnCercle.setBackground(Color.LIGHT_GRAY);
		buttonGroup.add(rdbtnCercle);
		rdbtnCercle.setBounds(43, 86, 109, 23);
		contentPane.add(rdbtnCercle);
		
		JRadioButton rdbtnCarre = new JRadioButton("Carré");
		rdbtnCarre.setBackground(Color.LIGHT_GRAY);
		buttonGroup.add(rdbtnCarre);
		rdbtnCarre.setSelected(true);
		rdbtnCarre.setBounds(43, 133, 109, 23);
		contentPane.add(rdbtnCarre);
		
		Dessin_Animation dessin_Animation = new Dessin_Animation();
		dessin_Animation.setBounds(168, 11, 547, 212);
		contentPane.add(dessin_Animation);
	}
}
