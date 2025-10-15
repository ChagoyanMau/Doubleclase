

public class Contador {
    public class ListaSimple {
    private Nodo cabeza;
    

    private static class Nodo {
        int dato;
        Nodo siguiente;
        
        public Nodo(int dato) {
            this.dato = dato;
        }
    }
    
    
    public void agregar(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }
    

    public int contarOcurrencias(int numero) {
        int contador = 0;
        Nodo actual = cabeza;
        
        while (actual != null) {
            if (actual.dato == numero) {
                contador++;
            }
            actual = actual.siguiente;
        }
        return contador;
    }
    
    public void imprimir() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
    
    public static void main(String[] args) {
        ListaSimple lista = new ListaSimple();
        
        // Agregar 5 elementos
        lista.agregar(2);
        lista.agregar(3);
        lista.agregar(2);
        lista.agregar(5);
        lista.agregar(2);
        
   
        System.out.println("Lista:");
        lista.imprimir();
        
       
        int numeroBuscado = 2;
        int ocurrencias = lista.contarOcurrencias(numeroBuscado);
        System.out.println("Número de ocurrencias de " + numeroBuscado + ": " + ocurrencias);
    }
}
}
