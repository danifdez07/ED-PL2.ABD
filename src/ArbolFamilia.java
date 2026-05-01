public class ArbolFamilia {
    public static Nodo<String> crear(){
        Nodo<String> n0 = new Nodo<>("¿Es hombre?");/** creo los nodos que van a actuar como preguntras */
        Nodo<String> n1 = new Nodo<>("¿Ha hecho algo para que tu nazcas?");
        Nodo<String> n11 = new Nodo<>("¿Es solo una generación mayor a ti?");
        Nodo<String> n12 = new Nodo<>("¿Has hecho tu algo para que nazca?");
        Nodo<String> n2 = new Nodo<>("¿Ha hecho algo para que tu nazcas?");
        Nodo<String> n21 = new Nodo<>("¿Es solo una generación mayor a ti?");
        Nodo<String> n22 = new Nodo<>("¿Has hecho tu algo para que nazca?");
        Nodo<String> r111 = new Nodo<>("Padre");
        Nodo<String> r112 = new Nodo<>("Abuelo");
        Nodo<String> r121 = new Nodo<>("Hijo");
        Nodo<String> r122 = new Nodo<>("Hermano");
        Nodo<String> r211 = new Nodo<>("Madre");
        Nodo<String> r212 = new Nodo<>("Abuela");
        Nodo<String> r221 = new Nodo<>("Hija");
        Nodo<String> r222 = new Nodo<>("Hermana");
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
