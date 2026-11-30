package com.hanvika.web.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.hibernate.SQLQuery;
import org.hibernate.ScrollMode;
import org.hibernate.ScrollableResults;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StringType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hanvika.dto.DashBoardDTO;
import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.CentralDB_UniqueCodeMaster;
import com.hanvika.web.manager.DashBoardManager;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
@Repository
public class DashBoardManager extends GenericManager<CentralDB_UniqueCodeMaster, Long> {

	private final Log LOG = LogFactory.getLog(DashBoardManager.class);

	public DashBoardManager() {
		super(CentralDB_UniqueCodeMaster.class);
	}

	@Autowired
	private HibernateDao hibernateDao;


	//Primary Codes
//	@SuppressWarnings("unchecked")
//	public List<DashBoardDTO> getDashboardForPrimaryPrintedCodes() {
////	    String sql = "SELECT cm.line_number AS line, " +
////	                 "COUNT(*) AS generatedCodes, " +
////	                 "SUM(CASE WHEN cm.active = 1 AND cm.used = 1 THEN 1 ELSE 0 END) AS usedCodes, " +
////	                 "SUM(CASE WHEN cm.active = 1 AND cm.used = 0 THEN 1 ELSE 0 END) AS inActiveCodes, " +
////	                 "SUM(CASE WHEN pd.active = 1 AND pd.status = 'Printed' THEN 1 ELSE 0 END) AS printedCodes " +
////	                 "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER cm " +
////	                 "LEFT JOIN Central_DB_PRODUCTION_DATA pd " +
////	                 "ON cm.line_number COLLATE utf8mb3_general_ci = pd.line_code COLLATE utf8mb3_general_ci " +
////	                 "GROUP BY cm.line_number " +
////	                 "ORDER BY CAST(SUBSTRING(cm.line_number,2) AS UNSIGNED)";
//		String sql = "SELECT cm.LINE_NUMBER AS line,COUNT(*) AS generatedCodes,\r\n" + 
//				"SUM(CASE WHEN cm.USED = 1 THEN 1 ELSE 0 END) AS usedCodes,\r\n" + 
//				"SUM(CASE WHEN cm.USED = 0 OR cm.USED IS NULL THEN 1 ELSE 0 END) AS unusedCount,\r\n" + 
//				"SUM(CASE WHEN cm.ACTIVE = 0 THEN 1 ELSE 0 END) AS inActiveCodes,\r\n" + 
//				"COALESCE(pd.printedCodes, 0) AS printedCodes\r\n" + 
//				"FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER cm\r\n" + 
//				"LEFT JOIN (SELECT LINE_CODE,COUNT(*) AS printedCodes\r\n" + 
//				"FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE ACTIVE = 1 AND STATUS = 'Printed' \r\n" + 
//				"GROUP BY LINE_CODE) pd ON cm.LINE_NUMBER COLLATE utf8mb3_general_ci = pd.LINE_CODE COLLATE utf8mb3_general_ci\r\n" + 
//				"GROUP BY cm.LINE_NUMBER, pd.printedCodes\r\n" + 
//				"ORDER BY CAST(SUBSTRING(cm.LINE_NUMBER, 2) AS UNSIGNED)";
//	    LOG.info("getDashboardForPrimaryPrintedCodes:::" + sql);
//
//	    SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
//	        .createSQLQuery(sql)
//	        .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
//
//	    sqlQuery.addScalar("line", StringType.INSTANCE);
//	    sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("inActiveCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("unusedCount", StringType.INSTANCE);
//	    
//	    return sqlQuery.list();
//	} 
	
//	@SuppressWarnings("unchecked")
//	public List<DashBoardDTO> getDashboardForPrimaryPrintedCodesByYear(String year) {
////	    String sql = "SELECT cm.line_number AS line, " +
////	                 "COUNT(*) AS generatedCodes, " +
////	                 "SUM(CASE WHEN cm.active = 1 AND cm.used = 1 THEN 1 ELSE 0 END) AS usedCodes, " +
////	                 "SUM(CASE WHEN cm.active = 1 AND cm.used = 0 THEN 1 ELSE 0 END) AS inActiveCodes, " +
////	                 "SUM(CASE WHEN pd.active = 1 AND pd.status = 'Printed' THEN 1 ELSE 0 END) AS printedCodes " +
////	                 "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER cm " +
////	                 "LEFT JOIN Central_DB_PRODUCTION_DATA pd " +
////	                 "ON cm.line_number COLLATE utf8mb3_general_ci = pd.line_code COLLATE utf8mb3_general_ci " +
////	                 "AND pd.codes_year = :year " +
////	                 "WHERE cm.year = :year " +
////	                 "GROUP BY cm.line_number " +
////	                 "ORDER BY CAST(SUBSTRING(cm.line_number,2) AS UNSIGNED)";
//	    
//		String sql =
//			    "SELECT cm.LINE_NUMBER AS line, " +
//			    "COUNT(*) AS generatedCodes, " +
//			    "SUM(CASE WHEN cm.USED = 1 THEN 1 ELSE 0 END) AS usedCodes, " +
//			    "SUM(CASE WHEN cm.USED = 0 OR cm.USED IS NULL THEN 1 ELSE 0 END) AS unusedCount, " +
//			    "SUM(CASE WHEN cm.ACTIVE = 0 THEN 1 ELSE 0 END) AS inActiveCodes, " +
//			    "COALESCE(pd.printedCodes, 0) AS printedCodes " +
//			    "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER cm " +
//			    "LEFT JOIN ( " +
//			    "   SELECT LINE_CODE, COUNT(*) AS printedCodes " +
//			    "   FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
//			    "   WHERE ACTIVE = 1 " +
//			    "     AND STATUS = 'Printed' " +
//			    "     AND CODES_YEAR = :year " +
//			    "   GROUP BY LINE_CODE " +
//			    ") pd " +
//			    "ON cm.LINE_NUMBER COLLATE utf8mb3_general_ci = " +
//			    "   pd.LINE_CODE COLLATE utf8mb3_general_ci " +
//			    "WHERE cm.YEAR = :year " +
//			    "GROUP BY cm.LINE_NUMBER, pd.printedCodes " +
//			    "ORDER BY CAST(SUBSTRING(cm.LINE_NUMBER, 2) AS UNSIGNED)";
//
//	    LOG.info("getDashboardForPrimaryPrintedCodesByYear:::" + sql);
//
//	    SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
//	        .createSQLQuery(sql)
//	        .setParameter("year", year)
//	        .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
//	    sqlQuery.addScalar("line", StringType.INSTANCE);
//	    sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("inActiveCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("unusedCount", StringType.INSTANCE);
//	    return sqlQuery.list();
//	}
//	
//	@SuppressWarnings("unchecked")
//	public List<DashBoardDTO> getDashboardForPrimaryPrintedCodes() {
//
//	    String sql =
//	            "SELECT cm.LINE_NUMBER AS line, " +
//	            "COUNT(*) AS generatedCodes, " +
//	            "SUM(CASE WHEN cm.USED = 1 THEN 1 ELSE 0 END) AS usedCodes, " +
//	            "MAX(COALESCE(pd.printedCodes, 0)) AS printedCodes, " +
//	            "(SUM(CASE WHEN cm.USED = 1 THEN 1 ELSE 0 END) - MAX(COALESCE(pd.printedCodes, 0))) AS pendingPrintCodes, " +
//	            "SUM(CASE WHEN cm.USED = 0 OR cm.USED IS NULL THEN 1 ELSE 0 END) AS unUsedCodes, " +
//	            "SUM(CASE WHEN cm.ACTIVE = 0 THEN 1 ELSE 0 END) AS inactiveCodes " +
//	            "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER cm " +
//	            "LEFT JOIN ( " +
//	            "   SELECT LINE_CODE, COUNT(*) AS printedCodes " +
//	            "   FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
//	            "   WHERE ACTIVE = 1 " +
//	            "     AND STATUS = 'Printed' " +
//	            "   GROUP BY LINE_CODE " +
//	            ") pd ON cm.LINE_NUMBER = pd.LINE_CODE " +
//	            "GROUP BY cm.LINE_NUMBER " +
//	            "ORDER BY CAST(SUBSTRING(cm.LINE_NUMBER, 2) AS UNSIGNED)";
//
//	    LOG.info("getDashboardForPrimaryPrintedCodes ::: " + sql);
//
//	    SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
//	            .createSQLQuery(sql)
//	            .setReadOnly(true)
//	            .setCacheable(true)
//	            .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
//
//	    sqlQuery.addScalar("line", StringType.INSTANCE);
//	    sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("pendingPrintCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("unUsedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("inactiveCodes", StringType.INSTANCE);
//
//	    return sqlQuery.list();
//	}
//	
//	@SuppressWarnings("unchecked")
//	public List<DashBoardDTO> getDashboardForPrimaryPrintedCodesByYear(String year) {
//
//	    String sql =
//	            "SELECT cm.LINE_NUMBER AS line, " +
//	            "COUNT(*) AS generatedCodes, " +
//	            "SUM(CASE WHEN cm.USED = 1 THEN 1 ELSE 0 END) AS usedCodes, " +
//	            "MAX(COALESCE(pd.printedCodes, 0)) AS printedCodes, " +
//	            "(SUM(CASE WHEN cm.USED = 1 THEN 1 ELSE 0 END) - MAX(COALESCE(pd.printedCodes, 0))) AS pendingPrintCodes, " +
//	            "SUM(CASE WHEN cm.USED = 0 OR cm.USED IS NULL THEN 1 ELSE 0 END) AS unUsedCodes, " +
//	            "SUM(CASE WHEN cm.ACTIVE = 0 THEN 1 ELSE 0 END) AS inactiveCodes " +
//	            "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER cm " +
//	            "LEFT JOIN ( " +
//	            "   SELECT LINE_CODE, COUNT(*) AS printedCodes " +
//	            "   FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
//	            "   WHERE ACTIVE = 1 " +
//	            "     AND STATUS = 'Printed' " +
//	            "     AND CODES_YEAR = :year " +
//	            "   GROUP BY LINE_CODE " +
//	            ") pd ON cm.LINE_NUMBER = pd.LINE_CODE " +
//	            "WHERE cm.YEAR = :year " +
//	            "GROUP BY cm.LINE_NUMBER " +
//	            "ORDER BY CAST(SUBSTRING(cm.LINE_NUMBER, 2) AS UNSIGNED)";
//
//	    LOG.info("getDashboardForPrimaryPrintedCodesByYear ::: " + sql);
//
//	    SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
//	            .createSQLQuery(sql)
//	            .setParameter("year", Integer.parseInt(year))
//	            .setReadOnly(true)
//	            .setCacheable(true)
//	            .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
//
//	    sqlQuery.addScalar("line", StringType.INSTANCE);
//	    sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("pendingPrintCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("unUsedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("inactiveCodes", StringType.INSTANCE);
//
//	    return sqlQuery.list();
//	}
	//Secondary Codes
	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getDashboardForSecondaryPrintedCodes(Integer year) {
	    boolean filterByYear = (year != null);

	    String sql =
	            "SELECT " +
	            "cm.LINE_NUMBER AS line, " +
	            "COUNT(1) AS generatedCodes, " +
	            "SUM(cm.USED = 1) AS usedCodes, " +
	            "COALESCE(pd.printedCodes, 0) AS printedCodes, " +
	            "(SUM(cm.USED = 1) - COALESCE(pd.printedCodes, 0)) AS pendingPrintCodes, " +
	            "SUM(cm.USED = 0 OR cm.USED IS NULL) AS unUsedCodes, " +
	            "SUM(cm.ACTIVE = 0) AS inactiveCodes " +
	            "FROM CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER cm " +
	            "LEFT JOIN ( " +
	            "   SELECT LINE_CODE, COUNT(1) AS printedCodes " +
	            "   FROM CENTRAL_DB_SECONDARY_PRODUCTION_DATA " +
	            "   WHERE ACTIVE = 1 AND STATUS = 'Printed' " +
	            (filterByYear ? "     AND CODES_YEAR = :year " : "") +
	            "   GROUP BY LINE_CODE " +
	            ") pd ON cm.LINE_NUMBER = pd.LINE_CODE " +
	            (filterByYear ? "WHERE cm.YEAR = :year " : "") +
	            "GROUP BY cm.LINE_NUMBER, pd.printedCodes " +
	            "ORDER BY cm.LINE_NUMBER";

	    LOG.info("getDashboardForSecondaryPrintedCodes ::: year=" + year);

	    SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
	            .createSQLQuery(sql)
	            .setReadOnly(true)
	            .setCacheable(true)
	            .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));

	    if (filterByYear) {
	        sqlQuery.setParameter("year", year);
	    }

	    sqlQuery.addScalar("line", StringType.INSTANCE);
	    sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("pendingPrintCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("unUsedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("inactiveCodes", StringType.INSTANCE);

	    return sqlQuery.list();
	}

	public List<DashBoardDTO> getDashboardForSecondaryPrintedCodes() {
	    return getDashboardForSecondaryPrintedCodes((Integer) null);
	}

	public List<DashBoardDTO> getDashboardForSecondaryPrintedCodesByYear(String year) {
	    if (year == null || year.trim().isEmpty()) {
	        return getDashboardForSecondaryPrintedCodes((Integer) null);
	    }
	    try {
	        return getDashboardForSecondaryPrintedCodes(Integer.parseInt(year.trim()));
	    } catch (Exception e) {
	        LOG.error("Invalid year format for secondary dashboard: " + year, e);
	        return getDashboardForSecondaryPrintedCodes((Integer) null);
	    }
	}
	
	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getAllYears() {
		try {
			String sql = "select distinct YEAR as year from CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER";
			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
			sqlQuery.addScalar("year", StringType.INSTANCE);
			return sqlQuery.list();
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<DashBoardDTO>();
		}
	}

	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> printedCodes() {
		String hql = "select A.plantName,isnull(B.printedCodes,0) as printedCodes FROM\r\n"
				+ "(select distinct PLANT_NUMBER as plantName FROM \r\n"
				+ "CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER WHERE Active= 1 )  \r\n"
				+ "A left join (SELECT count(*)as printedCodes, PLANT_CODE as plantName FROM \r\n"
				+ "CENTRAL_DB_SECONDARY_PRODUCTION_DATA WHERE\r\n"
				+ "STATUS = 'Printed' and Active = 1  group by PLANT_CODE)\r\n"
				+ "B on B.plantName = A.plantName order by A.plantName asc";
		LOG.info("" + hql);
		SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(hql.toString())
				.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
		sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		return sqlQuery.list();
	}

	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getSeedcodesCodesCount() {
		String hql = "select A.plantName,isnull(B.generatedCodes,0) as generatedCodes,isnull(C.usedCodes,0) as usedCodes,\r\n"
				+ "isnull(D.inActivatedCodes,0) as inActivatedCodes\r\n"
				+ "from(select distinct PLANT_NUMBER as plantName from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER where active=1) \r\n"
				+ "A left join (select  count(*) as generatedCodes,PLANT_NUMBER as plantName  \r\n"
				+ "from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER  group by PLANT_NUMBER)\r\n"
				+ "B on B.plantName = A.plantName\r\n"
				+ "left join (select  count(*) as usedCodes,PLANT_NUMBER as plantName from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER where USED = 1 group by PLANT_NUMBER)\r\n"
				+ "C on C.plantName = A.plantName\r\n"
				+ "left join (select count(*) as inActivatedCodes,PLANT_NUMBER as plantName from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER  where ACTIVE = 0  group by PLANT_NUMBER)\r\n"
				+ "D on D.plantName = A.plantName\r\n" + "order by A.plantName asc";
		LOG.info("" + hql);
		SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(hql.toString())
				.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
		sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("inActivatedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		return sqlQuery.list();
	}

	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getPrintedCodesCount(String year) {
		String hql = "select A.plantName,isnull(B.printedCodes,0) as printedCodes \r\n"
				+ "from(select distinct PLANT_NUMBER as plantName FROM \r\n"
				+ "CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER WHERE\r\n" + " Active= 1 )  \r\n"
				+ "A left join (SELECT count(*)as printedCodes, PLANT_CODE as plantName FROM CENTRAL_DB_SECONDARY_PRODUCTION_DATA WHERE\r\n"
				+ "STATUS = 'Printed' and Active = 1 and CODES_YEAR ='" + year + "' group by PLANT_CODE)\r\n"
				+ "B on B.plantName = A.plantName order by A.plantName asc";
		LOG.info("" + hql);
		SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(hql.toString())
				.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
		sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		return sqlQuery.list();
	}

	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getyearWiseCodesForDashBoard(String year) {
		String hql = "select A.plantName,isnull(B.generatedCodes,0) as generatedCodes,isnull(C.usedCodes,0) as usedCodes,\r\n"
				+ "isnull(D.inActivatedCodes,0) as inActivatedCodes\r\n"
				+ "from(select distinct PLANT_NUMBER as plantName from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER where active=1) \r\n"
				+ "A left join (select  count(*) as generatedCodes,PLANT_NUMBER as plantName  \r\n"
				+ "from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER where YEAR='" + year + "'group by PLANT_NUMBER)\r\n"
				+ "B on B.plantName = A.plantName\r\n"
				+ "left join (select  count(*) as usedCodes,PLANT_NUMBER as plantName from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER where USED=1  and  YEAR = '"
				+ year + "' group by PLANT_NUMBER)\r\n" + "C on C.plantName = A.plantName\r\n"
				+ "left join (select count(*) as inActivatedCodes,PLANT_NUMBER as plantName from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER  where ACTIVE = 0  and YEAR ='"
				+ year + "' group by PLANT_NUMBER)\r\n" + "D on D.plantName = A.plantName\r\n"
				+ "order by A.plantName asc\r\n" + "";
		LOG.info("" + hql);
		SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(hql.toString())
				.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
		sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("inActivatedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		return sqlQuery.list();
	}
	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getAllOISPrimaryDashboardData() {
		String hql = "select CONCAT(A.PLANT_ID,'-',A.PLANT_NAME,'/',A.LINE_ID)as plantName,isnull(B.generatedCodes,0) as generatedCodes,isnull(C.printedCodes,0) as printedCodes from oi_codes_seeds.dbo.CENTRAL_DB_COMPANY_DETAILS A LEFT JOIN \r\n" + 
				"(select PLANT_NUMBER,LINE_NUMBER,COUNT(*) as generatedCodes \r\n" + 
				"from oi_codes_seeds.dbo.CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER\r\n" + 
				"group by PLANT_NUMBER,LINE_NUMBER) as B on B.PLANT_NUMBER=A.PLANT_ID and B.LINE_NUMBER=A.LINE_ID LEFT JOIN\r\n" + 
				"(select PLANT_CODE,LINE_CODE,COUNT(*) as printedCodes \r\n" + 
				"from oi_codes_seeds.dbo.CENTRAL_DB_PRIMARY_PRODUCTION_DATA\r\n" + 
				"group by PLANT_CODE,LINE_CODE) as C on C.PLANT_CODE=A.PLANT_ID and C.LINE_CODE=A.LINE_ID \r\n" + 
				"order by A.PLANT_ID,A.LINE_ID   ";
		LOG.info("/getAllDashboardData---->" + hql);
		SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(hql.toString())
				.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
		sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
		
		
		return sqlQuery.list();

	}
	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getAllOISSecondaryDashboardData() {
		String hql = "select CONCAT(A.PLANT_ID,'-',A.PLANT_NAME,'/',A.LINE_ID)as plantName,B.generatedCodes,C.printedCodes from oi_codes_seeds.dbo.CENTRAL_DB_COMPANY_DETAILS A LEFT JOIN \r\n" + 
				"(select PLANT_NUMBER,LINE_NUMBER,COUNT(*) as generatedCodes \r\n" + 
				"from oi_codes_seeds.dbo.CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER where USED=1\r\n" + 
				"group by PLANT_NUMBER,LINE_NUMBER) as B on B.PLANT_NUMBER=A.PLANT_ID and B.LINE_NUMBER=A.LINE_ID LEFT JOIN \r\n" + 
				"(select PLANT_CODE,COUNT(*) as printedCodes \r\n" + 
				"from oi_codes_seeds.dbo.CENTRAL_DB_SECONDARY_PRODUCTION_DATA \r\n" + 
				"group by PLANT_CODE) as C on C.PLANT_CODE=A.PLANT_ID \r\n" + 
				"where B.generatedCodes>0 order by A.PLANT_ID,A.LINE_ID ";
		LOG.info("/getAllDashboardData---->" + hql);
		SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(hql.toString())
				.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
		sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
		return sqlQuery.list();

	}
	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getAllDashboardData() {
		String hql = "SELECT DISTINCT A.YEAR AS year  from CENTRAL_DB_PRIMARY_UNIQUE_CODE_LOTS A  ";
		LOG.info("/getAllDashboardData---->" + hql);
		SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(hql.toString())
				.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
		sqlQuery.addScalar("year", StringType.INSTANCE);
		
		
		return sqlQuery.list();

	}
	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getPrimaryDashboardDataByNewYear(String year) {
		String hql = "select CONCAT(A.PLANT_ID,'-',A.PLANT_NAME,'/',A.LINE_ID)as plantName,isnull(B.generatedCodes,0) as generatedCodes,isnull(C.printedCodes,0) as printedCodes \r\n" + 
				"from oi_codes_seeds.dbo.CENTRAL_DB_COMPANY_DETAILS A LEFT JOIN\r\n" + 
				"(select PLANT_NUMBER,LINE_NUMBER,COUNT(*) as generatedCodes\r\n" + 
				"from oi_codes_seeds.dbo.CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER\r\n" + 
				"group by PLANT_NUMBER,LINE_NUMBER) as B on B.PLANT_NUMBER=A.PLANT_ID and B.LINE_NUMBER=A.LINE_ID LEFT JOIN\r\n" + 
				"(select PLANT_CODE,LINE_CODE,COUNT(*) as printedCodes,CODES_YEAR\r\n" + 
				"from oi_codes_seeds.dbo.CENTRAL_DB_PRIMARY_PRODUCTION_DATA\r\n" + 
				"group by PLANT_CODE,LINE_CODE,CODES_YEAR) as C on C.PLANT_CODE=A.PLANT_ID and C.LINE_CODE=A.LINE_ID where C.CODES_YEAR = '"+year+"'\r\n" + 
				"order by A.PLANT_ID,A.LINE_ID   ";
		LOG.info("/getAllDashboardData---->" + hql);
		SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(hql.toString())
				.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
		sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
		return sqlQuery.list();

	}

	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getSecondaryDashboardDataByNewYear(String year) {
		String hql = "select CONCAT(A.PLANT_ID,'-',A.PLANT_NAME,'/',A.LINE_ID)as plantName,B.generatedCodes,C.printedCodes from oi_codes_seeds.dbo.CENTRAL_DB_COMPANY_DETAILS A LEFT JOIN  \r\n" + 
				"(select PLANT_NUMBER,LINE_NUMBER,COUNT(*) as generatedCodes \r\n" + 
				"from oi_codes_seeds.dbo.CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER where USED=1\r\n" + 
				"group by PLANT_NUMBER,LINE_NUMBER) as B on B.PLANT_NUMBER=A.PLANT_ID and B.LINE_NUMBER=A.LINE_ID LEFT JOIN\r\n" + 
				"(select PLANT_CODE,COUNT(*) as printedCodes,CODES_YEAR\r\n" + 
				"from oi_codes_seeds.dbo.CENTRAL_DB_SECONDARY_PRODUCTION_DATA \r\n" + 
				"group by PLANT_CODE,CODES_YEAR) as C on C.PLANT_CODE=A.PLANT_ID\r\n" + 
				"where B.generatedCodes>0  AND C.CODES_YEAR =  '"+year+"'\r\n" + 
				"order by A.PLANT_ID,A.LINE_ID";
		LOG.info("/getAllDashboardData---->" + hql);
		SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(hql.toString())
				.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
		sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
		sqlQuery.addScalar("plantName", StringType.INSTANCE);
		sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);

		return sqlQuery.list();

	}
	
//	@SuppressWarnings("unchecked")
//	public List<DashBoardDTO> getProductsCatalogList() {
//		try {
//			String sql = "SELECT DISTINCT PRODUCT_NAME as productName FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA\r\n" + 
//					"WHERE ACTIVE = 1 ORDER BY UPPER(PRODUCT_NAME)";
//			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
//					.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
//			sqlQuery.addScalar("productName", StringType.INSTANCE);
//			return sqlQuery.list();
//		} catch (Exception e) {
//			LOG.info("" + e.getStackTrace(), e);
//			return new ArrayList<DashBoardDTO>();
//		}
//	}
//	@SuppressWarnings("unchecked")
//	public List<DashBoardDTO> getLinesCatalogList() {
//
//	    try {
//
//	        String sql =
//	                "SELECT DISTINCT LINE_CODE AS lineCode " +
//	                "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
//	                "WHERE ACTIVE = 1 " +
//	                "ORDER BY LINE_CODE";
//
//	        SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
//	                .createSQLQuery(sql)
//	                .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
//
//	        sqlQuery.addScalar("lineCode", StringType.INSTANCE);
//
//	        return sqlQuery.list();
//
//	    } catch (Exception e) {
//	        LOG.error("Error while loading lines", e);
//	        return new ArrayList<>();
//	    }
//	}
	
	@SuppressWarnings("unchecked")
	public Map<String, Object> getAllProductsSummaryMetrics(String filterMode, String productId, String year, String fromDate, String toDate) {
	    Map<String, Object> responseFinalResultMap = new HashMap<String, Object>();
	    try {
	        boolean isYearWise = "YEAR_WISE".equalsIgnoreCase(filterMode);
	        boolean isAllProductsSelected = "ALL".equalsIgnoreCase(productId);
	        
	        String variantMeasureExpression = "UPPER(CONCAT(trx.PRODUCT_NAME, ' ', CAST(trx.PACK_SIZE AS CHAR), ' ', trx.PACK_UNIT))";	        String targetTimeColumnSelector = isYearWise ? "MONTHNAME(trx.PRINTED_CODE_SYNC_ON)" : "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
	        String timeDimensionAlias = "timeDimensionLabel";

	        String baseProductName = productId;
	        if (!isAllProductsSelected && productId != null && productId.contains(" ")) {
	            baseProductName = productId.substring(0, productId.indexOf(" "));
	        }

	        // ========================================================================
	        // QUERY PART A: FETCH DYNAMIC MATRIX COLUMN METADATA HEADERS
	        // ========================================================================
	        StringBuilder colSql = new StringBuilder();
	        colSql.append("SELECT ")
	              .append(variantMeasureExpression).append(" AS columnHeaderName, ")
	              .append("UPPER(REPLACE(REPLACE(")
	              .append(variantMeasureExpression)
	              .append(", ' ', ''), '.', '')) AS columnKeyProperty ")
	              .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");
	        
	        if (!isAllProductsSelected) {
	            colSql.append("AND trx.PRODUCT_NAME = :baseProductName ");
	        }
	        colSql.append("GROUP BY trx.PRODUCT_NAME, trx.PACK_SIZE, trx.PACK_UNIT ORDER BY trx.PACK_SIZE ASC");
	        
	        SQLQuery columnQuery = hibernateDao.getSession().createSQLQuery(colSql.toString());
	        columnQuery.addScalar("columnKeyProperty", StringType.INSTANCE);
	        columnQuery.addScalar("columnHeaderName", StringType.INSTANCE);
	        columnQuery.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
	        
	        if (!isAllProductsSelected) {
	            columnQuery.setParameter("baseProductName", baseProductName);
	        }
	        List<DashBoardDTO> dynamicColumnsList = columnQuery.list();
	        responseFinalResultMap.put("leftGridColumns", dynamicColumnsList);

	        if (dynamicColumnsList.isEmpty()) {
	            responseFinalResultMap.put("leftGridRows", new ArrayList<Map<String, Object>>());
	            responseFinalResultMap.put("chartLabels", new ArrayList<String>());
	            responseFinalResultMap.put("trendDatasets", new ArrayList<Map<String, Object>>());
	            responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());
	            responseFinalResultMap.put("kpiTotalPrintedValue", 0);
	            responseFinalResultMap.put("metaTotalProducts", 0);
	            responseFinalResultMap.put("metaTotalSubProducts", 0);
	            responseFinalResultMap.put("metaActiveSubProductsCount", 0);
	            return responseFinalResultMap;
	        }

	        // ========================================================================
	        // QUERY PART B: CROSS-TAB PRODUCTION SUMMARY MATRIX GRID ROWS
	        // ========================================================================
	        StringBuilder rowSqlBuilder = new StringBuilder();
	        rowSqlBuilder.append("SELECT ").append(targetTimeColumnSelector).append(" AS ").append(timeDimensionAlias).append(", ");
	        
	        for (DashBoardDTO col : dynamicColumnsList) {
	            rowSqlBuilder.append("SUM(CASE WHEN REPLACE(REPLACE(")
	                         .append(variantMeasureExpression)
	                         .append(", ' ', ''), '.', '') = '")
	                         .append(col.getColumnKeyProperty())
	                         .append("' THEN 1 ELSE 0 END) AS `")
	                         .append(col.getColumnKeyProperty())
	                         .append("`, ");
	        }
	        rowSqlBuilder.append("COUNT(trx.ID) AS totalPrintedRowSum ");
	        rowSqlBuilder.append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");

	        if (!isAllProductsSelected) {
	            rowSqlBuilder.append("AND trx.PRODUCT_NAME = :baseProductName ");
	        }
	        
	        if (isYearWise) {
	            rowSqlBuilder.append("AND trx.CODES_YEAR = :targetYear ")
	                        .append("GROUP BY MONTH(trx.PRINTED_CODE_SYNC_ON), MONTHNAME(trx.PRINTED_CODE_SYNC_ON) ")
	                        .append("ORDER BY MONTH(trx.PRINTED_CODE_SYNC_ON) ASC");
	        } else {
	            rowSqlBuilder.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ")
	                        .append("GROUP BY DATE(trx.PRINTED_CODE_SYNC_ON), DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y') ")
	                        .append("ORDER BY DATE(trx.PRINTED_CODE_SYNC_ON) ASC");
	        }

	        SQLQuery rowsDataQuery = hibernateDao.getSession().createSQLQuery(rowSqlBuilder.toString());
	        rowsDataQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);

	        if (!isAllProductsSelected) {
	            rowsDataQuery.setParameter("baseProductName", baseProductName);
	        }
	        if (isYearWise) {
	            rowsDataQuery.setParameter("targetYear", year);
	        } else {
	            rowsDataQuery.setParameter("startDt", fromDate + " 00:00:00");
	            rowsDataQuery.setParameter("endDt", toDate + " 23:59:59");
	        }
	        
	        List<Map<String, Object>> resolvedGridRowsList = rowsDataQuery.list();
	        responseFinalResultMap.put("leftGridRows", resolvedGridRowsList);

	        // ========================================================================
	        // QUERY PART C: MASTER TOTAL KPI ACCUMULATORS & LINES RUN METRICS
	        // ========================================================================
	        long aggregateGlobalPrintedValue = 0;
	        List<String> chartLabels = new ArrayList<String>();
	        for (Map<String, Object> entryRow : resolvedGridRowsList) {
	            chartLabels.add(String.valueOf(entryRow.get(timeDimensionAlias)));
	            long rowSum = ((Number) (entryRow.get("totalPrintedRowSum") != null ? entryRow.get("totalPrintedRowSum") : 0)).longValue();
	            aggregateGlobalPrintedValue += rowSum;
	        }

	        // Handle parent total products metric card assignments cleanly
	        if (isAllProductsSelected) {
	            try {
	                String prodCountSql = "SELECT COUNT(DISTINCT trx.PRODUCT_NAME) FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE=1 AND trx.STATUS='PRINTED' AND trx.CODES_YEAR = :targetYear";
	                SQLQuery prodCountQuery = hibernateDao.getSession().createSQLQuery(prodCountSql);
	                prodCountQuery.setParameter("targetYear", year);
	                responseFinalResultMap.put("metaTotalProducts", ((Number) prodCountQuery.uniqueResult()).intValue());
	            } catch (Exception pe) {
	                responseFinalResultMap.put("metaTotalProducts", 1);
	            }
	        } else {
	            responseFinalResultMap.put("metaTotalProducts", 1);
	        }

	        try {
	            StringBuilder linesCountSql = new StringBuilder("SELECT COUNT(DISTINCT CONCAT(LINE_CODE, '-', PLANT_CODE)) FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE ACTIVE=1 AND STATUS='PRINTED' ");
	            if (!isAllProductsSelected) linesCountSql.append("AND PRODUCT_NAME = :baseProductName ");
	            if (isYearWise) linesCountSql.append("AND CODES_YEAR = :targetYear ");
	            else linesCountSql.append("AND PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
	            
	            SQLQuery runLinesQuery = hibernateDao.getSession().createSQLQuery(linesCountSql.toString());
	            if (!isAllProductsSelected) runLinesQuery.setParameter("baseProductName", baseProductName);
	            if (isYearWise) runLinesQuery.setParameter("targetYear", year);
	            else {
	                runLinesQuery.setParameter("startDt", fromDate + " 00:00:00");
	                runLinesQuery.setParameter("endDt", toDate + " 23:59:59");
	            }
	            responseFinalResultMap.put("metaTotalLinesUsed", ((Number) runLinesQuery.uniqueResult()).intValue());
	        } catch (Exception le) {
	            responseFinalResultMap.put("metaTotalLinesUsed", 0);
	        }

	        responseFinalResultMap.put("chartLabels", chartLabels);
	        responseFinalResultMap.put("kpiTotalPrintedValue", aggregateGlobalPrintedValue);
	        responseFinalResultMap.put("resolvedDateRangeText", isYearWise ? "01-Jan-" + year + " to 31-Dec-" + year : fromDate + " to " + toDate);

	        // ========================================================================
	        // QUERY PART D: FETCH MASTER REQUISITE CONFIGURATIONS CATALOG LAYOUTS
	        // ========================================================================
	        List<String> pieLabels = new ArrayList<String>();
	        List<Long> pieValues = new ArrayList<Long>();
	        List<String> piePercentages = new ArrayList<String>();
	        List<Map<String, Object>> trendDatasetsList = new ArrayList<Map<String, Object>>();

	        if (!isAllProductsSelected) {
	        	StringBuilder masterInfoSql = new StringBuilder();

	        	masterInfoSql.append("SELECT ")
	        	             .append(" pd.PRODUCT_NAME as productName, ")

	        	             .append(" MAX(pm.LEAFLET_PATH) as leafletPath, ")
	        	             .append(" MAX(pm.PRODUCT_IMAGE_PATH) as imagePath, ")

	        	             .append(" MAX(UPPER(CONCAT(pd.PRODUCT_NAME,' ',CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT))) as fullSubProductName, ")
	        	             .append(" MAX(CONCAT(CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT)) as volumeSkuMeasure, ")

	        	             .append(" MAX(pd.MRP) as mrp, ")
	        	             .append(" MAX(pd.UNIT_PRICE) as unitPrice, ")

	        	             .append(" MAX(pm.PRODUCT_CODE) as productCode, ")

	        	             .append(" MAX(pd.MANUFACTURE_DATE) as mfgDate, ")
	        	             .append(" MAX(pd.EXPIRY_DATE) as expDate, ")

	        	             .append(" MAX(pm.MANUFACTURER_NAME) as manufacturerName, ")
	        	            // .append(" MAX(pm.MARKETED_BY) as marketedBy, ")
	        	             .append(" MAX(pm.CAUTIONARY_SYMBOL) as cautionarySymbol, ")
	        	             .append(" MAX(pm.CUSTOMER_CARE_DETAILS) as customerCareDetails, ")

	        	             .append(" CASE WHEN EXISTS ( ")
	        	             .append("     SELECT 1 ")
	        	             .append("     FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA sub_trx ")
	        	             .append("     WHERE sub_trx.ACTIVE = 1 ")
	        	             .append("       AND sub_trx.STATUS = 'PRINTED' ")
	        	             .append("       AND sub_trx.PRODUCT_NAME = pd.PRODUCT_NAME ")
	        	             .append("       AND sub_trx.PACK_SIZE = pd.PACK_SIZE ")
	        	             .append("       AND UPPER(sub_trx.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")
	        	             .append(" ) THEN 1 ELSE 0 END AS isVariantActive ")

	        	             .append(" FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA pd ")

	        	             .append(" LEFT JOIN CENTRAL_DB_PRODUCT_MASTER pm ")
	        	             .append("   ON pm.PRODUCT_NAME = pd.PRODUCT_NAME ")
	        	             .append("  AND pm.PACK_SIZE = pd.PACK_SIZE ")
	        	             .append("  AND UPPER(pm.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")

	        	             .append(" WHERE pd.ACTIVE = 1 ")
	        	             .append("   AND pd.STATUS = 'PRINTED' ")
	        	             .append("   AND pd.PRODUCT_NAME = :baseProductName ")

	        	             .append(" GROUP BY ")
	        	             .append(" pd.PRODUCT_NAME, ")
	        	             .append(" pd.PACK_SIZE, ")
	        	             .append(" pd.PACK_UNIT ")

	        	             .append(" ORDER BY pd.PACK_SIZE ASC ");
	            SQLQuery masterQuery = hibernateDao.getSession().createSQLQuery(masterInfoSql.toString());
	            masterQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
	            masterQuery.setParameter("baseProductName", baseProductName);
	            
	            List<Map<String, Object>> resolvedMasterList = masterQuery.list();
	            responseFinalResultMap.put("subProductsGallery", resolvedMasterList);
	            responseFinalResultMap.put("metaTotalSubProducts", resolvedMasterList.size()); // Lock sub product counts to total master items (e.g. 4)
	            
	            int activeSubProductsCountAccumulator = 0;
	            long productSpecificTotalPrintedSum = 0;
	            
	            // Calculate a localized product sum first to ensure percentages compute up to exactly 100%
	            List<Map<String, Object>> dynamicCalculatedList = new ArrayList<Map<String, Object>>();
	            for (Map<String, Object> masterVar : resolvedMasterList) {
	                String subName = String.valueOf(masterVar.get("fullSubProductName"));
	                String cleanLookUpKey = subName.replace(" ", "").replace(".", "").toUpperCase();
	                
	                long totalPrintedForVariant = 0;
	                List<Long> variantMonthlyPoints = new ArrayList<Long>();
	                
	                for (Map<String, Object> gridRow : resolvedGridRowsList) {
	                    long val = gridRow.containsKey(cleanLookUpKey) && gridRow.get(cleanLookUpKey) != null ? ((Number) gridRow.get(cleanLookUpKey)).longValue() : 0L;
	                    variantMonthlyPoints.add(val);
	                    totalPrintedForVariant += val;
	                }
	                
	                productSpecificTotalPrintedSum += totalPrintedForVariant;
	                
	                if (((Number) masterVar.get("isVariantActive")).intValue() == 1) {
	                    activeSubProductsCountAccumulator++;
	                }
	                
	                Map<String, Object> calcHolder = new HashMap<String, Object>();
	                calcHolder.put("label", subName);
	                calcHolder.put("value", totalPrintedForVariant);
	                calcHolder.put("points", variantMonthlyPoints);
	                calcHolder.put("isActive", masterVar.get("isVariantActive"));
	                dynamicCalculatedList.add(calcHolder);
	            }
	            
	            responseFinalResultMap.put("metaActiveSubProductsCount", activeSubProductsCountAccumulator);

	            // Populate localized variant datasets
	            for (Map<String, Object> calcItem : dynamicCalculatedList) {
	                String subName = (String) calcItem.get("label");
	                long totalPrintedForVariant = (Long) calcItem.get("value");
	                List<Long> variantMonthlyPoints = (List<Long>) calcItem.get("points");
	                
	                if (((Number) calcItem.get("isActive")).intValue() == 1 || totalPrintedForVariant > 0) {
	                    pieLabels.add(subName);
	                    pieValues.add(totalPrintedForVariant);
	                    // Use productSpecificTotalPrintedSum to ensure local split sums up to exactly 100.00%
	                    double percentage = productSpecificTotalPrintedSum > 0 ? ((double) totalPrintedForVariant / productSpecificTotalPrintedSum) * 100 : 0.0;
	                    piePercentages.add(String.format("%.2f%%", percentage));
	                }
	                
	                Map<String, Object> seriesDataset = new HashMap<String, Object>();
	                seriesDataset.put("seriesName", subName);
	                seriesDataset.put("dataPointsValues", variantMonthlyPoints);
	                trendDatasetsList.add(seriesDataset);
	            }
	            
	            if (!resolvedMasterList.isEmpty() && resolvedMasterList.get(0).get("leafletPath") != null) {
	                responseFinalResultMap.put("leafletPath", String.valueOf(resolvedMasterList.get(0).get("leafletPath")));
	            } else {
	                responseFinalResultMap.put("leafletPath", "");
	            }
	        } else {
	            // Global Selection Fallbacks Block Configurations
	            responseFinalResultMap.put("metaTotalSubProducts", dynamicColumnsList.size());
	            responseFinalResultMap.put("metaActiveSubProductsCount", dynamicColumnsList.size());
	            responseFinalResultMap.put("leafletPath", "");
	            responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());

	            for (DashBoardDTO col : dynamicColumnsList) {
	                pieLabels.add(col.getColumnHeaderName());
	                long totalColSum = 0;
	                List<Long> points = new ArrayList<Long>();
	                for (Map<String, Object> row : resolvedGridRowsList) {
	                    long val = row.containsKey(col.getColumnKeyProperty()) && row.get(col.getColumnKeyProperty()) != null ? ((Number) row.get(col.getColumnKeyProperty())).longValue() : 0L;
	                    points.add(val);
	                    totalColSum += val;
	                }
	                pieValues.add(totalColSum);
	                double percentage = aggregateGlobalPrintedValue > 0 ? ((double) totalColSum / aggregateGlobalPrintedValue) * 100 : 0.0;
	                piePercentages.add(String.format("%.2f%%", percentage));

	                Map<String, Object> seriesDataset = new HashMap<String, Object>();
	                seriesDataset.put("seriesName", col.getColumnHeaderName());
	                seriesDataset.put("dataPointsValues", points);
	                trendDatasetsList.add(seriesDataset);
	            }
	        }
	        
	        responseFinalResultMap.put("pieLabels", pieLabels);
	        responseFinalResultMap.put("pieValues", pieValues);
	        responseFinalResultMap.put("piePercentages", piePercentages);
	        responseFinalResultMap.put("trendDatasets", trendDatasetsList);

	    } catch (Exception e) {
	        LOG.error("Critical error encountered within metrics processing manager layer: " + e.getMessage(), e);
	    }
	    return responseFinalResultMap;
	}
	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getDashboardForPrimaryPrintedCodes(Integer year) {

	    boolean filterByYear = (year != null);

	    String sql =
	            "SELECT " +
	            "cm.LINE_NUMBER AS line, " +
	            "COUNT(1) AS generatedCodes, " +
	            "SUM(cm.USED = 1) AS usedCodes, " +
	            "COALESCE(pd.printedCodes, 0) AS printedCodes, " +
	            "(SUM(cm.USED = 1) - COALESCE(pd.printedCodes, 0)) AS pendingPrintCodes, " +
	            "SUM(cm.USED = 0 OR cm.USED IS NULL) AS unUsedCodes, " +
	            "SUM(cm.ACTIVE = 0) AS inactiveCodes " +
	            "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER cm " +
	            "LEFT JOIN ( " +
	            "   SELECT LINE_CODE, COUNT(1) AS printedCodes " +
	            "   FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
	            "   WHERE ACTIVE = 1 AND STATUS = 'Printed' " +
	            (filterByYear ? "     AND CODES_YEAR = :year " : "") +
	            "   GROUP BY LINE_CODE " +
	            ") pd ON cm.LINE_NUMBER = pd.LINE_CODE " +
	            (filterByYear ? "WHERE cm.YEAR = :year " : "") +
	            "GROUP BY cm.LINE_NUMBER, pd.printedCodes " +
	            "ORDER BY cm.LINE_NUMBER";

	    LOG.info("getDashboardForPrimaryPrintedCodes ::: year={}"+ year);

	    long start = System.currentTimeMillis();

	    SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
	            .createSQLQuery(sql)
	            .setReadOnly(true)
	            .setCacheable(true)               // enables 2nd-level query cache if configured
	            .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));

	    if (filterByYear) {
	        sqlQuery.setParameter("year", year);
	    }


	    sqlQuery.addScalar("line", StringType.INSTANCE);
	    sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("pendingPrintCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("unUsedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("inactiveCodes", StringType.INSTANCE);

	    List<DashBoardDTO> list = sqlQuery.list();

	    LOG.info("Dashboard Query Time : {} ms | Records : {}"+ (System.currentTimeMillis() - start)+","+ list.size());

	    return list;
	}
