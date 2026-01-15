package Zadanie;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;


public class PanelRysowania extends JPanel implements KeyListener, MouseListener {
    private final List<Kulka> listaKulek = new CopyOnWriteArrayList<>();
    private JTextField polePromien;

    private volatile int aktualneDx = 0;
    private volatile int aktualneDy = 0;

    public PanelRysowania(JTextField polePromien) {
        this.polePromien = polePromien;

        setBackground(Color.WHITE);
        setFocusable(true);
        addKeyListener(this);
        addMouseListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Kulka k : listaKulek) {
            k.rysuj(g2d);
        }

        g2d.setColor(Color.BLACK);
        g2d.drawString("Sterowanie Strzałkami (klkinij aby dodac kulke)", 20, 30);
    }

    private int pobierzPromienZPola() {
        int promien = 30;
        try {
            promien = Integer.parseInt(polePromien.getText());
            if (promien < 2) promien = 2;
            if (promien > 100) promien = 100;
        } catch (NumberFormatException e) {}
        return promien;
    }
    public void dodajKulkeMyszka(int myszX, int myszY) {

        int promien = pobierzPromienZPola();
        int x = myszX - promien;
        int y = myszY - promien;

        if (x < 0) x = 0;
        if (y < 0) y = 0;
        if (x + promien * 2 > getWidth()) x = getWidth() - promien * 2;
        if (y + promien * 2 > getHeight()) y = getHeight() - promien * 2;
        if (!czyKolidujeZInnymi(x, y, promien)) {
            uruchomKulke(x, y, promien);
        } else {
            System.out.println("brak miejsca");
        }
    }

    private void uruchomKulke(int x, int y, int promien) {
        Kulka nowaKulka = new Kulka(x, y, promien, this);
        listaKulek.add(nowaKulka);
        new Thread(nowaKulka).start();
    }

    private boolean czyKolidujeZInnymi(int x, int y, int promien) {
        for (Kulka k : listaKulek) {
            if (sprawdzKolizje(x, y, promien, k.pobierzX(), k.pobierzY(), k.pobierzPromien())) {
                return true;
            }
        }
        return false;
    }

    public boolean sprawdzKolizje(int x1, int y1, int r1, int x2, int y2, int r2) {
        double centerX1 = x1 + r1;
        double centerY1 = y1 + r1;
        double centerX2 = x2 + r2;
        double centerY2 = y2 + r2;
        double dystans = Math.sqrt(Math.pow(centerX1 - centerX2, 2) + Math.pow(centerY1 - centerY2, 2));
        return dystans <= (r1 + r2);
    }

    public List<Kulka> pobierzListeKulek() { return listaKulek; }
    public int pobierzAktualneDx() { return aktualneDx; }
    public int pobierzAktualneDy() { return aktualneDy; }

    @Override
    public void keyPressed(KeyEvent e) {
        int klawisz = e.getKeyCode();
        switch (klawisz) {
            case KeyEvent.VK_UP:    aktualneDx = 0; aktualneDy = -2; break;
            case KeyEvent.VK_DOWN:  aktualneDx = 0; aktualneDy = 2; break;
            case KeyEvent.VK_LEFT:  aktualneDx = -2; aktualneDy = 0; break;
            case KeyEvent.VK_RIGHT: aktualneDx = 2; aktualneDy = 0; break;
        }
    }
    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    @Override
    public void mouseClicked(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
    public void mousePressed(MouseEvent e) {
        requestFocusInWindow();
        dodajKulkeMyszka(e.getX(), e.getY());
    }
}