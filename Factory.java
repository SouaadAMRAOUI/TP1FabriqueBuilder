import java.util.ArrayList;
import java.util.List;

// Une usine contient plusieurs entrepôts
public class Factory {
    private final String pays;
    private final List<Warehouse> entrepots = new ArrayList<>();

    public Factory(String pays) {
        this.pays = pays;
    }

    public void ajouterEntrepot(Warehouse w) {
        entrepots.add(w);
    }

    public int capacite() {
        int total = 0;
        for (Warehouse w : entrepots) total += w.getStock();
        return total;
    }

    // donne par exemple : M:<Me1:500-50,Me2:300-40>
    public String report() {
        String lettre = pays.substring(0, 1); // première lettre du pays
        List<String> parties = new ArrayList<>();
        int i = 1;
        for (Warehouse w : entrepots) {
            parties.add(lettre + "e" + i + ":" + w.getStock() + "-" + w.getEmployes());
            i++;
        }
        return lettre + ":<" + String.join(",", parties) + ">";
    }
}
