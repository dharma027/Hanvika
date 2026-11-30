package com.hanvika.aggregation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;

@Repository
public class AggregationRequestResponseLogManager  extends GenericManager<AggregationRequestResponseLog, Long> {

    @Autowired
    protected HibernateDao hibernateDao;

    public AggregationRequestResponseLogManager() {
        super(AggregationRequestResponseLog.class);
    }
    
    public void saveLog(AggregationRequestResponseLog log) {
        saveOrUpdate(log);
    }
}