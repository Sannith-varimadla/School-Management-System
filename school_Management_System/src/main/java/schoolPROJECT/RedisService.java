package schoolPROJECT;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {

    @Autowired
    private StringRedisTemplate redisTemplate;//it is from org.springframework.data.redis.core.StringRedisTemplate ,which is from spring data redis,It simplifies Redis operations like get/set/delete. 

    // ✅ Store token with expiry
//    public void saveToken(String key, String value, long timeoutMinutes) {	//key=redis key,value=data to be stored,timeoutMinutes=expiration time
//        redisTemplate.opsForValue()												//opsForValue() → used for simple key-value (String) storage
//                .set(key, value, timeoutMinutes, TimeUnit.MINUTES);
//    }
    
    
    public void saveToken(String loginerName, String token, long timeoutMinutes) {

        String userKey = "alltokens:" + loginerName;	//Creates Redis key for storing all tokens of that user
        String tokenKey = "token:" + token;			//Creates Redis key for storing token → user mapping

        // ✅ Add token to SET
        redisTemplate.opsForSet().add(userKey, token);	//Adds token into Redis SET

        // ✅ Store token → user mapping
        redisTemplate.opsForValue().set(tokenKey, loginerName, timeoutMinutes, TimeUnit.MINUTES);

        // ✅ Optional expiry
        redisTemplate.expire(userKey, timeoutMinutes, TimeUnit.MINUTES);

        System.out.println("Saved token: " + token);
    }

    // ✅ Get token
    public String getToken(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    // ✅ Delete token
    public void deleteToken(String key) {
        redisTemplate.delete(key);
    }

    // ✅ Check if key exists
    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }
    
    
    public Set<String> getTokens(String userType, String loginName) {
        String key = userType + ":tokens:" + loginName;
        return redisTemplate.opsForSet().members(key);
    }
    
    
    
    
    
    public Set<String> getRedisTokensByUserNameType(String studentLoginName,String userType) {
        String key = userType + studentLoginName;
        return redisTemplate.opsForSet().members(key);
    }
    
    

}