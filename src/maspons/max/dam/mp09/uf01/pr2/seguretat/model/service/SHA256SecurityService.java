package maspons.max.dam.mp09.uf01.pr2.seguretat.model.service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class SHA256SecurityService {

	public String encripta(String valorOriginal) {
		String resultat = null;

		try {
			MessageDigest md = MessageDigest.getInstance("SHA256");
			md.update(valorOriginal.getBytes());
			byte[] digestBytes = md.digest();

			resultat = Base64.getEncoder().encodeToString(digestBytes);

		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
		}

		return resultat;
	}

//	public String encripta(String valorOriginal)
//	{
//		String resultat = null;
//		
//		if (valorOriginal != null)
//		{
//			StringBuilder sb = new StringBuilder(valorOriginal);
//			resultat = sb.reverse().toString();
//		}
//		
//		return resultat;
//	}
}
