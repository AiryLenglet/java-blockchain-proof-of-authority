package ch.lenglet.misc;

import java.security.NoSuchAlgorithmException;
import java.security.Signature;

public class Signatures {

    public static Signature createSHA256withRSASignature() throws NoSuchAlgorithmException {
        return Signature.getInstance("SHA256withRSA");
    }
}
