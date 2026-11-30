package com.hanvika.hibernate.managers;

import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.CentralDB_Products;

@Repository
public class CentralDB_ProductsManager extends GenericManager<CentralDB_Products, Long> {

	private static final Log LOG = LogFactory.getLog(CentralDB_ProductsManager.class);

	public CentralDB_ProductsManager() {
		super(CentralDB_Products.class);
	}
	@SuppressWarnings("unchecked")
	public CentralDB_Products getRecordWithVarietyAndNetQuantity(String variety,String netQuantity,String mrp) 
	{
		String hql=" from CentralDB_Products where varietyName='"+variety+"' and packWeight="+netQuantity+" and mrp='"+(new BigDecimal(mrp))+"'order by id desc " ;
		LOG.info("get Record With Variety And Net Quantity=====================>>"+hql);
		List<CentralDB_Products> li = find(hql);
		return li!=null?(li.size()>0?li.get(0):null):null;
	}
	
}
