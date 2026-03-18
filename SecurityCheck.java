package com.ipdc.t24.apigateway;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.Base64;


import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;


public class SecurityCheck {
	private KeyGenerator keygenerator;
    private SecretKey mySecretKey;
    private Cipher myCipher;
    private KeyStore keyStore;
   // private String keyStorePath = "C:/Program Files/Java/jre1.8.0_201/lib/security/cacerts";
   // private String keyStorePath = "E:/cacerts";
    private String keyStorePath = "/Apache/cacerts";
    private KeyStore.ProtectionParameter protectionParam;
   // private char[] certFilePass = "changeit".toCharArray();
    private char[] certFilePass = "changeit".toCharArray();
    private static final int ITERATIONS = 10000;
    private static final int KEY_LENGTH = 256;
    
	public String getSecretKey() {
		String key = "";
		try {
			keygenerator = KeyGenerator.getInstance("AES");
			keygenerator.init(256,new SecureRandom());
			mySecretKey = keygenerator.generateKey();
			key = Base64.getEncoder().encodeToString(mySecretKey.getEncoded());
		} catch (NoSuchAlgorithmException e) {
			key = "-1";
		}
		return key;
		
	}
    
	public void storeKey(String secretKeyAlias) {
		if (mySecretKey != null) {
			try {
				initKeyStore();
				KeyStore.SecretKeyEntry secretKeyEntry = new KeyStore.SecretKeyEntry(mySecretKey);
				keyStore.setEntry(secretKeyAlias,secretKeyEntry, protectionParam);
				FileOutputStream fos = new FileOutputStream(keyStorePath);
				keyStore.store(fos, certFilePass);
				System.out.println("Stored Key:"+Base64.getEncoder().encodeToString(mySecretKey.getEncoded()));
			} catch (Exception e) {
				System.out.println("Exception:Key Not stored");
				e.printStackTrace();
			}
					
		}else
			System.out.println("Key not found.Generate Key First");
	}
		
	public void retriveKey(String secretKeyAlias) {
		try {
			initKeyStore();			
			KeyStore.SecretKeyEntry secretKeyEnt = (KeyStore.SecretKeyEntry)keyStore.getEntry(secretKeyAlias,protectionParam);
			mySecretKey = secretKeyEnt.getSecretKey();      
			System.out.println("Retrived Key:"+Base64.getEncoder().encodeToString(mySecretKey.getEncoded()));
		} catch (Exception e) {
			System.out.println("Exception:Key Not retrived");
			e.printStackTrace();
		} 
	}
	
	public byte[] hash(char[] password,byte[] salt) {
		
        PBEKeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, KEY_LENGTH);
        Arrays.fill(password, Character.MIN_VALUE);
        try {
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            return skf.generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new AssertionError("Error while hashing a password: " + e.getMessage(), e);
        } finally {
            spec.clearPassword();
        }
    }
	public String generateSecurePassword(String secretKeyAlias,String password) {
		/*retriveKey(secretKeyAlias);
		String returnValue = null;
		if (mySecretKey != null) {
	        String salt = Base64.getEncoder().encodeToString(mySecretKey.getEncoded());
	        byte[] securePassword = hash(password.toCharArray(), salt.getBytes());
	 
	        returnValue = Base64.getEncoder().encodeToString(securePassword);
		}
        return returnValue;*/
		return encrypt(secretKeyAlias,password);
    }
	
	public String verifyUserPassword(String secretKeyAlias,String providedPassword)
    {
        boolean returnValue = false;
        retriveKey(secretKeyAlias);
        String salt = Base64.getEncoder().encodeToString(mySecretKey.getEncoded());
        
        // Generate New secure password with the same salt
        String newSecurePassword = generateSecurePassword(providedPassword, salt);
        
        // Check if two passwords are equal
        //returnValue = newSecurePassword.equalsIgnoreCase(securedPassword);
        
        return newSecurePassword;
    }
	public String encrypt(String secretKeyAlias,String plainText) {
		String cipherText = "";
		byte[] text = plainText.getBytes();
		retriveKey(secretKeyAlias);
		try {
			byte[] iv = { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		    IvParameterSpec ivspec = new IvParameterSpec(iv);
			myCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			//myCipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
			myCipher.init(Cipher.ENCRYPT_MODE,mySecretKey,ivspec);
			byte[] encVal = myCipher.doFinal(text);
			//cipherText = Base64.getEncoder().encode(encVal).toString();
			//cipherText = new String(encVal,"UTF8");
			cipherText = Base64.getEncoder().encodeToString(encVal);

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return cipherText;
		
	}
	
	
	public String decrypt(String secretKeyAlias,String cipherText) {
		String plainText = "";
		//byte[] text = cipherText.getBytes();
	    byte[] text = Base64.getDecoder().decode(cipherText);
		retriveKey(secretKeyAlias);
		try {
			byte[] iv = { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		    IvParameterSpec ivspec = new IvParameterSpec(iv);
			myCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			myCipher.init(Cipher.DECRYPT_MODE,mySecretKey,ivspec);
			//byte[] decordedValue = Base64.getDecoder().decode(text);
			//plainText = myCipher.doFinal(decordedValue).toString();
			byte[] decVal = myCipher.doFinal(text);
			plainText = new String(decVal);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return plainText;
		
	}
	
	private void initKeyStore() throws Exception {
		keyStore = KeyStore.getInstance("JCEKS");
		//keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
		FileInputStream fis = new FileInputStream(keyStorePath);
		keyStore.load(fis, certFilePass);
		protectionParam = new KeyStore.PasswordProtection(certFilePass);
	}
	
}

