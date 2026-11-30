package com.hanvika.aggregation;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;

@Repository
public class AggregationManager extends GenericManager<PrimarySecondaryAggregationData, Long> {

	private static final Log LOG = LogFactory.getLog(AggregationManager.class);

	@Autowired
	protected HibernateDao hibernateDao;

	public AggregationManager() {
		super(PrimarySecondaryAggregationData.class);
	}

	/**
	 * Get aggregation record by Secondary UID
	 */
	@SuppressWarnings("unchecked")
	public PrimarySecondaryAggregationData getRecordBySecondaryUID(String secondaryUidCode) {
		String hql = " from PrimarySecondaryAggregationData where active=1 and secondaryUidCode='"+ secondaryUidCode + "' order by id desc ";
		LOG.info("getRecordBySecondaryUID ---> " + hql);
		List<PrimarySecondaryAggregationData> list = find(hql);
		if (list != null) {
			if (list.size() > 0) {
				return list.get(0);
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

	/**
	 * Check duplicate Secondary UID
	 */
	public long getRecordCountBySecondaryUID(String secondaryUidCode) {

		String hql = " select count(*) from PrimarySecondaryAggregationData where active=1 and secondaryUidCode='"
				+ secondaryUidCode + "' ";

		LOG.info("getRecordCountBySecondaryUID ---> " + hql);

		return (long) getCount(hql);
	}

	/**
	 * Get Aggregation by Primary UID
	 */
	@SuppressWarnings("unchecked")
	public List<PrimarySecondaryAggregationData> getRecordsByPrimaryUID(String primaryUidCode) {

		String hql = " from PrimarySecondaryAggregationData where active=1 and primaryUidCode='"
				+ primaryUidCode + "' order by id desc ";

		LOG.info("getRecordsByPrimaryUID ---> " + hql);

		List<PrimarySecondaryAggregationData> list = find(hql);

		return list;
	}
	
	public long getActiveLinksCount(String secondaryUid) {
	    String hql = "select count(*) from PrimarySecondaryAggregationData "+ "where active=1 and secondaryUidCode='" + secondaryUid + "'";
	    return (long) getCount(hql);
	}
	
    @SuppressWarnings("unchecked")
	public PrimarySecondaryAggregationData getRecordByPrimaryUID(String uid) {
	    String hql = " from PrimarySecondaryAggregationData where active=1 and primaryUidCode='" + uid + "' order by id desc";
		List<PrimarySecondaryAggregationData> list = find(hql);
	    return (list != null && !list.isEmpty()) ? list.get(0) : null;
	}
    @SuppressWarnings("unchecked")
    public List<PrimarySecondaryAggregationData> getActiveLinksBySecondaryUid(String secondaryUid) {

        String hql = "from PrimarySecondaryAggregationData "
                   + "where active=1 and secondaryUidCode='" + secondaryUid + "' "
                   + "and isActive=1 order by linkedAt";

        return find(hql);
    }
 
    public String getSecondaryQR(String secondaryUid) {

        String hql = "select secondaryUidCode from PrimarySecondaryAggregationData "
                   + "where secondaryUidCode='" + secondaryUid + "'";

        Object obj = getColumnValue(hql);

        return obj != null ? obj.toString() : null;
    }
    
    
    public String getProductDetailsWithUidCode(String secondaryUid) {

        String hql = "select s.Url from SecondaryPrintedDataDetailsSync s "
                   + "where s.uidCode='" + secondaryUid + "'";

        Object obj = getColumnValue(hql);

        return obj != null ? obj.toString() : null;
    }
}