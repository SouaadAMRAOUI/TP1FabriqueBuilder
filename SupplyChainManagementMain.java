public class SupplyChainManagementMain {
    public static void main(String[] args) {
        // Test 1 : le rapport
        System.out.println("=== Test 1: Affichage de la structure d'une entreprise ===");
        Company company1 = Company.builder()
                .ceo("Fatima Zahra")
                .factory("Maroc", "500", "50", "300", "40", "200", "30")
                .factory("Senegal", "400", "35", "250", "25")
                .build();

        String expected = "FatimaZahra:|M:<Me1:500-50,Me2:300-40,Me3:200-30>, S:<Se1:400-35,Se2:250-25>|";
        String actual = company1.report();
        System.out.println("Résultat attendu : " + expected);
        System.out.println("Résultat obtenu  : " + actual);
        System.out.println("Test réussi ? " + expected.equals(actual));

        // Test 2 : la capacité totale
        System.out.println("\n=== Test 2: Calcul de la capacité de production totale ===");
        Company company2 = Company.builder()
                .ceo("Ahmed")
                .factory("Maroc", "500", "50", "300", "40", "200", "30")
                .factory("Senegal", "400", "35", "250", "25")
                .build();

        int attendu = 500 + 300 + 200 + 400 + 250; // = 1650
        int obtenu = company2.currentProductionCapacity();
        System.out.println("Capacité attendue : " + attendu);
        System.out.println("Capacité obtenue : " + obtenu);
        System.out.println("Test réussi ? " + (attendu == obtenu));
    }
}
