package com.shpp.p2p.cs.vyevtushenko.assignment4;

import acm.graphics.GLine;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.event.MouseEvent;

public class Problem2 extends WindowProgram {
    private GLine line;

    public void run() {
        addMouseListeners();
    }

    public void mousePressed(MouseEvent e) {
        double x = e.getX();
        double y = e.getY();

        line = new GLine(x, y, x, y);
        add(line);
    }

    public void mouseDragged(MouseEvent e) {
        if (line != null) {
            line.setEndPoint(e.getX(), e.getY());
        }
    }

    public void mouseReleased(MouseEvent e) {
        if (line != null) {
            line.setEndPoint(e.getX(), e.getY());
            line = null;
        }
    }
}
