public class Main {
    public static void main(String[] args) {

        System.out.println("===== LISTA SIMPLE =====");
        ListaSimple<Integer> ls = new ListaSimple<>();
        ls.agregarInicio(10);
        ls.agregarInicio(5);
        System.out.println(ls.imprimir() + ", size=" + ls.size()); // [5 -> 10], size=2

        ls.agregarFinal(20);
        System.out.println(ls.imprimir()); // [5 -> 10 -> 20]

        System.out.println("buscarValor(10) -> " + ls.buscarValor(10)); // true
        System.out.println("buscarValor(99) -> " + ls.buscarValor(99)); // false

        System.out.println("removerInicio() -> " + ls.removerInicio()); // 5
        System.out.println(ls.imprimir()); // [10 -> 20]

        System.out.println("removerInicio() -> " + ls.removerInicio()); // 10
        System.out.println("removerInicio() -> " + ls.removerInicio()); // 20
        System.out.println(ls.imprimir()); // []

        try {
            ls.removerInicio();
        } catch (IllegalStateException e) {
            System.out.println("removerInicio() en vacío -> EXCEPCIÓN: " + e.getMessage());
        }

        System.out.println("\n===== LISTA DOBLE =====");
        DobleLista<String> ld = new DobleLista<>();
        ld.agregarFinal("A");
        ld.agregarFinal("B");
        ld.agregarInicio("Z");
        System.out.println(ld.imprimir()); // [Z <-> A <-> B]

        System.out.println("removerFinal() -> " + ld.removerFinal()); // B
        System.out.println(ld.imprimir()); // [Z <-> A]

        System.out.println("removerFinal() -> " + ld.removerFinal()); // A
        System.out.println("removerFinal() -> " + ld.removerFinal()); // Z
        System.out.println(ld.imprimir()); // []

        try {
            ld.removerFinal();
        } catch (IllegalStateException e) {
            System.out.println("removerFinal() en vacío -> EXCEPCIÓN: " + e.getMessage());
        }

        System.out.println("\n===== PILA =====");
        Pila<Integer> p = new Pila<>();
        p.push(1);
        p.push(2);
        p.push(3);

        System.out.println("peek() -> " + p.peek()); // 3
        System.out.println("pop() -> " + p.pop());   // 3
        System.out.println("pop() -> " + p.pop());   // 2
        System.out.println("isEmpty() -> " + p.isEmpty()); // false (todavía queda 1)

        System.out.println("pop() -> " + p.pop());   // 1
        System.out.println("isEmpty() -> " + p.isEmpty()); // true

        try {
            p.pop();
        } catch (IllegalStateException e) {
            System.out.println("pop() en vacío -> EXCEPCIÓN: " + e.getMessage());
        }
    }
}