//	@SuppressWarnings("unchecked")
//	public List<DashBoardDTO> getDashboardForPrimaryPrintedCodes() {
//
//	    String sql =
//	            "SELECT " +
//	            "cm.LINE_NUMBER AS line, " +
//	            "COUNT(1) AS generatedCodes, " +
//	            "SUM(cm.USED = 1) AS usedCodes, " +
//	            "COALESCE(pd.printedCodes, 0) AS printedCodes, " +
//	            "(SUM(cm.USED = 1) - COALESCE(pd.printedCodes, 0)) AS pendingPrintCodes, " +
//	            "SUM(cm.USED = 0 OR cm.USED IS NULL) AS unUsedCodes, " +
//	            "SUM(cm.ACTIVE = 0) AS inactiveCodes " +
//	            "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER cm " +
//	            "LEFT JOIN ( " +
//	            "   SELECT LINE_CODE, COUNT(1) AS printedCodes " +
//	            "   FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
//	            "   WHERE ACTIVE = 1 " +
//	            "     AND STATUS = 'Printed' " +
//	            "   GROUP BY LINE_CODE " +
//	            ") pd ON cm.LINE_NUMBER = pd.LINE_CODE " +
//	            "GROUP BY cm.LINE_NUMBER, pd.printedCodes " +
//	            "ORDER BY cm.LINE_NUMBER";
//
//	    LOG.info("getDashboardForPrimaryPrintedCodes ::: " + sql);
//
//	    long start = System.currentTimeMillis();
//
//	    SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
//	            .createSQLQuery(sql)
//	            .setReadOnly(true)
//	            .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
//
//	    sqlQuery.addScalar("line", StringType.INSTANCE);
//	    sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("pendingPrintCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("unUsedCodes", StringType.INSTANCE);
//	    sqlQuery.addScalar("inactiveCodes", StringType.INSTANCE);
//
//	    List<DashBoardDTO> list = sqlQuery.list();
//
//	    LOG.info("Dashboard Query Time : {} ms | Records : {}"+
//	            (System.currentTimeMillis() - start)+","+ list.size());
//
//	    return list;
//	}
	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getDashboardForPrimaryPrintedCodesByYear(String year) {

	    String sql =
	            "SELECT " +
	            "cm.LINE_NUMBER AS line, " +
	            "COUNT(1) AS generatedCodes, " +
	            "SUM(cm.USED = 1) AS usedCodes, " +
	            "COALESCE(pd.printedCodes, 0) AS printedCodes, " +
	            "(SUM(cm.USED = 1) - COALESCE(pd.printedCodes, 0)) AS pendingPrintCodes, " +
	            "SUM(cm.USED = 0 OR cm.USED IS NULL) AS unUsedCodes, " +
	            "SUM(cm.ACTIVE = 0) AS inactiveCodes " +
	            "FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER cm " +
	            "LEFT JOIN ( " +
	            "   SELECT LINE_CODE, COUNT(1) AS printedCodes " +
	            "   FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
	            "   WHERE ACTIVE = 1 " +
	            "     AND STATUS = 'Printed' " +
	            "     AND CODES_YEAR = :year " +
	            "   GROUP BY LINE_CODE " +
	            ") pd ON cm.LINE_NUMBER = pd.LINE_CODE " +
	            "WHERE cm.YEAR = :year " +
	            "GROUP BY cm.LINE_NUMBER, pd.printedCodes " +
	            "ORDER BY cm.LINE_NUMBER";

	    LOG.info("getDashboardForPrimaryPrintedCodesByYear ::: " + sql);

	    long start = System.currentTimeMillis();

	    SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
	            .createSQLQuery(sql)
	            .setParameter("year", Integer.parseInt(year))
	            .setReadOnly(true)
	            .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));

	    sqlQuery.addScalar("line", StringType.INSTANCE);
	    sqlQuery.addScalar("generatedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("usedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("printedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("pendingPrintCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("unUsedCodes", StringType.INSTANCE);
	    sqlQuery.addScalar("inactiveCodes", StringType.INSTANCE);

	    List<DashBoardDTO> list = sqlQuery.list();

	    LOG.info("Dashboard Query Time (Year={}) : {} ms | Records : {}"+
	            year+","+ (System.currentTimeMillis() - start)+","+ list.size());

	    return list;
	}
	@SuppressWarnings("unchecked")
	public Map<String, Object> getAllProductsSummaryMetricsNew(String filterMode, String productId, String year, String fromDate, String toDate,String lineCode) {
		LOG.info("Entering into getAllProductsSummaryMetricsNew:::");
		 LOG.info("lineCode:::"+lineCode);
		Map<String, Object> responseFinalResultMap = new HashMap<String, Object>();
	    try {
	        boolean isYearWise = "YEAR_WISE".equalsIgnoreCase(filterMode);
	        boolean isAllProductsSelected = "ALL".equalsIgnoreCase(productId);
	        
	        String variantMeasureExpression = "UPPER(CONCAT(trx.PRODUCT_NAME, ' ', CAST(trx.PACK_SIZE AS CHAR), ' ', trx.PACK_UNIT))";	
	        String targetTimeColumnSelector = isYearWise ? "MONTHNAME(trx.PRINTED_CODE_SYNC_ON)" : "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
	        String timeDimensionAlias = "timeDimensionLabel";

	        String baseProductName = productId;
	        if (!isAllProductsSelected && productId != null && productId.contains(" ")) {
	            baseProductName = productId.substring(0, productId.indexOf(" "));
	        }

	        // ========================================================================
	        // QUERY PART A: FETCH DYNAMIC MATRIX COLUMN METADATA HEADERS
	        // ========================================================================
	        StringBuilder colSql = new StringBuilder();
	        colSql.append("SELECT ")
	              .append(variantMeasureExpression).append(" AS columnHeaderName, ")
	              .append("UPPER(REPLACE(REPLACE(")
	              .append(variantMeasureExpression)
	              .append(", ' ', ''), '.', '')) AS columnKeyProperty ")
	              .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");
	        
	        if (!isAllProductsSelected) {
	            colSql.append("AND trx.PRODUCT_NAME = :baseProductName ");
	        }
	        if (lineCode != null && !lineCode.trim().isEmpty()) {
	            colSql.append("AND trx.LINE_CODE = :lineCode ");
	        }
	        colSql.append("GROUP BY trx.PRODUCT_NAME, trx.PACK_SIZE, trx.PACK_UNIT ORDER BY trx.PACK_SIZE ASC");
	        
	        SQLQuery columnQuery = hibernateDao.getSession().createSQLQuery(colSql.toString());
	        columnQuery.addScalar("columnKeyProperty", StringType.INSTANCE);
	        columnQuery.addScalar("columnHeaderName", StringType.INSTANCE);
	        columnQuery.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
	        
	        if (!isAllProductsSelected) {
	            columnQuery.setParameter("baseProductName", baseProductName);
	        }
	        if (lineCode != null && !lineCode.trim().isEmpty()) {
	            columnQuery.setParameter("lineCode", lineCode);
	        }
	        List<DashBoardDTO> dynamicColumnsList = columnQuery.list();
	        responseFinalResultMap.put("leftGridColumns", dynamicColumnsList);

	        if (dynamicColumnsList.isEmpty()) {
	            responseFinalResultMap.put("leftGridRows", new ArrayList<Map<String, Object>>());
	            responseFinalResultMap.put("chartLabels", new ArrayList<String>());
	            responseFinalResultMap.put("trendDatasets", new ArrayList<Map<String, Object>>());
	            responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());
	            responseFinalResultMap.put("kpiTotalPrintedValue", 0);
	            responseFinalResultMap.put("metaTotalProducts", 0);
	            responseFinalResultMap.put("metaTotalSubProducts", 0);
	            responseFinalResultMap.put("metaActiveSubProductsCount", 0);
	            return responseFinalResultMap;
	        }

	        // ========================================================================
	        // QUERY PART B: CROSS-TAB PRODUCTION SUMMARY MATRIX GRID ROWS
	        // ========================================================================
	        StringBuilder rowSqlBuilder = new StringBuilder();
	        rowSqlBuilder.append("SELECT ").append(targetTimeColumnSelector).append(" AS ").append(timeDimensionAlias).append(", ");
	        
	        for (DashBoardDTO col : dynamicColumnsList) {
	            rowSqlBuilder.append("SUM(CASE WHEN REPLACE(REPLACE(")
	                         .append(variantMeasureExpression)
	                         .append(", ' ', ''), '.', '') = '")
	                         .append(col.getColumnKeyProperty())
	                         .append("' THEN 1 ELSE 0 END) AS `")
	                         .append(col.getColumnKeyProperty())
	                         .append("`, ");
	        }
	        rowSqlBuilder.append("COUNT(trx.ID) AS totalPrintedRowSum ");
	        rowSqlBuilder.append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");

	        if (!isAllProductsSelected) {
	            rowSqlBuilder.append("AND trx.PRODUCT_NAME = :baseProductName ");
	        }
	        if (lineCode != null && !lineCode.trim().isEmpty()) {
	            rowSqlBuilder.append("AND trx.LINE_CODE = :lineCode ");
	        }
	        if (isYearWise) {
	            rowSqlBuilder.append("AND trx.CODES_YEAR = :targetYear ")
	                        .append("GROUP BY MONTH(trx.PRINTED_CODE_SYNC_ON), MONTHNAME(trx.PRINTED_CODE_SYNC_ON) ")
	                        .append("ORDER BY MONTH(trx.PRINTED_CODE_SYNC_ON) ASC");
	        } else {
	            rowSqlBuilder.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ")
	                        .append("GROUP BY DATE(trx.PRINTED_CODE_SYNC_ON), DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y') ")
	                        .append("ORDER BY DATE(trx.PRINTED_CODE_SYNC_ON) ASC");
	        }

	        SQLQuery rowsDataQuery = hibernateDao.getSession().createSQLQuery(rowSqlBuilder.toString());
	        rowsDataQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);

	        if (!isAllProductsSelected) {
	            rowsDataQuery.setParameter("baseProductName", baseProductName);
	        }
	        if (lineCode != null && !lineCode.trim().isEmpty()) {
	            rowsDataQuery.setParameter("lineCode", lineCode);
	        }
	        if (isYearWise) {
	            rowsDataQuery.setParameter("targetYear", year);
	        } else {
	            rowsDataQuery.setParameter("startDt", fromDate + " 00:00:00");
	            rowsDataQuery.setParameter("endDt", toDate + " 23:59:59");
	        }
	        
	        List<Map<String, Object>> resolvedGridRowsList = rowsDataQuery.list();
	        responseFinalResultMap.put("leftGridRows", resolvedGridRowsList);

	        // ========================================================================
	        // QUERY PART C: MASTER TOTAL KPI ACCUMULATORS & LINES RUN METRICS
	        // ========================================================================
	        long aggregateGlobalPrintedValue = 0;
	        List<String> chartLabels = new ArrayList<String>();
	        for (Map<String, Object> entryRow : resolvedGridRowsList) {
	            chartLabels.add(String.valueOf(entryRow.get(timeDimensionAlias)));
	            long rowSum = ((Number) (entryRow.get("totalPrintedRowSum") != null ? entryRow.get("totalPrintedRowSum") : 0)).longValue();
	            aggregateGlobalPrintedValue += rowSum;
	        }

	        // Handle parent total products metric card assignments cleanly
	        if (isAllProductsSelected) {
	            try {

	                StringBuilder prodCountSql = new StringBuilder(
	                        "SELECT COUNT(DISTINCT trx.PRODUCT_NAME) " +
	                        "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx " +
	                        "WHERE trx.ACTIVE = 1 " +
	                        "AND trx.STATUS = 'PRINTED' " +
	                        "AND trx.CODES_YEAR = :targetYear ");

	                if (lineCode != null && !lineCode.trim().isEmpty()) {
	                    prodCountSql.append("AND trx.LINE_CODE = :lineCode ");
	                }

	                SQLQuery prodCountQuery = hibernateDao.getSession()
	                        .createSQLQuery(prodCountSql.toString());

	                prodCountQuery.setParameter("targetYear", year);

	                if (lineCode != null && !lineCode.trim().isEmpty()) {
	                    prodCountQuery.setParameter("lineCode", lineCode);
	                }

	                responseFinalResultMap.put("metaTotalProducts",
	                        ((Number) prodCountQuery.uniqueResult()).intValue());

	            } catch (Exception pe) {
	                responseFinalResultMap.put("metaTotalProducts", 1);
	            }
	        } else {
	            responseFinalResultMap.put("metaTotalProducts", 1);
	        }

	        try {
	            StringBuilder linesCountSql = new StringBuilder("SELECT COUNT(DISTINCT CONCAT(LINE_CODE, '-', PLANT_CODE)) FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE ACTIVE=1 AND STATUS='PRINTED' ");
	            if (!isAllProductsSelected) linesCountSql.append("AND PRODUCT_NAME = :baseProductName ");
	            if (lineCode != null && !lineCode.trim().isEmpty()) {
	                linesCountSql.append("AND LINE_CODE = :lineCode ");
	            }
	            if (isYearWise) linesCountSql.append("AND CODES_YEAR = :targetYear ");
	            else linesCountSql.append("AND PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
	            
	            SQLQuery runLinesQuery = hibernateDao.getSession().createSQLQuery(linesCountSql.toString());
	            if (!isAllProductsSelected) runLinesQuery.setParameter("baseProductName", baseProductName);
	            if (lineCode != null && !lineCode.trim().isEmpty()) {
	                runLinesQuery.setParameter("lineCode", lineCode);
	            }
	            if (isYearWise) runLinesQuery.setParameter("targetYear", year);
	            
	            else {
	                runLinesQuery.setParameter("startDt", fromDate + " 00:00:00");
	                runLinesQuery.setParameter("endDt", toDate + " 23:59:59");
	            }
	            responseFinalResultMap.put("metaTotalLinesUsed", ((Number) runLinesQuery.uniqueResult()).intValue());
	        } catch (Exception le) {
	            responseFinalResultMap.put("metaTotalLinesUsed", 0);
	        }

	        responseFinalResultMap.put("chartLabels", chartLabels);
	        responseFinalResultMap.put("kpiTotalPrintedValue", aggregateGlobalPrintedValue);
	        responseFinalResultMap.put("resolvedDateRangeText", isYearWise ? "01-Jan-" + year + " to 31-Dec-" + year : fromDate + " to " + toDate);

	        // ========================================================================
	        // QUERY PART D: FETCH MASTER REQUISITE CONFIGURATIONS CATALOG LAYOUTS
	        // ========================================================================
	        List<String> pieLabels = new ArrayList<String>();
	        List<Long> pieValues = new ArrayList<Long>();
	        List<String> piePercentages = new ArrayList<String>();
	        List<Map<String, Object>> trendDatasetsList = new ArrayList<Map<String, Object>>();

	        if (!isAllProductsSelected) {
	        	StringBuilder masterInfoSql = new StringBuilder();

	        	masterInfoSql.append("SELECT ")
	        	             .append(" pd.PRODUCT_NAME as productName, ")

	        	             .append(" MAX(pm.LEAFLET_PATH) as leafletPath, ")
	        	             .append(" MAX(pm.PRODUCT_IMAGE_PATH) as imagePath, ")

	        	             .append(" MAX(UPPER(CONCAT(pd.PRODUCT_NAME,' ',CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT))) as fullSubProductName, ")
	        	             .append(" MAX(CONCAT(CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT)) as volumeSkuMeasure, ")

	        	             .append(" MAX(pd.MRP) as mrp, ")
	        	             .append(" MAX(pd.UNIT_PRICE) as unitPrice, ")

	        	             .append(" MAX(pm.PRODUCT_CODE) as productCode, ")

	        	             .append(" MAX(pd.MANUFACTURE_DATE) as mfgDate, ")
	        	             .append(" MAX(pd.EXPIRY_DATE) as expDate, ")

	        	             .append(" MAX(pm.MANUFACTURER_NAME) as manufacturerName, ")
	        	            // .append(" MAX(pm.MARKETED_BY) as marketedBy, ")
	        	             .append(" MAX(pm.CAUTIONARY_SYMBOL) as cautionarySymbol, ")
	        	             .append(" MAX(pm.CUSTOMER_CARE_DETAILS) as customerCareDetails, ")

	        	             .append(" CASE WHEN EXISTS ( ")
	        	             .append("     SELECT 1 ")
	        	             .append("     FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA sub_trx ")
	        	             .append("     WHERE sub_trx.ACTIVE = 1 ")
	        	             .append("       AND sub_trx.STATUS = 'PRINTED' ")
	        	             .append("       AND sub_trx.PRODUCT_NAME = pd.PRODUCT_NAME ") 
	        	             .append("       AND sub_trx.LINE_CODE = pd.LINE_CODE ") 
	        	             .append("       AND sub_trx.PACK_SIZE = pd.PACK_SIZE ")
	        	             .append("       AND UPPER(sub_trx.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")
	        	             .append(" ) THEN 1 ELSE 0 END AS isVariantActive ")

	        	             .append(" FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA pd ")

	        	             .append(" LEFT JOIN CENTRAL_DB_PRODUCT_MASTER pm ")
	        	             .append("   ON pm.PRODUCT_NAME = pd.PRODUCT_NAME ")
	        	             .append("  AND pm.PACK_SIZE = pd.PACK_SIZE ")
	        	             .append("  AND UPPER(pm.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")

	        	             .append(" WHERE pd.ACTIVE = 1 ")
	        	             .append("   AND pd.STATUS = 'PRINTED' ")
	        	             .append("   AND pd.PRODUCT_NAME = :baseProductName ");

	        	             if (lineCode != null && !lineCode.trim().isEmpty()) {
	        	                 masterInfoSql.append(" AND pd.LINE_CODE = :lineCode ");
	        	             }

	        	             masterInfoSql.append(" GROUP BY ")
	        	                          .append(" pd.PRODUCT_NAME, ")
	        	                          .append(" pd.PACK_SIZE, ")
	        	                          .append(" pd.PACK_UNIT ")
	        	                          .append(" ORDER BY pd.PACK_SIZE ASC ");
	        	            
	            SQLQuery masterQuery = hibernateDao.getSession().createSQLQuery(masterInfoSql.toString());
	            masterQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
	            masterQuery.setParameter("baseProductName", baseProductName);

	            if (lineCode != null && !lineCode.trim().isEmpty()) {
	                masterQuery.setParameter("lineCode", lineCode);
	            }
	        
	            List<Map<String, Object>> resolvedMasterList = masterQuery.list();
	            responseFinalResultMap.put("subProductsGallery", resolvedMasterList);
	            responseFinalResultMap.put("metaTotalSubProducts", resolvedMasterList.size()); // Lock sub product counts to total master items (e.g. 4)
	            
	            int activeSubProductsCountAccumulator = 0;
	            long productSpecificTotalPrintedSum = 0;
	            
	            // Calculate a localized product sum first to ensure percentages compute up to exactly 100%
	            List<Map<String, Object>> dynamicCalculatedList = new ArrayList<Map<String, Object>>();
	            for (Map<String, Object> masterVar : resolvedMasterList) {
	                String subName = String.valueOf(masterVar.get("fullSubProductName"));
	                String cleanLookUpKey = subName.replace(" ", "").replace(".", "").toUpperCase();
	                
	                long totalPrintedForVariant = 0;
	                List<Long> variantMonthlyPoints = new ArrayList<Long>();
	                
	                for (Map<String, Object> gridRow : resolvedGridRowsList) {
	                    long val = gridRow.containsKey(cleanLookUpKey) && gridRow.get(cleanLookUpKey) != null ? ((Number) gridRow.get(cleanLookUpKey)).longValue() : 0L;
	                    variantMonthlyPoints.add(val);
	                    totalPrintedForVariant += val;
	                }
	                
	                productSpecificTotalPrintedSum += totalPrintedForVariant;
	                
	                if (((Number) masterVar.get("isVariantActive")).intValue() == 1) {
	                    activeSubProductsCountAccumulator++;
	                }
	                
	                Map<String, Object> calcHolder = new HashMap<String, Object>();
	                calcHolder.put("label", subName);
	                calcHolder.put("value", totalPrintedForVariant);
	                calcHolder.put("points", variantMonthlyPoints);
	                calcHolder.put("isActive", masterVar.get("isVariantActive"));
	                dynamicCalculatedList.add(calcHolder);
	            }
	            
	            responseFinalResultMap.put("metaActiveSubProductsCount", activeSubProductsCountAccumulator);

	            // Populate localized variant datasets
	            for (Map<String, Object> calcItem : dynamicCalculatedList) {
	                String subName = (String) calcItem.get("label");
	                long totalPrintedForVariant = (Long) calcItem.get("value");
	                List<Long> variantMonthlyPoints = (List<Long>) calcItem.get("points");
	                
	                if (((Number) calcItem.get("isActive")).intValue() == 1 || totalPrintedForVariant > 0) {
	                    pieLabels.add(subName);
	                    pieValues.add(totalPrintedForVariant);
	                    // Use productSpecificTotalPrintedSum to ensure local split sums up to exactly 100.00%
	                    double percentage = productSpecificTotalPrintedSum > 0 ? ((double) totalPrintedForVariant / productSpecificTotalPrintedSum) * 100 : 0.0;
	                    piePercentages.add(String.format("%.2f%%", percentage));
	                }
	                
	                Map<String, Object> seriesDataset = new HashMap<String, Object>();
	                seriesDataset.put("seriesName", subName);
	                seriesDataset.put("dataPointsValues", variantMonthlyPoints);
	                trendDatasetsList.add(seriesDataset);
	            }
	            
	            if (!resolvedMasterList.isEmpty() && resolvedMasterList.get(0).get("leafletPath") != null) {
	                responseFinalResultMap.put("leafletPath", String.valueOf(resolvedMasterList.get(0).get("leafletPath")));
	            } else {
	                responseFinalResultMap.put("leafletPath", "");
	            }
	        } else {
	            // Global Selection Fallbacks Block Configurations
	            responseFinalResultMap.put("metaTotalSubProducts", dynamicColumnsList.size());
	            responseFinalResultMap.put("metaActiveSubProductsCount", dynamicColumnsList.size());
	            responseFinalResultMap.put("leafletPath", "");
	            responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());

	            for (DashBoardDTO col : dynamicColumnsList) {
	                pieLabels.add(col.getColumnHeaderName());
	                long totalColSum = 0;
	                List<Long> points = new ArrayList<Long>();
	                for (Map<String, Object> row : resolvedGridRowsList) {
	                    long val = row.containsKey(col.getColumnKeyProperty()) && row.get(col.getColumnKeyProperty()) != null ? ((Number) row.get(col.getColumnKeyProperty())).longValue() : 0L;
	                    points.add(val);
	                    totalColSum += val;
	                }
	                pieValues.add(totalColSum);
	                double percentage = aggregateGlobalPrintedValue > 0 ? ((double) totalColSum / aggregateGlobalPrintedValue) * 100 : 0.0;
	                piePercentages.add(String.format("%.2f%%", percentage));

	                Map<String, Object> seriesDataset = new HashMap<String, Object>();
	                seriesDataset.put("seriesName", col.getColumnHeaderName());
	                seriesDataset.put("dataPointsValues", points);
	                trendDatasetsList.add(seriesDataset);
	            }
	        }
	        
	        responseFinalResultMap.put("pieLabels", pieLabels);
	        responseFinalResultMap.put("pieValues", pieValues);
	        responseFinalResultMap.put("piePercentages", piePercentages);
	        responseFinalResultMap.put("trendDatasets", trendDatasetsList);

	    } catch (Exception e) {
	        LOG.error("Critical error encountered within metrics processing manager layer: " + e.getMessage(), e);
	    }
	    LOG.info("responseFinalResultMap.toString()"+responseFinalResultMap.toString());
	    return responseFinalResultMap;
	}
