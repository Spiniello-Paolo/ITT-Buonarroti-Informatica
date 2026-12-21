public class Badge<T> {


    private T codice;


    public Badge() {
    }

    public Badge(T codice) {
        this.codice = codice;
    }

    public void setCodice(T codice) {
        this.codice = codice;
    }

    public T getCodice() {
        return codice;
    }

    @Override
    public String toString() {
        return "Badge [codice=" + codice + "]";
    }
}