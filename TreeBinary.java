
public class TreeBinary {

    //Variables globales:
    private Node root;
    private int size;

    //Constructor (crea un árbol binario vacío)
    public TreeBinary() {
        root = null;
        size = 0;
    }

    //Método para crea la raiz del árbol binario
    public void putRoot(int value) {
        root = new Node(value);
        size = 1;
    }

    /*  Éste método inserta un nuevo nodo (hijo) con valor value,
        a la izquierda del nodo (padre) con valor valueParent   */
    public void putLeft(int valueParent, int value) {
        Node padre = getNode(valueParent, root);
        
        if(padre == null) return;
        
        Node hijo=new Node(value);
        padre.setLeft(hijo);
        size++;
    }

    /*  Éste método inserta un nuevo nodo (hijo) con valor value,
        a la derecha del nodo (padre) con valor valueParent   */
    public void putRight(int valueParent, int value) {
        Node padre = getNode(valueParent, root);
        
        if(padre == null) return;
        
        Node hijo=new Node(value);
        padre.setRight(hijo);
        size++;
    }

    /*  MÉTODO RECURSIVO PARA OBTENER EL NODO DE UN ÁRBOL
        (RECORRIDO PRE-ORDEN: raiz, izquierda, derecha)
            valueToSearch: valor del nodo a buscar
            node: nodo desde donde empezar a buscar */
    public Node getNode(int valueToSearch, Node node) {
        //  Caso base:
        if (node == null) {
            return null;
        }
        
        //  Raiz:
        if (node.getValue() == valueToSearch) {
            return node;
        }

        //  Izquierda:
        Node izq = getNode(valueToSearch, node.getLeft());
        if (izq != null) {
            return izq;
        } else {
            //  Derecha:
            Node der = getNode(valueToSearch, node.getRight());
            return der;
        }
    }

    public Node getRoot() {
        return root;
    }
    
    public void preOrden(Node nodo){
        //Caso Base: (si es nodo HOJA)
        if(nodo == null) return;
        
        //RAIZ
        System.out.print(nodo.getValue() + " ");
        //IZQUIERDA
        preOrden(nodo.getLeft());
        //DERECHA
        preOrden(nodo.getRight());
    }
    
    public void inOrden(Node nodo){
        //Caso Base: (si es nodo HOJA)
        if(nodo == null) return;
                
        //IZQUIERDA
        inOrden(nodo.getLeft());
        //RAIZ
        System.out.print(nodo.getValue() + " ");
        //DERECHA
        inOrden(nodo.getRight());
    }
    
    public void postOrden(Node nodo){
        //Caso Base: (si es nodo HOJA)
        if(nodo == null) return;
                
        //IZQUIERDA
        postOrden(nodo.getLeft());
        //DERECHA
        postOrden(nodo.getRight());
        //RAIZ
        System.out.print(nodo.getValue() + " ");
    }
    
    public int sum(Node nodo){
        if(nodo == null) return 0; //CASO BASE
        
        //Se hace el recorrido del árbol
        int contIzq = sum(nodo.getLeft());
        int contDer = sum(nodo.getRight());
        
        //Se hace la suma de los elementos de forma recursiva
        return nodo.getValue() + contIzq + contDer;
    }
    
    public int cantHojas(Node nodo) {
        if(nodo == null) return 0; //CASO BASE
        
        // condicion si es nodo hoja
        if(nodo.esHoja()) return 1;
        
        // recorrido del arbol
        int contIzq = cantHojas(nodo.getLeft());
        int contDer = cantHojas(nodo.getRight());
        
        //sumar la cantidad de hojas en cada recorrido
        return contIzq + contDer;
    }
    
    public boolean sonHermanos(int value1, int value2, Node nodo) {
        if(nodo == null) return false; //CASO BASE
        
        if(nodo.sonSusHijos(value1, value2)) return true;
        
        // RECORRIDO
        boolean izq = sonHermanos(value1, value2, nodo.getLeft());
        boolean der = sonHermanos(value1, value2, nodo.getRight());
        
        return izq || der;
    }
    
    public int getAltura(Node nodo) {
        if(nodo == null) return 0; //CASO BASE
        
        if(nodo.esHoja()) return 1;
        
        //RECORRIDO
        int izq = getAltura(nodo.getLeft());
        int der = getAltura(nodo.getRight());
        
        if(izq > der)
            return izq + 1;
        else
            return der + 1;
    }
    
    public boolean esLleno(Node nodo) {
        if(nodo == null) return true; //CASO BASE
        
        // SI SÓLO TIENE UN HIJO
        if(!nodo.esHoja() && !nodo.tieneDosHijos()) return false;
        
        //RECORRIDO
        boolean izq = esLleno(nodo.getLeft());
        boolean der = esLleno(nodo.getRight());
        
        return izq && der;
    }
    
    //METODO PARA OBTENER EL PADRE DEL NODO CON VALOR VALUE 
    public Node getPadre(Node nodo, int valueHijo) {
        if (nodo == null) return null;
        
        if (nodo.esSuHijo(valueHijo))
            return nodo;
        
        Node padreIzq = getPadre(nodo.getLeft(), valueHijo);
        Node padreDer = getPadre(nodo.getRight(), valueHijo);
        
        if(padreIzq != null)
            return padreIzq;
        if(padreDer != null)
            return padreDer;
        
        return null;
    }
    
    public static void main(String[] args) {
        TreeBinary arbol=new TreeBinary();
        
        arbol.putRoot(2);
        arbol.putLeft(2, 7);
        arbol.putRight(2, 5);
        arbol.putLeft(7, 1);
        arbol.putRight(7, 6);
        arbol.putLeft(5, 4);
        arbol.putRight(5, 10);
        
        Print p = new Print();
        p.print(arbol.root);
        
        System.out.println("Sum: " + arbol.sum(arbol.root));
        
        System.out.print("Cantidad de hojas: ");
        System.out.println(arbol.cantHojas(arbol.root)); 
        
        System.out.println("Son hermanos 1 y 6: " + arbol.sonHermanos(1, 6, arbol.root));
        System.out.println("Son hermanos 1 y 4: " + arbol.sonHermanos(1, 4, arbol.root));
        
        System.out.println("Altura: " + arbol.getAltura(arbol.root));
        
        System.out.println("Es lleno?: " + arbol.esLleno(arbol.root));
    }
}
