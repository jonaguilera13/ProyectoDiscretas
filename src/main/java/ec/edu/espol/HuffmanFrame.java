package ec.edu.espol;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
public class HuffmanFrame extends JFrame {
    private DefaultTableModel tableModel;
    private JTable dataTable;
    private JTextField charField, freqField;
    private JTextArea codeArea;
    private HuffmanTree huffmanTree;
    private TreePanel treePanel;
    private JTextField inputTextField;
    private JTextArea resultTextArea;

    public HuffmanFrame() {
        setTitle("Generador de Árbol de Huffman - Java");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        initComponents();
        huffmanTree = new HuffmanTree();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Esta es la entrada de datos
        JPanel inputPanel = createInputPanel();
        
        // Esta es la tabla para mostrar datos
        JPanel tablePanel = createTablePanel();
        
        // Es el panel para mostrar lo que es de códigos Huffman
        JPanel codePanel = createCodePanel();
        
        // Sirve para la codificación y decodificación
        JPanel conversionPanel = createConversionPanel();
        
        // Sirve para la observació del árbol
        JPanel treeContainer = createTreePanel();
        
        // Nos ayuda a la organización de los componentes dados.
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.NORTH);
        
        JPanel centerTopPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerTopPanel.add(tablePanel);
        centerTopPanel.add(conversionPanel);
        
        topPanel.add(centerTopPanel, BorderLayout.CENTER);
        topPanel.add(codePanel, BorderLayout.SOUTH);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(treeContainer, BorderLayout.CENTER);
        