//	@SuppressWarnings("unchecked")
//	public Map<String, Object> getAllProductsSummaryMetrics1(String filterMode, String productId, String lineCode, String year, String month, String fromDate, String toDate) {
//	    Map<String, Object> responseFinalResultMap = new HashMap<String, Object>();
//	    try {
//	        boolean isYearWise = "YEAR_WISE".equalsIgnoreCase(filterMode);
//	        boolean isMonthWise = "MONTH_WISE".equalsIgnoreCase(filterMode);
//	        boolean isAllProductsSelected = "ALL".equalsIgnoreCase(productId);
//	        boolean hasLineFilter = lineCode != null && !lineCode.trim().isEmpty();
//	        
//	        String variantMeasureExpression = "UPPER(CONCAT(trx.PRODUCT_NAME, ' ', CAST(trx.PACK_SIZE AS CHAR), ' ', trx.PACK_UNIT))";
//	        
//	        // Target time dimension selection based on filterMode
//	        String targetTimeColumnSelector;
//	        if (isYearWise) {
//	            targetTimeColumnSelector = "MONTHNAME(trx.PRINTED_CODE_SYNC_ON)";
//	        } else if (isMonthWise) {
//	            targetTimeColumnSelector = "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
//	        } else {
//	            targetTimeColumnSelector = "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
//	        }
//	        String timeDimensionAlias = "timeDimensionLabel";
//
//	        String baseProductName = productId;
//	        if (!isAllProductsSelected && productId != null && productId.contains(" ")) {
//	            baseProductName = productId.substring(0, productId.indexOf(" "));
//	        }
//
//	        // ========================================================================
//	        // QUERY PART A: FETCH DYNAMIC MATRIX COLUMN METADATA HEADERS
//	        // ========================================================================
//	        StringBuilder colSql = new StringBuilder();
//	        colSql.append("SELECT ")
//	              .append(variantMeasureExpression).append(" AS columnHeaderName, ")
//	              .append("UPPER(REPLACE(REPLACE(")
//	              .append(variantMeasureExpression)
//	              .append(", ' ', ''), '.', '')) AS columnKeyProperty ")
//	              .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");
//	        
//	        if (!isAllProductsSelected) {
//	            colSql.append("AND trx.PRODUCT_NAME = :baseProductName ");
//	        }
//	        if (hasLineFilter) {
//	            colSql.append("AND trx.LINE_CODE = :lineCode ");
//	        }
//	        colSql.append("GROUP BY trx.PRODUCT_NAME, trx.PACK_SIZE, trx.PACK_UNIT ORDER BY trx.PACK_SIZE ASC");
//	        
//	        SQLQuery columnQuery = hibernateDao.getSession().createSQLQuery(colSql.toString());
//	        columnQuery.addScalar("columnKeyProperty", StringType.INSTANCE);
//	        columnQuery.addScalar("columnHeaderName", StringType.INSTANCE);
//	        columnQuery.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
//	        
//	        if (!isAllProductsSelected) {
//	            columnQuery.setParameter("baseProductName", baseProductName);
//	        }
//	        if (hasLineFilter) {
//	            columnQuery.setParameter("lineCode", lineCode);
//	        }
//	        List<DashBoardDTO> dynamicColumnsList = columnQuery.list();
//	        responseFinalResultMap.put("leftGridColumns", dynamicColumnsList);
//
//	        if (dynamicColumnsList.isEmpty()) {
//	            responseFinalResultMap.put("leftGridRows", new ArrayList<Map<String, Object>>());
//	            responseFinalResultMap.put("chartLabels", new ArrayList<String>());
//	            responseFinalResultMap.put("trendDatasets", new ArrayList<Map<String, Object>>());
//	            responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());
//	            responseFinalResultMap.put("kpiTotalPrintedValue", 0);
//	            responseFinalResultMap.put("metaTotalProducts", 0);
//	            responseFinalResultMap.put("metaTotalSubProducts", 0);
//	            responseFinalResultMap.put("metaActiveSubProductsCount", 0);
//	            return responseFinalResultMap;
//	        }
//
//	        // ========================================================================
//	        // QUERY PART B: CROSS-TAB PRODUCTION SUMMARY MATRIX GRID ROWS
//	        // ========================================================================
//	        StringBuilder rowSqlBuilder = new StringBuilder();
//	        rowSqlBuilder.append("SELECT ").append(targetTimeColumnSelector).append(" AS ").append(timeDimensionAlias).append(", ");
//	        
//	        for (DashBoardDTO col : dynamicColumnsList) {
//	            rowSqlBuilder.append("SUM(CASE WHEN REPLACE(REPLACE(")
//	                     .append(variantMeasureExpression)
//	                     .append(", ' ', ''), '.', '') = '")
//	                     .append(col.getColumnKeyProperty())
//	                     .append("' THEN 1 ELSE 0 END) AS `")
//	                     .append(col.getColumnKeyProperty())
//	                     .append("`, ");
//	        }
//	        rowSqlBuilder.append("COUNT(trx.ID) AS totalPrintedRowSum ");
//	        rowSqlBuilder.append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");
//
//	        if (!isAllProductsSelected) {
//	            rowSqlBuilder.append("AND trx.PRODUCT_NAME = :baseProductName ");
//	        }
//	        if (hasLineFilter) {
//	            rowSqlBuilder.append("AND trx.LINE_CODE = :lineCode ");
//	        }
//	        
//	        if (isYearWise) {
//	            rowSqlBuilder.append("AND trx.CODES_YEAR = :targetYear ")
//	                        .append("GROUP BY MONTH(trx.PRINTED_CODE_SYNC_ON), MONTHNAME(trx.PRINTED_CODE_SYNC_ON) ")
//	                        .append("ORDER BY MONTH(trx.PRINTED_CODE_SYNC_ON) ASC");
//	        } else if (isMonthWise) {
//	            rowSqlBuilder.append("AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ")
//	                        .append("GROUP BY DATE(trx.PRINTED_CODE_SYNC_ON), DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y') ")
//	                        .append("ORDER BY DATE(trx.PRINTED_CODE_SYNC_ON) ASC");
//	        } else {
//	            rowSqlBuilder.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ")
//	                        .append("GROUP BY DATE(trx.PRINTED_CODE_SYNC_ON), DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y') ")
//	                        .append("ORDER BY DATE(trx.PRINTED_CODE_SYNC_ON) ASC");
//	        }
//
//	        SQLQuery rowsDataQuery = hibernateDao.getSession().createSQLQuery(rowSqlBuilder.toString());
//	        rowsDataQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
//
//	        if (!isAllProductsSelected) {
//	            rowsDataQuery.setParameter("baseProductName", baseProductName);
//	        }
//	        if (hasLineFilter) {
//	            rowsDataQuery.setParameter("lineCode", lineCode);
//	        }
//	        
//	        if (isYearWise) {
//	            rowsDataQuery.setParameter("targetYear", year);
//	        } else if (isMonthWise) {
//	            rowsDataQuery.setParameter("targetMonth", month);
//	        } else {
//	            rowsDataQuery.setParameter("startDt", fromDate + " 00:00:00");
//	            rowsDataQuery.setParameter("endDt", toDate + " 23:59:59");
//	        }
//	        
//	        List<Map<String, Object>> resolvedGridRowsList = rowsDataQuery.list();
//	        responseFinalResultMap.put("leftGridRows", resolvedGridRowsList);
//
//	        // ========================================================================
//	        // QUERY PART C: MASTER TOTAL KPI ACCUMULATORS & LINES RUN METRICS
//	        // ========================================================================
//	        long aggregateGlobalPrintedValue = 0;
//	        List<String> chartLabels = new ArrayList<String>();
//	        for (Map<String, Object> entryRow : resolvedGridRowsList) {
//	            chartLabels.add(String.valueOf(entryRow.get(timeDimensionAlias)));
//	            long rowSum = ((Number) (entryRow.get("totalPrintedRowSum") != null ? entryRow.get("totalPrintedRowSum") : 0)).longValue();
//	            aggregateGlobalPrintedValue += rowSum;
//	        }
//
//	        if (isAllProductsSelected) {
//	            try {
//	                String prodCountSql = "SELECT COUNT(DISTINCT trx.PRODUCT_NAME) FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE=1 AND trx.STATUS='PRINTED'";
//	                if (isYearWise) prodCountSql += " AND trx.CODES_YEAR = :targetYear";
//	                else if (isMonthWise) prodCountSql += " AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth";
//	                else prodCountSql += " AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt";
//	                
//	                SQLQuery prodCountQuery = hibernateDao.getSession().createSQLQuery(prodCountSql);
//	                if (isYearWise) prodCountQuery.setParameter("targetYear", year);
//	                else if (isMonthWise) prodCountQuery.setParameter("targetMonth", month);
//	                else {
//	                    prodCountQuery.setParameter("startDt", fromDate + " 00:00:00");
//	                    prodCountQuery.setParameter("endDt", toDate + " 23:59:59");
//	                }
//	                responseFinalResultMap.put("metaTotalProducts", ((Number) prodCountQuery.uniqueResult()).intValue());
//	            } catch (Exception pe) {
//	                responseFinalResultMap.put("metaTotalProducts", 1);
//	            }
//	        } else {
//	            responseFinalResultMap.put("metaTotalProducts", 1);
//	        }
//
//	        try {
//	            StringBuilder linesCountSql = new StringBuilder("SELECT COUNT(DISTINCT CONCAT(LINE_CODE, '-', PLANT_CODE)) FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE ACTIVE=1 AND STATUS='PRINTED' ");
//	            if (!isAllProductsSelected) linesCountSql.append("AND PRODUCT_NAME = :baseProductName ");
//	            if (hasLineFilter) linesCountSql.append("AND LINE_CODE = :lineCode ");
//	            
//	            if (isYearWise) linesCountSql.append("AND CODES_YEAR = :targetYear ");
//	            else if (isMonthWise) linesCountSql.append("AND DATE_FORMAT(PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
//	            else linesCountSql.append("AND PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
//	            
//	            SQLQuery runLinesQuery = hibernateDao.getSession().createSQLQuery(linesCountSql.toString());
//	            if (!isAllProductsSelected) runLinesQuery.setParameter("baseProductName", baseProductName);
//	            if (hasLineFilter) runLinesQuery.setParameter("lineCode", lineCode);
//	            
//	            if (isYearWise) runLinesQuery.setParameter("targetYear", year);
//	            else if (isMonthWise) runLinesQuery.setParameter("targetMonth", month);
//	            else {
//	                runLinesQuery.setParameter("startDt", fromDate + " 00:00:00");
//	                runLinesQuery.setParameter("endDt", toDate + " 23:59:59");
//	            }
//	            responseFinalResultMap.put("metaTotalLinesUsed", ((Number) runLinesQuery.uniqueResult()).intValue());
//	        } catch (Exception le) {
//	            responseFinalResultMap.put("metaTotalLinesUsed", 0);
//	        }
//
//	        responseFinalResultMap.put("chartLabels", chartLabels);
//	        responseFinalResultMap.put("kpiTotalPrintedValue", aggregateGlobalPrintedValue);
//
//	        // ========================================================================
//	        // QUERY PART D: FETCH MASTER REQUISITE CONFIGURATIONS CATALOG LAYOUTS
//	        // ========================================================================
//	        List<String> pieLabels = new ArrayList<String>();
//	        List<Long> pieValues = new ArrayList<Long>();
//	        List<String> piePercentages = new ArrayList<String>();
//	        List<Map<String, Object>> trendDatasetsList = new ArrayList<Map<String, Object>>();
//
//	        if (!isAllProductsSelected) {
//	            StringBuilder masterInfoSql = new StringBuilder();
//	            masterInfoSql.append("SELECT ")
//	                       .append(" pd.PRODUCT_NAME as productName, ")
//	                       .append(" MAX(pm.LEAFLET_PATH) as leafletPath, ")
//	                       .append(" MAX(pm.PRODUCT_IMAGE_PATH) as imagePath, ")
//	                       .append(" MAX(UPPER(CONCAT(pd.PRODUCT_NAME,' ',CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT))) as fullSubProductName, ")
//	                       .append(" MAX(CONCAT(CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT)) as volumeSkuMeasure, ")
//	                       .append(" MAX(pd.MRP) as mrp, ")
//	                       .append(" MAX(pd.UNIT_PRICE) as unitPrice, ")
//	                       .append(" MAX(pm.PRODUCT_CODE) as productCode, ")
//	                       .append(" MAX(pd.MANUFACTURE_DATE) as mfgDate, ")
//	                       .append(" MAX(pd.EXPIRY_DATE) as expDate, ")
//	                       .append(" MAX(pm.MANUFACTURER_NAME) as manufacturerName, ")
//	                       .append(" MAX(pm.CAUTIONARY_SYMBOL) as cautionarySymbol, ")
//	                       .append(" MAX(pm.CUSTOMER_CARE_DETAILS) as customerCareDetails, ")
//	                       .append(" CASE WHEN EXISTS ( ")
//	                       .append("     SELECT 1 FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA sub_trx ")
//	                       .append("     WHERE sub_trx.ACTIVE = 1 AND sub_trx.STATUS = 'PRINTED' ")
//	                       .append("       AND sub_trx.PRODUCT_NAME = pd.PRODUCT_NAME ")
//	                       .append("       AND sub_trx.PACK_SIZE = pd.PACK_SIZE ")
//	                       .append("       AND UPPER(sub_trx.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")
//	                       .append(" ) THEN 1 ELSE 0 END AS isVariantActive ")
//	                       .append(" FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA pd ")
//	                       .append(" LEFT JOIN CENTRAL_DB_PRODUCT_MASTER pm ON pm.PRODUCT_NAME = pd.PRODUCT_NAME AND pm.PACK_SIZE = pd.PACK_SIZE AND UPPER(pm.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")
//	                       .append(" WHERE pd.ACTIVE = 1 AND pd.STATUS = 'PRINTED' AND pd.PRODUCT_NAME = :baseProductName ")
//	                       .append(" GROUP BY pd.PRODUCT_NAME, pd.PACK_SIZE, pd.PACK_UNIT ORDER BY pd.PACK_SIZE ASC ");
//	                       
//	            SQLQuery masterQuery = hibernateDao.getSession().createSQLQuery(masterInfoSql.toString());
//	            masterQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
//	            masterQuery.setParameter("baseProductName", baseProductName);
//	            
//	            List<Map<String, Object>> resolvedMasterList = masterQuery.list();
//	            responseFinalResultMap.put("subProductsGallery", resolvedMasterList);
//	            responseFinalResultMap.put("metaTotalSubProducts", resolvedMasterList.size());
//	            
//	            int activeSubProductsCountAccumulator = 0;
//	            long productSpecificTotalPrintedSum = 0;
//	            
//	            List<Map<String, Object>> dynamicCalculatedList = new ArrayList<Map<String, Object>>();
//	            for (Map<String, Object> masterVar : resolvedMasterList) {
//	                String subName = String.valueOf(masterVar.get("fullSubProductName"));
//	                String cleanLookUpKey = subName.replace(" ", "").replace(".", "").toUpperCase();
//	                
//	                long totalPrintedForVariant = 0;
//	                List<Long> variantMonthlyPoints = new ArrayList<Long>();
//	                
//	                for (Map<String, Object> gridRow : resolvedGridRowsList) {
//	                    long val = gridRow.containsKey(cleanLookUpKey) && gridRow.get(cleanLookUpKey) != null ? ((Number) gridRow.get(cleanLookUpKey)).longValue() : 0L;
//	                    variantMonthlyPoints.add(val);
//	                    totalPrintedForVariant += val;
//	                }
//	                
//	                productSpecificTotalPrintedSum += totalPrintedForVariant;
//	                
//	                if (((Number) masterVar.get("isVariantActive")).intValue() == 1) {
//	                    activeSubProductsCountAccumulator++;
//	                }
//	                
//	                Map<String, Object> calcHolder = new HashMap<String, Object>();
//	                calcHolder.put("label", subName);
//	                calcHolder.put("value", totalPrintedForVariant);
//	                calcHolder.put("points", variantMonthlyPoints);
//	                calcHolder.put("isActive", masterVar.get("isVariantActive"));
//	                dynamicCalculatedList.add(calcHolder);
//	            }
//	            
//	            responseFinalResultMap.put("metaActiveSubProductsCount", activeSubProductsCountAccumulator);
//
//	            for (Map<String, Object> calcItem : dynamicCalculatedList) {
//	                String subName = (String) calcItem.get("label");
//	                long totalPrintedForVariant = (Long) calcItem.get("value");
//	                List<Long> variantMonthlyPoints = (List<Long>) calcItem.get("points");
//	                
//	                if (((Number) calcItem.get("isActive")).intValue() == 1 || totalPrintedForVariant > 0) {
//	                    pieLabels.add(subName);
//	                    pieValues.add(totalPrintedForVariant);
//	                    double percentage = productSpecificTotalPrintedSum > 0 ? ((double) totalPrintedForVariant / productSpecificTotalPrintedSum) * 100 : 0.0;
//	                    piePercentages.add(String.format("%.2f%%", percentage));
//	                }
//	                
//	                Map<String, Object> seriesDataset = new HashMap<String, Object>();
//	                seriesDataset.put("seriesName", subName);
//	                seriesDataset.put("dataPointsValues", variantMonthlyPoints);
//	                trendDatasetsList.add(seriesDataset);
//	            }
//	            
//	            if (!resolvedMasterList.isEmpty() && resolvedMasterList.get(0).get("leafletPath") != null) {
//	                responseFinalResultMap.put("leafletPath", String.valueOf(resolvedMasterList.get(0).get("leafletPath")));
//	            } else {
//	                responseFinalResultMap.put("leafletPath", "");
//	            }
//	        } else {
//	            responseFinalResultMap.put("metaTotalSubProducts", dynamicColumnsList.size());
//	            responseFinalResultMap.put("metaActiveSubProductsCount", dynamicColumnsList.size());
//	            responseFinalResultMap.put("leafletPath", "");
//	            responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());
//
//	            for (DashBoardDTO col : dynamicColumnsList) {
//	                pieLabels.add(col.getColumnHeaderName());
//	                long totalColSum = 0;
//	                List<Long> points = new ArrayList<Long>();
//	                for (Map<String, Object> row : resolvedGridRowsList) {
//	                    long val = row.containsKey(col.getColumnKeyProperty()) && row.get(col.getColumnKeyProperty()) != null ? ((Number) row.get(col.getColumnKeyProperty())).longValue() : 0L;
//	                    points.add(val);
//	                    totalColSum += val;
//	                }
//	                pieValues.add(totalColSum);
//	                double percentage = aggregateGlobalPrintedValue > 0 ? ((double) totalColSum / aggregateGlobalPrintedValue) * 100 : 0.0;
//	                piePercentages.add(String.format("%.2f%%", percentage));
//
//	                Map<String, Object> seriesDataset = new HashMap<String, Object>();
//	                seriesDataset.put("seriesName", col.getColumnHeaderName());
//	                seriesDataset.put("dataPointsValues", points);
//	                trendDatasetsList.add(seriesDataset);
//	            }
//	        }
//	        
//	        responseFinalResultMap.put("pieLabels", pieLabels);
//	        responseFinalResultMap.put("pieValues", pieValues);
//	        responseFinalResultMap.put("piePercentages", piePercentages);
//	        responseFinalResultMap.put("trendDatasets", trendDatasetsList);
//
//	    } catch (Exception e) {
//	        LOG.error("Critical error encountered within metrics processing manager layer: " + e.getMessage(), e);
//	    }
//	    return responseFinalResultMap;
//	}
	
