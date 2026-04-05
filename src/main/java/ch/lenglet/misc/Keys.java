package ch.lenglet.misc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class Keys {
    public static PublicKey getX509PublicKey(Path publicKeyPath) {
        final String base64EncodedKeyContent;
        try {
            base64EncodedKeyContent = new String(Files.readAllBytes(publicKeyPath))
                    .replace("-----BEGIN PUBLIC KEY-----", "")
                    .replace("-----END PUBLIC KEY-----", "")
                    .replaceAll("\\s+", "");

            final var keyBytes = Base64.getDecoder().decode(base64EncodedKeyContent);
            final var keySpec = new X509EncodedKeySpec(keyBytes);
            final var keyFactory = KeyFactory.getInstance("RSA");
            return keyFactory.generatePublic(keySpec);
        } catch (IOException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RuntimeException(e);
        }
    }

    public static PrivateKey getPrivateKey(Path privateKey) {
        try {
            final var keyContent = new String(Files.readAllBytes(privateKey))
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s+", ""); // Remove newlines/spaces
            byte[] keyBytes = Base64.getDecoder().decode(keyContent);
            final var keySpec = new PKCS8EncodedKeySpec(keyBytes);
            final var keyFactory = KeyFactory.getInstance("RSA");
            return keyFactory.generatePrivate(keySpec);
        } catch (IOException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RuntimeException(e);
        }
    }
}
