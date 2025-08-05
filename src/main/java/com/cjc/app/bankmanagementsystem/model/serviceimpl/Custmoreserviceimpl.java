package com.cjc.app.bankmanagementsystem.model.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.bankmanagementsystem.model.model.Custmore;
import com.cjc.app.bankmanagementsystem.model.netBanking.LoginCredentials;
import com.cjc.app.bankmanagementsystem.model.reposatry.BankReposaitry;
import com.cjc.app.bankmanagementsystem.model.service.CustmoreService;

@Service
public class Custmoreserviceimpl implements CustmoreService {

	@Autowired
	BankReposaitry custmorereposaitry;
	
	@Override
	public void saveCustmoreInfo(Custmore custmore) {
		System.out.println("in sid the service layer");
		System.out.println(custmore);
		custmorereposaitry.save(custmore);
		
	}

	@Override
	public boolean logincheck(String username, String password) {
	 if(LoginCredentials.USSER.equals(username)&& LoginCredentials.PASS.equals(password)) {
		 return true;
	 }
		return false;
	}

	@Override
	public List<Custmore> getCustmore() {
		
		List<Custmore> custmore=(List<Custmore>) custmorereposaitry.findAll();
		return custmore;
	}
	

}