//	@SuppressWarnings("unchecked")
//	public Map<String, Object> getAllProductsSummaryMetrics1(String filterMode, String productId, String lineCode, String year, String month, String fromDate, String toDate) {
//	    Map<String, Object> responseFinalResultMap = new HashMap<String, Object>();
//	    try {
//	        boolean isYearWise = "YEAR_WISE".equalsIgnoreCase(filterMode);
//	        boolean isMonthWise = "MONTH_WISE".equalsIgnoreCase(filterMode);
//	        boolean isAllProductsSelected = "ALL".equalsIgnoreCase(productId);
//	        boolean hasLineFilter = lineCode != null && !lineCode.trim().isEmpty();
//	        
//	        String variantMeasureExpression = "UPPER(CONCAT(trx.PRODUCT_NAME, ' ', CAST(trx.PACK_SIZE AS CHAR), ' ', trx.PACK_UNIT))";
//	        
//	        // Target time dimension selection based on filterMode
//	        String targetTimeColumnSelector;
//	        if (isYearWise) {
//	            targetTimeColumnSelector = "MONTHNAME(trx.PRINTED_CODE_SYNC_ON)";
//	        } else if (isMonthWise) {
//	            targetTimeColumnSelector = "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
//	        } else {
//	            targetTimeColumnSelector = "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
//	        }
//	        String timeDimensionAlias = "timeDimensionLabel";
//
//	        String baseProductName = productId;
//	        if (!isAllProductsSelected && productId != null && productId.contains(" ")) {
//	            baseProductName = productId.substring(0, productId.indexOf(" "));
//	        }
//
//	        // ========================================================================
//	        // QUERY PART A: FETCH DYNAMIC MATRIX COLUMN METADATA HEADERS
//	        // ========================================================================
//	        StringBuilder colSql = new StringBuilder();
//	        colSql.append("SELECT ")
//	              .append(variantMeasureExpression).append(" AS columnHeaderName, ")
//	              .append("UPPER(REPLACE(REPLACE(")
//	              .append(variantMeasureExpression)
//	              .append(", ' ', ''), '.', '')) AS columnKeyProperty ")
//	              .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");
//	        
//	        if (!isAllProductsSelected) {
//	            colSql.append("AND trx.PRODUCT_NAME = :baseProductName ");
//	        }
//	        if (hasLineFilter) {
//	            colSql.append("AND trx.LINE_CODE = :lineCode ");
//	        }
//	        colSql.append("GROUP BY trx.PRODUCT_NAME, trx.PACK_SIZE, trx.PACK_UNIT ORDER BY trx.PACK_SIZE ASC");
//	        
//	        SQLQuery columnQuery = hibernateDao.getSession().createSQLQuery(colSql.toString());
//	        columnQuery.addScalar("columnKeyProperty", StringType.INSTANCE);
//	        columnQuery.addScalar("columnHeaderName", StringType.INSTANCE);
//	        columnQuery.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
//	        
//	        if (!isAllProductsSelected) {
//	            columnQuery.setParameter("baseProductName", baseProductName);
//	        }
//	        if (hasLineFilter) {
//	            columnQuery.setParameter("lineCode", lineCode);
//	        }
//	        List<DashBoardDTO> dynamicColumnsList = columnQuery.list();
//	        responseFinalResultMap.put("leftGridColumns", dynamicColumnsList);
//
//	        if (dynamicColumnsList.isEmpty()) {
//	            responseFinalResultMap.put("leftGridRows", new ArrayList<Map<String, Object>>());
//	            responseFinalResultMap.put("chartLabels", new ArrayList<String>());
//	            responseFinalResultMap.put("trendDatasets", new ArrayList<Map<String, Object>>());
//	            responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());
//	            responseFinalResultMap.put("kpiTotalPrintedValue", 0);
//	            responseFinalResultMap.put("metaTotalProducts", 0);
//	            responseFinalResultMap.put("metaTotalSubProducts", 0);
//	            responseFinalResultMap.put("metaActiveSubProductsCount", 0);
//	            return responseFinalResultMap;
//	        }
//
//	        // ========================================================================
//	        // QUERY PART B: CROSS-TAB PRODUCTION SUMMARY MATRIX GRID ROWS
//	        // ========================================================================
//	        StringBuilder rowSqlBuilder = new StringBuilder();
//	        rowSqlBuilder.append("SELECT ").append(targetTimeColumnSelector).append(" AS ").append(timeDimensionAlias).append(", ");
//	        
//	        for (DashBoardDTO col : dynamicColumnsList) {
//	            rowSqlBuilder.append("SUM(CASE WHEN REPLACE(REPLACE(")
//	                 .append(variantMeasureExpression)
//	                 .append(", ' ', ''), '.', '') = '")
//	                 .append(col.getColumnKeyProperty())
//	                 .append("' THEN 1 ELSE 0 END) AS `")
//	                 .append(col.getColumnKeyProperty())
//	                 .append("`, ");
//	        }
//	        rowSqlBuilder.append("COUNT(trx.ID) AS totalPrintedRowSum ");
//	        rowSqlBuilder.append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");
//
//	        if (!isAllProductsSelected) {
//	            rowSqlBuilder.append("AND trx.PRODUCT_NAME = :baseProductName ");
//	        }
//	        if (hasLineFilter) {
//	            rowSqlBuilder.append("AND trx.LINE_CODE = :lineCode ");
//	        }
//	        
//	        if (isYearWise) {
//	            rowSqlBuilder.append("AND trx.CODES_YEAR = :targetYear ")
//	                        .append("GROUP BY MONTH(trx.PRINTED_CODE_SYNC_ON), MONTHNAME(trx.PRINTED_CODE_SYNC_ON) ")
//	                        .append("ORDER BY MONTH(trx.PRINTED_CODE_SYNC_ON) ASC");
//	        } else if (isMonthWise) {
//	            rowSqlBuilder.append("AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ")
//	                        .append("GROUP BY DATE(trx.PRINTED_CODE_SYNC_ON), DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y') ")
//	                        .append("ORDER BY DATE(trx.PRINTED_CODE_SYNC_ON) ASC");
//	        } else {
//	            rowSqlBuilder.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ")
//	                        .append("GROUP BY DATE(trx.PRINTED_CODE_SYNC_ON), DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y') ")
//	                        .append("ORDER BY DATE(trx.PRINTED_CODE_SYNC_ON) ASC");
//	        }
//
//	        SQLQuery rowsDataQuery = hibernateDao.getSession().createSQLQuery(rowSqlBuilder.toString());
//	        rowsDataQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
//
//	        if (!isAllProductsSelected) {
//	            rowsDataQuery.setParameter("baseProductName", baseProductName);
//	        }
//	        if (hasLineFilter) {
//	            rowsDataQuery.setParameter("lineCode", lineCode);
//	        }
//	        
//	        if (isYearWise) {
//	            rowsDataQuery.setParameter("targetYear", year);
//	        } else if (isMonthWise) {
//	            rowsDataQuery.setParameter("targetMonth", month);
//	        } else {
//	            rowsDataQuery.setParameter("startDt", fromDate + " 00:00:00");
//	            rowsDataQuery.setParameter("endDt", toDate + " 23:59:59");
//	        }
//	        
//	        List<Map<String, Object>> resolvedGridRowsList = rowsDataQuery.list();
//	        responseFinalResultMap.put("leftGridRows", resolvedGridRowsList);
//
//	        // ========================================================================
//	        // QUERY PART C: MASTER TOTAL KPI ACCUMULATORS & LINES RUN METRICS
//	        // ========================================================================
//	        long aggregateGlobalPrintedValue = 0;
//	        List<String> chartLabels = new ArrayList<String>();
//	        for (Map<String, Object> entryRow : resolvedGridRowsList) {
//	            chartLabels.add(String.valueOf(entryRow.get(timeDimensionAlias)));
//	            long rowSum = ((Number) (entryRow.get("totalPrintedRowSum") != null ? entryRow.get("totalPrintedRowSum") : 0)).longValue();
//	            aggregateGlobalPrintedValue += rowSum;
//	        }
//
//	        if (isAllProductsSelected) {
//	            try {
//	                StringBuilder prodCountSql = new StringBuilder("SELECT COUNT(DISTINCT trx.PRODUCT_NAME) FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE=1 AND trx.STATUS='PRINTED'");
//	                
//	                if (hasLineFilter) {
//	                    prodCountSql.append(" AND trx.LINE_CODE = :lineCode");
//	                }
//	                
//	                if (isYearWise) {
//	                    prodCountSql.append(" AND trx.CODES_YEAR = :targetYear");
//	                } else if (isMonthWise) {
//	                    prodCountSql.append(" AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth");
//	                } else {
//	                    prodCountSql.append(" AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt");
//	                }
//	                
//	                SQLQuery prodCountQuery = hibernateDao.getSession().createSQLQuery(prodCountSql.toString());
//	                
//	                if (hasLineFilter) {
//	                    prodCountQuery.setParameter("lineCode", lineCode);
//	                }
//	                if (isYearWise) {
//	                    prodCountQuery.setParameter("targetYear", year);
//	                } else if (isMonthWise) {
//	                    prodCountQuery.setParameter("targetMonth", month);
//	                } else {
//	                    prodCountQuery.setParameter("startDt", fromDate + " 00:00:00");
//	                    prodCountQuery.setParameter("endDt", toDate + " 23:59:59");
//	                }
//	                
//	                responseFinalResultMap.put("metaTotalProducts", ((Number) prodCountQuery.uniqueResult()).intValue());
//	            } catch (Exception pe) {
//	                responseFinalResultMap.put("metaTotalProducts", 1);
//	            }
//	        } else {
//	            responseFinalResultMap.put("metaTotalProducts", 1);
//	        }
//
//	        try {
//	            StringBuilder linesCountSql = new StringBuilder("SELECT COUNT(DISTINCT CONCAT(LINE_CODE, '-', PLANT_CODE)) FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE ACTIVE=1 AND STATUS='PRINTED' ");
//	            if (!isAllProductsSelected) linesCountSql.append("AND PRODUCT_NAME = :baseProductName ");
//	            if (hasLineFilter) linesCountSql.append("AND LINE_CODE = :lineCode ");
//	            
//	            if (isYearWise) linesCountSql.append("AND CODES_YEAR = :targetYear ");
//	            else if (isMonthWise) linesCountSql.append("AND DATE_FORMAT(PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
//	            else linesCountSql.append("AND PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
//	            
//	            SQLQuery runLinesQuery = hibernateDao.getSession().createSQLQuery(linesCountSql.toString());
//	            if (!isAllProductsSelected) runLinesQuery.setParameter("baseProductName", baseProductName);
//	            if (hasLineFilter) runLinesQuery.setParameter("lineCode", lineCode);
//	            
//	            if (isYearWise) runLinesQuery.setParameter("targetYear", year);
//	            else if (isMonthWise) runLinesQuery.setParameter("targetMonth", month);
//	            else {
//	                runLinesQuery.setParameter("startDt", fromDate + " 00:00:00");
//	                runLinesQuery.setParameter("endDt", toDate + " 23:59:59");
//	            }
//	            responseFinalResultMap.put("metaTotalLinesUsed", ((Number) runLinesQuery.uniqueResult()).intValue());
//	        } catch (Exception le) {
//	            responseFinalResultMap.put("metaTotalLinesUsed", 0);
//	        }
//
//	        responseFinalResultMap.put("chartLabels", chartLabels);
//	        responseFinalResultMap.put("kpiTotalPrintedValue", aggregateGlobalPrintedValue);
//
//	        // ========================================================================
//	        // QUERY PART D: FETCH MASTER REQUISITE CONFIGURATIONS CATALOG LAYOUTS
//	        // ========================================================================
//	        List<String> pieLabels = new ArrayList<String>();
//	        List<Long> pieValues = new ArrayList<Long>();
//	        List<String> piePercentages = new ArrayList<String>();
//	        List<Map<String, Object>> trendDatasetsList = new ArrayList<Map<String, Object>>();
//
//	        if (!isAllProductsSelected) {
//	            StringBuilder masterInfoSql = new StringBuilder();
//	            masterInfoSql.append("SELECT ")
//	                       .append(" pd.PRODUCT_NAME as productName, ")
//	                       .append(" MAX(pm.LEAFLET_PATH) as leafletPath, ")
//	                       .append(" MAX(pm.PRODUCT_IMAGE_PATH) as imagePath, ")
//	                       .append(" MAX(UPPER(CONCAT(pd.PRODUCT_NAME,' ',CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT))) as fullSubProductName, ")
//	                       .append(" MAX(CONCAT(CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT)) as volumeSkuMeasure, ")
//	                       .append(" MAX(pd.MRP) as mrp, ")
//	                       .append(" MAX(pd.UNIT_PRICE) as unitPrice, ")
//	                       .append(" MAX(pm.PRODUCT_CODE) as productCode, ")
//	                       .append(" MAX(pd.MANUFACTURE_DATE) as mfgDate, ")
//	                       .append(" MAX(pd.EXPIRY_DATE) as expDate, ")
//	                       .append(" MAX(pm.MANUFACTURER_NAME) as manufacturerName, ")
//	                       .append(" MAX(pm.CAUTIONARY_SYMBOL) as cautionarySymbol, ")
//	                       .append(" MAX(pm.CUSTOMER_CARE_DETAILS) as customerCareDetails, ")
//	                       .append(" CASE WHEN EXISTS ( ")
//	                       .append("    SELECT 1 FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA sub_trx ")
//	                       .append("    WHERE sub_trx.ACTIVE = 1 AND sub_trx.STATUS = 'PRINTED' ")
//	                       .append("      AND sub_trx.PRODUCT_NAME = pd.PRODUCT_NAME ")
//	                       .append("      AND sub_trx.PACK_SIZE = pd.PACK_SIZE ")
//	                       .append("      AND UPPER(sub_trx.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")
//	                       .append(" ) THEN 1 ELSE 0 END AS isVariantActive ")
//	                       .append(" FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA pd ")
//	                       .append(" LEFT JOIN CENTRAL_DB_PRODUCT_MASTER pm ON pm.PRODUCT_NAME = pd.PRODUCT_NAME AND pm.PACK_SIZE = pd.PACK_SIZE AND UPPER(pm.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")
//	                       .append(" WHERE pd.ACTIVE = 1 AND pd.STATUS = 'PRINTED' AND pd.PRODUCT_NAME = :baseProductName ")
//	                       .append(" GROUP BY pd.PRODUCT_NAME, pd.PACK_SIZE, pd.PACK_UNIT ORDER BY pd.PACK_SIZE ASC ");
//	                       
//	            SQLQuery masterQuery = hibernateDao.getSession().createSQLQuery(masterInfoSql.toString());
//	            masterQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
//	            masterQuery.setParameter("baseProductName", baseProductName);
//	            
//	            List<Map<String, Object>> resolvedMasterList = masterQuery.list();
//	            responseFinalResultMap.put("subProductsGallery", resolvedMasterList);
//	            responseFinalResultMap.put("metaTotalSubProducts", resolvedMasterList.size());
//	            
//	            int activeSubProductsCountAccumulator = 0;
//	            long productSpecificTotalPrintedSum = 0;
//	            
//	            List<Map<String, Object>> dynamicCalculatedList = new ArrayList<Map<String, Object>>();
//	            for (Map<String, Object> masterVar : resolvedMasterList) {
//	                String subName = String.valueOf(masterVar.get("fullSubProductName"));
//	                String cleanLookUpKey = subName.replace(" ", "").replace(".", "").toUpperCase();
//	                
//	                long totalPrintedForVariant = 0;
//	                List<Long> variantMonthlyPoints = new ArrayList<Long>();
//	                
//	                for (Map<String, Object> gridRow : resolvedGridRowsList) {
//	                    long val = gridRow.containsKey(cleanLookUpKey) && gridRow.get(cleanLookUpKey) != null ? ((Number) gridRow.get(cleanLookUpKey)).longValue() : 0L;
//	                    variantMonthlyPoints.add(val);
//	                    totalPrintedForVariant += val;
//	                }
//	                
//	                productSpecificTotalPrintedSum += totalPrintedForVariant;
//	                
//	                if (((Number) masterVar.get("isVariantActive")).intValue() == 1) {
//	                    activeSubProductsCountAccumulator++;
//	                }
//	                
//	                Map<String, Object> calcHolder = new HashMap<String, Object>();
//	                calcHolder.put("label", subName);
//	                calcHolder.put("value", totalPrintedForVariant);
//	                calcHolder.put("points", variantMonthlyPoints);
//	                calcHolder.put("isActive", masterVar.get("isVariantActive"));
//	                dynamicCalculatedList.add(calcHolder);
//	            }
//	            
//	            responseFinalResultMap.put("metaActiveSubProductsCount", activeSubProductsCountAccumulator);
//
//	            for (Map<String, Object> calcItem : dynamicCalculatedList) {
//	                String subName = (String) calcItem.get("label");
//	                long totalPrintedForVariant = (Long) calcItem.get("value");
//	                List<Long> variantMonthlyPoints = (List<Long>) calcItem.get("points");
//	                
//	                if (((Number) calcItem.get("isActive")).intValue() == 1 || totalPrintedForVariant > 0) {
//	                    pieLabels.add(subName);
//	                    pieValues.add(totalPrintedForVariant);
//	                    double percentage = productSpecificTotalPrintedSum > 0 ? ((double) totalPrintedForVariant / productSpecificTotalPrintedSum) * 100 : 0.0;
//	                    piePercentages.add(String.format("%.2f%%", percentage));
//	                }
//	                
//	                Map<String, Object> seriesDataset = new HashMap<String, Object>();
//	                seriesDataset.put("seriesName", subName);
//	                seriesDataset.put("dataPointsValues", variantMonthlyPoints);
//	                trendDatasetsList.add(seriesDataset);
//	            }
//	            
//	            if (!resolvedMasterList.isEmpty() && resolvedMasterList.get(0).get("leafletPath") != null) {
//	                responseFinalResultMap.put("leafletPath", String.valueOf(resolvedMasterList.get(0).get("leafletPath")));
//	            } else {
//	                responseFinalResultMap.put("leafletPath", "");
//	            }
//	        } else {
//	            responseFinalResultMap.put("metaTotalSubProducts", dynamicColumnsList.size());
//	            responseFinalResultMap.put("metaActiveSubProductsCount", dynamicColumnsList.size());
//	            responseFinalResultMap.put("leafletPath", "");
//	            responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());
//
//	            for (DashBoardDTO col : dynamicColumnsList) {
//	                pieLabels.add(col.getColumnHeaderName());
//	                long totalColSum = 0;
//	                List<Long> points = new ArrayList<Long>();
//	                for (Map<String, Object> row : resolvedGridRowsList) {
//	                    long val = row.containsKey(col.getColumnKeyProperty()) && row.get(col.getColumnKeyProperty()) != null ? ((Number) row.get(col.getColumnKeyProperty())).longValue() : 0L;
//	                    points.add(val);
//	                    totalColSum += val;
//	                }
//	                pieValues.add(totalColSum);
//	                double percentage = aggregateGlobalPrintedValue > 0 ? ((double) totalColSum / aggregateGlobalPrintedValue) * 100 : 0.0;
//	                piePercentages.add(String.format("%.2f%%", percentage));
//
//	                Map<String, Object> seriesDataset = new HashMap<String, Object>();
//	                seriesDataset.put("seriesName", col.getColumnHeaderName());
//	                seriesDataset.put("dataPointsValues", points);
//	                trendDatasetsList.add(seriesDataset);
//	            }
//	        }
//	        
//	        responseFinalResultMap.put("pieLabels", pieLabels);
//	        responseFinalResultMap.put("pieValues", pieValues);
//	        responseFinalResultMap.put("piePercentages", piePercentages);
//	        responseFinalResultMap.put("trendDatasets", trendDatasetsList);
//
//	    } catch (Exception e) {
//	        LOG.error("Critical error encountered within metrics processing manager layer: " + e.getMessage(), e);
//	    }
//	    return responseFinalResultMap;
//	}
	@SuppressWarnings("unchecked")
	public Map<String, Object> getAllProductsSummaryMetrics2(String filterMode, String productId, String lineCode, String year, String month, String fromDate, String toDate) {
	    Map<String, Object> responseFinalResultMap = new HashMap<String, Object>();
	    try {
	        boolean isYearWise = "YEAR_WISE".equalsIgnoreCase(filterMode);
	        boolean isMonthWise = "MONTH_WISE".equalsIgnoreCase(filterMode);
	        boolean isAllProductsSelected = "ALL".equalsIgnoreCase(productId);
	        boolean hasLineFilter = lineCode != null && !lineCode.trim().isEmpty();

	        StringBuilder sql = new StringBuilder();
	        sql.append("SELECT ")
	           .append("trx.PRODUCT_NAME AS productName, ")
	           .append("UPPER(CONCAT(trx.PRODUCT_NAME, ' ', CAST(trx.PACK_SIZE AS CHAR), ' ', trx.PACK_UNIT)) AS subProductName, ")
	           .append("COUNT(trx.ID) AS printedCount, ")
	           .append("trx.PLANT_CODE AS plantCode, ")
	           .append("trx.LINE_CODE AS lineCode, ")
	           .append("MONTHNAME(trx.PRINTED_CODE_SYNC_ON) AS monthName, ")
	           .append("trx.CODES_YEAR AS codesYear ")
	           .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx ")
	           .append("WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");

	        if (!isAllProductsSelected) {
	            sql.append("AND trx.PRODUCT_NAME = :baseProductName ");
	        }
	        if (hasLineFilter) {
	            sql.append("AND trx.LINE_CODE = :lineCode ");
	        }

	        if (isYearWise) {
	            sql.append("AND trx.CODES_YEAR = :targetYear ");
	        } else if (isMonthWise) {
	            sql.append("AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
	        } else {
	            sql.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
	        }

	        sql.append("GROUP BY trx.PRODUCT_NAME, trx.PACK_SIZE, trx.PACK_UNIT, trx.PLANT_CODE, trx.LINE_CODE, trx.CODES_YEAR, MONTH(trx.PRINTED_CODE_SYNC_ON) ")
	           .append("ORDER BY trx.PRODUCT_NAME ASC, trx.PACK_SIZE ASC");

	        SQLQuery query = hibernateDao.getSession().createSQLQuery(sql.toString());
	        query.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);

	        if (!isAllProductsSelected) {
	            String baseProductName = productId.contains(" ") ? productId.substring(0, productId.indexOf(" ")) : productId;
	            query.setParameter("baseProductName", baseProductName);
	        }
	        if (hasLineFilter) {
	            query.setParameter("lineCode", lineCode);
	        }

	        if (isYearWise) {
	            query.setParameter("targetYear", year);
	        } else if (isMonthWise) {
	            query.setParameter("targetMonth", month);
	        } else {
	            query.setParameter("startDt", fromDate + " 00:00:00");
	            query.setParameter("endDt", toDate + " 23:59:59");
	        }

	        List<Map<String, Object>> rawRows = query.list();
	        responseFinalResultMap.put("detailedRows", rawRows);

	    } catch (Exception e) {
	        LOG.error("Error in getAllProductsSummaryMetrics1: " + e.getMessage(), e);
	    }
	    return responseFinalResultMap;
	}

