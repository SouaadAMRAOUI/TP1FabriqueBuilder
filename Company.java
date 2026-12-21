import java.util.ArrayList;
import java.util.List;

public class Company {
    private final String ceo;
    private final List<Factory> usines;

    // constructeur privé : on passe obligatoirement par le builder
    private Company(Builder b) {
        this.ceo = b.ceo;
        this.usines = new ArrayList<>(b.usines);
    }

    public static Builder builder() {
        return new Builder();
    }

    public String report() {
        List<String> parties = new ArrayList<>();
        for (Factory f : usines) parties.add(f.report());
        // le nom du CEO est affiché sans espaces
        return ceo.replace(" ", "") + ":|" + String.join(", ", parties) + "|";
    }

    public int currentProductionCapacity() {
        int total = 0;
        for (Factory f : usines) total += f.capacite();
        return total;
    }

    public static class Builder {
        private String ceo;
        private final List<Factory> usines = new ArrayList<>();

        public Builder ceo(String ceo) {
            this.ceo = ceo;
            return this; // pour pouvoir chaîner les appels
        }

        // valeurs = stock1, employés1, stock2, employés2, ...
        public Builder factory(String pays, String... valeurs) {
            if (valeurs.length % 2 != 0) {
                throw new IllegalArgumentException("Il faut des paires stock/employés");
            }
            Factory f = new Factory(pays);
            for (int i = 0; i < valeurs.length; i += 2) {
                f.ajouterEntrepot(new Warehouse(Integer.parseInt(valeurs[i]),
                                                Integer.parseInt(valeurs[i + 1])));
            }
            usines.add(f);
            return this;
        }

        public Company build() {
            return new Company(this);
        }
    }
}
