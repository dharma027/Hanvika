package com.hanvika.hibernate.managers;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.transform.Transformers;
import org.hibernate.type.BigDecimalType;
import org.hibernate.type.IntegerType;
import org.hibernate.type.LongType;
import org.hibernate.type.StringType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import com.hanvika.dto.CompanyDetailsDTO;
import com.hanvika.dto.DropDownDTO;
import com.hanvika.dto.PrintDataDetailsSyncDTO;
import com.hanvika.dto.SeedReportDTO;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.utils.DBUtil;

@Repository
public class SQLQueryManager {
	private static final Log LOG = LogFactory.getLog(SQLQueryManager.class);

	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;
	@Autowired
	private Properties appConfig;

	@SuppressWarnings("unchecked")
	public List<String> getNamesByIds(String tableName, String ids) {
		return hibernateDao.findByNativeSql("select name from " + tableName + " where id in (" + ids + ")", "name");
	}

	public Long validateIdAndPassword(long id, String password) {
		String sql = "select id from USER_MASTER where ACTIVE = 1 and ID = " + id + " and PASSWORD = '" + password
				+ "' ";
		LOG.info("" + sql);
		Object obj = (Number) hibernateDao.getSession().createSQLQuery(sql.toString()).uniqueResult();

		if (obj != null)
			return ((BigInteger) obj).longValue();
		else
			return 0l;
	}

