package com.hanvika.web.controllers;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/validator")
public class Validator
{
    @SuppressWarnings("unused")
	private static final Log LOG = LogFactory.getLog(Validator.class);


   /* @RequestMapping(value = "/validateLoginId", method = RequestMethod.POST)
    public String validateLoginId(@RequestParam("value") String value, @RequestParam("id") Long id)
    {
        try
        {
            return mdrInfoService.validateLoginId(value, id);
        }
        catch (Exception e)
        {
            LOG.info(e.getCause(), e);
            return null;
        }
    }*/
    
    /*@RequestMapping(value = "/validateSeasonCalendar", method = RequestMethod.POST)
    public String validateSeasonCalendar(@RequestParam("value") String value, @RequestParam("id") Long id)
    {
        return seasonCalendarService.validateCalendarName(value, id);
    }*/

    /*@RequestMapping(value = "/validateHybridName", method = RequestMethod.POST)
    public String validateHybridName(@RequestParam("value") String value, @RequestParam("id") Long id, @RequestParam("crop") Long crop)
    {
        return hybridInfoService.validateHybridName(value, id, crop);
    }*/

    /*@RequestMapping(value = "/validateMobileNo", method = RequestMethod.POST)
    public String validateMobileNo(@RequestParam("value") String value, @RequestParam("id") Long id)
    {
        return mdrInfoService.validateMobileNo(value, id);
    }*/
    

}
