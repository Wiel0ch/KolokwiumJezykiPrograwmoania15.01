package Zadanie;

import java.awt.*;

public class Kulka implements Runnable {
    private volatile int x, y;
    private final int promien;
    private final Color kolor;
    private final PanelRysowania panel;

    public Kulka(int x, int y, int promien, PanelRysowania panel) {
        this.x = x;
        this.y = y;
        this.promien = promien;
        this.panel = panel;
        this.kolor = Color.BLUE;
    }

    public void rysuj(Graphics2D g2d) {
        g2d.setColor(kolor);
        g2d.fillOval(x, y, promien * 2, promien * 2);
    }

    public int pobierzX() { return x; }
    public int pobierzY() { return y; }
    public int pobierzPromien() { return promien; }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(16);

                int dx = panel.pobierzAktualneDx();
                int dy = panel.pobierzAktualneDy();
                int noweX = x + dx;
                int noweY = y + dy;

                if (noweX < 0 || noweX + (promien * 2) > panel.getWidth() ||
                        noweY < 0 || noweY + (promien * 2) > panel.getHeight()) {
                    continue;
                }

                boolean kolizja = false;
                    for (Kulka inna : panel.pobierzListeKulek()) {
                        if (inna == this)
                            continue;
                        if (panel.sprawdzKolizje(noweX, noweY, this.promien, inna.pobierzX(), inna.pobierzY(), inna.pobierzPromien())) {
                             kolizja = true;
                             break;
                    }
                 }

                if (kolizja)
                    continue;

                x = noweX;
                y = noweY;
                panel.repaint();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}