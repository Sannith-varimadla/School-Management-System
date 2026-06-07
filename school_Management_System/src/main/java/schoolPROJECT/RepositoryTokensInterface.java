package schoolPROJECT;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryTokensInterface extends JpaRepository<TokensEntityClass ,Integer>{

	
	TokensEntityClass findByAllTokens(String allTokens);	//always match method name with field like findByAllTokens=allTokens
	
	TokensEntityClass  deleteByTokenUserName(String tokenUserName); 
	List<TokensEntityClass> findBytokenUserName(String tokenUserName);   //for multiple records
	
	
}
