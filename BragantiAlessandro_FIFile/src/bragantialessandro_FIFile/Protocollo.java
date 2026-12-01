package bragantialessandro_FIFile;

public class Protocollo {
    public static final String SEPARATORE = ";";

    // Comandi inviati dal Client al Server
    public static final String CARICA_E_RESET = "CARICA_E_RESET"; // Carica Promozione da file locali
    public static final String CARICA_API = "CARICA_API";         // Carica Serie C dalle API REST
    public static final String SCEGLI_SQUADRA = "SCEGLI_SQUADRA";
    public static final String PROSSIMA_GIORNATA = "PROSSIMA_GIORNATA";
    public static final String SALVA_FILE = "SALVA_FILE";
    public static final String CARICA_FILE = "CARICA_FILE";

    // Risposte inviate dal Server al Client
    public static final String RISPOSTA_OK = "OK";
    public static final String RISPOSTA_SALVATO = "SALVATO";
}