<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body style="background-color: white;">
<h1 style="background-color: darkblue;color: white; width: 255px;border-bottom-color: black; height: 65px;">HDFC BANK</h1>
<form  action="custmoreDetils" method="get"><br><br>
<a href="/log" >Login</a>
<div align="right">
    <table style="background-color: rgb(219, 234, 234); font-size: 20px; height: 350px; width: 150px;" >   
        <tr>
            <td>
<h1>Instant Loan Made Easy</h1>
</td>
</tr>
<tr>
   
    <td>
    <input type="hidden" name="custmoreId" value="custmoreId">
<select  name="productName"  style="width: 300px; height: 25px;">
<option value="select" >Select Product Type</option>
    <option value="housing_loan">Housing Loan</option> 
</select>
    </td>
</tr>
<tr>
    <td>
    <select  name="loanName" value="loanName" style="width: 300px; height: 25px;">
    
        <option  value="selectProduct" >Select Product</option>
        
        <option value="plotLoans"  >Plot Loans</option>
<option value="hosueRenovationLoan" >Hosue Renovation Loan</option>
<option value="topUpLoans" >Top Up Loans</option>
<option value="ruralHousingLoans" >Rural Housing Loans</option>
<option value="loanAgainstPropert" >Loan Against Property</option>
<option value="homeLoanBalanceTransfer" >Home Loan Balance Transfer</option>
    </select><br><br>
    
    </td>
</tr>


</table>
<button style="background-color: red;color: whitesmoke;" onclick="alert('dataSelect')">Apply Now</button>
</form>
</body>
</html>