package maspons.max.dam.mp09.uf01.pr2.seguretat.model.service;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;


public class AESSecurityService {

	
	private final String ENCRYPT_KEY = "clave-32-chars__________________";
	private final String ENCRYPT_ALGORITHM = "AES";
	// private final String CODE = "UTF-8";

	public String encripta(String valorOriginal) {

		String result = null;

		byte[] encrypted = null;
		try {
			Key aesKey = new SecretKeySpec(ENCRYPT_KEY.getBytes(StandardCharsets.UTF_8), ENCRYPT_ALGORITHM);
			Cipher cipher = Cipher.getInstance(ENCRYPT_ALGORITHM);
			cipher.init(Cipher.ENCRYPT_MODE, aesKey);
			encrypted = cipher.doFinal(valorOriginal.getBytes(StandardCharsets.UTF_8));

		} catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException
				| BadPaddingException e) {
			System.err.println(e.getMessage());

		}

		if (encrypted != null) {
			result = Base64.getEncoder().encodeToString(encrypted);
		}

		return result;

	}

	public String desencripta(String encrypted) {
	    String result = null;

	    try {
	        Key aesKey = new SecretKeySpec(ENCRYPT_KEY.getBytes(StandardCharsets.UTF_8), ENCRYPT_ALGORITHM);
	        Cipher cipher = Cipher.getInstance(ENCRYPT_ALGORITHM);
	        cipher.init(Cipher.DECRYPT_MODE, aesKey);

	        byte[] encryptedBytes = Base64.getDecoder().decode(encrypted);
	        result = new String(cipher.doFinal(encryptedBytes), StandardCharsets.UTF_8);
	    } catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException
				| BadPaddingException e) {
	        e.printStackTrace();
	    }

	    return result;
	}
	
//		
//	public String encripta(String valorOriginal) {
//		return reverse(valorOriginal);
//	}
//
//	public String desencripta(String valorEncriptat) {
//		return reverse(valorEncriptat);
//	}
//
//	private String reverse(String valorOriginal) {
//		String resultat = null;
//
//		if (valorOriginal != null) {
//			StringBuilder sb = new StringBuilder(valorOriginal);
//			resultat = sb.reverse().toString();
//		}
//
//		return resultat;
//	}

}