        add(mainPanel);
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createTitledBorder("Entrada de Datos"));
        
        panel.add(new JLabel("Carácter:"));
        charField = new JTextField(5);
        panel.add(charField);
        
        panel.add(new JLabel("Frecuencia:"));
        freqField = new JTextField(5);
        panel.add(freqField);
        
        JButton addButton = new JButton("Agregar");
        addButton.addActionListener(e -> addData());
        panel.add(addButton);
        
        JButton generateButton = new JButton("Generar Árbol");
        generateButton.addActionListener(e -> generateTree());
        panel.add(generateButton);
        
        JButton clearButton = new JButton("Limpiar Todo");
        clearButton.addActionListener(e -> clearAll());
        panel.add(clearButton);
        
        return panel;
    }

    private JPanel createTablePanel() {
        tableModel = new DefaultTableModel(new String[]{"Carácter", "Frecuencia"}, 0);
        dataTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(dataTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Datos Ingresados"));
        tableScroll.setPreferredSize(new Dimension(300, 150));
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(tableScroll, BorderLayout.CENTER);
        
        JButton deleteButton = new JButton("Eliminar Seleccionado");
        deleteButton.addActionListener(e -> deleteSelected());
        panel.add(deleteButton, BorderLayout.SOUTH);
        
        return panel;
    }

    private JPanel createCodePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Códigos Huffman"));
        codeArea = new JTextArea(5, 20);
        codeArea.setEditable(false);
        panel.add(new JScrollPane(codeArea), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createConversionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Codificar/Decodificar"));
        panel.setPreferredSize(new Dimension(400, 150));
        
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.add(new JLabel("Texto:"));
        inputTextField = new JTextField(20);
        inputPanel.add(inputTextField);
        
        JButton encodeButton = new JButton("Codificar");
        encodeButton.addActionListener(e -> encodeText());
        inputPanel.add(encodeButton);
        
        JButton decodeButton = new JButton("Decodificar");
        decodeButton.addActionListener(e -> decodeText());
        inputPanel.add(decodeButton);
        
        panel.add(inputPanel, BorderLayout.NORTH);
        
        resultTextArea = new JTextArea(3, 40);
        resultTextArea.setEditable(false);
        panel.add(new JScrollPane(resultTextArea), BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createTreePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Árbol de Huffman"));
        treePanel = new TreePanel();
        
        JScrollPane treeScroll = new JScrollPane(treePanel, 
            JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, 
            JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        
        treeScroll.getVerticalScrollBar().setUnitIncrement(16);
        treeScroll.getHorizontalScrollBar().setUnitIncrement(16);
        treeScroll.setPreferredSize(new Dimension(800, 400));
        
        panel.add(treeScroll, BorderLayout.CENTER);
        return panel;
    }

    private void addData() {
        String character = charField.getText().trim();
        String frequencyText = freqField.getText().trim();
        
        if (character.isEmpty() || frequencyText.isEmpty()) {
            showError("Por favor, ingrese ambos valores.");
            return;
        }
        
        if (character.length() != 1) {
            showError("Por favor, ingrese solo un carácter.");
            return;
        }
        
        try {
            int frequency = Integer.parseInt(frequencyText);
            if (frequency <= 0) {
                showError("La frecuencia debe ser un número positivo.");
                return;
            }
            
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String existingChar = (String) tableModel.getValueAt(i, 0);
                if (existingChar.equals(character)) {
                    showError("El carácter '" + character + "' ya existe.");
                    return;
                }
            }
            
            tableModel.addRow(new Object[]{character, frequency});
            charField.setText("");
            freqField.setText("");
            
        } catch (NumberFormatException ex) {
            showError("La frecuencia debe ser un número entero.");
        }
    }

    private void deleteSelected() {
        int selectedRow = dataTable.getSelectedRow();
        if (selectedRow == -1) {
            showWarning("Por favor, seleccione un elemento para eliminar.");
            return;
        }
        tableModel.removeRow(selectedRow);
    }

    private void generateTree() {
        if (tableModel.getRowCount() < 2) {
            showError("Se necesitan al menos 2 caracteres para generar el árbol.");
            return;
        }
        
        List<Character> characters = new ArrayList<>();
        List<Integer> frequencies = new ArrayList<>();
        
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String charStr = (String) tableModel.getValueAt(i, 0);
            int freq = (Integer) tableModel.getValueAt(i, 1);
            characters.add(charStr.charAt(0));
            frequencies.add(freq);
        }
        
        huffmanTree.buildTree(characters, frequencies);
        displayCodes();
        treePanel.setRoot(huffmanTree.getRoot());
    }
    
    private void encodeText() {
        if (huffmanTree.getCodes().isEmpty()) {
            showError("Primero debe generar el árbol de Huffman.");
            return;
        }
        
        String text = inputTextField.getText().trim();
        if (text.isEmpty()) {
            showError("Por favor, ingrese un texto para codificar.");
            return;
        }
        
        try {
            String encoded = huffmanTree.encode(text);
            resultTextArea.setText("Texto codificado: " + encoded);
        } catch (IllegalArgumentException e) {
            showError("Error: " + e.getMessage());
        }
    }
    
    private void decodeText() {
        if (huffmanTree.getRoot() == null) {
            showError("Primero debe generar el árbol de Huffman.");
            return;
        }
        
        String text = inputTextField.getText().trim();
        if (text.isEmpty()) {
            showError("Por favor, ingrese un código para decodificar.");
            return;
        }
        
        if (!text.matches("[01]+")) {
            showError("El código debe contener solo 0 y 1.");
            return;
        }
        
        try {
            String decoded = huffmanTree.decode(text);
            resultTextArea.setText("Texto decodificado: " + decoded);
        } catch (IllegalArgumentException e) {
            showError("Error: " + e.getMessage());
        }
    }

    private void displayCodes() {
        StringBuilder sb = new StringBuilder("Códigos Huffman generados (izquierda=1, derecha=0):\n");
        
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String character = (String) tableModel.getValueAt(i, 0);
            char c = character.charAt(0);
            String code = huffmanTree.getCodes().get(c);
            if (code != null) {
                sb.append("'").append(c).append("': ").append(code).append("\n");
            }
        }
        
        codeArea.setText(sb.toString());
    }

    private void clearAll() {
        tableModel.setRowCount(0);
        codeArea.setText("");
        inputTextField.setText("");
        resultTextArea.setText("");
        huffmanTree.clear();
        treePanel.setRoot(null);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }
}