//	@SuppressWarnings("unchecked")
//	public Map<String, Object> getExcelReportData(String targetGrid, String filterMode, String productId, 
//	        String lineCode, String year, String month, String fromDate, String toDate, String targetMonthRow) {
//	    
//	    Map<String, Object> reportMap = new HashMap<>();
//	    boolean isAllProducts = "ALL".equalsIgnoreCase(productId);
//	    boolean hasLine = lineCode != null && !lineCode.trim().isEmpty();
//	    
//	    StringBuilder sql = new StringBuilder();
//	    sql.append("SELECT ")
//	       .append("trx.PRODUCT_NAME AS productName, ")
//	       .append("UPPER(CONCAT(trx.PRODUCT_NAME, ' ', CAST(trx.PACK_SIZE AS CHAR), ' ', trx.PACK_UNIT)) AS subProductName, ")
//	       .append("COUNT(trx.ID) AS totalPrintedCount, ")
//	       .append("trx.LINE_CODE AS lineCode, ")
//	       .append("COALESCE(trx.PACK_SIZE, 0) AS packSize, ")
//	       .append("DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%b') AS monthName, ")
//	       .append("trx.CODES_YEAR AS codeYear ")
//	       .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx ")
//	       .append("WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");
//
//	    if (!isAllProducts) {
//	        sql.append("AND trx.PRODUCT_NAME = :productId ");
//	    }
//	    if (hasLine) {
//	        sql.append("AND trx.LINE_CODE = :lineCode ");
//	    }
//	    
//	    // Apply Filter Mode conditions
//	    if ("YEAR_WISE".equalsIgnoreCase(filterMode)) {
//	        sql.append("AND trx.CODES_YEAR = :targetYear ");
//	    } else if ("MONTH_WISE".equalsIgnoreCase(filterMode)) {
//	        sql.append("AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
//	    } else if ("DATE_WISE".equalsIgnoreCase(filterMode)) {
//	        sql.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
//	    }
//	    
//	    sql.append("GROUP BY trx.PRODUCT_NAME, trx.PACK_SIZE, trx.PACK_UNIT, trx.LINE_CODE, DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%b'), trx.CODES_YEAR ")
//	       .append("ORDER BY trx.PRODUCT_NAME ASC, trx.PACK_SIZE ASC");
//
//	    SQLQuery query = hibernateDao.getSession().createSQLQuery(sql.toString());
//	    query.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
//
//	    if (!isAllProducts) {
//	        query.setParameter("productId", productId);
//	    }
//	    if (hasLine) {
//	        query.setParameter("lineCode", lineCode);
//	    }
//	    
//	    if ("YEAR_WISE".equalsIgnoreCase(filterMode)) {
//	        query.setParameter("targetYear", year);
//	    } else if ("MONTH_WISE".equalsIgnoreCase(filterMode)) {
//	        query.setParameter("targetMonth", month);
//	    } else if ("DATE_WISE".equalsIgnoreCase(filterMode)) {
//	        query.setParameter("startDt", fromDate + " 00:00:00");
//	        query.setParameter("endDt", toDate + " 23:59:59");
//	    }
//
//	    List<Map<String, Object>> rows = query.list();
//	    reportMap.put("reportRows", rows);
//	    reportMap.put("fromDate", fromDate);
//	    reportMap.put("toDate", toDate);
//	    
//	    return reportMap;
//	}
	@SuppressWarnings("unchecked")
	public Map<String, Object> getExcelReportData(String targetGrid, String filterMode, String productId, 
	        String lineCode, String year, String month, String fromDate, String toDate, String targetMonthRow) {
	    
	    Map<String, Object> reportMap = new HashMap<>();
	    boolean isAllProducts = "ALL".equalsIgnoreCase(productId);
	    boolean hasLine = lineCode != null && !lineCode.trim().isEmpty();
	    
	    StringBuilder sql = new StringBuilder();
	    sql.append("SELECT ")
	       .append("trx.PRODUCT_NAME AS productName, ")
	       .append("UPPER(CONCAT(trx.PRODUCT_NAME, ' ', CAST(trx.PACK_SIZE AS CHAR), ' ', trx.PACK_UNIT)) AS subProductName, ")
	       .append("COUNT(trx.ID) AS totalPrintedCount, ")
	       .append("trx.LINE_CODE AS lineCode, ")
	       .append("COALESCE(trx.PACK_SIZE, 0) AS packSize, ")
	       .append("UPPER(trx.PACK_UNIT) AS packUnit, ") // Added packUnit to distinguish GM/ML vs KG/L
	       .append("DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%b') AS monthName, ")
	       .append("trx.CODES_YEAR AS codeYear ")
	       .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx ")
	       .append("WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");

	    if (!isAllProducts) {
	        sql.append("AND trx.PRODUCT_NAME = :productId ");
	    }
	    if (hasLine) {
	        sql.append("AND trx.LINE_CODE = :lineCode ");
	    }
	    
	    if ("YEAR_WISE".equalsIgnoreCase(filterMode)) {
	        sql.append("AND trx.CODES_YEAR = :targetYear ");
	    } else if ("MONTH_WISE".equalsIgnoreCase(filterMode)) {
	        sql.append("AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
	    } else if ("DATE_WISE".equalsIgnoreCase(filterMode)) {
	        sql.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
	    }
	    
	    sql.append("GROUP BY trx.PRODUCT_NAME, trx.PACK_SIZE, trx.PACK_UNIT, trx.LINE_CODE, DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%b'), trx.CODES_YEAR ")
	       .append("ORDER BY trx.PRODUCT_NAME ASC, trx.PACK_SIZE ASC");

	    SQLQuery query = hibernateDao.getSession().createSQLQuery(sql.toString());
	    query.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);

	    if (!isAllProducts) {
	        query.setParameter("productId", productId);
	    }
	    if (hasLine) {
	        query.setParameter("lineCode", lineCode);
	    }
	    
	    if ("YEAR_WISE".equalsIgnoreCase(filterMode)) {
	        query.setParameter("targetYear", year);
	    } else if ("MONTH_WISE".equalsIgnoreCase(filterMode)) {
	        query.setParameter("targetMonth", month);
	    } else if ("DATE_WISE".equalsIgnoreCase(filterMode)) {
	        query.setParameter("startDt", fromDate + " 00:00:00");
	        query.setParameter("endDt", toDate + " 23:59:59");
	    }

	    List<Map<String, Object>> rows = query.list();
	    reportMap.put("reportRows", rows);
	    reportMap.put("fromDate", fromDate);
	    reportMap.put("toDate", toDate);
	    
	    return reportMap;
	}
