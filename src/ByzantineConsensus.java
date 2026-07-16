import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class ByzantineConsensus implements Serializable {
    private static final long serialVersionUID = 1L;
    private String fileName; // Nombre del archivo a enviar
    private Map<String, Boolean> votes; // Almacena los votos (usuario -> voto)

    public ByzantineConsensus(String fileName) {
        this.fileName = fileName;
        this.votes = new HashMap<>();
    }

    public void addVote(String user, boolean accept) {
        votes.put(user, accept);
    }

    public boolean hasConsensus(int totalUsers) {
        int acceptVotes = (int) votes.values().stream().filter(v -> v).count();
        return acceptVotes > totalUsers / 2; // Mayoría simple
    }

    public String getFileName() {
        return fileName;
    }

    public Map<String, Boolean> getVotes() {
        return votes;
    }
}
