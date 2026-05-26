import java.util.Scanner;

public class Listas {
    static Scanner sc = new Scanner(System.in);

    // ---- NODO ----
    static class Nodo {
        int dato;
        Nodo sig, ant;
        Nodo(int d) { dato = d; }
    }

    // ---- LISTA SIMPLE ----
    static Nodo cabezaSimple = null;

    static void insertarSimple(int d) {
        Nodo n = new Nodo(d);
        if (cabezaSimple == null) { cabezaSimple = n; return; }
        Nodo a = cabezaSimple;
        while (a.sig != null) a = a.sig;
        a.sig = n;
    }

    static void eliminarSimple(int d) {
        if (cabezaSimple == null) { System.out.println("Lista vacia"); return; }
        if (cabezaSimple.dato == d) { cabezaSimple = cabezaSimple.sig; return; }
        Nodo a = cabezaSimple;
        while (a.sig != null && a.sig.dato != d) a = a.sig;
        if (a.sig == null) System.out.println("No encontrado");
        else a.sig = a.sig.sig;
    }

    static void mostrarSimple() {
        Nodo a = cabezaSimple;
        while (a != null) { System.out.print(a.dato + " -> "); a = a.sig; }
        System.out.println("null");
    }

    // ---- LISTA ORDENADA ----
    static Nodo cabezaOrd = null;

    static void insertarOrdenada(int d) {
        Nodo n = new Nodo(d);
        if (cabezaOrd == null || d < cabezaOrd.dato) { n.sig = cabezaOrd; cabezaOrd = n; return; }
        Nodo a = cabezaOrd;
        while (a.sig != null && a.sig.dato < d) a = a.sig;
        n.sig = a.sig; a.sig = n;
    }

    static void mostrarOrdenada() {
        Nodo a = cabezaOrd;
        while (a != null) { System.out.print(a.dato + " -> "); a = a.sig; }
        System.out.println("null");
    }

    // ---- PILA ----
    static Nodo tope = null;

    static void push(int d) { Nodo n = new Nodo(d); n.sig = tope; tope = n; }

    static void pop() {
        if (tope == null) { System.out.println("Pila vacia"); return; }
        System.out.println("Sacado: " + tope.dato); tope = tope.sig;
    }

    static void mostrarPila() {
        Nodo a = tope;
        System.out.print("TOPE -> ");
        while (a != null) { System.out.print(a.dato + " "); a = a.sig; }
        System.out.println();
    }

    // ---- COLA ----
    static Nodo frente = null, fin = null;

    static void enqueue(int d) {
        Nodo n = new Nodo(d);
        if (fin != null) fin.sig = n;
        fin = n;
        if (frente == null) frente = n;
    }

    static void dequeue() {
        if (frente == null) { System.out.println("Cola vacia"); return; }
        System.out.println("Sacado: " + frente.dato);
        frente = frente.sig;
        if (frente == null) fin = null;
    }

    static void mostrarCola() {
        Nodo a = frente;
        while (a != null) { System.out.print(a.dato + " -> "); a = a.sig; }
        System.out.println();
    }

    // ---- DOBLE ----
    static Nodo cabezaD = null;

    static void insertarDoble(int d) {
        Nodo n = new Nodo(d);
        if (cabezaD == null) { cabezaD = n; return; }
        Nodo a = cabezaD;
        while (a.sig != null) a = a.sig;
        a.sig = n; n.ant = a;
    }

    static void eliminarDoble(int d) {
        Nodo a = cabezaD;
        while (a != null && a.dato != d) a = a.sig;
        if (a == null) { System.out.println("No encontrado"); return; }
        if (a.ant != null) a.ant.sig = a.sig; else cabezaD = a.sig;
        if (a.sig != null) a.sig.ant = a.ant;
    }

    static void mostrarDoble() {
        Nodo a = cabezaD;
        System.out.print("null <-> ");
        while (a != null) { System.out.print(a.dato + " <-> "); a = a.sig; }
        System.out.println("null");
    }

    // ---- CIRCULAR ----
    static Nodo cabezaC = null;

    static void insertarCircular(int d) {
        Nodo n = new Nodo(d);
        if (cabezaC == null) { cabezaC = n; n.sig = cabezaC; return; }
        Nodo a = cabezaC;
        while (a.sig != cabezaC) a = a.sig;
        a.sig = n; n.sig = cabezaC;
    }

    static void mostrarCircular() {
        if (cabezaC == null) { System.out.println("Lista vacia"); return; }
        Nodo a = cabezaC;
        do { System.out.print(a.dato + " -> "); a = a.sig; } while (a != cabezaC);
        System.out.println("(inicio)");
    }

    // ---- MAIN ----
    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Lista Simple");
            System.out.println("2. Lista Ordenada");
            System.out.println("3. Pila");
            System.out.println("4. Cola");
            System.out.println("5. Lista Doble");
            System.out.println("6. Lista Circular");
            System.out.println("0. Salir");
            System.out.print("Opcion: "); op = sc.nextInt();

            if (op == 1) {
                System.out.println("1-Insertar 2-Eliminar 3-Mostrar");
                int s = sc.nextInt();
                if (s == 1) { System.out.print("Dato: "); insertarSimple(sc.nextInt()); }
                else if (s == 2) { System.out.print("Dato: "); eliminarSimple(sc.nextInt()); }
                else mostrarSimple();

            } else if (op == 2) {
                System.out.println("1-Insertar 2-Mostrar");
                int s = sc.nextInt();
                if (s == 1) { System.out.print("Dato: "); insertarOrdenada(sc.nextInt()); }
                else mostrarOrdenada();

            } else if (op == 3) {
                System.out.println("1-Push 2-Pop 3-Mostrar");
                int s = sc.nextInt();
                if (s == 1) { System.out.print("Dato: "); push(sc.nextInt()); }
                else if (s == 2) pop();
                else mostrarPila();

            } else if (op == 4) {
                System.out.println("1-Enqueue 2-Dequeue 3-Mostrar");
                int s = sc.nextInt();
                if (s == 1) { System.out.print("Dato: "); enqueue(sc.nextInt()); }
                else if (s == 2) dequeue();
                else mostrarCola();

            } else if (op == 5) {
                System.out.println("1-Insertar 2-Eliminar 3-Mostrar");
                int s = sc.nextInt();
                if (s == 1) { System.out.print("Dato: "); insertarDoble(sc.nextInt()); }
                else if (s == 2) { System.out.print("Dato: "); eliminarDoble(sc.nextInt()); }
                else mostrarDoble();

            } else if (op == 6) {
                System.out.println("1-Insertar 2-Mostrar");
                int s = sc.nextInt();
                if (s == 1) { System.out.print("Dato: "); insertarCircular(sc.nextInt()); }
                else mostrarCircular();
            }

        } while (op != 0);
        System.out.println("Bye!");
    }
}