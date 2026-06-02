package umg.edu.progra.arboles;

public class Principal {

    public static void main(String[] args) {

        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        int[] valores = {50, 30, 70, 20, 40, 60, 80, 10};

        for (int i = 0; i < valores.length; i++) {
            arbol.insertar(valores[i]);
        }

        System.out.println("===== Arbol Binario de Busqueda =====");

        System.out.println("\n--- Datos generales ---");
        System.out.println("Tamanio: " + arbol.tamanio());
        System.out.println("Altura:  " + arbol.altura());
        System.out.println("Minimo:  " + arbol.minimo());
        System.out.println("Maximo:  " + arbol.maximo());
        System.out.println("Hojas:   " + arbol.contarHojas());

        System.out.println("\n--- Arbol visual ---");
        arbol.imprimirArbol();

        System.out.println("\n--- Recorridos ---");
        System.out.print("InOrden    (ascendente): ");
        arbol.inOrden();

        System.out.print("PreOrden   (raiz primero): ");
        arbol.preOrden();

        System.out.print("PostOrden  (raiz al final): ");
        arbol.postOrden();

        System.out.print("Por niveles (BFS): ");
        arbol.recorridoPorNiveles();

        System.out.println("\n--- Busqueda ---");
        System.out.println("Contiene 40?: " + arbol.contiene(40));
        System.out.println("Contiene 99?: " + arbol.contiene(99));

        System.out.println("\n===== Problemas de la tarea =====");

        // Problema 1
        System.out.println("\nProblema 1: contarNodos()");
        System.out.println("Tamanio usando tamanio(): " + arbol.tamanio());
        System.out.println("Total de nodos recursivo: " + arbol.contarNodos());

        // Prueba antes y despues de eliminar
        arbol.eliminar(10);
        System.out.println("Despues de eliminar 10:");
        System.out.println("Tamanio usando tamanio(): " + arbol.tamanio());
        System.out.println("Total de nodos recursivo: " + arbol.contarNodos());

        // Se vuelve a insertar 10 para continuar con el arbol original
        arbol.insertar(10);

        // Problema 2
        System.out.println("\nProblema 2: esBalanceado()");
        System.out.println("Arbol principal balanceado?: " + arbol.esBalanceado());

        ArbolBinarioBusqueda arbolDesbalanceado = new ArbolBinarioBusqueda();
        arbolDesbalanceado.insertar(1);
        arbolDesbalanceado.insertar(2);
        arbolDesbalanceado.insertar(3);
        arbolDesbalanceado.insertar(4);
        arbolDesbalanceado.insertar(5);

        System.out.println("Arbol desbalanceado con 1,2,3,4,5 balanceado?: "
                + arbolDesbalanceado.esBalanceado());

        // Problema 3
        System.out.println("\nProblema 3: esBSTValido()");
        System.out.println("Arbol principal es BST valido?: " + arbol.esBSTValido());

        ArbolBinarioBusqueda arbolRoto = new ArbolBinarioBusqueda();
        arbolRoto.insertar(50);
        arbolRoto.insertar(30);
        arbolRoto.insertar(70);

        // Se rompe manualmente la propiedad BST:
        // el lado izquierdo de 50 no deberia tener un valor mayor a 50.
        arbolRoto.getRaiz().izquierdo.dato = 100;

        System.out.println("Arbol roto es BST valido?: " + arbolRoto.esBSTValido());

        // Problema 4
        System.out.println("\nProblema 4: ancestroComunMasBajo()");
        System.out.println("LCA de 10 y 40: " + arbol.ancestroComunMasBajo(10, 40));
        System.out.println("LCA de 10 y 80: " + arbol.ancestroComunMasBajo(10, 80));
        System.out.println("LCA de 60 y 80: " + arbol.ancestroComunMasBajo(60, 80));

        try {
            System.out.println("LCA de 10 y 99: " + arbol.ancestroComunMasBajo(10, 99));
        } catch (IllegalArgumentException e) {
            System.out.println("LCA de 10 y 99: " + e.getMessage());
        }

        // Problema 5
        System.out.println("\nProblema 5: invertir()");

        System.out.println("\nArbol antes de invertir:");
        arbol.imprimirArbol();

        System.out.print("InOrden antes de invertir: ");
        arbol.inOrden();

        arbol.invertir();

        System.out.println("\nArbol despues de invertir:");
        arbol.imprimirArbol();

        System.out.print("InOrden despues de invertir: ");
        arbol.inOrden();

        System.out.println("\n===== Fin de la prueba =====");
    }
}