package ua.nure.kryvko.dh;

import java.util.List;

public record ChatMessageRequest(
        String senderId,
        List<RecipientEncryptedMessage> recipients
) {
}