//	@SuppressWarnings("unchecked")
//	public List<Map<String, Object>> getAllProductionDataForExport(String productId, String lineCode, String fromDate, String toDate) {
//	    StringBuilder sql = new StringBuilder(
//	        "SELECT id as id, company_name as companyName, plant_code as plantCode, line_code as lineCode, " +
//	        "pack_size as packSize, pack_unit as packUnit, batch_number as batchNumber, manufacture_date as manufactureDate, " +
//	        "expiry_date as expiryDate, mrp as mrp, unit_price as unitPrice, uid_code as uidCode, url as url, " +
//	        "status as status, serial_number as serialNumber, printed_code_sync_on as printedCodeSyncOn, " +
//	        "printed_on as printedOn, line_name as lineName, used as used, " +
//	        "used_date as usedDate, year_of_usage as yearOfUsage, uid_by as uidBy, use_short_url as useShortUrl, " +
//	        "short_url as shortUrl, production_plan_id as productionPlanId, user_id as userId, " +
//	        "no_of_packets as noOfPackets, date_of_test as dateOfTest " +
//	        "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE 1=1 "
//	    );
//	    
//	    boolean hasProduct = (productId != null && !"ALL".equals(productId) && !productId.isEmpty());
//	    boolean hasLine = (lineCode != null && !"ALL".equals(lineCode) && !lineCode.isEmpty());
//	    boolean hasDates = (fromDate != null && !fromDate.isEmpty() && toDate != null && !toDate.isEmpty());
//
//	    if (hasProduct) {
//	        sql.append(" AND product_name = :pId ");
//	    }
//	    if (hasLine) {
//	        sql.append(" AND line_code = :lCode ");
//	    }
//	    if (hasDates) {
//	        sql.append(" AND STR_TO_DATE(printed_on, '%Y-%m-%d') BETWEEN STR_TO_DATE(:fromDate, '%Y-%m-%d') AND STR_TO_DATE(:toDate, '%Y-%m-%d') ");
//	    }
//
//	    SQLQuery query = hibernateDao.getCurrentSession().createSQLQuery(sql.toString());
//	    query.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
//
//	    if (hasProduct) {
//	        query.setParameter("pId", productId);
//	    }
//	    if (hasLine) {
//	        query.setParameter("lCode", lineCode);
//	    }
//	    if (hasDates) {
//	        query.setParameter("fromDate", fromDate);
//	        query.setParameter("toDate", toDate);
//	    }
//
//	    return query.list();
//	}
	@SuppressWarnings("unchecked")
	public void exportLargeDataStreaming(String productId, String lineCode, String fromDate, String toDate, HttpServletResponse response) throws Exception {
	    
	    // Setup SXSSFWorkbook with window size 100 (flushes older rows to disk to save RAM)
	    SXSSFWorkbook workbook = new SXSSFWorkbook(100);
	    workbook.setCompressTempFiles(true);
	    
	    // Styling definitions (created once to save memory)
	    Font headerFont = workbook.createFont();
	    headerFont.setFontName("Calibri");
	    headerFont.setFontHeightInPoints((short) 10);
	    headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);

	    Font dataFont = workbook.createFont();
	    dataFont.setFontName("Calibri");
	    dataFont.setFontHeightInPoints((short) 10);

	    CellStyle centerHeaderStyle = workbook.createCellStyle();
	    centerHeaderStyle.setFont(headerFont);
	    centerHeaderStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
	    centerHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    centerHeaderStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    centerHeaderStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
	    centerHeaderStyle.setBorderBottom(CellStyle.BORDER_THIN);
	    centerHeaderStyle.setBorderTop(CellStyle.BORDER_THIN);
	    centerHeaderStyle.setBorderRight(CellStyle.BORDER_THIN);
	    centerHeaderStyle.setBorderLeft(CellStyle.BORDER_THIN);

	    CellStyle centerDataStyle = workbook.createCellStyle();
	    centerDataStyle.setFont(dataFont);
	    centerDataStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    centerDataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
	    centerDataStyle.setBorderBottom(CellStyle.BORDER_THIN);
	    centerDataStyle.setBorderTop(CellStyle.BORDER_THIN);
	    centerDataStyle.setBorderRight(CellStyle.BORDER_THIN);
	    centerDataStyle.setBorderLeft(CellStyle.BORDER_THIN);

	    String[] headers = {
	        "ID", "COMPANY_NAME", "PLANT_CODE", "LINE_CODE", "PACK_SIZE", "PACK_UNIT", 
	        "BATCH_NUMBER", "MANUFACTURE_DATE", "EXPIRY_DATE", "MRP", "UNIT_PRICE", 
	        "UID_CODE", "URL", "STATUS", "SERIAL_NUMBER", "PRINTED_CODE_SYNC_ON", 
	        "PRINTED_ON", "LINE_NAME", "USED", "USED_DATE", "YEAR_OF_USAGE", "UID_BY", 
	        "USE_SHORT_URL", "SHORT_URL", "PRODUCTION_PLAN_ID", "USER_ID", "NO_OF_PACKETS", "DATE_OF_TEST"
	    };

	    // Database Streaming Query Setup
	    StringBuilder sql = new StringBuilder(
	        "SELECT id, company_name, plant_code, line_code, " +
	        "pack_size, pack_unit, batch_number, manufacture_date, " +
	        "expiry_date, mrp, unit_price, uid_code, url, " +
	        "status, serial_number, printed_code_sync_on, " +
	        "printed_on, line_name, used, " +
	        "used_date, year_of_usage, uid_by, use_short_url, " +
	        "short_url, production_plan_id, user_id, " +
	        "no_of_packets, date_of_test " +
	        "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE 1=1 "
	    );
	    
	    boolean hasProduct = (productId != null && !"ALL".equals(productId) && !productId.isEmpty());
	    boolean hasLine = (lineCode != null && !"ALL".equals(lineCode) && !lineCode.isEmpty());
	    boolean hasDates = (fromDate != null && !fromDate.isEmpty() && toDate != null && !toDate.isEmpty());

	    if (hasProduct) sql.append(" AND product_name = :pId ");
	    if (hasLine) sql.append(" AND line_code = :lCode ");
	    if (hasDates) sql.append(" AND STR_TO_DATE(printed_on, '%Y-%m-%d') BETWEEN STR_TO_DATE(:fromDate, '%Y-%m-%d') AND STR_TO_DATE(:toDate, '%Y-%m-%d') ");

	    org.hibernate.Session session = hibernateDao.getCurrentSession();
	    SQLQuery query = session.createSQLQuery(sql.toString());
	    query.setFetchSize(10000); // Fetch rows in batches from database cursor
	    query.setReadOnly(true);

	    if (hasProduct) query.setParameter("pId", productId);
	    if (hasLine) query.setParameter("lCode", lineCode);
	    if (hasDates) {
	        query.setParameter("fromDate", fromDate);
	        query.setParameter("toDate", toDate);
	    }

	    int sheetIndex = 1;
	    int rowIdx = 0;
	    int maxRowsPerSheet = 400000; // Automatically split into a new sheet every 4 Lakhs records

	    Sheet sheet = workbook.createSheet("Export_Part_" + sheetIndex);
	    
	    // Create initial header row on the first sheet
	    Row headerRow = sheet.createRow(rowIdx++);
	    headerRow.setHeightInPoints(24);
	    for (int i = 0; i < headers.length; i++) {
	        Cell cell = headerRow.createCell(i);
	        cell.setCellValue(headers[i]);
	        cell.setCellStyle(centerHeaderStyle);
	    }

	    ScrollableResults results = query.scroll(ScrollMode.FORWARD_ONLY);
	    try {
	        while (results.next()) {
	            // Sheet splitting check: if current sheet reaches 400,000 rows, create a fresh sheet
	            if (rowIdx >= maxRowsPerSheet) {
	                sheetIndex++;
	                rowIdx = 0;
	                sheet = workbook.createSheet("Export_Part_" + sheetIndex);
	                
	                // Re-create header row on the new sheet
	                headerRow = sheet.createRow(rowIdx++);
	                headerRow.setHeightInPoints(24);
	                for (int i = 0; i < headers.length; i++) {
	                    Cell cell = headerRow.createCell(i);
	                    cell.setCellValue(headers[i]);
	                    cell.setCellStyle(centerHeaderStyle);
	                }
	            }

	            Object[] rowValues = results.get();
	            Row dataRow = sheet.createRow(rowIdx++);

	            for (int i = 0; i < rowValues.length; i++) {
	                Cell cell = dataRow.createCell(i);
	                Object val = rowValues[i];
	                
	                if (val != null) {
	                    if (val instanceof Number) {
	                        cell.setCellValue(((Number) val).doubleValue());
	                    } else {
	                        cell.setCellValue(String.valueOf(val));
	                    }
	                } else {
	                    cell.setCellValue("");
	                }
	                cell.setCellStyle(centerDataStyle);
	            }
	        }
	    } finally {
	        results.close();
	    }

	    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
	    response.setHeader("Content-Disposition", "attachment; filename=Hanvika_Production_Complete_Data_Export.xlsx");
	    
	    workbook.write(response.getOutputStream());
	    workbook.dispose(); // Cleans up temporary disk cache files
	}
	/**
     * Manager method to query a single record from the CENTRAL_DB_PRIMARY_PRODUCTION_DATA table by UID Code
     */
	@SuppressWarnings("unchecked")
	public Map<String, Object> getRecordByUidCode(String uidOrUrl) {

	    StringBuilder sql = new StringBuilder(
	        "SELECT p.id as id, p.product_name as productName, p.company_name as companyName, p.plant_code as plantCode, p.line_code as lineCode, " +
	        "p.pack_size as packSize, p.pack_unit as packUnit, p.batch_number as batchNumber, p.manufacture_date as manufactureDate, " +
	        "p.expiry_date as expiryDate, p.mrp as mrp, p.unit_price as unitPrice, p.uid_code as uidCode, p.url as url, " +
	        "p.status as status, p.serial_number as serialNumber, p.printed_on as printedOn, p.line_name as lineName, " +
	        "p.used as used, p.used_date as usedDate, p.year_of_usage as yearOfUsage, p.uid_by as uidBy, " +
	        "p.use_short_url as useShortUrl, p.short_url as shortUrl, p.production_plan_id as productionPlanId, " +
	        "p.user_id as userId, p.no_of_packets as noOfPackets, p.date_of_test as dateOfTest, " +
	        "m.PRODUCT_IMAGE_PATH as productImagePath, " +
	        "m.LEAFLET_PATH as leafletPath, " +
	        "m.CAUTIONARY_SYMBOL as cautionarySymbol, " +
	        "m.MANUFACTURER_NAME as manufacturerName, " +
	        "m.CUSTOMER_CARE_DETAILS as customerCareDetails, " +
	        "m.PRODUCT_TECHNICAL_NAME as productTechnicalName " +
	        "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA p " +
	        "LEFT JOIN CENTRAL_DB_PRODUCT_MASTER m " +
	        "ON p.product_name = m.PRODUCT_NAME " +
	        "AND p.pack_size = m.PACK_SIZE " +
	        "WHERE (p.uid_code = :uidOrUrl OR p.url = :uidOrUrl) " +
	        "LIMIT 1"
	    );

	    SQLQuery query = hibernateDao.getCurrentSession().createSQLQuery(sql.toString());
	    query.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
	    query.setParameter("uidOrUrl", uidOrUrl);

	    List<Map<String, Object>> resultList = query.list();

	    if (resultList != null && !resultList.isEmpty()) {
	        return resultList.get(0);
	    }

	    return null;
	}
//    @SuppressWarnings("unchecked")
//    public Map<String, Object> getRecordByUidCode(String uidCode) {
//        StringBuilder sql = new StringBuilder(
//            "SELECT id as id, company_name as companyName, plant_code as plantCode, line_code as lineCode, " +
//            "pack_size as packSize, pack_unit as packUnit, batch_number as batchNumber, manufacture_date as manufactureDate, " +
//            "expiry_date as expiryDate, mrp as mrp, unit_price as unitPrice, uid_code as uidCode, url as url, " +
//            "status as status, serial_number as serialNumber, printed_on as printedOn, line_name as lineName, " +
//            "used as used, used_date as usedDate, year_of_usage as yearOfUsage, uid_by as uidBy, " +
//            "use_short_url as useShortUrl, short_url as shortUrl, production_plan_id as productionPlanId, " +
//            "user_id as userId, no_of_packets as noOfPackets, date_of_test as dateOfTest " +
//            "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE uid_code = :uidCode LIMIT 1"
//        );
//
//        SQLQuery query = hibernateDao.getCurrentSession().createSQLQuery(sql.toString());
//        query.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
//        query.setParameter("uidCode", uidCode);
//
//        List<Map<String, Object>> resultList = query.list();
//        if (resultList != null && !resultList.isEmpty()) {
//            return resultList.get(0);
//        }
//        return null;
//    }

    /**
     * Manager method to fetch aggregated monthly production trends for the Analytics line chart
     */
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> getMonthlyProductionTrends() {
        StringBuilder sql = new StringBuilder(
            "SELECT codes_year AS label, COUNT(uid_code) AS count " +
            "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
            "WHERE codes_year IS NOT NULL AND codes_year != '' " +
            "GROUP BY codes_year " +
            "ORDER BY codes_year ASC"
        );

        SQLQuery query = hibernateDao.getCurrentSession().createSQLQuery(sql.toString());
        query.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        return query.list();
    }

    /**
     * Manager method to fetch line-wise distribution breakdown for the Analytics doughnut chart
     */
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> getLineDistributionMetrics() {
        StringBuilder sql = new StringBuilder(
            "SELECT line_code AS lineCode, COUNT(uid_code) AS count " +
            "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
            "WHERE line_code IS NOT NULL AND line_code != '' " +
            "GROUP BY line_code " +
            "ORDER BY count DESC"
        );

        SQLQuery query = hibernateDao.getCurrentSession().createSQLQuery(sql.toString());
        query.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        return query.list();
    }
    /*
     * ============================================================================
     * IMPORTANT - DB INDEX RECOMMENDATION (biggest speed win, do this first):
     * The Java-side fix below removes the N-times-per-row CONCAT/REPLACE/UPPER
     * evaluation, but every query still filters on:
     *      ACTIVE = 1 AND STATUS = 'PRINTED'
     * plus PRODUCT_NAME / LINE_CODE / CODES_YEAR / PRINTED_CODE_SYNC_ON.
     * If these columns are not indexed, the DB is doing a full table scan on
     * every call regardless of how clean the SQL is. Ask your DBA to add:
     *
     *   ALTER TABLE CENTRAL_DB_PRIMARY_PRODUCTION_DATA
     *     ADD INDEX idx_active_status_date (ACTIVE, STATUS, PRINTED_CODE_SYNC_ON);
     *
     *   ALTER TABLE CENTRAL_DB_PRIMARY_PRODUCTION_DATA
     *     ADD INDEX idx_active_status_product (ACTIVE, STATUS, PRODUCT_NAME, LINE_CODE);
     *
     *   ALTER TABLE CENTRAL_DB_PRIMARY_PRODUCTION_DATA
     *     ADD INDEX idx_active_status_year (ACTIVE, STATUS, CODES_YEAR);
     *
     * This alone often turns multi-second scans into millisecond lookups.
     * ============================================================================
     */

    /*
     * ============================================================================
     * WHAT CHANGED FROM THE PREVIOUS VERSION
     * ----------------------------------------------------------------------------
     * Part A (columns), Part B (grid rows - already rewritten to not depend on
     * Part A), Part C (counts) and Part D (master gallery, when a single product
     * is selected) are fully independent of each other - none of them consumes
     * another's result before it can run. Previously they executed strictly
     * sequentially, so total latency = sum of all 3-4 round trips. Here they are
     * dispatched concurrently on a small thread pool, so total latency drops to
     * roughly the slowest single query instead of the sum of all of them.
     *
     * Each parallel task opens its OWN short-lived Hibernate Session (a Session
     * is not thread-safe and the request-bound session can't be shared across
     * threads), runs its read-only query in its own transaction, then closes the
     * session. This is a standard pattern for fan-out read queries.
     *
     * REQUIREMENTS / THINGS TO CHECK BEFORE DEPLOYING THIS:
     *   1. hibernateDao.getSession().getSessionFactory() must be reachable - any
     *      real Hibernate Session exposes getSessionFactory(), so this works
     *      without changing hibernateDao's interface.
     *   2. Your JDBC connection pool needs enough spare connections to support
     *      up to 4 concurrent connections PER in-flight request. If you're
     *      already close to the pool ceiling under load, raise
     *      maximumPoolSize/maxActive accordingly, or this can start throwing
     *      pool-exhaustion timeouts instead of query timeouts.
     *   3. Uses java.util.concurrent.CompletableFuture (Java 8+).
     *   4. The static thread pool below is created once per JVM. If this class
     *      is a Spring singleton bean (normal case), that's fine. If you'd
     *      rather manage its lifecycle via Spring, swap it for an injected
     *      ThreadPoolTaskExecutor bean instead of the static field.
     * ============================================================================
     */

    private static final java.util.concurrent.ExecutorService METRICS_QUERY_EXECUTOR =
            java.util.concurrent.Executors.newFixedThreadPool(4);

