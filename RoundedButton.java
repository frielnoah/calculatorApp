import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {

    private int cornerRadius;

    public RoundedButton(String label, int cornerRadius) {
        super(label);

        this.cornerRadius = cornerRadius;

        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setForeground(Color.WHITE); // text color
        setBackground(Color.DARK_GRAY); // button color
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Smooth edges
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // Fill rounded rectangle
        Color fillColor = getModel().isArmed() ? getBackground().darker() : getBackground();
        g2.setColor(fillColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);

        super.paintComponent(g2); // Draw text
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        // Optional: Draw a border if you want
        // Graphics2D g2 = (Graphics2D) g.create();
        // g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
        // RenderingHints.VALUE_ANTIALIAS_ON);
        // g2.setColor(getForeground());
        // g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, cornerRadius,
        // cornerRadius);
        // g2.dispose();
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension size = super.getPreferredSize();
        // Keep it a bit wider for a rectangle
        return new Dimension(Math.max(size.width, 80), Math.max(size.height, 40));
    }
}
