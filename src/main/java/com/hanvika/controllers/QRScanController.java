package com.hanvika.controllers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.hanvika.dto.ProductDetailsDTO;
import com.hanvika.services.CentralDBService;
import com.hanvika.utils.DateUtils;



@RestController
@RequestMapping(value="/01")
public class QRScanController {

	private static final Log LOG = LogFactory.getLog(QRScanController.class);

	@Autowired private CentralDBService centralDBService;
	
	@RequestMapping("/{str}")
    public ModelAndView scanPage(@PathVariable String str,ModelMap model)
    {
		LOG.info("==SCAN==="+str);
        model.addAttribute("productName", "Almix");
        return new ModelAndView("getProductDetails"); 
    }
	@SuppressWarnings("unused")
	@RequestMapping(value = "/{gtinValue}/{suid}/{year}/{plant}/{line}/{batchno}/{lotno}/{company}/{marketedBy}/{category}/{subCategory}/{product}/{variety}/{noofpacks}/{mfgDate}/{expDate}/{units}/{weight}", method = RequestMethod.GET)
    public ModelAndView getPrimarySecondaryMappingDetails(@PathVariable String gtinValue,@PathVariable String suid,@PathVariable String year,
    		@PathVariable String plant,@PathVariable String line,@PathVariable String batchno,@PathVariable String lotno,
    		@PathVariable String company,@PathVariable String marketedBy,@PathVariable String category,@PathVariable String subCategory,
    		@PathVariable String product,@PathVariable String variety,@PathVariable String noofpacks,@PathVariable String mfgDate,
    		@PathVariable String expDate,@PathVariable String units,@PathVariable String weight,
    		ModelMap model) throws JSONException
    {
		LOG.info("==getPrimarySecondaryMappingDetails==");
    	ProductDetailsDTO printDto = new ProductDetailsDTO();
    	printDto.setGtinNumber(gtinValue);
    	printDto.setUid(suid);
    	printDto.setYear(year);
    	printDto.setPlantNumber(plant);
    	printDto.setLineNumber(line);
    	printDto.setBatchNumber(batchno);
    	printDto.setLotNumber(lotno);
    	printDto.setManufacturerName(company);
    	printDto.setMarketedBy(marketedBy);
    	printDto.setCategory(category);
    	printDto.setSubCategory(subCategory);
    	printDto.setProductName(product);
    	printDto.setVariety(variety);
    	printDto.setNoofpacks(noofpacks);
    	printDto.setMfgDt(mfgDate);
    	printDto.setExpDt(expDate);
    	printDto.setPackUnit(weight+""+units);
    	printDto.setPackSize(new BigDecimal(weight));
    	
    	
    	ProductDetailsDTO prdMaster = centralDBService.getProductDetailsFromMasterByGTIN(gtinValue);
    	
    	model.addAttribute("gtinNumber", gtinValue);
    	model.addAttribute("suid", suid);
    	model.addAttribute("batchNumber", batchno);
    	model.addAttribute("lotNumber", lotno);
    	model.addAttribute("manufacturerName", company);
    	model.addAttribute("marketedBy", marketedBy);
    	model.addAttribute("category", category);
    	model.addAttribute("subCategory", subCategory);
    	model.addAttribute("productName", product);
    	model.addAttribute("variety", variety);
    	model.addAttribute("noofUnits", noofpacks);
        model.addAttribute("mfgDt",DateUtils.convertDateFormatyyMMddToddMMMyyyy(mfgDate));
        model.addAttribute("expDt",DateUtils.convertDateFormatyyMMddToddMMMyyyy(expDate));
        model.addAttribute("packUnit", weight+""+units);
        
        List<String> myList = new ArrayList<>();
	     // Add elements to the list
	     myList.add("https://unlb.co/csd/?id=e1~12_257,2n1nk0rlnih1mmh6,2:N1:27P37:YP22S1217:18-04-2023:3230789227:1275.00:3.00");
	     myList.add("https://unlb.co/csd/?id=e1~12_257,2n1nk0rlnih1mmh6,2:N1:27P37:YP22S1217:18-04-2023:3230789227:1275.00:4.00");
	     myList.add("https://unlb.co/csd/?id=e1~12_257,2n1nk0rlnih1mmh6,2:N1:27P37:YP22S1217:18-04-2023:3230789227:1275.00:5.00");
       
	     
	     model.addAttribute("primaryDataList",myList);
        return new ModelAndView("primarySecondaryMappingDetails"); 
    }

	
	
	
	
	
}
