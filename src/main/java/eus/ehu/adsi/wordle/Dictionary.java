package eus.ehu.adsi.wordle;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Date;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

public class Dictionary {

    private final List<String> words;
    private final Random random;

    public Dictionary() {
        this(loadWordsFromResource(), new Random());
    }

    Dictionary(Collection<String> words, Random random) {
        this.words = words.stream()
                .map(Dictionary::normalize)
                .filter(Dictionary::isValidWord)
                .distinct()
                .toList();
        this.random = random;

        if (this.words.isEmpty()) {
            throw new IllegalArgumentException("El diccionario no contiene palabras válidas");
        }
    }

    public boolean contains(String word) {
        return words.contains(normalize(word));
    }

    public String randomWord() {
        return words.get(random.nextInt(words.size()));
    }

    private static List<String> loadWordsFromResource() {
        InputStream input = Dictionary.class.getResourceAsStream("/words.txt");
        if (input == null) {
            throw new IllegalStateException("No se ha encontrado el fichero words.txt");
        }

        List<String> loadedWords = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(input, StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                loadedWords.add(line);
            }
        } catch (IOException e) {
            throw new IllegalStateException("No se ha podido leer el diccionario", e);
        }

        return loadedWords;
    }

    private static boolean isValidWord(String word) {
        return word.matches("[A-ZÑ]{" + Game.WORD_LENGTH + "}");
    }

    private static String normalize(String word) {
        if (word == null) {
            return "";
        }
        return word.trim().toUpperCase(Locale.ROOT);
    }

    public String getRandomHitza(int pLuzera) {
        // TODO
        return randomWord();
    }

    public String lortuGaurkoHitza(Date pGaurkoData) {
        // Data jakin bateko eguneko hitza itzultzen du.
        // Data horretan oraindik hitzik ez badago, ausaz bat aukeratu eta gordetzen du.
        
        // Data testu bihurtu (adib. "2026-12-27"), datu-basean horrela gordetzeko
        String data = new SimpleDateFormat("yyyy-MM-dd").format(pGaurkoData);

        // SQL aginduak. "?" ikurren lekuan balioak jarriko dira gero
        String txertatu = "INSERT OR IGNORE INTO EGUNEKO_HITZA (data, hitza) VALUES (?, ?)";
        String bilatu = "SELECT hitza FROM EGUNEKO_HITZA WHERE data = ?";

        // Konexioa ireki eta aginduak prestatu. try honek automatikoki ixten ditu amaitzean
        try (Connection conn = DBKudeatzailea.konektatu();
            PreparedStatement insert = conn.prepareStatement(txertatu);
            PreparedStatement select = conn.prepareStatement(bilatu)) {

            // Lehenengo "?" = data, bigarrena = ausazko hitz bat
            insert.setString(1, data);
            insert.setString(2, randomWord());
            // Data horretarako hitzik badago, IGNORE-ri esker ez da ezer aldatzen
            insert.executeUpdate();

            // Data horretan gordetako hitza bilatu
            select.setString(1, data);
            try (ResultSet rs = select.executeQuery()) {
                rs.next();                                  // Emaitzaren lehen errenkadara joan
                return rs.getString("hitza");  // Hitza itzuli
            }
        } catch (SQLException e) {
            // Datu-basearekin arazorik badago, errorea jaurti azalpen batekin
            throw new IllegalStateException("Ezin izan da eguneko hitza lortu", e);
        }
    }

    public void gordeHitza(String pHitza) {
        // TODO
    }
}
