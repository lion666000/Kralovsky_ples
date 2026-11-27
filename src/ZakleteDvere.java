public class ZakleteDvere implements Runnable {

    private final String jmeno;
    private final int od;
    private final int doo;

    public ZakleteDvere(String jmeno, int od, int doo) {
        this.jmeno = jmeno;
        this.od = od;
        this.doo = doo;
    }

    @Override
    public void run() {
        // Plná varianta: nejmenší prvočíselný palindrom
        int kod = najdiKod();
        if (kod == -1) {
            System.out.println(jmeno + ": v intervalu žádný kód není.");
        } else {
            System.out.println(jmeno + ": kód ke dveřím je " + kod + ".");
        }


        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private int najdiKod() {
        for (int i = od; i <= doo; i++) {
            if (jePrvocislo(i) && jePalindrom(i)) {
                return i;
            }
        }
        return -1;
    }

    private int spocitejSoucet() {
        int soucet = 0;
        for (int i = od; i <= doo; i++) {
            soucet += i;
        }
        return soucet;
    }

    private boolean jePrvocislo(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    private boolean jePalindrom(int n) {
        String text = String.valueOf(n);
        return text.equals(new StringBuilder(text).reverse().toString());
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] vlakna = {
                new Thread(new ZakleteDvere("Princ Míša", 10, 99)),
                new Thread(new ZakleteDvere("Princ Lukáš", 100, 200)),
                new Thread(new ZakleteDvere("Princ Štěpán", 700, 800)),
                new Thread(new ZakleteDvere("Princ Vašek", 300, 500))
        };

        for (Thread v : vlakna) {
            v.start();
        }
        for (Thread v : vlakna) {
            v.join();
        }

        System.out.println("Všechny chodby byly prozkoumány.");
        Thread.sleep(500);
    }
}
