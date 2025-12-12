package ua.nure.kryvko.dh;

public record RecipientEncryptedMessage(
        String recipientId,
        String senderEphemeralKey,
        String nonce,
        String ciphertext
) {
}
