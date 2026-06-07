package schoolPROJECT;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TokensEntityClass {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int tokensId;
	
	
	private String tokenUserName;
	private String allTokens;
	
	public String getTokenUserName() {
		return tokenUserName;
	}
	public void setTokenUserName(String tokenUserName) {
		this.tokenUserName = tokenUserName;
	}
	
	
	
	public int getTokensId() {
		return tokensId;
	}
	public void setTokensId(int tokensId) {
		this.tokensId = tokensId;
	}
	public String getAllTokens() {
		return allTokens;
	}
	public void setAllTokens(String allTokens) {
		this.allTokens = allTokens;
	}
	
	public TokensEntityClass( String tokenUserName, String allTokens) {
		super();
		
		this.tokenUserName = tokenUserName;
		this.allTokens = allTokens;
	}
	public TokensEntityClass() {
		super();
	}
	
	
	
}
