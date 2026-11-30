package com.hanvika.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
@RequestMapping("/mobile/api")
public class BarCodeController {

	@RequestMapping(value = "/barCodeMethod", method = RequestMethod.POST)
	@ResponseBody
	public String barCodeMethod(@RequestParam("barCode") String barCode) throws Exception
	{
		return barCode;
	}
}