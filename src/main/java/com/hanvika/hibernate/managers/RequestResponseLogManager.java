package com.hanvika.hibernate.managers;

import org.springframework.stereotype.Repository;
import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.RequestResponseLog;


@Repository
public class RequestResponseLogManager extends GenericManager<RequestResponseLog, Long>
{
    //private static final Log LOG = LogFactory.getLog(RequestResponseLogManager.class);
    public RequestResponseLogManager()
    {
        super(RequestResponseLog.class);
    }
    public void saveLog(RequestResponseLog log) {
        saveOrUpdate(log);
    }
}