//    @SuppressWarnings("unchecked")
//    public Map<String, Object> getAllProductsSummaryMetrics1(String filterMode, String productId, String lineCode, String year, String month, String fromDate, String toDate) {
//        Map<String, Object> responseFinalResultMap = new HashMap<String, Object>();
//        try {
//            final boolean isYearWise = "YEAR_WISE".equalsIgnoreCase(filterMode);
//            final boolean isMonthWise = "MONTH_WISE".equalsIgnoreCase(filterMode);
//            final boolean isAllProductsSelected = "ALL".equalsIgnoreCase(productId);
//            final boolean hasLineFilter = lineCode != null && !lineCode.trim().isEmpty();
//
//            final String variantMeasureExpression = "UPPER(CONCAT(trx.PRODUCT_NAME, ' ', CAST(trx.PACK_SIZE AS CHAR), ' ', trx.PACK_UNIT))";
//            final String variantKeyExpression = "UPPER(REPLACE(REPLACE(" + variantMeasureExpression + ", ' ', ''), '.', ''))";
//
//            final String targetTimeColumnSelector;
//            final String orderKeyExpr;
//            if (isYearWise) {
//                targetTimeColumnSelector = "MONTHNAME(trx.PRINTED_CODE_SYNC_ON)";
//                orderKeyExpr = "MONTH(trx.PRINTED_CODE_SYNC_ON)";
//            } else if (isMonthWise) {
//                targetTimeColumnSelector = "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
//                orderKeyExpr = "DATE(trx.PRINTED_CODE_SYNC_ON)";
//            } else {
//                targetTimeColumnSelector = "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
//                orderKeyExpr = "DATE(trx.PRINTED_CODE_SYNC_ON)";
//            }
//            final String timeDimensionAlias = "timeDimensionLabel";
//
//            String baseProductNameTmp = productId;
//            if (!isAllProductsSelected && productId != null && productId.contains(" ")) {
//                baseProductNameTmp = productId.substring(0, productId.indexOf(" "));
//            }
//            final String baseProductName = baseProductNameTmp;
//
//            final org.hibernate.SessionFactory sessionFactory = hibernateDao.getSession().getSessionFactory();
//
//            // ====================================================================
//            // FAN OUT: dispatch all independent queries at once
//            // ====================================================================
//            java.util.concurrent.CompletableFuture<List<DashBoardDTO>> colFuture =
//                    java.util.concurrent.CompletableFuture.supplyAsync(() ->
//                            fetchDynamicColumns(sessionFactory, variantMeasureExpression, variantKeyExpression,
//                                    isAllProductsSelected, hasLineFilter, baseProductName, lineCode), METRICS_QUERY_EXECUTOR);
//
//            java.util.concurrent.CompletableFuture<List<Map<String, Object>>> rowFuture =
//                    java.util.concurrent.CompletableFuture.supplyAsync(() ->
//                            fetchFlatVariantRows(sessionFactory, targetTimeColumnSelector, orderKeyExpr, variantKeyExpression,
//                                    isAllProductsSelected, hasLineFilter, baseProductName, lineCode,
//                                    isYearWise, isMonthWise, year, month, fromDate, toDate), METRICS_QUERY_EXECUTOR);
//
//            java.util.concurrent.CompletableFuture<Map<String, Object>> countsFuture =
//                    java.util.concurrent.CompletableFuture.supplyAsync(() ->
//                            fetchCounts(sessionFactory, isAllProductsSelected, hasLineFilter, baseProductName, lineCode,
//                                    isYearWise, isMonthWise, year, month, fromDate, toDate), METRICS_QUERY_EXECUTOR);
//
//            java.util.concurrent.CompletableFuture<List<Map<String, Object>>> masterFuture = isAllProductsSelected
//                    ? java.util.concurrent.CompletableFuture.completedFuture(new ArrayList<Map<String, Object>>())
//                    : java.util.concurrent.CompletableFuture.supplyAsync(() ->
//                            fetchMasterInfo(sessionFactory, baseProductName), METRICS_QUERY_EXECUTOR);
//
//            // ====================================================================
//            // QUERY PART A RESULT: dynamic matrix column headers
//            // ====================================================================
//            List<DashBoardDTO> dynamicColumnsList = colFuture.join();
//            responseFinalResultMap.put("leftGridColumns", dynamicColumnsList);
//
//            if (dynamicColumnsList.isEmpty()) {
//                // Let the other in-flight futures complete quietly (don't leak threads/sessions)
//                // but we don't need their results.
//                rowFuture.exceptionally(ex -> null);
//                countsFuture.exceptionally(ex -> null);
//                masterFuture.exceptionally(ex -> null);
//
//                responseFinalResultMap.put("leftGridRows", new ArrayList<Map<String, Object>>());
//                responseFinalResultMap.put("chartLabels", new ArrayList<String>());
//                responseFinalResultMap.put("trendDatasets", new ArrayList<Map<String, Object>>());
//                responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());
//                responseFinalResultMap.put("kpiTotalPrintedValue", 0);
//                responseFinalResultMap.put("metaTotalProducts", 0);
//                responseFinalResultMap.put("metaTotalSubProducts", 0);
//                responseFinalResultMap.put("metaActiveSubProductsCount", 0);
//                return responseFinalResultMap;
//            }
//
//            // ====================================================================
//            // QUERY PART B RESULT: pivot the compact (time, variantKey, count) rows
//            // into the same leftGridRows shape as before.
//            // ====================================================================
//            List<Map<String, Object>> flatVariantCountRows = rowFuture.join();
//
//            java.util.LinkedHashMap<String, Map<String, Object>> pivotedRowsMap = new java.util.LinkedHashMap<String, Map<String, Object>>();
//            for (Map<String, Object> flatRow : flatVariantCountRows) {
//                String timeLabel = String.valueOf(flatRow.get("timeDimensionLabel"));
//                String variantKey = String.valueOf(flatRow.get("variantKey"));
//                long cnt = ((Number) flatRow.get("cnt")).longValue();
//
//                Map<String, Object> gridRow = pivotedRowsMap.get(timeLabel);
//                if (gridRow == null) {
//                    gridRow = new HashMap<String, Object>();
//                    gridRow.put(timeDimensionAlias, timeLabel);
//                    for (DashBoardDTO col : dynamicColumnsList) {
//                        gridRow.put(col.getColumnKeyProperty(), 0L);
//                    }
//                    gridRow.put("totalPrintedRowSum", 0L);
//                    pivotedRowsMap.put(timeLabel, gridRow);
//                }
//                gridRow.put(variantKey, cnt);
//                long prevTotal = ((Number) gridRow.get("totalPrintedRowSum")).longValue();
//                gridRow.put("totalPrintedRowSum", prevTotal + cnt);
//            }
//            List<Map<String, Object>> resolvedGridRowsList = new ArrayList<Map<String, Object>>(pivotedRowsMap.values());
//            responseFinalResultMap.put("leftGridRows", resolvedGridRowsList);
//
//            long aggregateGlobalPrintedValue = 0;
//            List<String> chartLabels = new ArrayList<String>();
//            for (Map<String, Object> entryRow : resolvedGridRowsList) {
//                chartLabels.add(String.valueOf(entryRow.get(timeDimensionAlias)));
//                long rowSum = ((Number) (entryRow.get("totalPrintedRowSum") != null ? entryRow.get("totalPrintedRowSum") : 0)).longValue();
//                aggregateGlobalPrintedValue += rowSum;
//            }
//
//            // ====================================================================
//            // QUERY PART C RESULT: totals
//            // ====================================================================
//            Map<String, Object> countsResult = countsFuture.join();
//            if (isAllProductsSelected) {
//                responseFinalResultMap.put("metaTotalProducts", countsResult.get("metaTotalProducts"));
//                responseFinalResultMap.put("metaTotalLinesUsed", countsResult.get("metaTotalLinesUsed"));
//            } else {
//                responseFinalResultMap.put("metaTotalProducts", 1);
//                responseFinalResultMap.put("metaTotalLinesUsed", countsResult.get("metaTotalLinesUsed"));
//            }
//
//            responseFinalResultMap.put("chartLabels", chartLabels);
//            responseFinalResultMap.put("kpiTotalPrintedValue", aggregateGlobalPrintedValue);
//
//            // ====================================================================
//            // QUERY PART D RESULT: master gallery / per-variant breakdown
//            // ====================================================================
//            List<String> pieLabels = new ArrayList<String>();
//            List<Long> pieValues = new ArrayList<Long>();
//            List<String> piePercentages = new ArrayList<String>();
//            List<Map<String, Object>> trendDatasetsList = new ArrayList<Map<String, Object>>();
//
//            if (!isAllProductsSelected) {
//                List<Map<String, Object>> resolvedMasterList = masterFuture.join();
//                responseFinalResultMap.put("subProductsGallery", resolvedMasterList);
//                responseFinalResultMap.put("metaTotalSubProducts", resolvedMasterList.size());
//
//                int activeSubProductsCountAccumulator = 0;
//                long productSpecificTotalPrintedSum = 0;
//
//                List<Map<String, Object>> dynamicCalculatedList = new ArrayList<Map<String, Object>>();
//                for (Map<String, Object> masterVar : resolvedMasterList) {
//                    String subName = String.valueOf(masterVar.get("fullSubProductName"));
//                    String cleanLookUpKey = subName.replace(" ", "").replace(".", "").toUpperCase();
//
//                    long totalPrintedForVariant = 0;
//                    List<Long> variantMonthlyPoints = new ArrayList<Long>();
//
//                    for (Map<String, Object> gridRow : resolvedGridRowsList) {
//                        long val = gridRow.containsKey(cleanLookUpKey) && gridRow.get(cleanLookUpKey) != null ? ((Number) gridRow.get(cleanLookUpKey)).longValue() : 0L;
//                        variantMonthlyPoints.add(val);
//                        totalPrintedForVariant += val;
//                    }
//
//                    productSpecificTotalPrintedSum += totalPrintedForVariant;
//
//                    if (((Number) masterVar.get("isVariantActive")).intValue() == 1) {
//                        activeSubProductsCountAccumulator++;
//                    }
//
//                    Map<String, Object> calcHolder = new HashMap<String, Object>();
//                    calcHolder.put("label", subName);
//                    calcHolder.put("value", totalPrintedForVariant);
//                    calcHolder.put("points", variantMonthlyPoints);
//                    calcHolder.put("isActive", masterVar.get("isVariantActive"));
//                    dynamicCalculatedList.add(calcHolder);
//                }
//
//                responseFinalResultMap.put("metaActiveSubProductsCount", activeSubProductsCountAccumulator);
//
//                for (Map<String, Object> calcItem : dynamicCalculatedList) {
//                    String subName = (String) calcItem.get("label");
//                    long totalPrintedForVariant = (Long) calcItem.get("value");
//                    List<Long> variantMonthlyPoints = (List<Long>) calcItem.get("points");
//
//                    if (((Number) calcItem.get("isActive")).intValue() == 1 || totalPrintedForVariant > 0) {
//                        pieLabels.add(subName);
//                        pieValues.add(totalPrintedForVariant);
//                        double percentage = productSpecificTotalPrintedSum > 0 ? ((double) totalPrintedForVariant / productSpecificTotalPrintedSum) * 100 : 0.0;
//                        piePercentages.add(String.format("%.2f%%", percentage));
//                    }
//
//                    Map<String, Object> seriesDataset = new HashMap<String, Object>();
//                    seriesDataset.put("seriesName", subName);
//                    seriesDataset.put("dataPointsValues", variantMonthlyPoints);
//                    trendDatasetsList.add(seriesDataset);
//                }
//
//                if (!resolvedMasterList.isEmpty() && resolvedMasterList.get(0).get("leafletPath") != null) {
//                    responseFinalResultMap.put("leafletPath", String.valueOf(resolvedMasterList.get(0).get("leafletPath")));
//                } else {
//                    responseFinalResultMap.put("leafletPath", "");
//                }
//            } else {
//                responseFinalResultMap.put("metaTotalSubProducts", dynamicColumnsList.size());
//                responseFinalResultMap.put("metaActiveSubProductsCount", dynamicColumnsList.size());
//                responseFinalResultMap.put("leafletPath", "");
//                responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());
//
//                for (DashBoardDTO col : dynamicColumnsList) {
//                    pieLabels.add(col.getColumnHeaderName());
//                    long totalColSum = 0;
//                    List<Long> points = new ArrayList<Long>();
//                    for (Map<String, Object> row : resolvedGridRowsList) {
//                        long val = row.containsKey(col.getColumnKeyProperty()) && row.get(col.getColumnKeyProperty()) != null ? ((Number) row.get(col.getColumnKeyProperty())).longValue() : 0L;
//                        points.add(val);
//                        totalColSum += val;
//                    }
//                    pieValues.add(totalColSum);
//                    double percentage = aggregateGlobalPrintedValue > 0 ? ((double) totalColSum / aggregateGlobalPrintedValue) * 100 : 0.0;
//                    piePercentages.add(String.format("%.2f%%", percentage));
//
//                    Map<String, Object> seriesDataset = new HashMap<String, Object>();
//                    seriesDataset.put("seriesName", col.getColumnHeaderName());
//                    seriesDataset.put("dataPointsValues", points);
//                    trendDatasetsList.add(seriesDataset);
//                }
//            }
//
//            responseFinalResultMap.put("pieLabels", pieLabels);
//            responseFinalResultMap.put("pieValues", pieValues);
//            responseFinalResultMap.put("piePercentages", piePercentages);
//            responseFinalResultMap.put("trendDatasets", trendDatasetsList);
//
//        } catch (Exception e) {
//            LOG.error("Critical error encountered within metrics processing manager layer: " + e.getMessage(), e);
//        }
//        return responseFinalResultMap;
//    }
    @SuppressWarnings("unchecked")
    public Map<String, Object> getAllProductsSummaryMetrics1(String filterMode, String productId, String lineCode, String year, String month, String fromDate, String toDate) {
        Map<String, Object> responseFinalResultMap = new HashMap<String, Object>();
        try {
            final boolean isYearWise = "YEAR_WISE".equalsIgnoreCase(filterMode);
            final boolean isMonthWise = "MONTH_WISE".equalsIgnoreCase(filterMode);
            final boolean isAllProductsSelected = "ALL".equalsIgnoreCase(productId);
            final boolean hasLineFilter = lineCode != null && !lineCode.trim().isEmpty();

            final String variantMeasureExpression = "UPPER(CONCAT(trx.PRODUCT_NAME, ' ', CAST(trx.PACK_SIZE AS CHAR), ' ', trx.PACK_UNIT))";
            final String variantKeyExpression = "UPPER(REPLACE(REPLACE(" + variantMeasureExpression + ", ' ', ''), '.', ''))";

            final String targetTimeColumnSelector;
            final String orderKeyExpr;
            if (isYearWise) {
                targetTimeColumnSelector = "MONTHNAME(trx.PRINTED_CODE_SYNC_ON)";
                orderKeyExpr = "MONTH(trx.PRINTED_CODE_SYNC_ON)";
            } else if (isMonthWise) {
                targetTimeColumnSelector = "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
                orderKeyExpr = "DATE(trx.PRINTED_CODE_SYNC_ON)";
            } else {
                targetTimeColumnSelector = "DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%d-%b-%Y')";
                orderKeyExpr = "DATE(trx.PRINTED_CODE_SYNC_ON)";
            }
            final String timeDimensionAlias = "timeDimensionLabel";

            String baseProductNameTmp = productId;
            if (!isAllProductsSelected && productId != null && productId.contains(" ")) {
                baseProductNameTmp = productId.substring(0, productId.indexOf(" "));
            }
            final String baseProductName = baseProductNameTmp;

            final org.hibernate.SessionFactory sessionFactory = hibernateDao.getSession().getSessionFactory();

            // ====================================================================
            // FAN OUT: dispatch all independent queries at once
            // ====================================================================
            java.util.concurrent.CompletableFuture<List<DashBoardDTO>> colFuture =
                    java.util.concurrent.CompletableFuture.supplyAsync(() ->
                            fetchDynamicColumns(sessionFactory, variantMeasureExpression, variantKeyExpression,
                                    isAllProductsSelected, hasLineFilter, baseProductName, lineCode), METRICS_QUERY_EXECUTOR);

            java.util.concurrent.CompletableFuture<List<Map<String, Object>>> rowFuture =
                    java.util.concurrent.CompletableFuture.supplyAsync(() ->
                            fetchFlatVariantRows(sessionFactory, targetTimeColumnSelector, orderKeyExpr, variantKeyExpression,
                                    isAllProductsSelected, hasLineFilter, baseProductName, lineCode,
                                    isYearWise, isMonthWise, year, month, fromDate, toDate), METRICS_QUERY_EXECUTOR);

            // Updated or wrapped to return both total count and the actual distinct line codes list (e.g., ["L1"])
            java.util.concurrent.CompletableFuture<Map<String, Object>> countsFuture =
                    java.util.concurrent.CompletableFuture.supplyAsync(() ->
                            fetchCounts(sessionFactory, isAllProductsSelected, hasLineFilter, baseProductName, lineCode,
                                    isYearWise, isMonthWise, year, month, fromDate, toDate), METRICS_QUERY_EXECUTOR);

            java.util.concurrent.CompletableFuture<List<Map<String, Object>>> masterFuture = isAllProductsSelected
                    ? java.util.concurrent.CompletableFuture.completedFuture(new ArrayList<Map<String, Object>>())
                    : java.util.concurrent.CompletableFuture.supplyAsync(() ->
                            fetchMasterInfo(sessionFactory, baseProductName), METRICS_QUERY_EXECUTOR);

            // ====================================================================
            // QUERY PART A RESULT: dynamic matrix column headers
            // ====================================================================
            List<DashBoardDTO> dynamicColumnsList = colFuture.join();
            responseFinalResultMap.put("leftGridColumns", dynamicColumnsList);

            if (dynamicColumnsList.isEmpty()) {
                rowFuture.exceptionally(ex -> null);
                countsFuture.exceptionally(ex -> null);
                masterFuture.exceptionally(ex -> null);

                responseFinalResultMap.put("leftGridRows", new ArrayList<Map<String, Object>>());
                responseFinalResultMap.put("chartLabels", new ArrayList<String>());
                responseFinalResultMap.put("trendDatasets", new ArrayList<Map<String, Object>>());
                responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());
                responseFinalResultMap.put("kpiTotalPrintedValue", 0);
                responseFinalResultMap.put("metaTotalProducts", 0);
                responseFinalResultMap.put("metaTotalSubProducts", 0);
                responseFinalResultMap.put("metaActiveSubProductsCount", 0);
                responseFinalResultMap.put("metaTotalLinesUsed", 0);
                responseFinalResultMap.put("metaLineCodesList", new ArrayList<String>());
                return responseFinalResultMap;
            }

            // ====================================================================
            // QUERY PART B RESULT: pivot the compact rows
            // ====================================================================
            List<Map<String, Object>> flatVariantCountRows = rowFuture.join();

            java.util.LinkedHashMap<String, Map<String, Object>> pivotedRowsMap = new java.util.LinkedHashMap<String, Map<String, Object>>();
            for (Map<String, Object> flatRow : flatVariantCountRows) {
                String timeLabel = String.valueOf(flatRow.get("timeDimensionLabel"));
                String variantKey = String.valueOf(flatRow.get("variantKey"));
                long cnt = ((Number) flatRow.get("cnt")).longValue();

                Map<String, Object> gridRow = pivotedRowsMap.get(timeLabel);
                if (gridRow == null) {
                    gridRow = new HashMap<String, Object>();
                    gridRow.put(timeDimensionAlias, timeLabel);
                    for (DashBoardDTO col : dynamicColumnsList) {
                        gridRow.put(col.getColumnKeyProperty(), 0L);
                    }
                    gridRow.put("totalPrintedRowSum", 0L);
                    pivotedRowsMap.put(timeLabel, gridRow);
                }
                gridRow.put(variantKey, cnt);
                long prevTotal = ((Number) gridRow.get("totalPrintedRowSum")).longValue();
                gridRow.put("totalPrintedRowSum", prevTotal + cnt);
            }
            List<Map<String, Object>> resolvedGridRowsList = new ArrayList<Map<String, Object>>(pivotedRowsMap.values());
            responseFinalResultMap.put("leftGridRows", resolvedGridRowsList);

            long aggregateGlobalPrintedValue = 0;
            List<String> chartLabels = new ArrayList<String>();
            for (Map<String, Object> entryRow : resolvedGridRowsList) {
                chartLabels.add(String.valueOf(entryRow.get(timeDimensionAlias)));
                long rowSum = ((Number) (entryRow.get("totalPrintedRowSum") != null ? entryRow.get("totalPrintedRowSum") : 0)).longValue();
                aggregateGlobalPrintedValue += rowSum;
            }

            // ====================================================================
            // QUERY PART C RESULT: totals & line codes list mapping
            // ====================================================================
            Map<String, Object> countsResult = countsFuture.join();
            if (isAllProductsSelected) {
                responseFinalResultMap.put("metaTotalProducts", countsResult.get("metaTotalProducts"));
            } else {
                responseFinalResultMap.put("metaTotalProducts", 1);
            }
            
            // Pass counts and exact line code names list to the response map
            responseFinalResultMap.put("metaTotalLinesUsed", countsResult.get("metaTotalLinesUsed"));
            responseFinalResultMap.put("metaLineCodesList", countsResult.get("metaLineCodesList"));

            responseFinalResultMap.put("chartLabels", chartLabels);
            responseFinalResultMap.put("kpiTotalPrintedValue", aggregateGlobalPrintedValue);

            // ====================================================================
            // QUERY PART D RESULT: master gallery / per-variant breakdown
            // ====================================================================
            List<String> pieLabels = new ArrayList<String>();
            List<Long> pieValues = new ArrayList<Long>();
            List<String> piePercentages = new ArrayList<String>();
            List<Map<String, Object>> trendDatasetsList = new ArrayList<Map<String, Object>>();

            if (!isAllProductsSelected) {
                List<Map<String, Object>> resolvedMasterList = masterFuture.join();
                responseFinalResultMap.put("subProductsGallery", resolvedMasterList);
                responseFinalResultMap.put("metaTotalSubProducts", resolvedMasterList.size());

                int activeSubProductsCountAccumulator = 0;
                long productSpecificTotalPrintedSum = 0;

                List<Map<String, Object>> dynamicCalculatedList = new ArrayList<Map<String, Object>>();
                for (Map<String, Object> masterVar : resolvedMasterList) {
                    String subName = String.valueOf(masterVar.get("fullSubProductName"));
                    String cleanLookUpKey = subName.replace(" ", "").replace(".", "").toUpperCase();

                    long totalPrintedForVariant = 0;
                    List<Long> variantMonthlyPoints = new ArrayList<Long>();

                    for (Map<String, Object> gridRow : resolvedGridRowsList) {
                        long val = gridRow.containsKey(cleanLookUpKey) && gridRow.get(cleanLookUpKey) != null ? ((Number) gridRow.get(cleanLookUpKey)).longValue() : 0L;
                        variantMonthlyPoints.add(val);
                        totalPrintedForVariant += val;
                    }

                    productSpecificTotalPrintedSum += totalPrintedForVariant;

                    if (((Number) masterVar.get("isVariantActive")).intValue() == 1) {
                        activeSubProductsCountAccumulator++;
                    }

                    Map<String, Object> calcHolder = new HashMap<String, Object>();
                    calcHolder.put("label", subName);
                    calcHolder.put("value", totalPrintedForVariant);
                    calcHolder.put("points", variantMonthlyPoints);
                    calcHolder.put("isActive", masterVar.get("isVariantActive"));
                    dynamicCalculatedList.add(calcHolder);
                }

                responseFinalResultMap.put("metaActiveSubProductsCount", activeSubProductsCountAccumulator);

                for (Map<String, Object> calcItem : dynamicCalculatedList) {
                    String subName = (String) calcItem.get("label");
                    long totalPrintedForVariant = (Long) calcItem.get("value");
                    List<Long> variantMonthlyPoints = (List<Long>) calcItem.get("points");

                    if (((Number) calcItem.get("isActive")).intValue() == 1 || totalPrintedForVariant > 0) {
                        pieLabels.add(subName);
                        pieValues.add(totalPrintedForVariant);
                        double percentage = productSpecificTotalPrintedSum > 0 ? ((double) totalPrintedForVariant / productSpecificTotalPrintedSum) * 100 : 0.0;
                        piePercentages.add(String.format("%.2f%%", percentage));
                    }

                    Map<String, Object> seriesDataset = new HashMap<String, Object>();
                    seriesDataset.put("seriesName", subName);
                    seriesDataset.put("dataPointsValues", variantMonthlyPoints);
                    trendDatasetsList.add(seriesDataset);
                }

                if (!resolvedMasterList.isEmpty() && resolvedMasterList.get(0).get("leafletPath") != null) {
                    responseFinalResultMap.put("leafletPath", String.valueOf(resolvedMasterList.get(0).get("leafletPath")));
                } else {
                    responseFinalResultMap.put("leafletPath", "");
                }
            } else {
                responseFinalResultMap.put("metaTotalSubProducts", dynamicColumnsList.size());
                responseFinalResultMap.put("metaActiveSubProductsCount", dynamicColumnsList.size());
                responseFinalResultMap.put("leafletPath", "");
                responseFinalResultMap.put("subProductsGallery", new ArrayList<Map<String, Object>>());

                for (DashBoardDTO col : dynamicColumnsList) {
                    pieLabels.add(col.getColumnHeaderName());
                    long totalColSum = 0;
                    List<Long> points = new ArrayList<Long>();
                    for (Map<String, Object> row : resolvedGridRowsList) {
                        long val = row.containsKey(col.getColumnKeyProperty()) && row.get(col.getColumnKeyProperty()) != null ? ((Number) row.get(col.getColumnKeyProperty())).longValue() : 0L;
                        points.add(val);
                        totalColSum += val;
                    }
                    pieValues.add(totalColSum);
                    double percentage = aggregateGlobalPrintedValue > 0 ? ((double) totalColSum / aggregateGlobalPrintedValue) * 100 : 0.0;
                    piePercentages.add(String.format("%.2f%%", percentage));

                    Map<String, Object> seriesDataset = new HashMap<String, Object>();
                    seriesDataset.put("seriesName", col.getColumnHeaderName());
                    seriesDataset.put("dataPointsValues", points);
                    trendDatasetsList.add(seriesDataset);
                }
            }

            responseFinalResultMap.put("pieLabels", pieLabels);
            responseFinalResultMap.put("pieValues", pieValues);
            responseFinalResultMap.put("piePercentages", piePercentages);
            responseFinalResultMap.put("trendDatasets", trendDatasetsList);

        } catch (Exception e) {
            LOG.error("Critical error encountered within metrics processing manager layer: " + e.getMessage(), e);
        }
        return responseFinalResultMap;
    }
    // ============================================================================
    // PARALLEL QUERY HELPERS - each opens/closes its own independent Session
    // ============================================================================

    @SuppressWarnings("unchecked")
    private List<DashBoardDTO> fetchDynamicColumns(org.hibernate.SessionFactory sessionFactory,
            String variantMeasureExpression, String variantKeyExpression,
            boolean isAllProductsSelected, boolean hasLineFilter, String baseProductName, String lineCode) {
        org.hibernate.Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            StringBuilder colSql = new StringBuilder();
            colSql.append("SELECT ")
                  .append(variantMeasureExpression).append(" AS columnHeaderName, ")
                  .append(variantKeyExpression).append(" AS columnKeyProperty ")
                  .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");
            if (!isAllProductsSelected) colSql.append("AND trx.PRODUCT_NAME = :baseProductName ");
            if (hasLineFilter) colSql.append("AND trx.LINE_CODE = :lineCode ");
            colSql.append("GROUP BY trx.PRODUCT_NAME, trx.PACK_SIZE, trx.PACK_UNIT ORDER BY trx.PACK_SIZE ASC");

            SQLQuery columnQuery = session.createSQLQuery(colSql.toString());
            columnQuery.addScalar("columnKeyProperty", StringType.INSTANCE);
            columnQuery.addScalar("columnHeaderName", StringType.INSTANCE);
            columnQuery.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
            if (!isAllProductsSelected) columnQuery.setParameter("baseProductName", baseProductName);
            if (hasLineFilter) columnQuery.setParameter("lineCode", lineCode);

            List<DashBoardDTO> result = columnQuery.list();
            session.getTransaction().commit();
            return result;
        } catch (RuntimeException ex) {
            safeRollback(session);
            throw ex;
        } finally {
            session.close();
        }
    }

    @SuppressWarnings("unchecked")
    private List<Map<String, Object>> fetchFlatVariantRows(org.hibernate.SessionFactory sessionFactory,
            String targetTimeColumnSelector, String orderKeyExpr, String variantKeyExpression,
            boolean isAllProductsSelected, boolean hasLineFilter, String baseProductName, String lineCode,
            boolean isYearWise, boolean isMonthWise, String year, String month, String fromDate, String toDate) {
        org.hibernate.Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            StringBuilder rowSqlBuilder = new StringBuilder();
            rowSqlBuilder.append("SELECT t.timeDimensionLabel AS timeDimensionLabel, t.variantKey AS variantKey, COUNT(*) AS cnt ");
            rowSqlBuilder.append("FROM ( SELECT trx.ID AS ID, ")
                         .append(targetTimeColumnSelector).append(" AS timeDimensionLabel, ")
                         .append(orderKeyExpr).append(" AS orderKey, ")
                         .append(variantKeyExpression).append(" AS variantKey ")
                         .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE = 1 AND trx.STATUS = 'PRINTED' ");

            if (!isAllProductsSelected) rowSqlBuilder.append("AND trx.PRODUCT_NAME = :baseProductName ");
            if (hasLineFilter) rowSqlBuilder.append("AND trx.LINE_CODE = :lineCode ");

            if (isYearWise) {
                rowSqlBuilder.append("AND trx.CODES_YEAR = :targetYear ");
            } else if (isMonthWise) {
                rowSqlBuilder.append("AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
            } else {
                rowSqlBuilder.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
            }

            rowSqlBuilder.append(") t GROUP BY t.timeDimensionLabel, t.orderKey, t.variantKey ORDER BY t.orderKey ASC, t.timeDimensionLabel ASC");

            SQLQuery rowsDataQuery = session.createSQLQuery(rowSqlBuilder.toString());
            rowsDataQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);

            if (!isAllProductsSelected) rowsDataQuery.setParameter("baseProductName", baseProductName);
            if (hasLineFilter) rowsDataQuery.setParameter("lineCode", lineCode);

            if (isYearWise) {
                rowsDataQuery.setParameter("targetYear", year);
            } else if (isMonthWise) {
                rowsDataQuery.setParameter("targetMonth", month);
            } else {
                rowsDataQuery.setParameter("startDt", fromDate + " 00:00:00");
                rowsDataQuery.setParameter("endDt", toDate + " 23:59:59");
            }

            List<Map<String, Object>> result = rowsDataQuery.list();
            session.getTransaction().commit();
            return result;
        } catch (RuntimeException ex) {
            safeRollback(session);
            throw ex;
        } finally {
            session.close();
        }
    }

