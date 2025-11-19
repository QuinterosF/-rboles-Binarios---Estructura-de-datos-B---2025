import java.util.*;

public class Print {

    private static class NodeInfo {
        Node node;
        int level;
        int x;      // índice in-order
        int center; // columna central calculada posteriormente
        NodeInfo(Node node, int level, int x) {
            this.node = node;
            this.level = level;
            this.x = x;
        }
    }

    private int xCounter;

    public void print(Node root) {
        if (root == null) {
            System.out.println("(árbol vacío)");
            return;
        }

        // 1) Recorrer in-order para asignar x indices y niveles
        List<NodeInfo> infos = new ArrayList<>();
        xCounter = 0;
        assignInOrder(root, 0, infos);

        // 2) Agrupar por nivel y obtener rango x
        Map<Integer, List<NodeInfo>> byLevel = new TreeMap<>();
        int minX = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE;
        for (NodeInfo ni : infos) {
            if (!byLevel.containsKey(ni.level)) byLevel.put(ni.level, new ArrayList<NodeInfo>());
            byLevel.get(ni.level).add(ni);
            minX = Math.min(minX, ni.x);
            maxX = Math.max(maxX, ni.x);
        }

        // 3) parámetros de formato
        final int nodeWidth = 2;    // ancho visual para el número (ajusta si usas números largos)
        final int spacing = 0;      // separación extra entre columnas
        final int colWidth = nodeWidth + spacing;

        // calcular ancho total en caracteres
        int totalCols = (maxX - minX + 1);
        int totalWidth = totalCols * colWidth + 4;

        // 4) calcular 'center' (columna central) para cada NodeInfo
        for (NodeInfo ni : infos) {
            ni.center = (ni.x - minX) * colWidth + (colWidth / 2); // centro aproximado
        }

        // 5) Imprimir nivel por nivel y líneas de ramas intercaladas
        List<Integer> levels = new ArrayList<>(byLevel.keySet());
        for (int i = 0; i < levels.size(); i++) {
            int level = levels.get(i);
            List<NodeInfo> lvl = byLevel.get(level);
            // ordenar por x para consistencia
            Collections.sort(lvl, new Comparator<NodeInfo>() {
                public int compare(NodeInfo a, NodeInfo b) { return Integer.compare(a.x, b.x); }
            });

            // Línea de nodos (inicializamos con espacios)
            char[] nodeLine = new char[totalWidth];
            Arrays.fill(nodeLine, ' ');

            for (NodeInfo ni : lvl) {
                String s = String.format("%" + nodeWidth + "d", ni.node.getValue());
                int start = ni.center - (s.length() / 2);
                // colocar el texto centrado (si sale de rango, lo recortamos)
                for (int k = 0; k < s.length(); k++) {
                    int pos = start + k;
                    if (pos >= 0 && pos < nodeLine.length) nodeLine[pos] = s.charAt(k);
                }
            }
            System.out.println(new String(nodeLine));

            // Si hay un siguiente nivel, imprimir la línea de ramas
            if (i + 1 < levels.size()) {
                int nextLevel = levels.get(i + 1);
                List<NodeInfo> nextLvlInfos = byLevel.get(nextLevel);

                // construir mapa para acceso rápido: Node -> NodeInfo
                Map<Node, NodeInfo> map = new HashMap<>();
                for (NodeInfo ni : infos) map.put(ni.node, ni);

                char[] branchLine = new char[totalWidth];
                Arrays.fill(branchLine, ' ');

                // para cada nodo del nivel actual, colocar / o \ en la posición media hacia cada hijo existente
                for (NodeInfo ni : lvl) {
                    Node left = ni.node.getLeft();
                    Node right = ni.node.getRight();

                    if (left != null && map.containsKey(left)) {
                        int childCenter = map.get(left).center;
                        int parentCenter = ni.center;
                        int mid = (parentCenter + childCenter) / 2;
                        if (mid >= 0 && mid < branchLine.length) branchLine[mid] = '/';
                    }
                    if (right != null && map.containsKey(right)) {
                        int childCenter = map.get(right).center;
                        int parentCenter = ni.center;
                        int mid = (parentCenter + childCenter) / 2;
                        if (mid >= 0 && mid < branchLine.length) branchLine[mid] = '\\';
                    }
                }
                System.out.println(new String(branchLine));
            }
        }

        System.out.println(); // línea final vacía
    }

    // asigna índices x por recorrido in-order y registra el nivel
    private void assignInOrder(Node node, int level, List<NodeInfo> out) {
        if (node == null) return;
        assignInOrder(node.getLeft(), level + 1, out);
        out.add(new NodeInfo(node, level, xCounter++));
        assignInOrder(node.getRight(), level + 1, out);
    }
}
