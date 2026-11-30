package com.hanvika.utils;

import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class StringEncryptionDecryption 
{
	private static final Log LOG = LogFactory.getLog(StringEncryptionDecryption.class);	
	static Cipher cipher;  
	
	public static String encrypt(String plainText)  
	 {
		try
		{
			KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
			keyGenerator.init(128); // block size is 128bits
			SecretKey secretKey = keyGenerator.generateKey();
		    cipher = Cipher.getInstance("AES"); //SunJCE provider AES algorithm, mode(optional) and padding schema(optional)  

	        byte[] plainTextByte = plainText.getBytes();
	        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
	        byte[] encryptedByte = cipher.doFinal(plainTextByte);
	        Base64.Encoder encoder = Base64.getEncoder();
	        String encryptedText = encoder.encodeToString(encryptedByte);
	        return encryptedText;
		}
		catch(Exception e)
		{
			LOG.info(""+e.getStackTrace(),e);
			return "";
		}
	 }

	    public static String decrypt(String encryptedText)
	    {
	        try
	        {
		    	KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
				keyGenerator.init(128); // block size is 128bits
				SecretKey secretKey = keyGenerator.generateKey();
			    cipher = Cipher.getInstance("AES"); //SunJCE provider AES algorithm, mode(optional) and padding schema(optional)  
		    	
		    	Base64.Decoder decoder = Base64.getDecoder();
		        byte[] encryptedTextByte = decoder.decode(encryptedText);
		        cipher.init(Cipher.DECRYPT_MODE, secretKey);
		        byte[] decryptedByte = cipher.doFinal(encryptedTextByte);
		        String decryptedText = new String(decryptedByte);
		        return decryptedText;
	        }
	        catch(Exception e)
	        {
	        	LOG.info(""+e.getStackTrace(),e);
	        	return "";
	        }
	    }
	
}
