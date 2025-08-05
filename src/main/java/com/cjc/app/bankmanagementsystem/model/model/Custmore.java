package com.cjc.app.bankmanagementsystem.model.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.hibernate.annotations.GeneratorType;

@Entity
public class Custmore {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int custmoreId;
	
	@GeneratedValue(strategy = GenerationType.AUTO)
	private String productName;
	private String loanName;
	private String fullName;
	private String emailId;
	private String mobileNo;
	private String pancardNumber;
	private String aadarcardNo;
	private String address;
	private String enterPincode;
	private String cityName;
	public int getCustmoreId() {
		return custmoreId;
	}
	public void setCustmoreId(int custmoreId) {
		this.custmoreId = custmoreId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getLoanName() {
		return loanName;
	}
	public void setLoanName(String loanName) {
		this.loanName = loanName;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getPancardNumber() {
		return pancardNumber;
	}
	public void setPancardNumber(String pancardNumber) {
		this.pancardNumber = pancardNumber;
	}
	public String getAadarcardNo() {
		return aadarcardNo;
	}
	public void setAadarcardNo(String aadarcardNo) {
		this.aadarcardNo = aadarcardNo;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getEnterPincode() {
		return enterPincode;
	}
	public void setEnterPincode(String enterPincode) {
		this.enterPincode = enterPincode;
	}
	public String getCityName() {
		return cityName;
	}
	public void setCityName(String cityName) {
		this.cityName = cityName;
	}
	@Override
	public String toString() {
		return "Custmore [custmoreId=" + custmoreId + ", productName=" + productName + ", loanName=" + loanName
				+ ", fullName=" + fullName + ", emailId=" + emailId + ", mobileNo=" + mobileNo + ", pancardNumber="
				+ pancardNumber + ", aadarcardNo=" + aadarcardNo + ", address=" + address + ", enterPincode="
				+ enterPincode + ", cityName=" + cityName + "]";
	}
	
	
	
	
}
