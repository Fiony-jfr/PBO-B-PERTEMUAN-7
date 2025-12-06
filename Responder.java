import java.util.ArrayList;
import java.util.*;

public class Responder {
    private Map responses;
    private Random random;

    public Responder() {
        responses = new HashMap<>();
        random = new Random();
        responses.put("error", "Apakah Anda menerima pesan kesalahan? Coba restart sistem.");
        responses.put("help", "Apa yang bisa saya bantu?");
        responses.put("crash", "Kapan crash terjadi? Apakah ada pesan spesifik?");
        responses.put("slow", "Sudahkah Anda memeriksa penggunaan CPU dan RAM?");
        responses.put("network", "Periksa kabel jaringan|Coba flush DNS|Restart modem/router");
        responses.put("login", "Periksa username/password|Reset password via link lupa");
    }

    public String generateResponse(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Silakan masukkan masalah atau pertanyaan Anda.";
        }
        String[] words = input.toLowerCase().split("\\s+");
        for (String w : words) {
            if (responses.containsKey(w)) {
                String val = responses.get(w);
                if (val.contains("|")) {
                    String[] options = val.split("\\|");
                    return options[random.nextInt(options.length)];
                } else {
                    return val;
                }
            }
        }
        String[] generic = {
            "Coba jelaskan lebih rinci.",
            "Saya belum mengerti, bisa ulangi?",
            "Bisakah Anda memberi detail lebih lanjut?"
        };
        return generic[random.nextInt(generic.length)];
    }
}