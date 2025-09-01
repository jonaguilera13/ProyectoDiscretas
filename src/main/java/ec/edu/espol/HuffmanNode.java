package ec.edu.espol;
import java.util.UUID;
//Sirve para los nodos del árbol de Huffman
public class HuffmanNode {
    public char character;
    public int frequency;
    public HuffmanNode left, right;
    public String id;
    public int x, y;
    public int width;

    public HuffmanNode(char character, int frequency) {
        this.character = character;
        this.frequency = frequency;
        this.left = null;
        this.right = null;
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.width = 1;
    }

    public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
        this.character = '\0';
        this.frequency = frequency;
        this.left = left;
        this.right = right;
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.width = (left != null ? left.width : 0) + (right != null ? right.width : 0);
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }
}