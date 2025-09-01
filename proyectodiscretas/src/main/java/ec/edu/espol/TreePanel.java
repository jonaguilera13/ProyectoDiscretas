package ec.edu.espol;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

public class TreePanel extends JPanel {
    private HuffmanNode root;
    private static final int NODE_RADIUS = 25;
    private static final int HORIZONTAL_GAP = 60;
    private static final int VERTICAL_GAP = 80;
    private int panelWidth;
    private int panelHeight;
    
    public TreePanel() {
        setBackground(Color.WHITE);
    }
    
    @Override
    public Dimension getPreferredSize() {
        return root != null ? new Dimension(panelWidth, panelHeight) : new Dimension(800, 500);
    }
    
    public void setRoot(HuffmanNode root) {
        this.root = root;
        if (root != null) {
            panelWidth = calculateTreeWidth(root) * HORIZONTAL_GAP + 200;
            panelHeight = calculateTreeDepth(root) * VERTICAL_GAP + 100;
        } else {
            panelWidth = 800;
            panelHeight = 500;
        }
        revalidate();
        repaint();
    }
    
    private int calculateTreeWidth(HuffmanNode node) {
        return node == null ? 0 : node.isLeaf() ? 1 : calculateTreeWidth(node.left) + calculateTreeWidth(node.right);
    }
    
    private int calculateTreeDepth(HuffmanNode node) {
        return node == null ? 0 : 1 + Math.max(calculateTreeDepth(node.left), calculateTreeDepth(node.right));
    }
    
    private void calculatePositions(HuffmanNode node, int depth, int x) {
        if (node == null) return;
        
        node.x = x;
        node.y = depth * VERTICAL_GAP + 50;
        
        if (!node.isLeaf()) {
            int leftWidth = calculateTreeWidth(node.left);
            int rightWidth = calculateTreeWidth(node.right);
            
            if (node.left != null) calculatePositions(node.left, depth + 1, x - (rightWidth * HORIZONTAL_GAP / 2));
            if (node.right != null) calculatePositions(node.right, depth + 1, x + (leftWidth * HORIZONTAL_GAP / 2));
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (root == null) {
            g.drawString("No hay árbol para mostrar", getWidth() / 2 - 50, getHeight() / 2);
            return;
        }
        
        calculatePositions(root, 0, panelWidth / 2);
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        drawTree(g2d, root);
    }
    
    private void drawTree(Graphics2D g, HuffmanNode node) {
        if (node == null) return;
        
        if (node.left != null) {
            g.drawLine(node.x, node.y, node.left.x, node.left.y);
            drawLabelOnLine(g, "1", node.x, node.y, node.left.x, node.left.y);
        }
        
        if (node.right != null) {
            g.drawLine(node.x, node.y, node.right.x, node.right.y);
            drawLabelOnLine(g, "0", node.x, node.y, node.right.x, node.right.y);
        }
        
        g.setColor(Color.LIGHT_GRAY);
        g.fillOval(node.x - NODE_RADIUS, node.y - NODE_RADIUS, 2 * NODE_RADIUS, 2 * NODE_RADIUS);
        g.setColor(Color.BLACK);
        g.drawOval(node.x - NODE_RADIUS, node.y - NODE_RADIUS, 2 * NODE_RADIUS, 2 * NODE_RADIUS);
        
        String label = node.isLeaf() ? node.character + "\n" + node.frequency : String.valueOf(node.frequency);
        drawCenteredString(g, label, node.x, node.y);
        
        drawTree(g, node.left);
        drawTree(g, node.right);
    }
    
    private void drawCenteredString(Graphics2D g, String text, int x, int y) {
        FontMetrics fm = g.getFontMetrics();
        String[] lines = text.split("\n");
        
        for (int i = 0; i < lines.length; i++) {
            int lineWidth = fm.stringWidth(lines[i]);
            g.drawString(lines[i], x - lineWidth / 2, y - fm.getHeight() / 2 + fm.getAscent() + i * fm.getHeight());
        }
    }
    
    private void drawLabelOnLine(Graphics2D g, String label, int x1, int y1, int x2, int y2) {
        int midX = (x1 + x2) / 2;
        int midY = (y1 + y2) / 2;
        
        FontMetrics fm = g.getFontMetrics();
        int labelWidth = fm.stringWidth(label);
        
        g.setColor(Color.WHITE);
        g.fillOval(midX - labelWidth / 2 - 2, midY - fm.getHeight() / 2, labelWidth + 4, fm.getHeight());
        
        g.setColor(Color.RED);
        g.drawString(label, midX - labelWidth / 2, midY + fm.getAscent() / 2);
    }
}