//    @SuppressWarnings("unchecked")
//    private Map<String, Object> fetchCounts(org.hibernate.SessionFactory sessionFactory,
//            boolean isAllProductsSelected, boolean hasLineFilter, String baseProductName, String lineCode,
//            boolean isYearWise, boolean isMonthWise, String year, String month, String fromDate, String toDate) {
//        Map<String, Object> result = new HashMap<String, Object>();
//
//        if (isAllProductsSelected) {
//            org.hibernate.Session session = sessionFactory.openSession();
//            try {
//                session.beginTransaction();
//                StringBuilder combinedCountSql = new StringBuilder();
//                combinedCountSql.append("SELECT COUNT(DISTINCT trx.PRODUCT_NAME) AS totalProducts, ")
//                                 .append("COUNT(DISTINCT CONCAT(trx.LINE_CODE, '-', trx.PLANT_CODE)) AS totalLines ")
//                                 .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE=1 AND trx.STATUS='PRINTED' ");
//                if (hasLineFilter) combinedCountSql.append("AND trx.LINE_CODE = :lineCode ");
//                if (isYearWise) combinedCountSql.append("AND trx.CODES_YEAR = :targetYear ");
//                else if (isMonthWise) combinedCountSql.append("AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
//                else combinedCountSql.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
//
//                SQLQuery combinedCountQuery = session.createSQLQuery(combinedCountSql.toString());
//                combinedCountQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
//                if (hasLineFilter) combinedCountQuery.setParameter("lineCode", lineCode);
//                if (isYearWise) combinedCountQuery.setParameter("targetYear", year);
//                else if (isMonthWise) combinedCountQuery.setParameter("targetMonth", month);
//                else {
//                    combinedCountQuery.setParameter("startDt", fromDate + " 00:00:00");
//                    combinedCountQuery.setParameter("endDt", toDate + " 23:59:59");
//                }
//
//                Map<String, Object> combinedResult = (Map<String, Object>) combinedCountQuery.uniqueResult();
//                result.put("metaTotalProducts", ((Number) combinedResult.get("totalProducts")).intValue());
//                result.put("metaTotalLinesUsed", ((Number) combinedResult.get("totalLines")).intValue());
//                session.getTransaction().commit();
//            } catch (Exception ce) {
//                safeRollback(session);
//                result.put("metaTotalProducts", 1);
//                result.put("metaTotalLinesUsed", 0);
//            } finally {
//                session.close();
//            }
//        } else {
//            org.hibernate.Session session = sessionFactory.openSession();
//            try {
//                session.beginTransaction();
//                StringBuilder linesCountSql = new StringBuilder("SELECT COUNT(DISTINCT CONCAT(LINE_CODE, '-', PLANT_CODE)) FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE ACTIVE=1 AND STATUS='PRINTED' ");
//                linesCountSql.append("AND PRODUCT_NAME = :baseProductName ");
//                if (hasLineFilter) linesCountSql.append("AND LINE_CODE = :lineCode ");
//                if (isYearWise) linesCountSql.append("AND CODES_YEAR = :targetYear ");
//                else if (isMonthWise) linesCountSql.append("AND DATE_FORMAT(PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
//                else linesCountSql.append("AND PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");
//
//                SQLQuery runLinesQuery = session.createSQLQuery(linesCountSql.toString());
//                runLinesQuery.setParameter("baseProductName", baseProductName);
//                if (hasLineFilter) runLinesQuery.setParameter("lineCode", lineCode);
//                if (isYearWise) runLinesQuery.setParameter("targetYear", year);
//                else if (isMonthWise) runLinesQuery.setParameter("targetMonth", month);
//                else {
//                    runLinesQuery.setParameter("startDt", fromDate + " 00:00:00");
//                    runLinesQuery.setParameter("endDt", toDate + " 23:59:59");
//                }
//                result.put("metaTotalLinesUsed", ((Number) runLinesQuery.uniqueResult()).intValue());
//                session.getTransaction().commit();
//            } catch (Exception le) {
//                safeRollback(session);
//                result.put("metaTotalLinesUsed", 0);
//            } finally {
//                session.close();
//            }
//        }
//        return result;
//    }
    @SuppressWarnings("unchecked")
    private Map<String, Object> fetchCounts(org.hibernate.SessionFactory sessionFactory,
            boolean isAllProductsSelected, boolean hasLineFilter, String baseProductName, String lineCode,
            boolean isYearWise, boolean isMonthWise, String year, String month, String fromDate, String toDate) {
        Map<String, Object> result = new HashMap<String, Object>();
        List<String> lineCodesList = new ArrayList<String>();

        if (isAllProductsSelected) {
            org.hibernate.Session session = sessionFactory.openSession();
            try {
                session.beginTransaction();
                StringBuilder combinedCountSql = new StringBuilder();
                combinedCountSql.append("SELECT COUNT(DISTINCT trx.PRODUCT_NAME) AS totalProducts, ")
                                .append("COUNT(DISTINCT CONCAT(trx.LINE_CODE, '-', trx.PLANT_CODE)) AS totalLines, ")
                                .append("GROUP_CONCAT(DISTINCT trx.LINE_CODE) AS lineCodesStr ")
                                .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA trx WHERE trx.ACTIVE=1 AND trx.STATUS='PRINTED' ");
                if (hasLineFilter) combinedCountSql.append("AND trx.LINE_CODE = :lineCode ");
                if (isYearWise) combinedCountSql.append("AND trx.CODES_YEAR = :targetYear ");
                else if (isMonthWise) combinedCountSql.append("AND DATE_FORMAT(trx.PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
                else combinedCountSql.append("AND trx.PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");

                SQLQuery combinedCountQuery = session.createSQLQuery(combinedCountSql.toString());
                combinedCountQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
                if (hasLineFilter) combinedCountQuery.setParameter("lineCode", lineCode);
                if (isYearWise) combinedCountQuery.setParameter("targetYear", year);
                else if (isMonthWise) combinedCountQuery.setParameter("targetMonth", month);
                else {
                    combinedCountQuery.setParameter("startDt", fromDate + " 00:00:00");
                    combinedCountQuery.setParameter("endDt", toDate + " 23:59:59");
                }

                Map<String, Object> combinedResult = (Map<String, Object>) combinedCountQuery.uniqueResult();
                result.put("metaTotalProducts", ((Number) combinedResult.get("totalProducts")).intValue());
                result.put("metaTotalLinesUsed", ((Number) combinedResult.get("totalLines")).intValue());

                Object lineCodesObj = combinedResult.get("lineCodesStr");
                if (lineCodesObj != null) {
                    String[] codes = lineCodesObj.toString().split(",");
                    for (String c : codes) {
                        if (c != null && !c.trim().isEmpty() && !lineCodesList.contains(c.trim())) {
                            lineCodesList.add(c.trim());
                        }
                    }
                }
                session.getTransaction().commit();
            } catch (Exception ce) {
                safeRollback(session);
                result.put("metaTotalProducts", 1);
                result.put("metaTotalLinesUsed", 0);
            } finally {
                session.close();
            }
        } else {
            org.hibernate.Session session = sessionFactory.openSession();
            try {
                session.beginTransaction();
                StringBuilder linesCountSql = new StringBuilder("SELECT COUNT(DISTINCT CONCAT(LINE_CODE, '-', PLANT_CODE)) AS totalLines, ")
                                              .append("GROUP_CONCAT(DISTINCT LINE_CODE) AS lineCodesStr ")
                                              .append("FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE ACTIVE=1 AND STATUS='PRINTED' ")
                                              .append("AND PRODUCT_NAME = :baseProductName ");
                if (hasLineFilter) linesCountSql.append("AND LINE_CODE = :lineCode ");
                if (isYearWise) linesCountSql.append("AND CODES_YEAR = :targetYear ");
                else if (isMonthWise) linesCountSql.append("AND DATE_FORMAT(PRINTED_CODE_SYNC_ON, '%Y-%m') = :targetMonth ");
                else linesCountSql.append("AND PRINTED_CODE_SYNC_ON BETWEEN :startDt AND :endDt ");

                SQLQuery runLinesQuery = session.createSQLQuery(linesCountSql.toString());
                runLinesQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
                runLinesQuery.setParameter("baseProductName", baseProductName);
                if (hasLineFilter) runLinesQuery.setParameter("lineCode", lineCode);
                if (isYearWise) runLinesQuery.setParameter("targetYear", year);
                else if (isMonthWise) runLinesQuery.setParameter("targetMonth", month);
                else {
                    runLinesQuery.setParameter("startDt", fromDate + " 00:00:00");
                    runLinesQuery.setParameter("endDt", toDate + " 23:59:59");
                }

                Map<String, Object> lineResult = (Map<String, Object>) runLinesQuery.uniqueResult();
                result.put("metaTotalLinesUsed", ((Number) lineResult.get("totalLines")).intValue());

                Object lineCodesObj = lineResult.get("lineCodesStr");
                if (lineCodesObj != null) {
                    String[] codes = lineCodesObj.toString().split(",");
                    for (String c : codes) {
                        if (c != null && !c.trim().isEmpty() && !lineCodesList.contains(c.trim())) {
                            lineCodesList.add(c.trim());
                        }
                    }
                }
                session.getTransaction().commit();
            } catch (Exception le) {
                safeRollback(session);
                result.put("metaTotalLinesUsed", 0);
            } finally {
                session.close();
            }
        }

        // Include the list of actual line codes names so frontend can render like "1 (L1)" or "3 (L1, L3 & L8)"
        result.put("metaLineCodesList", lineCodesList);
        return result;
    }
    @SuppressWarnings("unchecked")
    private List<Map<String, Object>> fetchMasterInfo(org.hibernate.SessionFactory sessionFactory, String baseProductName) {
        org.hibernate.Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            StringBuilder masterInfoSql = new StringBuilder();
            masterInfoSql.append("SELECT ")
                       .append(" pd.PRODUCT_NAME as productName, ")
                       .append(" MAX(pm.LEAFLET_PATH) as leafletPath, ")
                       .append(" MAX(pm.PRODUCT_IMAGE_PATH) as imagePath, ")
                       .append(" MAX(UPPER(CONCAT(pd.PRODUCT_NAME,' ',CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT))) as fullSubProductName, ")
                       .append(" MAX(CONCAT(CAST(pd.PACK_SIZE AS CHAR),' ',pd.PACK_UNIT)) as volumeSkuMeasure, ")
                       .append(" MAX(pd.MRP) as mrp, ")
                       .append(" MAX(pd.UNIT_PRICE) as unitPrice, ")
                       .append(" MAX(pm.PRODUCT_CODE) as productCode, ")
                       .append(" MAX(pd.MANUFACTURE_DATE) as mfgDate, ")
                       .append(" MAX(pd.EXPIRY_DATE) as expDate, ")
                       .append(" MAX(pm.MANUFACTURER_NAME) as manufacturerName, ")
                       .append(" MAX(pm.CAUTIONARY_SYMBOL) as cautionarySymbol, ")
                       .append(" MAX(pm.CUSTOMER_CARE_DETAILS) as customerCareDetails, ")
                       .append(" CASE WHEN EXISTS ( ")
                       .append("    SELECT 1 FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA sub_trx ")
                       .append("    WHERE sub_trx.ACTIVE = 1 AND sub_trx.STATUS = 'PRINTED' ")
                       .append("      AND sub_trx.PRODUCT_NAME = pd.PRODUCT_NAME ")
                       .append("      AND sub_trx.PACK_SIZE = pd.PACK_SIZE ")
                       .append("      AND UPPER(sub_trx.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")
                       .append(" ) THEN 1 ELSE 0 END AS isVariantActive ")
                       .append(" FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA pd ")
                       .append(" LEFT JOIN CENTRAL_DB_PRODUCT_MASTER pm ON pm.PRODUCT_NAME = pd.PRODUCT_NAME AND pm.PACK_SIZE = pd.PACK_SIZE AND UPPER(pm.PACK_UNIT) = UPPER(pd.PACK_UNIT) ")
                       .append(" WHERE pd.ACTIVE = 1 AND pd.STATUS = 'PRINTED' AND pd.PRODUCT_NAME = :baseProductName ")
                       .append(" GROUP BY pd.PRODUCT_NAME, pd.PACK_SIZE, pd.PACK_UNIT ORDER BY pd.PACK_SIZE ASC ");

            SQLQuery masterQuery = session.createSQLQuery(masterInfoSql.toString());
            masterQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
            masterQuery.setParameter("baseProductName", baseProductName);

            List<Map<String, Object>> result = masterQuery.list();
            session.getTransaction().commit();
            return result;
        } catch (RuntimeException ex) {
            safeRollback(session);
            throw ex;
        } finally {
            session.close();
        }
    }

//    private void safeRollback(org.hibernate.Session session) {
//        try {
//            if (session.getTransaction() != null && session.getTransaction().isActive()) {
//                session.getTransaction().rollback();
//            }
//        } catch (Exception ignore) {
//            // best-effort rollback only
//        }
//    }    
    /*
     * ============================================================================
     * DB INDEX RECOMMENDATION (do this first - biggest win):
     *
     *   CREATE INDEX idx_prod_active_name
     *     ON CENTRAL_DB_PRIMARY_PRODUCTION_DATA (ACTIVE, PRODUCT_NAME);
     *
     *   CREATE INDEX idx_prod_active_line
     *     ON CENTRAL_DB_PRIMARY_PRODUCTION_DATA (ACTIVE, LINE_CODE);
     *
     * With these, "SELECT DISTINCT PRODUCT_NAME WHERE ACTIVE=1 ORDER BY ..." and
     * the LINE_CODE equivalent become index-only scans (the engine can walk the
     * index itself to produce both the filter and the distinct/order-by result,
     * "Using index for group-by") instead of scanning + sorting the full table
     * on every call.
     * ============================================================================
     */

    // ----------------------------------------------------------------------------
    // MANAGER LAYER (DashBoardManager)
    // ----------------------------------------------------------------------------

    private static final java.util.concurrent.ExecutorService CATALOG_QUERY_EXECUTOR =
            java.util.concurrent.Executors.newFixedThreadPool(2);

    /**
     * Combined replacement for calling getProductsCatalogList() and
     * getLinesCatalogList() back-to-back. Both queries are independent, so they
     * are dispatched in parallel (each on its own short-lived Session, since a
     * Session isn't thread-safe) instead of running one after the other.
     * Returns a map with the same two lists the service layer already expects:
     *   "products" -> List<DashBoardDTO>
     *   "lines"    -> List<DashBoardDTO>
     */
    public Map<String, Object> getProductsAndLinesCatalog() {
        final org.hibernate.SessionFactory sessionFactory = hibernateDao.getSession().getSessionFactory();

        java.util.concurrent.CompletableFuture<List<DashBoardDTO>> productsFuture =
                java.util.concurrent.CompletableFuture.supplyAsync(
                        () -> runProductsCatalogQuery(sessionFactory), CATALOG_QUERY_EXECUTOR);

        java.util.concurrent.CompletableFuture<List<DashBoardDTO>> linesFuture =
                java.util.concurrent.CompletableFuture.supplyAsync(
                        () -> runLinesCatalogQuery(sessionFactory), CATALOG_QUERY_EXECUTOR);

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("products", productsFuture.join());
        result.put("lines", linesFuture.join());
        return result;
    }

    // Existing single-purpose methods kept as-is (still used elsewhere, and now
    // also usable as-is if you ever need just one of the two lists on their own).
    @SuppressWarnings("unchecked")
    public List<DashBoardDTO> getProductsCatalogList() {
        try {
            String sql = "SELECT DISTINCT PRODUCT_NAME as productName FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA\r\n" +
                    "WHERE ACTIVE = 1 ORDER BY UPPER(PRODUCT_NAME)";
            SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
                    .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
            sqlQuery.addScalar("productName", StringType.INSTANCE);
            return sqlQuery.list();
        } catch (Exception e) {
            LOG.info("" + e.getStackTrace(), e);
            return new ArrayList<DashBoardDTO>();
        }
    }

    @SuppressWarnings("unchecked")
    public List<DashBoardDTO> getLinesCatalogList() {
        try {
            String sql =
                    "SELECT DISTINCT LINE_CODE AS lineCode " +
                    "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
                    "WHERE ACTIVE = 1 " +
                    "ORDER BY LINE_CODE";
            SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession()
                    .createSQLQuery(sql)
                    .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
            sqlQuery.addScalar("lineCode", StringType.INSTANCE);
            return sqlQuery.list();
        } catch (Exception e) {
            LOG.error("Error while loading lines", e);
            return new ArrayList<>();
        }
    }

    // Internal helpers used by the parallel path - identical SQL to the methods
    // above, just running on their own Session so they're safe to call from a
    // background thread.
    @SuppressWarnings("unchecked")
    private List<DashBoardDTO> runProductsCatalogQuery(org.hibernate.SessionFactory sessionFactory) {
        org.hibernate.Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            String sql = "SELECT DISTINCT PRODUCT_NAME as productName FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
                    "WHERE ACTIVE = 1 ORDER BY UPPER(PRODUCT_NAME)";
            SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
                    .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
            sqlQuery.addScalar("productName", StringType.INSTANCE);
            List<DashBoardDTO> result = sqlQuery.list();
            session.getTransaction().commit();
            return result;
        } catch (Exception e) {
            safeRollback(session);
            LOG.info("" + e.getStackTrace(), e);
            return new ArrayList<DashBoardDTO>();
        } finally {
            session.close();
        }
    }

    @SuppressWarnings("unchecked")
    private List<DashBoardDTO> runLinesCatalogQuery(org.hibernate.SessionFactory sessionFactory) {
        org.hibernate.Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            String sql = "SELECT DISTINCT LINE_CODE AS lineCode " +
                    "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA " +
                    "WHERE ACTIVE = 1 " +
                    "ORDER BY LINE_CODE";
            SQLQuery sqlQuery = (SQLQuery) session.createSQLQuery(sql)
                    .setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
            sqlQuery.addScalar("lineCode", StringType.INSTANCE);
            List<DashBoardDTO> result = sqlQuery.list();
            session.getTransaction().commit();
            return result;
        } catch (Exception e) {
            safeRollback(session);
            LOG.error("Error while loading lines", e);
            return new ArrayList<DashBoardDTO>();
        } finally {
            session.close();
        }
    }

    private void safeRollback(org.hibernate.Session session) {
        try {
            if (session.getTransaction() != null && session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
        } catch (Exception ignore) {
            // best-effort rollback only
        }
    }

    // ----------------------------------------------------------------------------
    // SERVICE LAYER (dashboardService) - now calls the single combined manager
    // method instead of two sequential manager calls.
    // ----------------------------------------------------------------------------

    
}
