package com.cjc.app.bankmanagementsystem.model.service;

import org.springframework.stereotype.Service;


import com.cjc.app.bankmanagementsystem.model.model.Custmore;

@Service
public interface CustmoreService {

	void saveCustmoreInfo(Custmore custmore);

	boolean logincheck(String username, String password);

	java.util.List<Custmore> getCustmore();

}
