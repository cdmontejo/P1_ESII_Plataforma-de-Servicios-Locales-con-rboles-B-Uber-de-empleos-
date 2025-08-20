package modelo;

/**
 * Clase que representa el árbol B completo.
 * Permite insertar proveedores, buscar por ID, buscar por servicio
 * y recorrer en orden.
 */
public class BTree {
    private BTreeNode root;    // Nodo raíz del árbol
    private int t;             // Grado mínimo del árbol (factor de ramificación)

    /**
     * Constructor del árbol B.
     * 
     * @param t Grado mínimo del árbol B (define el tamaño mínimo y máximo de nodos)
     */
    public BTree(int t) {
        this.root = null;
        this.t = t;
    }

    /**
     * Método público para insertar un proveedor en el árbol B.
     * 
     * @param proveedor Proveedor a insertar
     */
    public void insertar(Proveedor proveedor) {
        // Si el árbol está vacío, creamos la raíz y agregamos el proveedor
        if (root == null) {
            root = new BTreeNode(t, true);
            root.insertarClave(proveedor);
        } else {
            // Si la raíz está llena, hay que dividirla
            if (root.getNumClaves() == 2 * t - 1) {
                BTreeNode nuevo = new BTreeNode(t, false);
                nuevo.setHijo(0, root);  // El antiguo root se convierte en hijo del nuevo nodo

                // Dividimos el nodo raíz antiguo y ajustamos la raíz
                dividirHijo(nuevo, 0, root);

                root = nuevo;  // Nuevo nodo se vuelve la raíz

                // Insertamos el proveedor en el nodo adecuado
                insertarNoLleno(root, proveedor);
            } else {
                // Si la raíz no está llena, insertamos directamente
                insertarNoLleno(root, proveedor);
            }
        }
    }

    /**
     * Método auxiliar para insertar un proveedor en un nodo que no está lleno.
     */
    private void insertarNoLleno(BTreeNode nodo, Proveedor proveedor) {
        int i = nodo.getNumClaves() - 1;

        if (nodo.esHoja()) {
            // Si es hoja, insertamos la clave en la posición correcta
            while (i >= 0 && nodo.getClave(i).getId() > proveedor.getId()) {
                nodo.setClave(i + 1, nodo.getClave(i));
                i--;
            }
            nodo.setClave(i + 1, proveedor);
            nodo.setNumClaves(nodo.getNumClaves() + 1);  // Usamos setter
        } else {
            // Si no es hoja, buscamos el hijo adecuado para insertar
            while (i >= 0 && nodo.getClave(i).getId() > proveedor.getId()) {
                i--;
            }
            i++;

            // Si el hijo está lleno, primero hay que dividirlo
            if (nodo.getHijo(i).getNumClaves() == 2 * t - 1) {
                dividirHijo(nodo, i, nodo.getHijo(i));

                if (nodo.getClave(i).getId() < proveedor.getId()) {
                    i++;
                }
            }
            insertarNoLleno(nodo.getHijo(i), proveedor);
        }
    }

    /**
     * Método para dividir un hijo lleno de un nodo padre.
     */
    private void dividirHijo(BTreeNode padre, int i, BTreeNode hijo) {
        BTreeNode nuevo = new BTreeNode(t, hijo.esHoja());
        nuevo.setNumClaves(t - 1);  

        // Copiamos las últimas (t-1) claves de hijo a nuevo
        for (int j = 0; j < t - 1; j++) {
            nuevo.setClave(j, hijo.getClave(j + t));
        }

        // Si no es hoja, copiamos los hijos correspondientes también
        if (!hijo.esHoja()) {
            for (int j = 0; j < t; j++) {
                nuevo.setHijo(j, hijo.getHijo(j + t));
            }
        }

        hijo.setNumClaves(t - 1);  

        // Movemos hijos del padre para hacer espacio para nuevo hijo
        for (int j = padre.getNumClaves(); j >= i + 1; j--) {
            padre.setHijo(j + 1, padre.getHijo(j));
        }
        padre.setHijo(i + 1, nuevo);

        // Movemos claves del padre para hacer espacio para la clave que sube
        for (int j = padre.getNumClaves() - 1; j >= i; j--) {
            padre.setClave(j + 1, padre.getClave(j));
        }

        // Subimos la clave media del hijo al padre
        padre.setClave(i, hijo.getClave(t - 1));
        padre.setNumClaves(padre.getNumClaves() + 1);  
    }

    /**
     * Buscar proveedor por ID.
     */
    public Proveedor buscar(int id) {
        return buscarEnNodo(root, id);
    }

    private Proveedor buscarEnNodo(BTreeNode nodo, int id) {
        if (nodo == null) return null;

        int i = 0;
        while (i < nodo.getNumClaves() && id > nodo.getClave(i).getId()) {
            i++;
        }

        if (i < nodo.getNumClaves() && nodo.getClave(i).getId() == id) {
            return nodo.getClave(i);
        }

        if (nodo.esHoja()) {
            return null;
        } else {
            return buscarEnNodo(nodo.getHijo(i), id);
        }
    }

    /**
     * Buscar proveedores por servicio (ejemplo: "Transporte", "Alimentos").
     */
    public void buscarPorServicio(String servicio) {
        buscarPorServicio(root, servicio);
    }

    private void buscarPorServicio(BTreeNode nodo, String servicio) {
        if (nodo == null) return;

        int i;
        for (i = 0; i < nodo.getNumClaves(); i++) {
            if (!nodo.esHoja()) {
                buscarPorServicio(nodo.getHijo(i), servicio);
            }
            if (nodo.getClave(i).getServicio().equalsIgnoreCase(servicio)) {
                System.out.println(nodo.getClave(i));
            }
        }

        if (!nodo.esHoja()) {
            buscarPorServicio(nodo.getHijo(i), servicio);
        }
    }

    /**
     * Recorrido en orden del árbol (por ID).
     */
    public void recorridoEnOrden() {
        recorridoEnOrdenNodo(root);
    }

    private void recorridoEnOrdenNodo(BTreeNode nodo) {
        if (nodo != null) {
            int i;
            for (i = 0; i < nodo.getNumClaves(); i++) {
                if (!nodo.esHoja()) {
                    recorridoEnOrdenNodo(nodo.getHijo(i));
                }
                System.out.println(nodo.getClave(i));
            }
            if (!nodo.esHoja()) {
                recorridoEnOrdenNodo(nodo.getHijo(i));
            }
        }
    }
}
