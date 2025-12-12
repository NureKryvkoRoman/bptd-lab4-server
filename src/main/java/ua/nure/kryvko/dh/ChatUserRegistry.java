package ua.nure.kryvko.dh;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ChatUserRegistry {

    private final Map<String, String> publicKeys = new ConcurrentHashMap<>();

    public void addUser(String sessionId, String publicKey) {
        publicKeys.put(sessionId, publicKey);
    }

    public void removeUser(String sessionId) {
        publicKeys.remove(sessionId);
    }

    public Map<String, String> getAllPublicKeys() {
        return publicKeys;
    }

    public String getPublicKey(String sessionId) {
        return publicKeys.get(sessionId);
    }
}