	@SuppressWarnings("unchecked")
	public List<DropDownDTO> getPlantsListByComapnyCode(String compCode) {
		try {
			String sql = "select distinct PLANT_ID as id,PLANT_NAME as name from CENTRAL_DB_COMPANY_DETAILS where active = 1 and COMPANY_ID = '"
					+ compCode + "'";
			LOG.info("Product_name ==> " + sql);
			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(DropDownDTO.class));
			sqlQuery.addScalar("id", StringType.INSTANCE);
			sqlQuery.addScalar("name", StringType.INSTANCE);
			return sqlQuery.list();

		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<DropDownDTO>();
		}
	}

	@SuppressWarnings("unchecked")
	public List<DropDownDTO> getLinesByComapnyCodePlantCode(String compCode, String plantCode) {
		try {
			String sql = "select distinct LINE_ID as id,LINE_NAME as name from CENTRAL_DB_COMPANY_DETAILS where active = 1 and COMPANY_ID = '"
					+ compCode + "' and PLANT_ID = '" + plantCode + "' ";
			LOG.info("Product_name ==> " + sql);
			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(DropDownDTO.class));
			sqlQuery.addScalar("id", StringType.INSTANCE);
			sqlQuery.addScalar("name", StringType.INSTANCE);
			return sqlQuery.list();

		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<DropDownDTO>();
		}
	}
	/*
	 * ============================================================================
	 * DB INDEX RECOMMENDATION (this is the main win - do this first):
	 *
	 * The inner subquery does:
	 *     SELECT UNIQUE_CODE_LOTS_ID, COUNT(*) 
	 *     FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER
	 *     WHERE USED = 1
	 *     GROUP BY UNIQUE_CODE_LOTS_ID
	 *
	 * Without a supporting index, this is a full table scan over
	 * CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER (usually the biggest table in this
	 * kind of schema - one row per generated code) followed by a sort/hash
	 * aggregation. Add this composite index:
	 *
	 *   CREATE INDEX idx_ucm_used_lotid
	 *     ON CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER (USED, UNIQUE_CODE_LOTS_ID);
	 *
	 * This lets the engine seek straight to USED = 1 and walk the index in
	 * UNIQUE_CODE_LOTS_ID order to produce the group counts WITHOUT touching the
	 * underlying table rows at all (index-only / covering scan) - this alone can
	 * turn a multi-second scan into a few milliseconds on large tables.
	 *
	 * Also make sure CENTRAL_DB_PRIMARY_UNIQUE_CODE_LOTS.ID is indexed (it
	 * usually already is, being the primary key) - the query below now orders by
	 * A.ID DESC instead of A.CREATED_ON DESC, so the PK index can be used
	 * directly and no separate filesort/Java re-sort is needed.
	 *
	 * LONGER TERM (if the master table is very large, e.g. tens of millions+
	 * rows, and even the covering index isn't fast enough): maintain a
	 * NO_OF_CODES_USED counter column directly on CENTRAL_DB_PRIMARY_UNIQUE_CODE_LOTS,
	 * incremented whenever a code is marked USED, so this endpoint never has to
	 * aggregate at read time at all. That's a schema/write-path change though,
	 * so only worth it if the index above still isn't enough.
	 * ============================================================================
	 */

	@SuppressWarnings("unchecked")
	public List<CompanyDetailsDTO> getGenerateCodesHeader(int offset, int pageSize) {

	    try {

	        String sql =
	                "SELECT A.ID id," +
	                " DATE_FORMAT(A.CREATED_ON,'%d %b %Y %h:%i %p') AS date," +
	                " A.CUSTOMER_CODE companyId," +
	                " A.CUSTOMER_NAME companyName," +
	                " A.LINE_NUMBER lineId," +
	                " A.LINE_NAME lineName," +
	                " A.PLANT_NUMBER plantId," +
	                " A.PLANT_NAME plantName," +
	                " A.YEAR year," +
	                " A.NO_OF_LOTS noOfLots," +
	                " A.NO_OF_CODES noOfCodes," +
	                " COALESCE(sub.cnt,0) noOfCodesUsed " +
	                "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_LOTS A " +
	                "LEFT JOIN (" +
	                "SELECT UNIQUE_CODE_LOTS_ID ulid, COUNT(*) cnt " +
	                "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER " +
	                "WHERE USED=1 " +
	                "GROUP BY UNIQUE_CODE_LOTS_ID" +
	                ") sub ON sub.ulid=A.ID " +
	                "ORDER BY A.ID DESC " +
	                "LIMIT :offset,:pageSize";

	        SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
	                .createSQLQuery(sql)
	                .setResultTransformer(
	                        Transformers.aliasToBean(CompanyDetailsDTO.class));

	        sqlQuery.addScalar("id", LongType.INSTANCE);
	        sqlQuery.addScalar("date", StringType.INSTANCE);
	        sqlQuery.addScalar("companyId", StringType.INSTANCE);
	        sqlQuery.addScalar("companyName", StringType.INSTANCE);
	        sqlQuery.addScalar("lineId", StringType.INSTANCE);
	        sqlQuery.addScalar("lineName", StringType.INSTANCE);
	        sqlQuery.addScalar("plantId", StringType.INSTANCE);
	        sqlQuery.addScalar("plantName", StringType.INSTANCE);
	        sqlQuery.addScalar("year", IntegerType.INSTANCE);
	        sqlQuery.addScalar("noOfLots", IntegerType.INSTANCE);
	        sqlQuery.addScalar("noOfCodes", IntegerType.INSTANCE);
	        sqlQuery.addScalar("noOfCodesUsed", IntegerType.INSTANCE);

	        sqlQuery.setParameter("offset", offset);
	        sqlQuery.setParameter("pageSize", pageSize);

	        return sqlQuery.list();

	    } catch (Exception e) {

	        LOG.info(e.getCause(), e);
	        return new ArrayList<>();
	    }
	}
	
	public Long getGenerateCodesHeaderCount() {

	    try {

	        String sql = "SELECT COUNT(*) FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_LOTS";

	        SQLQuery query = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql);

	        Number count = (Number) query.uniqueResult();

	        return count.longValue();

	    } catch (Exception e) {

	        LOG.info(e.getCause(), e);
	        return 0L;
	    }
	}
