public class Pila<T> {
    private Nodo<T> top;
    private int size;

    public Pila() {
        this.top = null;
        this.size = 0;
    }

    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.siguiente = top;
        top = nuevo;
        size++;
    }

    public T pop() {
        if (top == null) {
            throw new IllegalStateException("Pila está vacía. No se puede pop().");
        }
        T valor = top.dato;
        top = top.siguiente;
        size--;
        return valor;
    }

    public T peek() {
        if (top == null) {
            throw new IllegalStateException("Pila está vacía. No se puede peek().");
        }
        return top.dato;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    public String imprimir() {
        if (top == null) return "[]";

        StringBuilder sb = new StringBuilder();
        sb.append("[top -> ");

        Nodo<T> actual = top;
        while (actual != null) {
            sb.append(actual.dato);
            if (actual.siguiente != null) sb.append(" -> ");
            actual = actual.siguiente;
        }
        sb.append("]");
        return sb.toString();
    }
}