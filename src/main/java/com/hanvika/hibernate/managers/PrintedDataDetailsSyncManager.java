package com.hanvika.hibernate.managers;

import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hanvika.dto.PrintDataDetailsSyncDTO;
import com.hanvika.dto.ProductDetailsDTO;
import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.PrintedDataDetailsSync;


@Repository
public class PrintedDataDetailsSyncManager extends GenericManager<PrintedDataDetailsSync, Long> {
	private static final Log LOG = LogFactory.getLog(PrintedDataDetailsSyncManager.class);
	@Autowired protected HibernateDao hibernateDao;
	 
	   public PrintedDataDetailsSyncManager()
	   {
	       super(PrintedDataDetailsSync.class);
	   }

	   
	   @SuppressWarnings("unchecked")
		public PrintedDataDetailsSync getRecordByParamsOnScan(ProductDetailsDTO printDto)
		{
			String hql=" from PrintedDataDetailsSync where active=1 and gtinNumber='"+printDto.getGtinNumber().trim()+"' and batchNumber='"+printDto.getBatchNumber().trim()+"' and serialNumber='"+printDto.getSerialNumber().trim()+"' and uidCode='"+printDto.getUid().trim()+"' and status in ('Printed') ";
			LOG.info(""+hql);
			List<PrintedDataDetailsSync> printedData= find(hql);
			if(printedData!=null) {
				if(printedData.size()>0) {
					return printedData.get(0);
				}
				else {
					return null;
				}
			}
			else {
				return null;
			}
		}


	@SuppressWarnings("unchecked")
	public PrintedDataDetailsSync getRecordByParamsOnScanForRejected(PrintDataDetailsSyncDTO prnData)
	{
		String hql=" from PrintedDataDetailsSync where active=1 and gtinNumber='"+prnData.getGtinNumber()+"' and batchNumber='"+prnData.getBatchNumber()+"' and serialNumber='"+prnData.getSerialNo()+"' and uidCode='"+prnData.getUidCode()+"' ";
		List<PrintedDataDetailsSync> printedData= find(hql);
		if(printedData!=null) {
			if(printedData.size()>0) {
				return printedData.get(0);
			}
			else {
				return null;
			}
		}
		else {
			return null;
		}
	}
	public long getRecordCountByUIDCode(String uidCode)
	{
		String hql=" select count(*) from PrintedDataDetailsSync where active=1 and uidCode='"+uidCode+"' ";
		return (long)getCount(hql);
	} 
	
	@SuppressWarnings("unchecked")
	public PrintedDataDetailsSync getProductDetailsWithUidCode(String uidCode) 
	{
		String hql=" from PrintedDataDetailsSync where active=1  and uidCode='"+uidCode+"' order by id desc " ;
		LOG.info("getProductDetailsWithUidCode---**->"+hql);
		List<PrintedDataDetailsSync> li = find(hql);
		return li!=null?(li.size()>0?li.get(0):null):null;
	}
	
}
