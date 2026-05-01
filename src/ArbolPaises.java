public class ArbolPaises {
    public static Nodo<String> crear(){

            Nodo<String> n0 = new Nodo<>("¿Esta a la izquierda del Meridiano de Greenwich?");/** creo los nodos que van a actuar como preguntras */
            Nodo<String> n1 = new Nodo<>("¿Esta por encima del ecuador del lado elegido?");
            Nodo<String> n11 = new Nodo<>("¿Esta en America del Norte?");
            Nodo<String> n12 = new Nodo<>("¿El pais elegido es grande (tamaño) comparado con los que tiene al rededor?");
            Nodo<String> n2 = new Nodo<>("¿Esta por encima del ecuador del lado elegido?");
            Nodo<String> n21 = new Nodo<>("¿Tu pais esta en Europa?");
            Nodo<String> n22 = new Nodo<>("¿Tu pais esta en Oceania?");
            Nodo<String> r111 = new Nodo<>("Estados Unidos");
            Nodo<String> r112 = new Nodo<>("España");
            Nodo<String> r121 = new Nodo<>("Brasil");
            Nodo<String> r122 = new Nodo<>("Peru");
            Nodo<String> r211 = new Nodo<>("Alemania");
            Nodo<String> r212 = new Nodo<>("China");
            Nodo<String> r221 = new Nodo<>("Nueva Zelanda");
            Nodo<String> r222 = new Nodo<>("Madagascar");
            n0.setNodoIzquierda(n1);
            n0.setNodoDerecha(n2);
            n1.setNodoIzquierda(n11);
            n1.setNodoDerecha(n12);
            n2.setNodoIzquierda(n21);
            n2.setNodoDerecha(n22);
            n11.setNodoDerecha(r111);
            n11.setNodoIzquierda(r112);
            n12.setNodoIzquierda(r121);
            n12.setNodoDerecha(r122);
            n21.setNodoIzquierda(r211);
            n21.setNodoDerecha(r212);
            n22.setNodoIzquierda(r221);
            n22.setNodoDerecha(r222);
            return n0;

    }
}
