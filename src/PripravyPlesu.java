public class PripravyPlesu {

    public static void main(String[] args) throws InterruptedException {
        Thread ostep = new Thread(() -> vypis("Princ Oštěp říká, že má hotovo."));
        Thread dan = new Thread(() -> vypis("Princ Dan dochystal hostinu."));
        Thread kuba = new Thread(() -> vypis("Princ Kuba přivítal všechny hosty."));

        ostep.start();
        dan.start();
        kuba.start();


        ostep.join();
        dan.join();
        kuba.join();

        vypis("Královna Jita děkuje za přípravy a zahajuje ples.");
    }


    private static void vypis(String text) {
        System.out.println(text);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
