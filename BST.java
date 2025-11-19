
public class BST {

    TreeBinary arbol = new TreeBinary();

    public void insertar(int value) {
        if (arbol.getRoot() == null) {
            arbol.putRoot(value);
        } else {
            insertarRecursivo(arbol.getRoot(), value);
        }
    }

    public void insertarRecursivo(Node nodo, int value) {
        if (nodo.getValue() == value) //NO INSERTAR DUPLICADOS
            return;
        
        if (value < nodo.getValue())
            if (nodo.getLeft() != null)
                insertarRecursivo(nodo.getLeft(), value);
            else
                arbol.putLeft(nodo.getValue(), value);

        else
            if (nodo.getRight() != null)
                insertarRecursivo(nodo.getRight(), value);
            else
                arbol.putRight(nodo.getValue(), value);
            
    }

    public String buscar(Node nodo, int valorBuscado) {
        if (nodo == null)
            return "NO ENCONTRADO";

        if (valorBuscado == nodo.getValue())
            return "ENCONTRADO!";
        
        if(valorBuscado < nodo.getValue())
            return buscar(nodo.getLeft(), valorBuscado);
        else
            return buscar(nodo.getRight(), valorBuscado);
    }
    
    public void eliminarNodoConUnHijo(Node nodoPadre, int value) {
        if(nodoPadre == null) return; //CASO BASE
        
        if(nodoPadre.getLeft() != null) {
            Node nodoHijoIzq = nodoPadre.getLeft();
            if(value == nodoHijoIzq.getValue()) {
                nodoPadre.setLeft(nodoHijoIzq.getHijoUnico());
                nodoHijoIzq.setHijoUnicoNull();
            }
        }
        
        if(nodoPadre.getRight()!= null) {
            Node nodoHijoDer = nodoPadre.getRight();
            if(value == nodoHijoDer.getValue()) {
                nodoPadre.setRight(nodoHijoDer.getHijoUnico());
                nodoHijoDer.setHijoUnicoNull();
            }
        }
        
        eliminarNodoConUnHijo(nodoPadre.getLeft(), value);
        eliminarNodoConUnHijo(nodoPadre.getRight(), value);
    }
    
    public Node getPredecesor(Node nodo) {
        if (nodo == null) return null;

        // Si el nodo ya no tiene hijo derecho, este es el máximo predecesor
        if (nodo.getRight() == null) {
            return nodo;
        }

        // Si tiene hijo derecho, seguir bajando a la derecha
        return getPredecesor(nodo.getRight());
    }
    
    // MÉTODO PARA ELIMINAR
    public void eliminar(int value) {
        eliminar(arbol.getRoot(), value);
    }
    public void eliminar(Node nodo, int value) {
        if(nodo == null) return; //CASO BASE
        
        //SI ENCUENTRA EL VALOR
        if(value == nodo.getValue()) {
            //SI ES HOJA
            if(nodo.esHoja()){
                Node padre = arbol.getPadre(arbol.getRoot(), nodo.getValue());
                if(padre.tieneUnSoloHijo())
                    padre.setHijoUnicoNull();
                else {
                    if(padre.getLeft() == nodo)
                        padre.setLeft(null);
                    else
                        padre.setRight(null);
                }
            }
            
            //SI TIENE UN SOLO HIJO
            else if(nodo.tieneUnSoloHijo())
                eliminarNodoConUnHijo(arbol.getRoot(), value);
            
            //SI TIENE DOS HIJOS
            else if (nodo.tieneDosHijos()) {

                // 1. obtener el valor del predecesor
                int predecesorValue = getPredecesor(nodo.getLeft()).getValue();

                // 2. reemplazar el valor del nodo actual
                nodo.setValue(predecesorValue);

                // 3. eliminar el predecesor del subárbol izquierdo
                nodo.setLeft(eliminarRecursivoPredecesor(nodo.getLeft(), predecesorValue));

                return;
            }
        }
        
        //RECORRIDO DEL ÁRBOL POR LA IZQUIERDA Y DERECHA
        eliminar(nodo.getLeft(), value);
        eliminar(nodo.getRight(), value);
    }
    
    private Node eliminarRecursivoPredecesor(Node nodo, int value) {
        if (nodo == null) return null;

        if (value < nodo.getValue()) {
            nodo.setLeft(eliminarRecursivoPredecesor(nodo.getLeft(), value));
        }
        else if (value > nodo.getValue()) {
            nodo.setRight(eliminarRecursivoPredecesor(nodo.getRight(), value));
        }
        else {
            // CASO 1: hoja
            if (nodo.esHoja())
                return null;

            // CASO 2: un hijo
            if (nodo.tieneUnSoloHijo())
                return nodo.getHijoUnico();
        }

        return nodo;
    }

    public static void main(String[] args) {
        BST bst = new BST();
        bst.insertar(20);
        bst.insertar(50);
        bst.insertar(23);
        bst.insertar(12);
        bst.insertar(22);
        bst.insertar(10);
        bst.insertar(40);
        bst.insertar(15);
        bst.insertar(25);
        bst.insertar(14);

        Print p = new Print();
        p.print(bst.arbol.getRoot());
        
        String msg = bst.buscar(bst.arbol.getRoot(), 40);
        System.out.println("40: " + msg);
        
        bst.eliminar(25);
        System.out.println("DESPUES DE ELIMINAR 25: ");
        p.print(bst.arbol.getRoot());
        
        bst.eliminar(15);
        System.out.println("DESPUES DE ELIMINAR 15: ");
        p.print(bst.arbol.getRoot());
        
        bst.eliminar(20);
        System.out.println("DESPUES DE ELIMINAR 20: ");
        p.print(bst.arbol.getRoot());
    }
}
