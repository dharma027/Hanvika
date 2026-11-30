package com.hanvika.hibernate.common;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.Enumeration;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

/**
 * @author sarada.m
 *
 */
@Component
public class JWTTokenImplementation 
{
	private static final Log LOG = LogFactory.getLog(JWTTokenImplementation.class);

	private static String CERTIFICATE_PATH;

	static 
	{
		Properties properties = new Properties();

		try 
		{
			properties.load(JWTTokenImplementation.class.getClassLoader().getResourceAsStream("appConfig.properties"));
			CERTIFICATE_PATH = properties.getProperty("CERTIFICATE_PATH");
		} 
		catch (Exception e) 
		{
			LOG.info(e.getCause(), e);
		}
	}

	@SuppressWarnings("unused")
	public static void main(String[] args) 
	{
		String compactJws = Jwts.builder().setSubject("{\"customerId\":10}")				
				.signWith(SignatureAlgorithm.RS256, getPriKey()).compact();
		System.out.println("compactJws-----------" + compactJws);
		Boolean flag = Jwts.parser().setSigningKey(getMyPublicKey()).parseClaimsJws(compactJws).getBody().getSubject().equals("Joe");
		System.out.println("compactJws flag---------"+ Jwts.parser().setSigningKey(getMyPublicKey()).parseClaimsJws(compactJws).getBody().getSubject());
	}

	public static String encode(String json) 
	{
		String compactJws = null;
		try 
		{
			compactJws = Jwts.builder().setPayload(json).signWith(SignatureAlgorithm.RS256, getPriKey()).compact();
			// LOG.info("encoded compactJws is " + compactJws);
			// System.out.println("encodedtext-----------------" + compactJws);
		} 
		catch (Exception e) 
		{
			LOG.info(e.getCause(), e);
			return null;
		}
		return compactJws;
	}

	public static String decode(String encodedJson) 
	{
		Claims compactJws = null;
		String obj = null;
		try 
		{
//			LOG.info("encodedJson is "+encodedJson);
//			LOG.info("encodedJson is "+Jwts.parser().setSigningKey(getMyPublicKey()).parseClaimsJws(encodedJson).getBody().getSubject());
//			LOG.info("encodedJson is "+Jwts.parser().setSigningKey(getMyPublicKey()).parseClaimsJws(encodedJson));
//			LOG.info("encodedJson is "+Jwts.parser().setSigningKey(getMyPublicKey()).parseClaimsJws(encodedJson).toString());
			
			compactJws = Jwts.parser().setSigningKey(getMyPublicKey()).parseClaimsJws(encodedJson).getBody();
//			LOG.info("compactJws is "+compactJws.toString());
			Gson gson = new Gson();

            obj = gson.toJson(compactJws);
//            LOG.info("decoded string :"+obj);
//					.getSubject();// .toString();// .getSubject();
			// Jwt
			// jwt=Jwts.parser().setSigningKey(getMyPublicKey()).parseClaimsJws(encodedJson).getBody().getSubject();
			// LOG.info("claims are "+claims.getSubject().toString());
		//	LOG.info("compactJws are " + compactJws);

			// System.out.println("decodedtext-----------------" + compactJws);
		} 
		catch (Exception e) 
		{
			LOG.info(e.getCause(), e);
			return null;
		}
		return obj;
	}

	public static PrivateKey getPriKey() 
	{
		PrivateKey pKey = null;
		try 
		{
			System.setProperty("javax.net.ssl.keyStoreType", "pkcs12");
			char[] password = "dn".toCharArray();
			// String certificatePath =
			// properties.getProperty("CERTIFICATE_PATH");
			File file = new File(CERTIFICATE_PATH);
			InputStream is = new FileInputStream(file);
			KeyStore ks = KeyStore.getInstance("PKCS12");
			ks.load(is, password);
			Enumeration<String> aliases = ks.aliases();
			String alias = "";
			while (aliases.hasMoreElements()) {
				alias = aliases.nextElement();
				if (ks.isKeyEntry(alias)) {
					break;
				}
			}
			pKey = (PrivateKey) ks.getKey(alias, password);
			is.close();
		} 
		catch (Exception e) 
		{
			LOG.info(e.getCause(), e);
			e.printStackTrace();
		}
		return pKey;
	}

	public static PublicKey getMyPublicKey() 
	{
		PublicKey pubKey = null;
		try 
		{
			// properties.load(DBUtil.class.getClassLoader().getResourceAsStream("appConfig.properties"));
			// String certificatePath =
			// properties.getProperty("CERTIFICATE_PATH");
			// LOG.info("certificatePath:"+CERTIFICATE_PATH);
			System.setProperty("javax.net.ssl.keyStoreType", "pkcs12");
			char[] password = "dn".toCharArray();
			File file = new File(CERTIFICATE_PATH);
			InputStream is = new FileInputStream(file);
			KeyStore ks = KeyStore.getInstance("PKCS12");
			ks.load(is, password);
			Enumeration<String> aliases = ks.aliases();
			String alias = "";
			while (aliases.hasMoreElements()) {
				alias = aliases.nextElement();
				if (ks.isKeyEntry(alias)) {
					break;
				}
			}
			Certificate cert = ks.getCertificate(alias);
			pubKey = cert.getPublicKey();
			is.close();
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			LOG.info(e.getCause(), e);
		}
		return pubKey;
	}

	public static String dataDecode(String str) 
	{
		String data = null;
		try 
		{
			JSONObject json = new JSONObject(str);
			data = JWTTokenImplementation.decode(json.getString("data"));
		} 
		catch (Exception e) 
		{
			LOG.info(e.getCause(), e);
		}
		return data;
	}
	
	
	public static String decodeAddress(String str)
	{
		String data = null;
		try 
		{
			JSONObject json = new JSONObject(str);
//			LOG.info("encoded data "+str);
			Claims decodedData = Jwts.parser().setSigningKey(getMyPublicKey()).parseClaimsJws(json.getString("data")).getBody();
			Gson gson = new Gson();
//			LOG.info("decodedData data "+decodedData);
			data= gson.toJson(decodedData);
//			LOG.info("data data "+data);
		} 
		catch (Exception e) 
		{
			LOG.info(e.getCause(), e);
			data=null;
		}
		return data;
	}

}