//	@SuppressWarnings("unchecked")
//	public List<CompanyDetailsDTO> getGenerateCodesHeader() {
//		try {
//			String sql = "select A.ID id,DATE_FORMAT(A.CREATED_ON,'%d %b %Y %h:%i %p') as date,A.CUSTOMER_CODE companyId,A.CUSTOMER_NAME companyName,A.LINE_NUMBER lineId,A.LINE_NAME lineName,\r\n"
//					+ "A.PLANT_NUMBER plantId,A.PLANT_NAME plantName,A.YEAR year,A.NO_OF_LOTS noOfLots,A.NO_OF_CODES noOfCodes,coalesce(sub.cnt,0) noOfCodesUsed\r\n"
//					+ "from CENTRAL_DB_PRIMARY_UNIQUE_CODE_LOTS A left join\r\n"
//					+ "(select UNIQUE_CODE_LOTS_ID as ulid,count(uid_code) as cnt from CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER where USED = 1 group by UNIQUE_CODE_LOTS_ID)\r\n"
//					+ "sub on sub.ulid = A.ID order by A.CREATED_ON desc";
//			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
//					.setResultTransformer(Transformers.aliasToBean(CompanyDetailsDTO.class));
//			sqlQuery.addScalar("id", LongType.INSTANCE);
//			sqlQuery.addScalar("date", StringType.INSTANCE);
//			sqlQuery.addScalar("companyId", StringType.INSTANCE);
//			sqlQuery.addScalar("companyName", StringType.INSTANCE);
//			sqlQuery.addScalar("lineId", StringType.INSTANCE);
//			sqlQuery.addScalar("lineName", StringType.INSTANCE);
//			sqlQuery.addScalar("plantId", StringType.INSTANCE);
//			sqlQuery.addScalar("plantName", StringType.INSTANCE);
//			sqlQuery.addScalar("year", IntegerType.INSTANCE);
//			sqlQuery.addScalar("noOfLots", IntegerType.INSTANCE);
//			sqlQuery.addScalar("noOfCodes", IntegerType.INSTANCE);
//			sqlQuery.addScalar("noOfCodesUsed", IntegerType.INSTANCE);
//			return sqlQuery.list();
//		} catch (Exception e) {
//			LOG.info(e.getCause(), e);
//			return null;
//		}
//	}

	@SuppressWarnings("unchecked")
	public List<CompanyDetailsDTO> getGenerateSecondaryCodesHeader() {
		try {
			String sql = "select A.ID id,DATE_FORMAT(A.CREATED_ON,'%d %b %Y %h:%i %p') as date,A.CUSTOMER_CODE companyId,A.CUSTOMER_NAME companyName,A.LINE_NUMBER lineId,A.LINE_NAME lineName,\r\n"
					+ "	A.PLANT_NUMBER plantId,A.PLANT_NAME plantName,A.YEAR year,A.NO_OF_LOTS noOfLots,A.NO_OF_CODES noOfCodes,coalesce(sub.cnt,0) noOfCodesUsed\r\n"
					+ "	from CENTRAL_DB_SECONDARY_UNIQUE_CODE_LOTS A left join\r\n"
					+ "	(select UNIQUE_CODE_LOTS_ID as ulid,count(uid_code) as cnt from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER where USED = 1 group by UNIQUE_CODE_LOTS_ID) \r\n"
					+ "	sub on sub.ulid = A.ID order by A.CREATED_ON desc";
			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(CompanyDetailsDTO.class));
			sqlQuery.addScalar("id", LongType.INSTANCE);
			sqlQuery.addScalar("date", StringType.INSTANCE);
			sqlQuery.addScalar("companyId", StringType.INSTANCE);
			sqlQuery.addScalar("companyName", StringType.INSTANCE);
			sqlQuery.addScalar("lineId", StringType.INSTANCE);
			sqlQuery.addScalar("lineName", StringType.INSTANCE);
			sqlQuery.addScalar("plantId", StringType.INSTANCE);
			sqlQuery.addScalar("plantName", StringType.INSTANCE);
			sqlQuery.addScalar("year", IntegerType.INSTANCE);
			sqlQuery.addScalar("noOfLots", IntegerType.INSTANCE);
			sqlQuery.addScalar("noOfCodes", IntegerType.INSTANCE);
			sqlQuery.addScalar("noOfCodesUsed", IntegerType.INSTANCE);
			return sqlQuery.list();
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public List<PrintDataDetailsSyncDTO> generateCentralDBProductionDataReport1(Session session) {

		try {
			String sql = "select  UID_CODE as uidCode,PLANT_CODE as plantCode,CROP_NAME as cropName,VARIETY as variety,\r\n"
					+ "                  LOT_NUMBER as lotNumber,\r\n"
					+ "                  format(CAST(MANUFACTURE_DATE as date),'dd-MM-yyyy') as packedOn,\r\n"
					+ "                  format(CAST(EXPIRY_DATE as date),'dd-MM-yyyy')  as validUpto,MRP as mrp,\r\n"
					+ "                  MATERIAL_SUFFIX as materialSuffix, PACK_SIZE as netWeight,BATCH_NUMBER as batchNumber,':' as delimiter,\r\n"
					+ "                  LINE_CODE as lineCode,\r\n"
					+ "                  format(CAST(PRINTED_ON as date),'dd-MM-yyyy') as dateOfTest,TREATMENT as treatment,SERIAL_NUMBER as serialNo\r\n"
					+ "                  from [dbo].[CENTRAL_DB_PRIMARY_PRODUCTION_DATA] where PLANT_CODE = 'P1' and LINE_CODE = 'L1'\r\n"
					+ "                  and CREATED_ON <= '2022-08-23 23:59:59.999'\r\n" + "                  ;  ";

			LOG.info("PrimaryPrintingReportData==>" + sql);
			SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(PrintDataDetailsSyncDTO.class));

			sqlQuery.addScalar("uidCode", StringType.INSTANCE);
			sqlQuery.addScalar("plantCode", StringType.INSTANCE);
			sqlQuery.addScalar("cropName", StringType.INSTANCE);
			sqlQuery.addScalar("variety", StringType.INSTANCE);
			sqlQuery.addScalar("lotNumber", StringType.INSTANCE);
			sqlQuery.addScalar("packedOn", StringType.INSTANCE);
			sqlQuery.addScalar("validUpto", StringType.INSTANCE);
			sqlQuery.addScalar("mrp", BigDecimalType.INSTANCE);
			sqlQuery.addScalar("materialSuffix", StringType.INSTANCE);
			sqlQuery.addScalar("netWeight", BigDecimalType.INSTANCE);
			sqlQuery.addScalar("batchNumber", StringType.INSTANCE);
			sqlQuery.addScalar("delimiter", StringType.INSTANCE);
			sqlQuery.addScalar("lineCode", StringType.INSTANCE);
			sqlQuery.addScalar("dateOfTest", StringType.INSTANCE);
			sqlQuery.addScalar("treatment", StringType.INSTANCE);
			sqlQuery.addScalar("serialNo", LongType.INSTANCE);

			return sqlQuery.list();
		} catch (Exception e) {

			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<PrintDataDetailsSyncDTO>();
		}
	}

	@SuppressWarnings("unchecked")
	public List<PrintDataDetailsSyncDTO> generateCentralDBProductionDataReport(Session session, String plantCode,
			String lineCode, String curDate) {

		try {
			String sql = "select A.UID_CODE as uidCode,A.PLANT_CODE as plantCode,A.CROP_NAME as cropName,A.VARIETY as variety,A.LOT_NUMBER as lotNumber,\r\n"
					+ "format(CAST(A.MANUFACTURE_DATE as date),'dd-MM-yyyy') as packedOn,\r\n"
					+ "format(CAST(A.EXPIRY_DATE as date),'dd-MM-yyyy')  as validUpto,A.MRP as mrp,\r\n"
					+ "A.MATERIAL_SUFFIX as materialSuffix, A.PACK_SIZE as netWeight,A.BATCH_NUMBER as batchNumber,':' as delimiter,\r\n"
					+ "CONCAT('LINE-',SUBSTRING(A.LINE_CODE,2,LEN(A.LINE_CODE))) as line_no,\r\n"
					+ "format(CAST(A.PRINTED_ON as date),'dd-MM-yyyy') as dateOfTest,A.TREATMENT as treatment,A.SERIAL_NUMBER as serialNo\r\n"
					+ "from [dbo].[CENTRAL_DB_PRIMARY_PRODUCTION_DATA] A\r\n"
					+ "join [dbo].[CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER] B on B.UID_CODE=A.UID_CODE\r\n"
					+ "where A.PLANT_CODE='" + plantCode + "' and A.LINE_CODE ='" + lineCode
					+ "' and B.UID_BY='ACVISS' AND \r\n" + "A.CREATED_ON >= '" + curDate
					+ " 00:00:00.000'  and A.CREATED_ON <= '" + curDate + " 23:59:59.999' order by A.SERIAL_NUMBER asc";

			LOG.info("generateCentralDBProductionDataReport_SQL==>" + sql);
			SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(PrintDataDetailsSyncDTO.class));

			sqlQuery.addScalar("uidCode", StringType.INSTANCE);
			sqlQuery.addScalar("plantCode", StringType.INSTANCE);
			sqlQuery.addScalar("cropName", StringType.INSTANCE);
			sqlQuery.addScalar("variety", StringType.INSTANCE);
			sqlQuery.addScalar("lotNumber", StringType.INSTANCE);
			sqlQuery.addScalar("packedOn", StringType.INSTANCE);
			sqlQuery.addScalar("validUpto", StringType.INSTANCE);
			sqlQuery.addScalar("mrp", BigDecimalType.INSTANCE);
			sqlQuery.addScalar("materialSuffix", StringType.INSTANCE);
			sqlQuery.addScalar("netWeight", BigDecimalType.INSTANCE);
			sqlQuery.addScalar("batchNumber", StringType.INSTANCE);
			sqlQuery.addScalar("delimiter", StringType.INSTANCE);
			sqlQuery.addScalar("line_no", StringType.INSTANCE);
			sqlQuery.addScalar("dateOfTest", StringType.INSTANCE);
			sqlQuery.addScalar("treatment", StringType.INSTANCE);
			sqlQuery.addScalar("serialNo", LongType.INSTANCE);

			return sqlQuery.list();
		} catch (Exception e) {

			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<PrintDataDetailsSyncDTO>();
		}
	}

	@SuppressWarnings("unchecked")
	public List<PrintDataDetailsSyncDTO> getPlantDetailsByPlantCodeAndLineCode(Session session) {
		try {
			String sql = "select distinct PLANT_CODE as plantCode,LINE_CODE as lineCode from [CENTRAL_DB_PRIMARY_PRODUCTION_DATA]";
			LOG.info("getPlantDetailsByCompanyId==>" + sql);
			SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(PrintDataDetailsSyncDTO.class));
			sqlQuery.addScalar("plantCode", StringType.INSTANCE);
			sqlQuery.addScalar("lineCode", StringType.INSTANCE);
			return sqlQuery.list();
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public List<PrintDataDetailsSyncDTO> getSerialNumbers(Session session, String plantCode, String lineCode,
			String curDate) {

		try {
			String sql = "select min(SERIAL_NUMBER) as minSerialNo,max(SERIAL_NUMBER) as maxSerialNo from [dbo].[CENTRAL_DB_PRIMARY_PRODUCTION_DATA] \r\n"
					+ "where PLANT_CODE = '" + plantCode + "' and LINE_CODE = '" + lineCode + "'"
					+ " and CREATED_ON >= '" + curDate + " 00:00:00.000'  and CREATED_ON <='" + curDate
					+ " 23:59:59.999'";

			LOG.info("getMinMaxSerialNumbers==>" + sql);
			SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(PrintDataDetailsSyncDTO.class));
			sqlQuery.addScalar("minSerialNo", LongType.INSTANCE);
			sqlQuery.addScalar("maxSerialNo", LongType.INSTANCE);
			return sqlQuery.list();
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	public String insertQRCodeScanData(String sql) {
		Connection connection = null;
		try {
			if ("LIVE".equalsIgnoreCase(appConfig.getProperty("SERVER_TYPE_FOR_QUERY_EXECUTION"))) {
				connection = DBUtil.getOISDBConnectionProd_CPUser();
			} else {
				connection = DBUtil.getOISDBConnectionUAT();
			}

			LOG.info("insertQRCodeScanData_Query====> " + sql);
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.executeUpdate();
			return "Success";
		} catch (Exception e) {
			LOG.info("insertQRCodeScanData ==> " + e.getStackTrace(), e);
			return "Failure";
		}

	}

//	public long getRecordCountByRandomNumber_old(String randomNumber) {
//		String hql = " select count(*) from RANDOM_NUMBER_MASTER where RANDOM_NUMBER='" + randomNumber + "' ";
//		return ((Number) hibernateDao.getSession().createSQLQuery(hql.toString()).uniqueResult()).longValue();
//	}

	public long getRecordCountByRandomNumber(String randomNumber) {
		long cnt = 0l;
		Connection connection = null;
		try {
			if ("LIVE".equalsIgnoreCase(appConfig.getProperty("SERVER_TYPE_FOR_QUERY_EXECUTION"))) {
				connection = DBUtil.getOISDBConnectionProd_CPUser();
			} else {
				connection = DBUtil.getOISDBConnectionUAT();
			}
			String sql = "select count(*) from RANDOM_NUMBER_MASTER where RANDOM_NUMBER='" + randomNumber + "' ";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			ResultSet resultSet = preparedStatement.executeQuery();
			if (resultSet.next()) {
				cnt = resultSet.getLong(1);
			}
		} catch (Exception e) {
			LOG.info("getRecordCountByRandomNumber ==> " + e.getStackTrace(), e);
			return 0L;
		} finally {
			try {
				if (connection != null) {
					connection.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return cnt;
	}

//	public String insertGeneratedRandomNumber(String query) {
//		Connection connection = null;
//		if ("LIVE".equalsIgnoreCase(appConfig.getProperty("SERVER_TYPE_FOR_QUERY_EXECUTION"))) {
//			// connection = DBUtil.getSSPL_PROD_Connection();
//			connection = DBUtil.getSSPL_LIVE_Connection();
//		} else {
//			connection = DBUtil.getSSPL_UAT_Connection();
//		}
//		try {
//			LOG.info("insert'14'digitRandomNumber Query ==> " + query);
//			PreparedStatement preparedStatement = connection.prepareStatement(query);
//			preparedStatement.executeUpdate();
//			return "Success";
//		} catch (Exception e) {
//			LOG.info(e.getStackTrace(), e);
//			return "Failure";
//		} finally {
//			try {
//				connection.close();
//				LOG.info("Connection Closed");
//			} catch (Exception e2) {
//				LOG.info(e2.getStackTrace(), e2);
//			}
//		}
//
//	}
	public String insertGeneratedRandomNumber(String query) {

	    Connection connection = null;
	    PreparedStatement preparedStatement = null;

	    try {

	        if ("LIVE".equalsIgnoreCase(
	                appConfig.getProperty("SERVER_TYPE_FOR_QUERY_EXECUTION"))) {

	            connection = DBUtil.getSSPL_LIVE_Connection();

	        } else {

	            connection = DBUtil.getSSPL_UAT_Connection();
	        }

	        LOG.info("insert'24'digitRandomNumber Query ==> " + query);

	        preparedStatement = connection.prepareStatement(query);

	        int result = preparedStatement.executeUpdate();

	        return result > 0 ? "Success" : "Failure";

	    } catch (Exception e) {

	        LOG.info("Error inserting random number", e);

	        return "Failure";

	    } finally {

	        if (preparedStatement != null) {
	            try {
	                preparedStatement.close();
	            } catch (Exception e) {
	                LOG.info("Error closing PreparedStatement", e);
	            }
	        }

	        if (connection != null) {
	            try {
	                connection.close();
	                LOG.info("Connection Closed");
	            } catch (Exception e) {
	                LOG.info("Error closing Connection", e);
	            }
	        }
	    }
	}
	@SuppressWarnings("unchecked")
	public List<SeedReportDTO> getTotalSeedCodes(String primarySec, String mastertable, String prodTable,
			Session session) {
		String seedSchema = "";
		if ("UAT".equalsIgnoreCase(appConfig.getProperty("SERVER_TYPE_FOR_QUERY_EXECUTION"))) {
			seedSchema = "OperatorInterface..";
		} else {
			seedSchema = "oi_codes_seeds..";
		}
		String sql = " select 'SEED' AS cpSeed,'" + primarySec
				+ "' AS primaryOrSecondary,count(*) as generatedCodes,(SELECT count(*) from " + seedSchema + prodTable
				+ ") AS syncedCodes \r\n" + "from " + seedSchema + mastertable + " ";

		LOG.info("\r\n\n getTotalSeedCodes---------->" + sql);
		SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
				.setResultTransformer(Transformers.aliasToBean(SeedReportDTO.class));
		sqlQuery.addScalar("cpSeed", StringType.INSTANCE);
		sqlQuery.addScalar("primaryOrSecondary", StringType.INSTANCE);
		sqlQuery.addScalar("generatedCodes", LongType.INSTANCE);
		sqlQuery.addScalar("syncedCodes", LongType.INSTANCE);
		return sqlQuery.list();
	}

	@SuppressWarnings("unchecked")
	public List<SeedReportDTO> getYearWiseSeedCodes(String primarySec, String mastertable, String prodTable,
			Session session) {
		String seedSchema = "";
		if ("UAT".equalsIgnoreCase(appConfig.getProperty("SERVER_TYPE_FOR_QUERY_EXECUTION"))) {
			seedSchema = "OperatorInterface..";
		} else {
			seedSchema = "oi_codes_seeds..";
		}
		String sql = "  select'SEED' AS cpSeed,'" + primarySec
				+ "' AS primaryOrSecondary,a.codesYear,ISNULL(sum(a.generatedCodes),0) as generatedCodes,ISNULL(sum(b.syncedCodes),0) as syncedCodes from (\r\n"
				+ "(select Year as codesYear,count(*) as generatedCodes from " + seedSchema + mastertable
				+ " group by YEAR) a\r\n" + "left join\r\n"
				+ "(select CODES_YEAR as codesYear,count(*) as syncedCodes from " + seedSchema + prodTable
				+ " group by CODES_YEAR) b \r\n"
				+ "on a.codesYear=b.codesYear) group by a.codesYear order by a.codesYear desc ";

		LOG.info("\r\n\n getYearWiseSeedCodes---------->" + sql);
		SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
				.setResultTransformer(Transformers.aliasToBean(SeedReportDTO.class));
		sqlQuery.addScalar("cpSeed", StringType.INSTANCE);
		sqlQuery.addScalar("primaryOrSecondary", StringType.INSTANCE);
		sqlQuery.addScalar("codesYear", IntegerType.INSTANCE);
		sqlQuery.addScalar("generatedCodes", LongType.INSTANCE);
		sqlQuery.addScalar("syncedCodes", LongType.INSTANCE);
		return sqlQuery.list();
	}

	@SuppressWarnings("unchecked")
	public List<SeedReportDTO> getPlantWiseSeedCodes(String primarySec, String mastertable, String prodTable,
			Session session) {
		String seedSchema = "";
		if ("UAT".equalsIgnoreCase(appConfig.getProperty("SERVER_TYPE_FOR_QUERY_EXECUTION"))) {
			seedSchema = "OperatorInterface..";
		} else {
			seedSchema = "oi_codes_seeds..";
		}
		String sql = "  select 'SEED' AS cpSeed,'" + primarySec
				+ "' AS primaryOrSecondary,a.codesYear,c.PLANT_NAME as plantName,a.plantNumber,ISNULL(sum(a.generatedCodes),0) as generatedCodes,ISNULL(sum(b.syncedCodes),0) as syncedCodes from (\r\n"
				+ "(select Year as codesYear,PLANT_NUMBER as plantNumber,count(*) as generatedCodes \r\n" + "from "
				+ seedSchema + mastertable + " group by YEAR,PLANT_NUMBER) a\r\n" + "left join\r\n"
				+ "(select CODES_YEAR as codesYear,PLANT_CODE as plantNumber,count(*) as syncedCodes \r\n" + "from "
				+ seedSchema + prodTable + " group by CODES_YEAR,PLANT_CODE) b \r\n"
				+ "on (a.codesYear=b.codesYear and a.plantNumber=b.plantNumber)) \r\n"
				+ "join (select distinct PLANT_ID,PLANT_NAME from " + seedSchema
				+ "CENTRAL_DB_COMPANY_DETAILS WHERE ACTIVE=1) c on c.PLANT_ID=a.plantNumber \r\n"
				+ "group by a.codesYear,c.PLANT_NAME,a.plantNumber order by a.codesYear desc,a.plantNumber asc ";
		LOG.info("\r\n\n getPlantWiseSeedCodes---------->" + sql);
		SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
				.setResultTransformer(Transformers.aliasToBean(SeedReportDTO.class));
		sqlQuery.addScalar("cpSeed", StringType.INSTANCE);
		sqlQuery.addScalar("primaryOrSecondary", StringType.INSTANCE);
		sqlQuery.addScalar("codesYear", IntegerType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		sqlQuery.addScalar("plantNumber", StringType.INSTANCE);
		sqlQuery.addScalar("generatedCodes", LongType.INSTANCE);
		sqlQuery.addScalar("syncedCodes", LongType.INSTANCE);
		return sqlQuery.list();

	}

	@SuppressWarnings("unchecked")
	public List<SeedReportDTO> getLineWiseSeedCodes(String primarySec, String mastertable, String prodTable,
			Session session) {
		String seedSchema = "";
		if ("UAT".equalsIgnoreCase(appConfig.getProperty("SERVER_TYPE_FOR_QUERY_EXECUTION"))) {
			seedSchema = "OperatorInterface..";
		} else {
			seedSchema = "oi_codes_seeds..";
		}
		String sql = " select 'SEED' AS cpSeed,'" + primarySec
				+ "' AS primaryOrSecondary,a.codesYear,c.PLANT_NAME as plantName,a.plantNumber,c.LINE_NAME as lineName,a.lineNumber,ISNULL(sum(a.generatedCodes),0) as generatedCodes,ISNULL(sum(b.syncedCodes),0) as syncedCodes from (\r\n"
				+ "(select Year as codesYear,PLANT_NUMBER as plantNumber,LINE_NUMBER as lineNumber,count(*) as generatedCodes \r\n"
				+ "from " + seedSchema + mastertable + " group by YEAR,PLANT_NUMBER,LINE_NUMBER) a\r\n"
				+ "left join\r\n"
				+ "(select CODES_YEAR as codesYear,PLANT_CODE as plantNumber,LINE_CODE as lineNumber,count(*) as syncedCodes \r\n"
				+ "from " + seedSchema + prodTable + " group by CODES_YEAR,PLANT_CODE,LINE_CODE) b \r\n"
				+ "on (a.codesYear=b.codesYear and a.plantNumber=b.plantNumber and a.lineNumber=b.lineNumber)) \r\n"
				+ "join (select distinct PLANT_ID,PLANT_NAME,LINE_ID,LINE_NAME from " + seedSchema
				+ "CENTRAL_DB_COMPANY_DETAILS WHERE ACTIVE=1) c on (c.PLANT_ID=a.plantNumber and c.LINE_ID=a.lineNumber) \r\n"
				+ "group by a.codesYear,c.PLANT_NAME,a.plantNumber,c.LINE_NAME,a.lineNumber order by a.codesYear desc,a.plantNumber,a.lineNumber asc  ";
		LOG.info("\r\n\n getLineWiseSeedCodes---------->" + sql);
		SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
				.setResultTransformer(Transformers.aliasToBean(SeedReportDTO.class));
		sqlQuery.addScalar("cpSeed", StringType.INSTANCE);
		sqlQuery.addScalar("primaryOrSecondary", StringType.INSTANCE);
		sqlQuery.addScalar("codesYear", IntegerType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		sqlQuery.addScalar("plantNumber", StringType.INSTANCE);
		sqlQuery.addScalar("lineName", StringType.INSTANCE);
		sqlQuery.addScalar("lineNumber", StringType.INSTANCE);
		sqlQuery.addScalar("generatedCodes", LongType.INSTANCE);
		sqlQuery.addScalar("syncedCodes", LongType.INSTANCE);
		return sqlQuery.list();

	}

	public long getRecordCountByRandomNumberMaster(String randomNumber) {
		long cnt = 0L;
		try {
			// Use a native SQL query to get the count
			String sql = "SELECT COUNT(*) FROM RANDOM_NUMBER_MASTER WHERE RANDOM_NUMBER = :randomNumber";
			SQLQuery query = hibernateDao.getSession().createSQLQuery(sql);
			query.setParameter("randomNumber", randomNumber);

			// Execute the query and get the result
			cnt = ((Number) query.uniqueResult()).longValue();
		} catch (Exception e) {
			LOG.error("Error in getRecordCountByRandomNumber: ", e);
			return 0L;
		}
		return cnt;
	}
	public long getRecordCountByRandomNumber_old(String randomNumber) {
	    String hql = " select count(*) from RANDOM_NUMBER_MASTER where RANDOM_NUMBER='" 
	            + randomNumber + "' ";

	    return ((Number) hibernateDao.getSession()
	            .createSQLQuery(hql.toString())
	            .uniqueResult())
	            .longValue();
	}
	
	public long getRecordCountByRandomNumber_oldNew(String randomNumber) {

	    String hql =
	            "SELECT COUNT(*) "
	            + "FROM RANDOM_NUMBER_MASTER "
	            + "WHERE RANDOM_NUMBER='"
	            + randomNumber
	            + "'";

	    return ((Number) hibernateDao
	            .getSession()
	            .createSQLQuery(hql)
	            .uniqueResult())
	            .longValue();
	}
}
