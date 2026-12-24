package lab16;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 * JFrame с BorderLayout, внутри панели с FlowLayout и GridLayout.
 */
public class LayoutManagersDemo extends JFrame {
    public LayoutManagersDemo() {
        super("Менеджеры компоновки: BorderLayout + FlowLayout + GridLayout");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 480);
        setLocationRelativeTo(null);

        // 1. Менеджер компоновки самого окна JFrame — BorderLayout
        setLayout(new BorderLayout(10, 10));

        JLabel north = new JLabel("JFrame: BorderLayout — область NORTH", SwingConstants.CENTER);
        north.setFont(new Font("SansSerif", Font.BOLD, 15));
        north.setOpaque(true);
        north.setBackground(new Color(220, 235, 255));
        north.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        add(north, BorderLayout.NORTH);

        JLabel west = new JLabel("WEST", SwingConstants.CENTER);
        west.setOpaque(true);
        west.setBackground(new Color(230, 255, 230));
        west.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        add(west, BorderLayout.WEST);

        JLabel east = new JLabel("EAST", SwingConstants.CENTER);
        east.setOpaque(true);
        east.setBackground(new Color(255, 240, 220));
        east.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        add(east, BorderLayout.EAST);

        // 2. JPanel в CENTER: менеджер FlowLayout
        JPanel flowPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        flowPanel.setBorder(BorderFactory.createTitledBorder(
                "JPanel: FlowLayout — кнопки идут в строку и переносятся при изменении ширины окна"));
        for (int i = 1; i <= 8; i++) {
            flowPanel.add(new JButton("Flow " + i));
        }
        add(flowPanel, BorderLayout.CENTER);

        // 3. JPanel в SOUTH: менеджер GridLayout (2 строки × 4 столбца)
        JPanel gridPanel = new JPanel(new GridLayout(2, 4, 6, 6));
        gridPanel.setBorder(BorderFactory.createTitledBorder(
                "JPanel: GridLayout (2 × 4) — все ячейки одинакового размера"));
        for (int i = 1; i <= 8; i++) {
            gridPanel.add(new JButton("Grid " + i));
        }
        add(gridPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LayoutManagersDemo().setVisible(true));
    }
}
