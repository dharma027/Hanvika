package com.hanvika.aggregation;

import javax.servlet.http.HttpServletRequest;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hanvika.dto.ResponseDTO;


/**
 * Aggregation/Reaggregation Sync API
 *
 * Developed by Ravi Kumar Medi on 09-03-2026
 *
 * This API is used to receive aggregation data from the local system(Mobile)
 * and synchronize it with the central database.
 *
 * It accepts JSON data containing primary and secondary UID aggregation
 * details and processes both single and bulk records.
 *
 * The API validates incoming data, checks for duplicate records,
 * and stores the aggregation information in the system.
 * 
 * sama as fallows reaggregation
 */

@RestController
@RequestMapping("/aggregation")
public class AggregationController {
	private static final Log LOG = LogFactory.getLog(AggregationController.class);

   @Autowired
   private AggregationService aggregationService;
   // validation
   @RequestMapping(value = "/validate-primary", method = RequestMethod.POST)
   public ResponseDTO validatingPrimaryUidCode(HttpServletRequest request, @RequestBody String jsonData)throws JSONException {
       ResponseDTO resp = new ResponseDTO();
       LOG.info("/validate-primary");
       try {
           resp = aggregationService.validatingPrimaryUidCode(resp, jsonData);
       } catch (Exception e) {
           LOG.error(e.getCause(), e);
       }
       return resp;
   } 
// mapping
   @RequestMapping(value = "/aggregate", method = RequestMethod.POST)
   public ResponseDTO aggregate(HttpServletRequest request, @RequestBody String jsonData) throws JSONException {
       ResponseDTO resp = new ResponseDTO();
       LOG.info("[AGG_API] Entering aggregate/reaggregate API");
       try {
           resp = aggregationService.processAggregationOperation(resp, jsonData);
       } catch (Exception e) {
           LOG.error("[AGG_API] Error processing request", e);
       }
       return resp;
   }
   
   //primary mapping with secondary
   @RequestMapping(value = "/validate", method = RequestMethod.POST)
   public ResponseDTO validateBags(HttpServletRequest request, @RequestBody String jsonData) throws JSONException {
       ResponseDTO resp = new ResponseDTO();
       LOG.info("[VALIDATE_API] Entering validate bag completeness API");
       try {
           resp = aggregationService.validateBagCompleteness(resp, jsonData);
       } catch (Exception e) {
           LOG.error("[VALIDATE_API] Error in validate API", e);
       }
       return resp;
   }
   
   @RequestMapping(value = "/secondary/{uid}", method = RequestMethod.GET)
   public ResponseDTO searchSecondary(@PathVariable("uid") String uid) {
       ResponseDTO resp = new ResponseDTO();
       LOG.info("[SEARCH_SECONDARY_API] Searching secondary bag for UID : " + uid);
       try {
           resp = aggregationService.searchSecondaryBag(resp, uid);
       } catch (Exception e) {
           LOG.error("[SEARCH_SECONDARY_API] Error searching secondary UID", e);
       }
       return resp;
   }
}