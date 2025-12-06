public class SupportSystem {
    private InputReader reader;
    private Responder responder;

    public SupportSystem() {
        reader = new InputReader();
        responder = new Responder();
    }

    public void start() {
        System.out.println("Selamat datang di sistem bantuan teknis.");
        System.out.println("Ketik 'bye' untuk keluar.");
        boolean finished = false;
        while (!finished) {
            String input = reader.getInput();
            if (input.equalsIgnoreCase("bye")) {
                finished = true;
            } else {
                String response = responder.generateResponse(input);
                System.out.println(response);
            }
        }
        System.out.println("Terima kasih telah menggunakan sistem bantuan.");
    }

    public static void main(String[] args) {
        new SupportSystem().start();
    }
}