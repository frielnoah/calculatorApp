import javax.swing.*;
import java.awt.*;

public class CircularButton extends JButton {
    public CircularButton(String label) {
        super(label);
        setOpaque(false);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);

    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Enable anti-aliasing for smooth edges
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

        // Fill the circle
        Color fillColor = getModel().isArmed() ? getBackground().darker() : getBackground();
        g2.setColor(fillColor);
        g2.fillOval(0, 0, getWidth(), getHeight());

        super.paintComponent(g2); // Draw text
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        // g.setColor(getForeground());
        // g.drawOval(0, 0, getWidth() - 1, getHeight() - 1);
    }

    @Override
    public boolean contains(int x, int y) {
        int radius = getWidth() / 2;
        int centerX = radius;
        int centerY = getHeight() / 2;
        return Math.pow(x - centerX, 2) + Math.pow(y - centerY, 2) <= Math.pow(radius, 2);
    }
}
