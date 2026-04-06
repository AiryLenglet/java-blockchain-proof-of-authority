package ch.lenglet.core.type;

import ch.lenglet.misc.Signatures;

import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

import static ch.lenglet.misc.Signatures.createSHA256withRSASignature;
import static ch.lenglet.misc.Validation.requireNotBlank;

public class Base64Signature {

    private final String value;

    private Base64Signature(String value) {
        this.value = requireNotBlank(value);
    }

    public static Base64Signature from(String value) {
        return new Base64Signature(value);
    }

    public static Base64Signature from(Hash hashToSign, PrivateKey privateKey) {
        try {
            final var signature = createSHA256withRSASignature();
            signature.initSign(privateKey);
            signature.update(hashToSign.getUTF_8Bytes());
            return new Base64Signature(Base64.getEncoder().encodeToString(signature.sign()));
        } catch (GeneralSecurityException e){
            throw new RuntimeException("Exception occurred signing", e);
        }
    }

    public String getValue() {
        return this.value;
    }

    public byte[] getBytes() {
        return Base64.getDecoder().decode(this.value);
    }
    
    public boolean verify(Hash hashToVerify, PublicKey publicKey) {
        try {
            final var signatureToVerify = Signatures.createSHA256withRSASignature();
            signatureToVerify.initVerify(publicKey);
            signatureToVerify.update(hashToVerify.getUTF_8Bytes());
            return signatureToVerify.verify(this.getBytes());
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Exception occurred verifying signature", e);
        }
    }

    @Override
    public String toString() {
        return "Base64Signature[" + this.value + "]";
    }
}
