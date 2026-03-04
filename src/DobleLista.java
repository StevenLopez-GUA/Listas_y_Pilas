public class DobleLista<T> {
    private NodoDoble<T> cabeza;
    private NodoDoble<T> cola;
    private int size;

    public DobleLista() {
        this.cabeza = null;
        this.cola = null;
        this.size = 0;
    }

    public void agregarInicio(T valor) {
        NodoDoble<T> nuevo = new NodoDoble<>(valor);

        if (cabeza == null) { // vacía
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
        size++;
    }

    public void agregarFinal(T valor) {
        NodoDoble<T> nuevo = new NodoDoble<>(valor);

        if (cola == null) { // vacía
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }
        size++;
    }

    public T removerFinal() {
        if (cola == null) {
            throw new IllegalStateException("DobleLista está vacía. No se puede removerFinal().");
        }

        T valor = cola.dato;
        cola = cola.anterior;
        size--;

        if (cola == null) { // quedó vacía
            cabeza = null;
        } else {
            cola.siguiente = null;
        }
        return valor;
    }

    public int size() {
        return size;
    }

    public String imprimir() {
        if (cabeza == null) return "[]";

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        NodoDoble<T> actual = cabeza;
        while (actual != null) {
            sb.append(actual.dato);
            if (actual.siguiente != null) sb.append(" <-> ");
            actual = actual.siguiente;
        }
        sb.append("]");
        return sb.toString();
    }
}