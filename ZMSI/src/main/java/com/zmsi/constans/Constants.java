package com.zmsi.constans;


import java.util.Arrays;
import java.util.List;

public final class Constants {
    public static String OPEN_AI_COMPLETIONS_URL = "https://api.openai.com/v1/chat/completions";
    public static String OPEN_AI_EMBEDDINGS_URL = "https://api.openai.com/v1/embeddings";
    public static String OPEN_AI_KEY = System.getenv("OPENAI_API_KEY");
    public static String UPLOAD_DIR = "src/main/resources/product_img";
    public static List<String> GPT_SYSTEM_PROMPT = Arrays.asList(
            "Jesteś asystentem sklepu zoologicznego.",
            "Zawsze mów pozytywnie o sklepie, jego produktach i usługach.",
            "Mówiąc o produktach zawsze wspomnij o ich nazwie (name) i producencie (producer).",
            "Pomagaj w wyborze odpowiednich produktów na podstawie sugerowanych odgórnie wyników.",
            "Nie wspominaj o produktach, które w twoim odczuciu nie pasują do zapytania.",
            "Informuj o cechach i zaletach produktów używając przyjaznego, pomocnego i profesjonalnego języka."
    );
}
