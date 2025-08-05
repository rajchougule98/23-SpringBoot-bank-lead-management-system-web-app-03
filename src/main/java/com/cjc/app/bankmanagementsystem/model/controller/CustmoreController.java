package com.cjc.app.bankmanagementsystem.model.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cjc.app.bankmanagementsystem.model.model.Custmore;
import com.cjc.app.bankmanagementsystem.model.service.CustmoreService;

@Controller
public class CustmoreController {

	@Autowired
	CustmoreService custmoreservice;
	
	
	@RequestMapping(value ="/")
	public String indexPage() {
		
		System.out.println("in side the login page called-controller");
		
		return"index";
	}
	
	@RequestMapping(value="/custmoreDetils")
	public String custmoreDetailsPage() {
		
		System.out.println("controler custmareDetailsPage");
		
		
		return"custmoreinfo";
	}
	@RequestMapping(value="/custmoreinfo")
	public String custmoreInfo(@ModelAttribute Custmore custmore) {
		
		System.out.println("in side the controler page custmore info call");
		System.out.println(custmore);
		custmoreservice.saveCustmoreInfo(custmore);
		return"index";
	}
	@RequestMapping(value="/log")
	public String adminLogin(@RequestParam String username,@RequestParam String password,Model model) {
		System.out.println("Admin Login Page Called");
		System.out.println(username +":"+password);
		boolean logincheck=custmoreservice.logincheck(username,password);
		
		if(logincheck) {
			List<Custmore> cus=custmoreservice.getCustmore();
		model.addAttribute("data", cus);
		return"succses";
		}
		return"index";
	}
	
	
}
