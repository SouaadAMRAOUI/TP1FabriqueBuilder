// Un entrepôt = un stock + un nombre d'employés
public class Warehouse {
    private final int stock;
    private final int employes;

    public Warehouse(int stock, int employes) {
        this.stock = stock;
        this.employes = employes;
    }

    public int getStock() { return stock; }
    public int getEmployes() { return employes; }
}
