package eus.ehu.adsi.wordle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBKudeatzailea {

    private static final String URL = "jdbc:sqlite:wordle.db";

    public static Connection konektatu() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);
        try (Statement st = conn.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON;");
        }
        return conn;
    }

    public static void sortuTaulak() {
        String[] sqlTaulak = {
            """
            CREATE TABLE IF NOT EXISTS ERABILTZAILEA (
                idErab INTEGER PRIMARY KEY AUTOINCREMENT,
                izena TEXT NOT NULL,
                erabiltzaileIzena TEXT UNIQUE NOT NULL,
                pasahitza TEXT NOT NULL,
                pasahitzaGaldera TEXT,
                pasahitzaErantzuna TEXT,
                postaElektronikoa TEXT,
                jaiotzeData TEXT,
                adminDa INTEGER DEFAULT 0,
                desaktibatuta INTEGER DEFAULT 0
            );
            """,
            """
            CREATE TABLE IF NOT EXISTS HITZA (
                hitza TEXT PRIMARY KEY
            );
            """,
            """
            CREATE TABLE IF NOT EXISTS EGUNEKO_HITZA (
                data TEXT PRIMARY KEY,
                hitza TEXT NOT NULL,
                FOREIGN KEY (hitza) REFERENCES HITZA(hitza)
            );
            """,
            """
            CREATE TABLE IF NOT EXISTS PARTIDA_MOTA (
                mota TEXT PRIMARY KEY,
                hitzLuzera INTEGER NOT NULL,
                saiakeraMax INTEGER NOT NULL,
                denboraMuga INTEGER
            );
            """,
            """
            CREATE TABLE IF NOT EXISTS PARTIDA (
                idPartida INTEGER PRIMARY KEY AUTOINCREMENT,
                hitzLuzera INTEGER NOT NULL,
                saiakeraMax INTEGER NOT NULL,
                denboraMuga INTEGER,
                saiakeraKop INTEGER DEFAULT 0,
                denbora INTEGER DEFAULT 0,
                asmatuta INTEGER DEFAULT 0,
                data TEXT,
                hitza TEXT NOT NULL,
                idErab INTEGER NOT NULL,
                mota TEXT,
                FOREIGN KEY (hitza) REFERENCES HITZA(hitza),
                FOREIGN KEY (idErab) REFERENCES ERABILTZAILEA(idErab),
                FOREIGN KEY (mota) REFERENCES PARTIDA_MOTA(mota)
            );
            """,
            """
            CREATE TABLE IF NOT EXISTS EGUNEKO_HITZA_ERREGISTROA (
                idErab INTEGER,
                data TEXT,
                hitza TEXT NOT NULL,
                asmatuta INTEGER NOT NULL,
                saiakerak INTEGER NOT NULL,
                PRIMARY KEY (idErab, data),
                FOREIGN KEY (idErab) REFERENCES ERABILTZAILEA(idErab),
                FOREIGN KEY (data) REFERENCES EGUNEKO_HITZA(data)
            );
            """,
            """
            CREATE TABLE IF NOT EXISTS EGUNEKO_HITZA_AURRERAPENA (
                idErab INTEGER,
                data TEXT,
                ordena INTEGER,
                saiakera TEXT NOT NULL,
                PRIMARY KEY (idErab, data, ordena),
                FOREIGN KEY (idErab) REFERENCES ERABILTZAILEA(idErab),
                FOREIGN KEY (data) REFERENCES EGUNEKO_HITZA(data)
            );
            """,
            """
            CREATE TABLE IF NOT EXISTS LORPENA (
                izenburua TEXT PRIMARY KEY,
                deskribapena TEXT,
                irudia TEXT
            );
            """,
            """
            CREATE TABLE IF NOT EXISTS ERABILTZAILE_LORPENA (
                idErab INTEGER,
                lorpenIzenburua TEXT,
                data TEXT NOT NULL,
                PRIMARY KEY (idErab, lorpenIzenburua),
                FOREIGN KEY (idErab) REFERENCES ERABILTZAILEA(idErab),
                FOREIGN KEY (lorpenIzenburua) REFERENCES LORPENA(izenburua)
            );
            """,
            """
            CREATE TABLE IF NOT EXISTS ERRONKA (
                idErronka INTEGER PRIMARY KEY AUTOINCREMENT,
                epemugaData TEXT NOT NULL,
                sorreraData TEXT NOT NULL,
                jolasData TEXT,
                emaitza TEXT,
                saiakerak INTEGER,
                hitza TEXT NOT NULL,
                idSortzailea INTEGER NOT NULL,
                idJasotzailea INTEGER NOT NULL,
                mota TEXT,
                FOREIGN KEY (hitza) REFERENCES HITZA(hitza),
                FOREIGN KEY (idSortzailea) REFERENCES ERABILTZAILEA(idErab),
                FOREIGN KEY (idJasotzailea) REFERENCES ERABILTZAILEA(idErab),
                FOREIGN KEY (mota) REFERENCES PARTIDA_MOTA(mota)
            );
            """
        };

        try (Connection conn = konektatu(); Statement stmt = conn.createStatement()) {
            for (String sql : sqlTaulak) {
                stmt.execute(sql);
            }
            System.out.println("Datu-basea eta taulak sortuta.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        sortuTaulak();
    }
}