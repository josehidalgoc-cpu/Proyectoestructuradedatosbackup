
public class NodoCompuesto<E, F> {
    private E data;
    private NodoCompuesto<E, F> next;
    private ListaSimple<F> referenciaLista; // lista secundaria correctamente tipada como F

    public NodoCompuesto(E dato) {
        this.data = dato;
        this.next = null;
        this.referenciaLista = null;
    }

    public E getData() {
        return this.data;
    }

    public NodoCompuesto<E, F> getNext() {
        return this.next;
    }

    public ListaSimple<F> getReferenciaLista() {
        return this.referenciaLista;
    }


    public void setData(E data) {
        this.data = data;
    }

    public void setNext(NodoCompuesto<E, F> nodo) {
        this.next = nodo;
    }

    public void setReferenciaLista(ListaSimple<F> lista) {
        this.referenciaLista = lista;
    }
}
