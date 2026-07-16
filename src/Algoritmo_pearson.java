import java.io.Serializable;

public class Algoritmo_pearson implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private String nickname;
	private String message;
	
	public Algoritmo_pearson(String nickname, String message) {
		this.nickname = nickname;
		this.message = message;
	}

	public String getNickname() {
		return nickname;
	}

	public String getMessage() {
		return message;
	}
	
	

}
