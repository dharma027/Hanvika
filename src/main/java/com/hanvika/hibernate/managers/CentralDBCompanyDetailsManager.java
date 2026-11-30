package com.hanvika.hibernate.managers;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StringType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.hanvika.dto.CompanyNameDTO;
import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.CentralDBCompanyDetails;

@Repository
public class CentralDBCompanyDetailsManager extends GenericManager<CentralDBCompanyDetails, Long> {

	private static final Log LOG = LogFactory.getLog(CentralDBCompanyDetailsManager.class);
	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;

	public CentralDBCompanyDetailsManager() {
		super(CentralDBCompanyDetails.class);
	}

	@SuppressWarnings("unchecked")
	public CentralDBCompanyDetails getCompanyDetailsByCompanyCode(String companyCode) {
		try {
			String hql = " from CentralDBCompanyDetails where active = 1 and companyId = '" + companyCode
					+ "' order by id desc";
			LOG.info("getCompanyDetailsByCompanyCode==>" + hql);
			List<CentralDBCompanyDetails> companyDetails = find(hql);
			if (companyDetails != null) {
				if (companyDetails.size() > 0) {
					return companyDetails.get(0);
				} else {
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public CentralDBCompanyDetails getCompanyDetailsByCompanyPlantLineCode(String companyCode, String plantCode,
			String lineCode) {
		LOG.info("companyCode==>" + companyCode);
		try {
			String hql = " from CentralDBCompanyDetails where active = 1 and companyId = '" + companyCode
					+ "' and plantId='" + plantCode + "' and lineId='" + lineCode + "' order by id desc";
			LOG.info("getCompanyDetailsByCompanyPlantLineCode==>" + hql);
			List<CentralDBCompanyDetails> companyDetails = find(hql);
			if (companyDetails != null) {
				if (companyDetails.size() > 0) {
					return companyDetails.get(0);
				} else {
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return null;
		}
	}

	public CentralDBCompanyDetails getCompanyDetailsByCompanyId(String companyId) {
		String hql = "from CentralDBCompanyDetails where active = 1 and companyId = '" + companyId
				+ "' order by id desc";
		LOG.info("getCompanyDetailsByCompanyId==>" + hql);
		return (CentralDBCompanyDetails) findObject(hql);
	}

	@SuppressWarnings("unchecked")
	public List<CentralDBCompanyDetails> getActiveCompanies() {
		String hql = "from CentralDBCompanyDetails where active = 1 order by id desc";
		LOG.info("getActiveCompanies==>" + hql);
		return find(hql);
	}

	@SuppressWarnings("unchecked")
	public List<CentralDBCompanyDetails> validateCompanySecureKey(String secureKey) {
		String hql = "from CentralDBCompanyDetails where active = 1 and secureKey = '" + secureKey + "'";
		LOG.info("getCompanyDetailsBySecureKey==>" + hql);
		return find(hql);
	}

	@SuppressWarnings("unchecked")
	public List<CompanyNameDTO> getUniqueCompanies() {
		try {
			String sql = "select distinct COMPANY_NAME as companyName from CENTRAL_DB_COMPANY_DETAILS where active = 1 ";
			LOG.info(" ==> " + sql);
			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(CompanyNameDTO.class));
			sqlQuery.addScalar("companyName", StringType.INSTANCE);
			return sqlQuery.list();
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<CompanyNameDTO>();
		}
	}

	@SuppressWarnings("unchecked")
	public List<CompanyNameDTO> getUniqueCompanyCodeByCompanyName(String companyName) {
		try {
			String sql = "select distinct COMPANY_ID as companyCode from CENTRAL_DB_COMPANY_DETAILS where active = 1 and COMPANY_NAME='"
					+ companyName + "'";
			LOG.info(" ==> " + sql);
			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(CompanyNameDTO.class));
			sqlQuery.addScalar("companyCode", StringType.INSTANCE);
			return sqlQuery.list();
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<CompanyNameDTO>();
		}
	}

	@SuppressWarnings("unchecked")
	public List<CompanyNameDTO> getUniquePlantsByCompanyCode(String companyCode) {
		try {
			String sql = "select distinct PLANT_NAME as plantName from CENTRAL_DB_COMPANY_DETAILS where active = 1 and COMPANY_ID='"
					+ companyCode + "'";
			LOG.info(" ==> " + sql);
			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(CompanyNameDTO.class));
			sqlQuery.addScalar("plantName", StringType.INSTANCE);
			return sqlQuery.list();
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<CompanyNameDTO>();
		}
	}

	public CentralDBCompanyDetails getUniquePlantCodesBycompanyCodePlantName(String companyCode, String plantName) {
		String hql = "from CentralDBCompanyDetails where active = 1 and companyId = '" + companyCode
				+ "' and plantName= '" + plantName + "'";
		LOG.info("==>" + hql);
		return (CentralDBCompanyDetails) findObject(hql);
	}

	@SuppressWarnings("unchecked")
	public List<CompanyNameDTO> getUniqueLineNameBycompanyCodeAndPlantName(String companyCode, String plantName) {
		try {
			String sql = "select distinct LINE_NAME as lineName from CENTRAL_DB_COMPANY_DETAILS where active = 1 and COMPANY_ID= '"
					+ companyCode + "' and PLANT_NAME= '" + plantName + "'";
			LOG.info(" ==> " + sql);
			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(CompanyNameDTO.class));
			sqlQuery.addScalar("lineName", StringType.INSTANCE);
			return sqlQuery.list();
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<CompanyNameDTO>();
		}
	}

	public CentralDBCompanyDetails getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName(String companyCode,
			String plantName, String lineName) {
		String hql = "from CentralDBCompanyDetails where active = 1 and companyId = '" + companyCode
				+ "' and plantName= '" + plantName + "' and lineName= '" + lineName + "'";
		LOG.info("==>" + hql);
		return (CentralDBCompanyDetails) findObject(hql);
	}
	@SuppressWarnings("unchecked")
	public CentralDBCompanyDetails getCompanyDetailsByCompanyCodeAndPlantIdAndLineId(String companyCode,String plantId, String lineId) {
		try {
			String hql = " from CentralDBCompanyDetails where active = 1 and companyId = '" +companyCode+ "'  and plantId = '"+plantId+"' and lineId ='"+lineId+"' order by id desc";
			LOG.info("getCompanyDetailsByCompanyCode==>" + hql);
			List<CentralDBCompanyDetails> companyDetails = find(hql);
			if (companyDetails != null) {
				if (companyDetails.size() > 0) {
					return companyDetails.get(0);
				} else {
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return null;
		}
	}
}
