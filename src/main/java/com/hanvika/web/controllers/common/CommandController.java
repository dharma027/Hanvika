package com.hanvika.web.controllers.common;

import java.util.Hashtable;
import java.util.List;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hanvika.components.AppContext;
import com.hanvika.components.ComboComponent;
import com.hanvika.components.ServiceComponent;
import com.hanvika.utils.GridFilter;

@RestController
public class CommandController {
	private static final Log LOG = LogFactory.getLog(CommandController.class);

	@SuppressWarnings("unused")
	@Autowired
	private GridFilter gridFilter;

	/**
	 * Used to parse sorting information from the request object
	 *
	 * @param request
	 */
	@SuppressWarnings("unused")
	private Vector<String> parseSortInfo(HttpServletRequest request) {
		Vector<String> sortInfo = new Vector<String>();
		try {
			if (request.getParameter("sort") != null)// Example Format for Sorting --
														// [{"property":"dariRecordNo","direction":"ASC"}]
			{
				JSONArray jsonArray = (JSONArray) (new JSONParser()).parse(request.getParameter("sort"));
				JSONObject jsonObject = (JSONObject) jsonArray.get(0);

				sortInfo.add(jsonObject.get("property").toString());
				sortInfo.add(jsonObject.get("direction").toString().toUpperCase());
			}
		} catch (Exception e) {
			LOG.trace(e.getCause(), e);
		}
		return sortInfo;
	}

	/**
	 * Used to parse filter information from the request object
	 * 
	 * @param request This class is specially written for preparing dynamic query
	 *                for Extjs grid based filter Some of this parameters passed
	 *                depends upon the manually written file overrides.js
	 */
	@SuppressWarnings("unused")
	private Hashtable<String, Hashtable<String, String>> parseFilters(HttpServletRequest request) {
		try {
			Hashtable<String, Hashtable<String, String>> map = new Hashtable<String, Hashtable<String, String>>();

			if (request.getParameter("filter") != null) {
				JSONArray jsonArray = (JSONArray) (new JSONParser()).parse(request.getParameter("filter"));
				for (int i = 0; i < jsonArray.size(); i++) {
					JSONObject jsonObject = (JSONObject) jsonArray.get(i);
					String fieldName = (String) jsonObject.get("fieldName");
					String dataType = (String) jsonObject.get("type");
					String searchValue = "";
					JSONArray searchList = new JSONArray();
					if (!"list".equals(dataType)) {
						searchValue = (String) jsonObject.get("value");
					} else {
						searchList = (JSONArray) jsonObject.get("value");
						for (Object s : searchList) {
							searchValue += (("".equals(searchValue)) ? s.toString() : "," + s.toString());
						}
					}

					String operator = (String) jsonObject.get("operator");
					String dateFormat = (String) ("date".equals(dataType) ? jsonObject.get("dateFormat") : "NONE");

					Hashtable<String, String> searchInfo = new Hashtable<String, String>();
					searchInfo.put("DATATYPE", dataType);
					try {
						searchInfo.put("SEARCHVALUE", searchValue);
					} catch (Exception e) {
						// TODO Auto-generated catch block
//							e.printStackTrace();
						LOG.info(e.getCause(), e);
						LOG.info(e.getLocalizedMessage(), e);
					}
					searchInfo.put("OPERATOR", operator);
					searchInfo.put("DATEFORMAT", dateFormat);

					map.put(i + "#" + fieldName, searchInfo);
				}

				return map;
			}
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return null;
	}

	/**
	 * This controller is to work with all the form submissions
	 */
	@RequestMapping("/command")
	public String insert(HttpServletRequest request, @RequestBody String jsonData) {
		try {
			LOG.info("IN COMMAND-->" + jsonData);
			ServiceComponent serviceComponent = (ServiceComponent) AppContext.getApplicationContext()
					.getBean(request.getParameter("actionType"));
			return serviceComponent.insert(jsonData, request.getParameter("extraParams"));
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return "{\"success\":false,\"message\":\"Remote Exception\"}";
		}
	}

	@RequestMapping("/comboData")
	public List<?> getData4Combo(HttpServletRequest request) {
		ComboComponent comboComponent = (ComboComponent) AppContext.getApplicationContext()
				.getBean(request.getParameter("actionType"));
		return comboComponent.getData4Combo(request.getParameter("extraParams"));
	}

	@SuppressWarnings("unused")
	private Hashtable<String, Hashtable<String, String>> parseSearchInfo(String search) {
		try {
			Hashtable<String, Hashtable<String, String>> map = new Hashtable<String, Hashtable<String, String>>();

			if (search != null) {
				JSONArray jsonArray = (JSONArray) (new JSONParser()).parse(search);
				for (int i = 0; i < jsonArray.size(); i++) {
					JSONObject jsonObject = (JSONObject) jsonArray.get(i);
					String fieldName = (String) jsonObject.get("fieldName");
					String dataType = (String) jsonObject.get("type");
					String searchValue = "";
					JSONArray searchList = new JSONArray();
					if (!"list".equals(dataType)) {
						searchValue = (String) jsonObject.get("value");
					} else {
						searchList = (JSONArray) jsonObject.get("value");
						for (Object s : searchList) {
							searchValue += (("".equals(searchValue)) ? s.toString() : "," + s.toString());
						}
					}

					String operator = (String) jsonObject.get("operator");
					String dateFormat = (String) ("date".equals(dataType) ? jsonObject.get("dateFormat") : "NONE");

					Hashtable<String, String> searchInfo = new Hashtable<String, String>();
					searchInfo.put("DATATYPE", dataType);
					searchInfo.put("SEARCHVALUE", searchValue);
					searchInfo.put("OPERATOR", operator);
					searchInfo.put("DATEFORMAT", dateFormat);

					map.put(i + "#" + fieldName, searchInfo);
				}

				return map;
			}
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return null;
	}

}
