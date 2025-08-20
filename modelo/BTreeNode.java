package modelo;

/**
 * Clase que representa un nodo dentro del árbol B.
 * Contiene un arreglo de proveedores (claves), referencias a hijos y control de número de claves.
 */

public class BTreeNode {
    private int t;                  // Grado mínimo (define rango de claves por nodo)
    private Proveedor[] claves;     // Arreglo de proveedores (claves) almacenados en el nodo
    private BTreeNode[] hijos;      // Arreglo de referencias a nodos hijos
    private int numClaves;          // Número actual de claves en el nodo
    private boolean esHoja;         // Indica si el nodo es hoja (no tiene hijos)

    /**
     * Constructor para crear un nodo B.
     * 
     * @param t    Grado mínimo del árbol B (número mínimo de claves por nodo)
     * @param esHoja Indica si el nodo es hoja
     */
    public BTreeNode(int t, boolean esHoja) {
        this.t = t;
        this.esHoja = esHoja;
        this.claves = new Proveedor[2 * t - 1];   // Un nodo puede tener máximo (2t-1) claves
        this.hijos = new BTreeNode[2 * t];        // Un nodo puede tener máximo (2t) hijos
        this.numClaves = 0;
    }

    // ===============================
    // Getters y setters básicos
    // ===============================

    public int getNumClaves() {
        return numClaves;
    }

    public void setNumClaves(int numClaves) {
    this.numClaves = numClaves;}

    public boolean esHoja() {
        return esHoja;
    }

    public Proveedor getClave(int index) {
        return claves[index];
    }

    public void setClave(int index, Proveedor proveedor) {
        claves[index] = proveedor;
    }

    public BTreeNode getHijo(int index) {
        return hijos[index];
    }

    public void setHijo(int index, BTreeNode hijo) {
        hijos[index] = hijo;
    }

    /**
     * Inserta una clave (proveedor) en el nodo. Este método se usará cuando el nodo no esté lleno.
     * La inserción respeta el orden de las claves (ordenado por ID).
     * Nota: Para simplificar, no manejaremos aquí la división del nodo (split).
     * 
     * @param proveedor Proveedor a insertar en el nodo
     */
    public void insertarClave(Proveedor proveedor) {
        int i = numClaves - 1;

        // Mueve las claves mayores hacia la derecha para hacer espacio
        while (i >= 0 && claves[i].getId() > proveedor.getId()) {
            claves[i + 1] = claves[i];
            i--;
        }
        // Inserta la nueva clave en su posición ordenada
        claves[i + 1] = proveedor;
        numClaves++;
    }

    /**
     * Método que imprime las claves del nodo, para depuración.
     */
    public void imprimirClaves() {
        System.out.print("[");
        for (int i = 0; i < numClaves; i++) {
            System.out.print(claves[i].getId());
            if (i < numClaves - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
