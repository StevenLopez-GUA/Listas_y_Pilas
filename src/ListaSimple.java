public class ListaSimple<T> {
    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int size;

    public ListaSimple() {
        this.cabeza = null;
        this.cola = null;
        this.size = 0;
    }

    public void agregarInicio(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (cabeza == null) { // lista vacía
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        }
        size++;
    }

    public void agregarFinal(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (cabeza == null) { // lista vacía
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        size++;
    }

    public T removerInicio() {
        if (cabeza == null) {
            throw new IllegalStateException("ListaSimple está vacía. No se puede removerInicio().");
        }

        T valor = cabeza.dato;
        cabeza = cabeza.siguiente;
        size--;

        if (cabeza == null) { // quedó vacía
            cola = null;
        }
        return valor;
    }

    public boolean buscarValor(T valor) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if ((valor == null && actual.dato == null) || (valor != null && valor.equals(actual.dato))) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public String imprimir() {
        if (cabeza == null) return "[]";

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Nodo<T> actual = cabeza;
        while (actual != null) {
            sb.append(actual.dato);
            if (actual.siguiente != null) sb.append(" -> ");
            actual = actual.siguiente;
        }
        sb.append("]");
        return sb.toString();
    }
}