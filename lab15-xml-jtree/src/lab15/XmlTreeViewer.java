package lab15;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * Парсер XML-файлов (без атрибутов тегов) с отображением дерева в JTree.
 */
public class XmlTreeViewer extends JFrame {
    private final JTree tree = new JTree();
    private final JFileChooser fileChooser = new JFileChooser();
    private final JLabel pathLabel = new JLabel("Файл не выбран");

    public XmlTreeViewer() {
        super("XML-парсер: просмотр в JTree");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JButton openButton = new JButton("Открыть XML...");
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(openButton);
        top.add(pathLabel);
        add(top, BorderLayout.NORTH);

        tree.setFont(new Font("Monospaced", Font.PLAIN, 14));
        tree.setRootVisible(true);
        tree.setShowsRootHandles(true);
        add(new JScrollPane(tree), BorderLayout.CENTER);

        openButton.addActionListener(e -> chooseAndShow());
        fileChooser.setFileFilter(new FileNameExtensionFilter("XML-файлы (*.xml)", "xml"));
    }

    private void chooseAndShow() {
        if (fileChooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Path path = fileChooser.getSelectedFile().toPath();
        try {
            DefaultMutableTreeNode root = buildTree(path);
            tree.setModel(new DefaultTreeModel(root));
            for (int i = 0; i < tree.getRowCount(); i++) {
                tree.expandRow(i);
            }
            pathLabel.setText(path.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось разобрать XML:\n" + ex.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Разбирает XML-файл и возвращает корневой узел дерева.
     * Атрибуты тегов не выводим.
     */
    public static DefaultMutableTreeNode buildTree(Path path) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(path.toFile());

        Element rootElement = document.getDocumentElement();
        DefaultMutableTreeNode rootNode =
                new DefaultMutableTreeNode("<" + rootElement.getTagName() + ">");
        appendChildren(rootElement, rootNode);
        return rootNode;
    }

    private static void appendChildren(Element parent, DefaultMutableTreeNode parentNode) {
        NodeList children = parent.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) child;
                DefaultMutableTreeNode elementNode =
                        new DefaultMutableTreeNode("<" + element.getTagName() + ">");
                parentNode.add(elementNode);
                appendChildren(element, elementNode);
            } else if (child.getNodeType() == Node.TEXT_NODE
                    || child.getNodeType() == Node.CDATA_SECTION_NODE) {
                String text = child.getNodeValue().trim();
                if (!text.isEmpty()) {
                    parentNode.add(new DefaultMutableTreeNode("Текст: \"" + text + "\""));
                }
            }
        }
    }

    /** Текстовое представление дерева (для консольной проверки). */
    private static void printTree(DefaultMutableTreeNode node, int level) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < level; i++) {
            sb.append("  ");
        }
        sb.append(node.getUserObject());
        System.out.println(sb);
        for (int i = 0; i < node.getChildCount(); i++) {
            printTree((DefaultMutableTreeNode) node.getChildAt(i), level + 1);
        }
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            // Консольный режим для проверки парсера без графического интерфейса
            int from = "--dump".equals(args[0]) ? 1 : 0;
            for (int i = from; i < args.length; i++) {
                try {
                    System.out.println("XML: " + args[i]);
                    printTree(buildTree(Paths.get(args[i])), 0);
                } catch (Exception e) {
                    System.err.println("Ошибка разбора " + args[i] + ": " + e.getMessage());
                }
            }
            return;
        }
        SwingUtilities.invokeLater(() -> new XmlTreeViewer().setVisible(true));
    }
}
