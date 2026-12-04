package com.swappy.sp;

public class Mainwindow {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            Update up = new Update();
            up.setVisible(true);
        });
    }
}
