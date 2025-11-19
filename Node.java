public class Node {
    //varables globales:
    private int value;
    private Node left;
    private Node right;
      
    //Constructor: Crea un nodo [null | value | null]
    public Node(int value)  {
        this.value = value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public void setRight(Node right) {
        this.right = right;
    }

    public int getValue() {
        return value;
    }

    public Node getLeft() {
        return left;
    }

    public Node getRight() {
        return right;
    }
    
    public boolean esHoja() {
        return left == null && right == null;
    }
    
    public boolean tieneDosHijos() {
        return left != null && right != null;
    }
    
    public boolean sonSusHijos(int value1, int value2){
        if(!tieneDosHijos()) return false;
        
        return (left.getValue() == value1 && right.getValue() == value2)
                                          ||
               (left.getValue() == value2 && right.getValue() == value1);
    }

        
    
    public boolean esSuHijo(int value){
        if(tieneDosHijos())
            if(left.getValue() == value || right.getValue() == value)
                return true;
        if(tieneUnSoloHijo() && right != null)
            if(right.getValue() == value)
                return true;
        if(tieneUnSoloHijo() && left != null)
            if(left.getValue() == value)
                return true;
        return false;
    }
    
    public boolean tieneUnSoloHijo() {
        return (left != null && right == null) || 
               (left == null && right != null);
    }
    
    public Node getHijoUnico() {
        if(tieneUnSoloHijo())
            if(left != null)
                return left;
            else
                return right;
        return null;
    }
    
    public Node setHijoUnicoNull() {
        if(tieneUnSoloHijo())
            if(left != null)
                setLeft(null);
            else
                setRight(null);
        return null;
    }
}
