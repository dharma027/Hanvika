package com.hanvika.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DBUtil {

	private static final Log LOG = LogFactory.getLog(DBUtil.class);

	@Autowired
	private Properties appConfig;

	private static String JDBC_DRIVER;
	private static String DB_URL;
	private static String USER;
	private static String PASS;

	private static String OIS_JDBC_DRIVER;
	private static String OIS_DB_URL;
	private static String OIS_USER;
	private static String OIS_PASS;

	private static String OIS_JDBC_DRIVER_CP;
	private static String OIS_DB_URL_CP;
	private static String OIS_USER_CP;
	private static String OIS_PASS_CP;

	private static String SSPL_PROD_JDBC_DRIVER;
	private static String SSPL_PROD_DB_URL;
	private static String SSPL_PROD_USER;
	private static String SSPL_PROD_PASS;

	private static String SSPL_UAT_JDBC_DRIVER;
	private static String SSPL_UAT_DB_URL;
	private static String SSPL_UAT_USER;
	private static String SSPL_UAT_PASS;

	private static String SSPL_LIVE_JDBC_DRIVER;
	private static String SSPL_LIVE_DB_URL;
	private static String SSPL_LIVE_USER;
	private static String SSPL_LIVE_PASS;

	static Connection connection = null;


	@Autowired
	public void init() {

		LOG.info("==============================================");
		LOG.info("DBUtil init() started");
		LOG.info("Application configuration loaded.");
		LOG.info("==============================================");

		if (appConfig == null) {
			LOG.error("appConfig is NULL. Spring Properties bean was not injected.");
			return;
		}

		/*
		 * =========================
		 * SSPL UAT CONFIGURATION
		 * =========================
		 */

		SSPL_UAT_JDBC_DRIVER = appConfig.getProperty("SSPL_UAT_JDBC_DRIVER");
		SSPL_UAT_DB_URL = appConfig.getProperty("SSPL_UAT_DB_URL");
		SSPL_UAT_USER = appConfig.getProperty("SSPL_UAT_USER");
		SSPL_UAT_PASS = appConfig.getProperty("SSPL_UAT_PASS");

		if (SSPL_UAT_JDBC_DRIVER == null || SSPL_UAT_JDBC_DRIVER.trim().isEmpty() || SSPL_UAT_JDBC_DRIVER.contains("sqlserver")) {
			SSPL_UAT_JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
		}
		if (SSPL_UAT_DB_URL == null || SSPL_UAT_DB_URL.trim().isEmpty()) {
			SSPL_UAT_DB_URL = appConfig.getProperty("datasource.url", "jdbc:mysql://localhost:3307/synergycodegen?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
		}
		if (SSPL_UAT_USER == null || SSPL_UAT_USER.trim().isEmpty()) {
			SSPL_UAT_USER = appConfig.getProperty("datasource.username", "");
		}
		if (SSPL_UAT_PASS == null || SSPL_UAT_PASS.trim().isEmpty()) {
			SSPL_UAT_PASS = appConfig.getProperty("datasource.password", "");
		}

        JDBC_DRIVER = SSPL_UAT_JDBC_DRIVER;
        DB_URL = SSPL_UAT_DB_URL;
        USER = SSPL_UAT_USER;
        PASS = SSPL_UAT_PASS;

        SSPL_PROD_JDBC_DRIVER = appConfig.getProperty("SSPL_PROD_JDBC_DRIVER");
        SSPL_PROD_DB_URL = appConfig.getProperty("SSPL_PROD_DB_URL");
        SSPL_PROD_USER = appConfig.getProperty("SSPL_PROD_USER");
        SSPL_PROD_PASS = appConfig.getProperty("SSPL_PROD_PASS");

		/*
		 * =========================
		 * SSPL LIVE CONFIGURATION
		 * =========================
		 */

		SSPL_LIVE_JDBC_DRIVER = appConfig.getProperty("SSPL_LIVE_JDBC_DRIVER");
		SSPL_LIVE_DB_URL = appConfig.getProperty("SSPL_LIVE_DB_URL");
		SSPL_LIVE_USER = appConfig.getProperty("SSPL_LIVE_USER");
		SSPL_LIVE_PASS = appConfig.getProperty("SSPL_LIVE_PASS");

		if (SSPL_LIVE_JDBC_DRIVER == null || SSPL_LIVE_JDBC_DRIVER.trim().isEmpty() || SSPL_LIVE_JDBC_DRIVER.contains("sqlserver")) {
			SSPL_LIVE_JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
		}
		if (SSPL_LIVE_DB_URL == null || SSPL_LIVE_DB_URL.trim().isEmpty()) {
			SSPL_LIVE_DB_URL = appConfig.getProperty("datasource.url", "jdbc:mysql://localhost:3307/synergycodegen?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
		}
		if (SSPL_LIVE_USER == null || SSPL_LIVE_USER.trim().isEmpty()) {
			SSPL_LIVE_USER = appConfig.getProperty("datasource.username", "");
		}
		if (SSPL_LIVE_PASS == null || SSPL_LIVE_PASS.trim().isEmpty()) {
			SSPL_LIVE_PASS = appConfig.getProperty("datasource.password", "");
		}

		/*
		 * =========================
		 * LOG CONFIGURATION
		 * =========================
		 */

		LOG.info("========== DBUtil Configuration ==========");

		LOG.info("SSPL_UAT_JDBC_DRIVER ==> "
				+ SSPL_UAT_JDBC_DRIVER);

		LOG.info("SSPL_UAT_DB_URL ==> "
				+ SSPL_UAT_DB_URL);

		LOG.info("SSPL_UAT_USER ==> "
				+ SSPL_UAT_USER);

		LOG.info("SSPL_LIVE_JDBC_DRIVER ==> "
				+ SSPL_LIVE_JDBC_DRIVER);

		LOG.info("SSPL_LIVE_DB_URL ==> "
				+ SSPL_LIVE_DB_URL);

		LOG.info("SSPL_LIVE_USER ==> "
				+ SSPL_LIVE_USER);

		LOG.info("==========================================");
	}

	public static Connection getOISDBConnectionProd_Admin()
	{
		LOG.info("OIS:::2:");

		try
		{
			LOG.info("OIS_JDBC_DRIVER==>" + OIS_JDBC_DRIVER);

			Class.forName(OIS_JDBC_DRIVER);

			connection = DriverManager.getConnection(
					OIS_DB_URL,
					OIS_USER,
					OIS_PASS
			);

			return connection;
		}
		catch (Exception e)
		{
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	public static Connection getOISDBConnectionProd_CPUser()
	{
		LOG.info("OIS::::");

		try
		{
			LOG.info("OIS_DB_URL====>" + OIS_DB_URL_CP);

			Class.forName(OIS_JDBC_DRIVER_CP);

			connection = DriverManager.getConnection(
					OIS_DB_URL_CP,
					OIS_USER_CP,
					OIS_PASS_CP
			);

			return connection;
		}
		catch (Exception e)
		{
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	public static Connection getOISDBConnectionUAT()
	{
		LOG.info("OIS:3:::");

		try
		{
			Class.forName(JDBC_DRIVER);

			connection = DriverManager.getConnection(
					DB_URL,
					USER,
					PASS
			);

			return connection;
		}
		catch (Exception e)
		{
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	public static Connection getSSPL_PROD_Connection()
	{
		LOG.info("OIS::4::");

		try
		{
			LOG.info("SSPL_PROD_DB_URL====>"
					+ SSPL_PROD_DB_URL);

			Class.forName(SSPL_PROD_JDBC_DRIVER);

			connection = DriverManager.getConnection(
					SSPL_PROD_DB_URL,
					SSPL_PROD_USER,
					SSPL_PROD_PASS
			);

			return connection;
		}
		catch (Exception e)
		{
			LOG.info(e.getCause(), e);
			return null;
		}
	}

//	public static Connection getSSPL_LIVE_Connection()
//    {
//        try
//        {
//        	LOG.info("SSPL_LIVE_DB_URL====>"+SSPL_LIVE_DB_URL);
//			Class.forName(SSPL_LIVE_JDBC_DRIVER);
//			connection = DriverManager.getConnection(SSPL_LIVE_DB_URL, SSPL_LIVE_USER, SSPL_LIVE_PASS);
//			return connection;
//        }
//        catch (Exception e)
//        {
//            LOG.info(e.getCause(), e);
//            return null;
//        }
//    }
//	
//	public static Connection getSSPL_UAT_Connection()
//    {
//        try
//        {
//        	LOG.info("HNVK_UAT_DB_URL====>"+SSPL_UAT_DB_URL);
//			Class.forName(SSPL_UAT_JDBC_DRIVER);
//			connection = DriverManager.getConnection(SSPL_UAT_DB_URL, SSPL_UAT_USER, SSPL_UAT_PASS);
//			return connection;
//        }
//        catch (Exception e)
//        {
//            LOG.info(e.getCause(), e);
//            return null;
//        }
//    }

	public static Connection getSSPL_UAT_Connection() {

		try {

			LOG.info("SSPL_UAT_JDBC_DRIVER ==> "
					+ SSPL_UAT_JDBC_DRIVER);

			LOG.info("SSPL_UAT_DB_URL ==> "
					+ SSPL_UAT_DB_URL);

			if (SSPL_UAT_JDBC_DRIVER == null
					|| SSPL_UAT_JDBC_DRIVER.trim().isEmpty()) {

				LOG.error("SSPL_UAT_JDBC_DRIVER is NULL");

				return null;
			}

			if (SSPL_UAT_DB_URL == null
					|| SSPL_UAT_DB_URL.trim().isEmpty()) {

				LOG.error("SSPL_UAT_DB_URL is NULL");

				return null;
			}

			if (SSPL_UAT_USER == null
					|| SSPL_UAT_USER.trim().isEmpty()) {

				LOG.error("SSPL_UAT_USER is NULL");

				return null;
			}

			Class.forName(SSPL_UAT_JDBC_DRIVER);

			connection = DriverManager.getConnection(
					SSPL_UAT_DB_URL,
					SSPL_UAT_USER,
					SSPL_UAT_PASS
			);

			LOG.info("SSPL UAT DB Connection Established Successfully");

			return connection;

		} catch (Exception e) {

			LOG.info("Error connecting DN UAT DB", e);

			return null;
		}
	}

	public static Connection getSSPL_LIVE_Connection() {

		try {

			LOG.info("SSPL_LIVE_JDBC_DRIVER ==> "
					+ SSPL_LIVE_JDBC_DRIVER);

			LOG.info("SSPL_LIVE_DB_URL ==> "
					+ SSPL_LIVE_DB_URL);

			if (SSPL_LIVE_JDBC_DRIVER == null
					|| SSPL_LIVE_JDBC_DRIVER.trim().isEmpty()) {

				LOG.error("SSPL_LIVE_JDBC_DRIVER is NULL");

				return null;
			}

			if (SSPL_LIVE_DB_URL == null
					|| SSPL_LIVE_DB_URL.trim().isEmpty()) {

				LOG.error("SSPL_LIVE_DB_URL is NULL");

				return null;
			}

			if (SSPL_LIVE_USER == null
					|| SSPL_LIVE_USER.trim().isEmpty()) {

				LOG.error("SSPL_LIVE_USER is NULL");

				return null;
			}

			Class.forName(SSPL_LIVE_JDBC_DRIVER);

			connection = DriverManager.getConnection(
					SSPL_LIVE_DB_URL,
					SSPL_LIVE_USER,
					SSPL_LIVE_PASS
			);

			LOG.info("SSPL LIVE DB Connection Established Successfully");

			return connection;

		} catch (Exception e) {

			LOG.info("Error connecting DN LIVE DB", e);

			return null;
		}
	}

}
