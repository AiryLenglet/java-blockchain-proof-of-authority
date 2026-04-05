package ch.lenglet.misc;

import org.erdtman.jcs.JsonCanonicalizer;

import java.io.IOException;

public class Json {

    public static String normalize(String original) {
        try {
            return new JsonCanonicalizer(original).getEncodedString();
        } catch (IOException e) {
            throw new RuntimeException("Exception occurred normalizing json", e);
        }

    }
}
