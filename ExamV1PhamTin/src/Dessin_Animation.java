import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;
import java.awt.event.MouseAdapter;

public class Dessin_Animation extends JPanel implements Runnable {

	private final double TAILLE = 50;
	private final double DEPLACEMENT = 7.2;
	private final long TEMPS_SLEEP = 45;

	private boolean enCoursDAnimation = false;
	private int nbClics = 0;

	private int x1_Ligne1 = 0;
	private int x2_Ligne1 = 0;
	private int y1_Ligne1 = 0;
	private int y2_Ligne1 = 0;

	private int x1_Ligne2 = 0;
	private int x2_Ligne2 = 0;
	private int y1_Ligne2 = 0;
	private int y2_Ligne2 = 0;

	private boolean carre = true;

	private double xForme;

	/**
	 * Create the panel.
	 */
	public Dessin_Animation() {
		
		
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				if (e.getButton() == MouseEvent.BUTTON1) {
					nbClics = nbClics + 1;
					if (nbClics == 4) {
						nbClics = 0;
						enCoursDAnimation = false;
					}
				}
				if (nbClics == 1) {
					x2_Ligne1 = e.getX();
					y1_Ligne1 = e.getY();
					y2_Ligne1 = e.getY();

					x1_Ligne2 = e.getX();
					x2_Ligne2 = e.getX();
					y2_Ligne2 = e.getY();
				}
				repaint();

			}
		});

	}

	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		


		if (nbClics >= 1) {
			g2d.drawLine(x1_Ligne1, y1_Ligne1, x2_Ligne1, y2_Ligne1);
			g2d.drawLine(x1_Ligne2, getHeight(), x2_Ligne2, y2_Ligne2);
		}

		if (nbClics >= 2) {
			xForme = x1_Ligne1;
			if (carre) {
				Rectangle2D.Double carre = new Rectangle2D.Double(xForme, y1_Ligne1 - TAILLE, TAILLE, TAILLE);
				g2d.setColor(Color.red);
				g2d.fill(carre);
			} else {
				Ellipse2D.Double cercle = new Ellipse2D.Double(xForme, y1_Ligne1 - TAILLE, TAILLE, TAILLE);
				g2d.setColor(Color.BLUE);
				g2d.fill(cercle);
			}
		}
		if (nbClics >= 3) {
			demarrer();
		}
		
		AffineTransform mat = new AffineTransform();
		mat.rotate(Math.toRadians(-90));
		g2d.setColor(Color.black);
		g2d.setTransform(mat);
		g2d.drawString("Examen pratique", -getHeight() - 10, getWidth() + 165);
	}

	@Override
	public void run() {
		while (enCoursDAnimation) {
			xForme += DEPLACEMENT;
			System.out.println("Allo");

			if (xForme > x2_Ligne1) {
				enCoursDAnimation = false;
			}
			repaint();

			try {
				Thread.sleep(TEMPS_SLEEP);
			} catch (InterruptedException e) {
				System.out.println("Processus interrompu!");
			}

		}

	}

	public void demarrer() {
		if (!enCoursDAnimation) {
			Thread processusAnim = new Thread(this);
			processusAnim.start();
			enCoursDAnimation = true;
		}
	}
	public void setForme(boolean carre) {
		this.carre = carre;
		repaint();
	}
	
	

}
