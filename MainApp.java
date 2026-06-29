public class MainApp {

    public static void main(String[] args) {

        HeroDAO dao = new HeroDAO();

        System.out.println("\n--- PROSES INSERT DATA ---");

        dao.tambahHero(new Hero("Gatotkaca", 99));
        dao.tambahHero(new Hero("Kadita", 45));

        System.out.println("\n--- PROSES UPDATE DATA ---");

        dao.updateLevel(1, 100);

        System.out.println("\n--- PROSES DELETE DATA ---");

        dao.hapusHero(2);

        System.out.println("\n--- ISI DATABASE SETELAH UPDATE & DELETE ---");

        dao.ambilSemuaHero();

    }

}