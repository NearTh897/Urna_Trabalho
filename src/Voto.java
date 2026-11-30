public class Voto {
    private String cargo;
    private String numero;
    private long timestamp;

    // Construtor vazio (exigido pelo Firebase)
    public Voto() {}

    public Voto(String cargo, String numero) {
        this.cargo = cargo;
        this.numero = numero;
        this.timestamp = System.currentTimeMillis();
    }

    public String getCargo() { return cargo; }
    public String getNumero() { return numero; }
    public long getTimestamp() { return timestamp; }
}