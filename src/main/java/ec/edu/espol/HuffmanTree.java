package ec.edu.espol;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanTree {
    private HuffmanNode root;
    private Map<Character, String> codes;
    
    public HuffmanTree() {
        root = null;
        codes = new HashMap<>();
    }
    
    public void buildTree(List<Character> characters, List<Integer> frequencies) {
        if (characters.size() != frequencies.size()) {
            throw new IllegalArgumentException("Las listas deben tener la misma longitud.");
        }
        
        PriorityQueue<HuffmanNode> queue = new PriorityQueue<>(
            (a, b) -> a.frequency != b.frequency ? 
                a.frequency - b.frequency : 
                a.id.compareTo(b.id)
        );
        
        for (int i = 0; i < characters.size(); i++) {
            queue.offer(new HuffmanNode(characters.get(i), frequencies.get(i)));
        }
        
        while (queue.size() > 1) {
            HuffmanNode left = queue.poll();
            HuffmanNode right = queue.poll();
            HuffmanNode parent = new HuffmanNode(left.frequency + right.frequency, left, right);
            queue.offer(parent);
        }
        
        if (!queue.isEmpty()) {
            root = queue.poll();
            generateCodes(root, "");
        }
    }
    
    private void generateCodes(HuffmanNode node, String code) {
        if (node == null) return;
        
        if (node.isLeaf()) {
            codes.put(node.character, code.isEmpty() ? "0" : code);
        } else {
            generateCodes(node.left, code + "1");
            generateCodes(node.right, code + "0");
        }
    }
    
    public String encode(String text) {
        if (codes.isEmpty()) {
            throw new IllegalStateException("El árbol no ha sido generado.");
        }
        
        StringBuilder encoded = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (!codes.containsKey(c)) {
                throw new IllegalArgumentException("Carácter '" + c + "' no está en el árbol.");
            }
            encoded.append(codes.get(c));
        }
        return encoded.toString();
    }
    
    public String decode(String encodedText) {
        if (root == null) {
            throw new IllegalStateException("El árbol no ha sido generado.");
        }
        
        StringBuilder decoded = new StringBuilder();
        HuffmanNode current = root;
        
        for (char bit : encodedText.toCharArray()) {
            if (bit == '1') current = current.left;
            else if (bit == '0') current = current.right;
            else throw new IllegalArgumentException("Código inválido.");
            
            if (current == null) throw new IllegalArgumentException("Código no coincide con el árbol.");
            
            if (current.isLeaf()) {
                decoded.append(current.character);
                current = root;
            }
        }
        
        if (current != root) throw new IllegalArgumentException("Código incompleto.");
        return decoded.toString();
    }
    
    public Map<Character, String> getCodes() {
        return codes;
    }
    
    public HuffmanNode getRoot() {
        return root;
    }
    
    public void clear() {
        root = null;
        codes.clear();
    }
}