package com.mf.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.internal.util.StringHelper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.google.gson.Gson;
import com.mf.amfi.response.ApiCalculatorAssetAllocation;
import com.mf.amfi.response.ApiCalculatorCompositePlanner;
import com.mf.amfi.response.ApiCalculatorCompounding;
import com.mf.amfi.response.ApiCalculatorEPF;
import com.mf.amfi.response.ApiCalculatorEPFTable;
import com.mf.amfi.response.ApiCalculatorEducationPlanner;
import com.mf.amfi.response.ApiCalculatorGoalBasedTopupSIP;
import com.mf.amfi.response.ApiCalculatorGoalSetting;
import com.mf.amfi.response.ApiCalculatorHumanLifeValue;
import com.mf.amfi.response.ApiCalculatorNetworth;
import com.mf.amfi.response.ApiCalculatorPPF;
import com.mf.amfi.response.ApiCalculatorPPFTable;
import com.mf.amfi.response.MutualFundSchemeAPIResponse;
import com.mf.response.ApiCalculatorCrorepati;
import com.mf.response.ApiCalculatorEMI;
import com.mf.response.ApiCalculatorFutureValue;
import com.mf.response.ApiCalculatorSIP;
import com.mf.response.ApiCalculatorSIPStepUp;
import com.mf.response.ApiCalculatorSIPStepUpTable;
import com.mf.response.ApiCalculatorTargetAmountSIPCalc;
import com.mf.utils.HttpPost;
import com.mf.utils.MfApiAccessor;
import com.mf.utils.MfApiUrls;
import com.mf.utils.StatusCodesAndMessages;
import com.mf.utils.StatusMessage;

@Controller
public class CalculatorController {
	
	@RequestMapping(value="/tools-and-calculators/become-a-crorepati")
   	public String crorepati2(HttpServletRequest request, HttpServletResponse response) 
   	{
		try 
   		{
			String current_age = request.getParameter("current_age");
	     	String retirement_age = request.getParameter("retirement_age");
            String wealth_amount = request.getParameter("wealth_amount");
            String inflation_rate = request.getParameter("inflation_rate");
            String expected_return = request.getParameter("expected_return");
            String savings_amount = request.getParameter("savings_amount");
            
            if(current_age == null || StringHelper.isEmpty(current_age)){current_age = "30";}
            if(retirement_age == null || StringHelper.isEmpty(retirement_age)){retirement_age = "60";}
            if(wealth_amount == null || StringHelper.isEmpty(wealth_amount)){wealth_amount = "50000000";}
            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "5.0";}
            if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "12";}
            if(savings_amount == null || StringHelper.isEmpty(savings_amount)){savings_amount = "2500000";}
                     
            current_age = current_age.trim();
            retirement_age = retirement_age.trim();
            wealth_amount = wealth_amount.trim();
            inflation_rate = inflation_rate.trim();
            expected_return = expected_return.trim();
            savings_amount = savings_amount.trim();
			
			request.setAttribute("current_age", current_age);
			request.setAttribute("retirement_age", retirement_age);
			request.setAttribute("wealth_amount", wealth_amount);
			request.setAttribute("inflation_rate", inflation_rate);
			request.setAttribute("expected_return", expected_return);
			request.setAttribute("savings_amount", savings_amount);
			
			request.setAttribute("page", "tcalc");
			request.setAttribute("menu", "Become A Crorepati");
			request.setAttribute("jsp", "../calculator/become-crorepati.jsp");
   		}
		catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
		
		return "layout/layout";
   	}
	
	@RequestMapping(value="/tools-and-calculators/getCrorepatiResult")
	public void getSIPReturnCalculator(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorCrorepati finalResult = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			
			finalResult = new ApiCalculatorCrorepati();
			
			String current_age = request.getParameter("current_age");
	     	String retirement_age = request.getParameter("retirement_age");
            String wealth_amount = request.getParameter("wealth_amount");
            String inflation_rate = request.getParameter("inflation_rate");
            String expected_return = request.getParameter("expected_return");
            String savings_amount = request.getParameter("savings_amount");
            
			if(current_age == null || StringHelper.isEmpty(current_age)){current_age = "";}
            if(retirement_age == null || StringHelper.isEmpty(retirement_age)){retirement_age = "";}
            if(wealth_amount == null || StringHelper.isEmpty(wealth_amount)){wealth_amount = "";}
            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "";}
            if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "";}
            if(savings_amount == null || StringHelper.isEmpty(savings_amount)){savings_amount = "";}
            
            current_age = current_age.trim();
            retirement_age = retirement_age.trim();
            wealth_amount = wealth_amount.trim();
            inflation_rate = inflation_rate.trim();
            expected_return = expected_return.trim();
            savings_amount = savings_amount.trim();
            
            HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("current_age", current_age);
	 		hashMap.put("retirement_age", retirement_age);
	 		hashMap.put("wealth_amount", wealth_amount);
	 		hashMap.put("inflation_rate",inflation_rate);
	 		hashMap.put("expected_return",expected_return);
	 		hashMap.put("savings_amount",savings_amount);
	 		hashMap.put("key","23c80a24-512a-4a20-81f5-86375a87757a");
	 		
	 		String formattedUrl, result = "";
	 		 
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getCrorepatiResult, hashMap);
	 		System.out.println("formattedUrl-->"+formattedUrl);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		ApiCalculatorCrorepati apiCalculatorCrorepati = new Gson().fromJson(result, ApiCalculatorCrorepati.class); 		

	 		finalResult.setStatus(StatusCodesAndMessages.SuccessCode);
	 		finalResult.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
	 		finalResult.setMsg(StatusCodesAndMessages.SuccessMessage);
	 		finalResult.setCurrent_age(apiCalculatorCrorepati.getCurrent_age()); 		
	 		finalResult.setRetirement_age(apiCalculatorCrorepati.getRetirement_age());
	 		finalResult.setWealth_amount(apiCalculatorCrorepati.getWealth_amount());
	 		finalResult.setInflation_rate(apiCalculatorCrorepati.getInflation_rate());
	 		finalResult.setExpected_return(apiCalculatorCrorepati.getExpected_return());
	 		finalResult.setSavings_amount(apiCalculatorCrorepati.getSavings_amount());
	 		finalResult.setTarget_wealth(apiCalculatorCrorepati.getTarget_wealth());
	 		finalResult.setTarget_savings(apiCalculatorCrorepati.getTarget_savings());
	 		finalResult.setTarget_amount(apiCalculatorCrorepati.getTarget_amount());
	 		finalResult.setYears(apiCalculatorCrorepati.getYears());
	 		finalResult.setMonthly_savings(apiCalculatorCrorepati.getMonthly_savings());
	 		finalResult.setInvested_amount(apiCalculatorCrorepati.getInvested_amount());
	 		finalResult.setTotal_earnings(apiCalculatorCrorepati.getTotal_earnings());
        	
            apiresponse = gson.toJson(finalResult);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/tools-and-calculators/systematic-investment-plan-calculator")
   	public String sipCalculator(HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{	 		
	 		String sip_amount = request.getParameter("sip_amount");
	     	String interest_rate = request.getParameter("interest_rate");
            String period = request.getParameter("period");
            
			if(sip_amount == null || StringHelper.isEmpty(sip_amount)){sip_amount = "25000";}
            if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "12.5";}
            if(period == null || StringHelper.isEmpty(period)){period = "120";}
            
            sip_amount = sip_amount.trim();
            interest_rate = interest_rate.trim();
            period = period.trim();
	 		
			request.setAttribute("sip_amount", sip_amount);
			request.setAttribute("interest_rate", interest_rate);
			request.setAttribute("period", period);
			request.setAttribute("page", "tcalc");
			request.setAttribute("menu", "SIP Calculator");
			request.setAttribute("jsp", "../calculator/sip-calculator.jsp");

   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/tools-and-calculators/target-amount-sip-calculator")
	public String target_amount_sip_calculator(HttpServletRequest request, HttpServletResponse response) 
	{
    	try 
		{
 	 		String wealth_amount = request.getParameter("wealth_amount");
            String inflation_rate = request.getParameter("inflation_rate");
            String expected_return = request.getParameter("expected_return");
            String period = request.getParameter("period");
             
            if(wealth_amount == null || StringHelper.isEmpty(wealth_amount)){wealth_amount = "2500000";}
            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "5";}
            if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "12";}
            if(period == null || StringHelper.isEmpty(period)){period = "30";}
             
            wealth_amount = wealth_amount.trim();
            inflation_rate = inflation_rate.trim();
            expected_return = expected_return.trim();
            period = period.trim();
 			
 			request.setAttribute("wealth_amount", wealth_amount);
 			request.setAttribute("inflation_rate", inflation_rate);
 			request.setAttribute("expected_return", expected_return);
 			request.setAttribute("period", period);
 			
 			request.setAttribute("menu", "target-amount-sip-calculator");
 			request.setAttribute("calculator", "target-amount-sip-calculator");
 			
 			request.setAttribute("page", "tools-calculators");
			request.setAttribute("subpage", "target-amount-sip-calculator");		
			request.setAttribute("jsp", "../calculator/target-amount-sip-calculator.jsp");
		}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/getTargetAmountSIPCalcResult")
	public void getTargetAmountSIPCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorTargetAmountSIPCalc finalResult = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			finalResult = new ApiCalculatorTargetAmountSIPCalc();
			
			String wealth_amount = request.getParameter("wealth_amount");
            String inflation_rate = request.getParameter("inflation_rate");
            String expected_return = request.getParameter("expected_return");
            String period = request.getParameter("period");
            
            if(wealth_amount == null || StringHelper.isEmpty(wealth_amount)){wealth_amount = "";}
            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "";}
            if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "";}
            if(period == null || StringHelper.isEmpty(period)){period = "";}
            
            wealth_amount = wealth_amount.trim();
            inflation_rate = inflation_rate.trim();
            expected_return = expected_return.trim();
            period = period.trim();
			
            HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("wealth_amount", wealth_amount);
	 		hashMap.put("inflation_rate", inflation_rate);
	 		hashMap.put("expected_return", expected_return);
	 		hashMap.put("period", period);
	 		
	 		String formattedUrl, result = "";
	 		 
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getTargetAmountSIPCalcResult, hashMap);
	 		System.out.println("formattedUrl-->"+formattedUrl);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		ApiCalculatorTargetAmountSIPCalc apiCalculatorTargetAmountSIPCalc = new Gson().fromJson(result, ApiCalculatorTargetAmountSIPCalc.class); 	

            
	 		finalResult.setStatus(StatusMessage.SuccessCode);
	 		finalResult.setStatus_msg(StatusMessage.SuccessMessage);
	 		finalResult.setMsg(StatusMessage.SuccessMessage);
	 		finalResult.setWealth_amount(apiCalculatorTargetAmountSIPCalc.getWealth_amount());
	 		finalResult.setInflation_rate(apiCalculatorTargetAmountSIPCalc.getInflation_rate());
	 		finalResult.setExpected_return(apiCalculatorTargetAmountSIPCalc.getExpected_return());
	 		finalResult.setPeriod(apiCalculatorTargetAmountSIPCalc.getPeriod());
	 		finalResult.setTarget_wealth(apiCalculatorTargetAmountSIPCalc.getTarget_wealth());
	 		finalResult.setSip_amount(apiCalculatorTargetAmountSIPCalc.getSip_amount());
	 		finalResult.setInvested_amount(apiCalculatorTargetAmountSIPCalc.getInvested_amount());
	 		finalResult.setGrowth_amount(apiCalculatorTargetAmountSIPCalc.getGrowth_amount());
            
            apiresponse = gson.toJson(finalResult);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/tools-and-calculators/getSIPCalcResult")
	public void getSIPCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorSIP finalResult = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			finalResult = new ApiCalculatorSIP();
			
			String sip_amount = request.getParameter("sip_amount");
	     	String interest_rate = request.getParameter("interest_rate");
            String period = request.getParameter("period");
            
			if(sip_amount == null || StringHelper.isEmpty(sip_amount)){sip_amount = "";}
            if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "";}
            if(period == null || StringHelper.isEmpty(period)){period = "";}
            
            sip_amount = sip_amount.trim();
            interest_rate = interest_rate.trim();
            period = period.trim();
            
            HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("sip_amount", sip_amount);
	 		hashMap.put("interest_rate", interest_rate);
	 		hashMap.put("period", period);
	 		
	 		String formattedUrl, result = "";
	 		 
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getSIPCalcResult, hashMap);
	 		System.out.println("formattedUrl-->"+formattedUrl);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		ApiCalculatorSIP apiCalculatorSIP = new Gson().fromJson(result, ApiCalculatorSIP.class); 	
            
	 		finalResult.setStatus(StatusCodesAndMessages.SuccessCode);
	 		finalResult.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
	 		finalResult.setMsg(StatusCodesAndMessages.SuccessMessage);
	 		finalResult.setSip_amount(apiCalculatorSIP.getSip_amount());
	 		finalResult.setInterest_rate(apiCalculatorSIP.getInterest_rate());
	 		finalResult.setPeriod(apiCalculatorSIP.getPeriod());
	 		finalResult.setInvested_amount(apiCalculatorSIP.getInvested_amount());
	 		finalResult.setGrowth_value(apiCalculatorSIP.getGrowth_value());
	 		finalResult.setMaturity_amount(apiCalculatorSIP.getMaturity_amount());
            
            apiresponse = gson.toJson(finalResult);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/tools-and-calculators/retirement-planning-calculator")
	public String retirementPlanning(HttpServletRequest request, HttpServletResponse response) 
	{
	       	try 
	   		{
		 		
		 		String current_age = request.getParameter("current_age");
		     	String retirement_age = request.getParameter("retirement_age");
	            String wealth_amount = request.getParameter("wealth_amount");
	            String inflation_rate = request.getParameter("inflation_rate");
	            String expected_return = request.getParameter("expected_return");
	            String savings_amount = request.getParameter("savings_amount");
	            
	            if(current_age == null || StringHelper.isEmpty(current_age)){current_age = "30";}
	            if(retirement_age == null || StringHelper.isEmpty(retirement_age)){retirement_age = "60";}
	            if(wealth_amount == null || StringHelper.isEmpty(wealth_amount)){wealth_amount = "5000000";}
	            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "5";}
	            if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "12.5";}
	            if(savings_amount == null || StringHelper.isEmpty(savings_amount)){savings_amount = "100000";}
	            
	            current_age = current_age.trim();
	            retirement_age = retirement_age.trim();
	            wealth_amount = wealth_amount.trim();
	            inflation_rate = inflation_rate.trim();
	            expected_return = expected_return.trim();
	            savings_amount = savings_amount.trim();
				
				request.setAttribute("current_age", current_age);
				request.setAttribute("retirement_age", retirement_age);
				request.setAttribute("wealth_amount", wealth_amount);
				request.setAttribute("inflation_rate", inflation_rate);
				request.setAttribute("expected_return", expected_return);
				request.setAttribute("savings_amount", savings_amount);
				
				request.setAttribute("menu", "Retirement Planning");
				request.setAttribute("page", "tcalc");
				request.setAttribute("jsp", "../calculator/retirement-planning.jsp");

	   		}
	       	catch(Exception ex)
	       	{
	       		ex.printStackTrace();
	       	}
	       	return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/asset-allocation")
   	public String assetcalc(HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{
	 		
	 		String age = request.getParameter("age");
	     	String risk = request.getParameter("risk");
            String horizon = request.getParameter("horizon");
            String believe = request.getParameter("believe");
            
            if(age == null || StringHelper.isEmpty(age)){age = "3";}
            if(risk == null || StringHelper.isEmpty(risk)){risk = "3";}
            if(horizon == null || StringHelper.isEmpty(horizon)){horizon = "2";}
            if(believe == null || StringHelper.isEmpty(believe)){believe = "2";}
            
            age = age.trim();
            risk = risk.trim();
            horizon = horizon.trim();
            believe = believe.trim();
			
			request.setAttribute("age", age);
			request.setAttribute("risk", risk);
			request.setAttribute("horizon", horizon);
			request.setAttribute("believe", believe);
			
			request.setAttribute("menu", "Asset Allocation");
			request.setAttribute("page", "tcalc");
			request.setAttribute("jsp", "../calculator/asset_allocation_calculator.jsp");

   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/tools-and-calculators/getAssetAllocationResult")
	public void getAssetAllocationResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorAssetAllocation result = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			result = new ApiCalculatorAssetAllocation();
			
			String current_age = request.getParameter("current_age");
            String risk_profile = request.getParameter("risk_profile");
            String investment_horizon = request.getParameter("investment_horizon");
            String do_you_know = request.getParameter("do_you_know");
            
            if(current_age == null || StringHelper.isEmpty(current_age)){current_age = "";}
            if(risk_profile == null || StringHelper.isEmpty(risk_profile)){risk_profile = "";}
            if(investment_horizon == null || StringHelper.isEmpty(investment_horizon)){investment_horizon = "";}
            if(do_you_know == null || StringHelper.isEmpty(do_you_know)){do_you_know = "";}
            
            current_age = current_age.trim();
            risk_profile = risk_profile.trim();
            investment_horizon = investment_horizon.trim();
            do_you_know = do_you_know.trim();
			
            
            Integer age = Integer.parseInt(current_age);
        	Integer risk = Integer.parseInt(risk_profile);
        	Integer horizon = Integer.parseInt(investment_horizon);
        	Integer believe = Integer.parseInt(do_you_know);
        	
        	int[] angles = {20, 25, 5, 5, 45};
        	
        	if (age == 1)
            {
                angles[0] = 10;
                angles[1] = 15;
                angles[2] = 5;
                angles[3] = 20;
                angles[4] = 50;
            }
            if (age == 2)
            {
                angles[0] = 15;
                angles[1] = 20;
                angles[2] = 5;
                angles[3] = 15;
                angles[4] = 45;
            }
            if (age == 3)
            {
                angles[0] = 20;
                angles[1] = 20;
                angles[2] = 10;
                angles[3] = 10;
                angles[4] = 40;
            }
            if (age == 4)
            {
                angles[0] = 30;
                angles[1] = 15;
                angles[2] = 15;
                angles[3] = 5;
                angles[4] = 35;
            }
            
            if (risk == 1)
            {
                angles[0] = angles[0] + 5;
                angles[1] = angles[1] + 5;
                angles[2] = angles[2];
                angles[3] = angles[3] - 5;
                angles[4] = angles[4] - 5;
            }
            if (risk == 2)
            {
                angles[0] = angles[0] + 2;
                angles[1] = angles[1] + 3;
                angles[2] = angles[2];
                angles[3] = angles[3] - 2;
                angles[4] = angles[4] - 3;
            }
            if (risk == 3)
            {
                angles[0] = angles[0];
                angles[1] = angles[1];
                angles[2] = angles[2];
                angles[3] = angles[3];
                angles[4] = angles[4];
            }
            if (risk == 4)
            {
                angles[0] = angles[0] - 2;
                angles[1] = angles[1] - 3;
                angles[2] = angles[2];
                angles[3] = angles[3] + 2;
                angles[4] = angles[4] + 3;
            }
            if (risk == 5)
            {
                angles[0] = angles[0] - 5;
                angles[1] = angles[1] - 5;
                angles[2] = angles[2];
                angles[3] = angles[3] + 5;
                angles[4] = angles[4] + 5;
            }
            
            if (horizon == 1)
            {
                angles[0] = angles[0] + 5;
                angles[1] = angles[1] + 5;
                angles[2] = angles[2];
                angles[3] = angles[3] - 5;
                angles[4] = angles[4] - 5;
            }
            if (horizon == 2)
            {
                angles[0] = angles[0] + 2;
                angles[1] = angles[1] + 3;
                angles[2] = angles[2];
                angles[3] = angles[3] - 2;
                angles[4] = angles[4] - 3;
            }
            if (horizon == 3)
            {
                angles[0] = angles[0];
                angles[1] = angles[1];
                angles[2] = angles[2];
                angles[3] = angles[3];
                angles[4] = angles[4];
            }
            if (horizon == 4)
            {
                angles[0] = angles[0] - 2;
                angles[1] = angles[1] - 3;
                angles[2] = angles[2];
                angles[3] = angles[3] + 2;
                angles[4] = angles[4] + 3;
            }
            
            if (believe == 1)
            {
                angles[0] = angles[0];
                angles[1] = angles[1];
                angles[2] = angles[2];
                angles[3] = angles[3] + 5;
                angles[4] = angles[4] - 5;
            }
            if (believe == 2)
            {
                angles[0] = angles[0];
                angles[1] = angles[1];
                angles[2] = angles[2];
                angles[3] = angles[3] - 5;
                angles[4] = angles[4] + 5;
            }
            if (believe == 3)
            {
                angles[0] = angles[0];
                angles[1] = angles[1];
                angles[2] = angles[2];
                angles[3] = angles[3];
                angles[4] = angles[4];
            }
            if (angles[3] < 0)
            {
                angles[4] = angles[4] + angles[3];
                angles[3] = angles[3] - angles[3];
            }
            
            Integer debt = angles[0] + angles[1] + angles[2];
            Integer equity = angles[3] + angles[4];
            Integer fmp_debt_value  = angles[0];
            Integer long_term_fixed_value = angles[1];
            Integer cash_liquid_value = angles[2];
            Integer mid_small_cap_value = angles[3];
            Integer large_cap_value = angles[4];
            
        	result.setStatus(StatusCodesAndMessages.SuccessCode);
        	result.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
        	result.setMsg(StatusCodesAndMessages.SuccessMessage);
        	result.setCurrent_age(age);
        	result.setRisk_profile(risk);
        	result.setInvestment_horizon(horizon);
        	result.setDo_you_know(believe);
        	result.setDebt(debt);
        	result.setEquity(equity);
        	result.setFmp_debt_value(fmp_debt_value);
        	result.setLong_term_fixed_value(long_term_fixed_value);
        	result.setCash_liquid_value(cash_liquid_value);
        	result.setMid_small_cap_value(mid_small_cap_value);
        	result.setLarge_cap_value(large_cap_value);
            
            
            apiresponse = gson.toJson(result);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}

	@RequestMapping(value="/tools-and-calculators/provident-fund-calculator")
   	public String ppfCalculator(HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{
	 		String investment_type = request.getParameter("investment_type");
	     	String start_year = request.getParameter("start_year");
            String amount = request.getParameter("amount");
            
            if(investment_type == null || StringHelper.isEmpty(investment_type)){investment_type = "1";}
            if(start_year == null || StringHelper.isEmpty(start_year)){start_year = "2010";}
            if(amount == null || StringHelper.isEmpty(amount)){amount = "2000";}
            
            investment_type = investment_type.trim();
            start_year = start_year.trim();
            amount = amount.trim();
			
			request.setAttribute("investment_type", investment_type);
			request.setAttribute("start_year", start_year);
			request.setAttribute("amount", amount);

			request.setAttribute("menu", "PPF");
			request.setAttribute("page", "tcalc");
			request.setAttribute("jsp", "../calculator/ppf_calculator.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/tools-and-calculators/getPPFCalcResult")
	public void getPPFCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorPPF result = null;
		List<ApiCalculatorPPFTable> list = null;
		ApiCalculatorPPFTable table = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			result = new ApiCalculatorPPF();
			list = new ArrayList<ApiCalculatorPPFTable>();
			
			String ppf_type = request.getParameter("ppf_type");
	     	String ppf_start_year = request.getParameter("ppf_start_year");
            String amount_array = request.getParameter("amount_array");
            
			if(ppf_type == null || StringHelper.isEmpty(ppf_type)){ppf_type = "";}
            if(ppf_start_year == null || StringHelper.isEmpty(ppf_start_year)){ppf_start_year = "";}
            if(amount_array == null || StringHelper.isEmpty(amount_array)){amount_array = "";}
            
            ppf_type = ppf_type.trim();
            ppf_start_year = ppf_start_year.trim();
            amount_array = amount_array.trim();
			
            Integer value = Integer.parseInt(ppf_type);
        	Integer years = Integer.parseInt(ppf_start_year);
        	List<String> amountList = new ArrayList<String>(Arrays.asList(amount_array.split(",")));
        	
        	Double OBal = 0.0;
        	Double CBal = 0.0;
        	Double[] CBalA = new Double[100];
        	Double Loan = 0.0;
        	Double Wid = 0.0;
        	Integer yer = years;
        	Calendar cal1 = Calendar.getInstance();
        	Integer current_year = cal1.get(Calendar.YEAR);
        	
        	Double intRate = 0.0;
        	for(int i=1;i<16;i++)
        	{
        		Integer yearText = (yer+i)-1;
        		if(yearText > current_year)
        		{
        			continue;
        		}
        		Double RateOfInt = 0.080;
        		if(yearText == 1980)
        		{
        			RateOfInt = 0.080;
        			intRate = 8.00;
        			
        		}else if(yearText == 1981 || yearText == 1982)
        		{
        			RateOfInt = 0.085;
        			intRate = 8.50;
        			
        		}else if(yearText == 1983)
        		{
        			RateOfInt = 0.090;
        			intRate = 9.00;
        			
        		}else if(yearText == 1984)
        		{
        			RateOfInt = 0.095;
        			intRate = 9.50;
        			
        		}else if(yearText == 1985)
        		{
        			RateOfInt = 0.10;
        			intRate = 10.00;
        			
        		}else if(yearText >= 1986 && yearText <= 1999)
        		{
        			RateOfInt = 0.12;
        			intRate = 12.00;
        			
        		}else if(yearText == 2000)
        		{
        			RateOfInt = 0.11;
        			intRate = 11.00;
        			
        		}else if(yearText == 2001)
        		{
        			RateOfInt = 0.095;
        			intRate = 9.50;
        			
        		}else if(yearText == 2002)
        		{
        			RateOfInt = 0.090;
        			intRate = 9.00;
        			
        		}else if(yearText >= 2003 && yearText <= 2010)
        		{
        			RateOfInt = 0.080;
        			intRate = 8.00;
        			
        		}else if(yearText == 2011)
        		{
        			RateOfInt = 0.086;
        			intRate = 8.60;
        			
        		}else if (yearText == 2012)
        		{
        			RateOfInt = 0.088; 
        			intRate = 8.80; 
        			
        		}else if(yearText >= 2013 && yearText <= 2015)
        		{
        			RateOfInt = 0.087; 
        			intRate = 8.70; 
        			
        		}else if (yearText == 2016)
        		{
        			RateOfInt = 0.081; 
        			intRate = 8.10; 
        			
        		}else
        		{
        			RateOfInt = 0.087; 
        			intRate = 8.70; 
        		}
        		Double investAmount = 0.0;
        		if(value == 1)
        		{
        			investAmount = Double.parseDouble(amountList.get(i-1));
        		}else
        		{
        			investAmount = Double.parseDouble(amountList.get(0));
        		}
        		Double TInvAmt = OBal + investAmount;
        		Double Interest = RateOfInt * TInvAmt;					
        		CBal = (TInvAmt + Interest);
        		CBalA[i] = CBal;
        		if(i>2)
        		{
        			Loan = (CBalA[i-2]*0.25);
        		}else
        		{
        			Loan = 0.0;
        		}
        		if(i>6)
        		{
        			Wid = (CBalA[i-3]*0.5);
        		}else
        		{
        			Wid = 0.0;
        		}
        		
        		table = new ApiCalculatorPPFTable();
        		table.setYear(yearText);
        		table.setInterest_rate(intRate);
        		table.setOpening_balance(OBal);
        		table.setInvestment_amount(investAmount);
        		table.setTotal_investment_amount(TInvAmt);
        		table.setInterest(Interest);
        		table.setCloseing_balance(CBal);
        		table.setWithdrawal(Wid);
        		table.setLoan_value(Loan);
        		list.add(table);

        		OBal = CBal;		
        	}	
            
        	result.setStatus(StatusCodesAndMessages.SuccessCode);
        	result.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
        	result.setMsg(StatusCodesAndMessages.SuccessMessage);
        	result.setList(list); 
           
            apiresponse = gson.toJson(result);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/tools-and-calculators/employees-provident-fund-calculator")
	public String epfCalculator(HttpServletRequest request, HttpServletResponse response) 
	{
    	try 
		{
 	 		
 	 		String age = request.getParameter("age");
 	     	String RetAge = request.getParameter("RetAge");
             String EPF = request.getParameter("EPF");
             String EmpC = request.getParameter("EmpC");
 	     	String EmprC = request.getParameter("EmprC");
             String GrthRate = request.getParameter("GrthRate");
             String Rate = request.getParameter("Rate");
             String CPF = request.getParameter("CPF");
             
             if(age == null || StringHelper.isEmpty(age)){age = "30";}
             if(RetAge == null || StringHelper.isEmpty(RetAge)){RetAge = "60";}
             if(EPF == null || StringHelper.isEmpty(EPF)){EPF = "25000";}
             if(EmpC == null || StringHelper.isEmpty(EmpC)){EmpC = "1000";}
             if(EmprC == null || StringHelper.isEmpty(EmprC)){EmprC = "1000";}
             if(GrthRate == null || StringHelper.isEmpty(GrthRate)){GrthRate = "8";}
             if(Rate == null || StringHelper.isEmpty(Rate)){Rate = "8";}
             if(CPF == null || StringHelper.isEmpty(CPF)){CPF = "25000";}
             
             age = age.trim();
             RetAge = RetAge.trim();
             EPF = EPF.trim();
             EmpC = EmpC.trim();
             EmprC = EmprC.trim();
             GrthRate = GrthRate.trim();
             Rate = Rate.trim();
             CPF = CPF.trim();
 			
 			request.setAttribute("age", age);
 			request.setAttribute("RetAge", RetAge);
 			request.setAttribute("EPF", EPF);
 			request.setAttribute("EmpC", EmpC);
 			request.setAttribute("EmprC", EmprC);
 			request.setAttribute("GrthRate", GrthRate);
 			request.setAttribute("Rate", Rate);
 			request.setAttribute("CPF", CPF);
 			
 			request.setAttribute("menu", "Employees PF");
 			request.setAttribute("page", "tcalc");
 			request.setAttribute("jsp", "../calculator/epf_calculator.jsp");

		}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/getEPFCalcResult")
		public void getEPFCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
		{
			PrintWriter writer = null;		
			Gson gson = null;
			String origin = null;
			ApiCalculatorEPF result = null;
			List<ApiCalculatorEPFTable> list = null;
			ApiCalculatorEPFTable table = null;
			String apiresponse = "";
			
			try 
			{	
				writer = response.getWriter();
				gson = new Gson();
				response.setContentType("text/html");
				origin = request.getHeader("Origin");
				if(origin == null){origin="";}
				result = new ApiCalculatorEPF();
				list = new ArrayList<ApiCalculatorEPFTable>();
				
				String current_age = request.getParameter("current_age");
		     	String retirement_age = request.getParameter("retirement_age");
	            String epf_balance = request.getParameter("epf_balance");
	            String employee_contibution = request.getParameter("employee_contibution");
	            String employer_contibution = request.getParameter("employer_contibution");
	            String epf_growth_rate = request.getParameter("epf_growth_rate");
	            String interest_rate = request.getParameter("interest_rate");
	            String pension_fund_balance = request.getParameter("pension_fund_balance");
	            
				if(current_age == null || StringHelper.isEmpty(current_age)){current_age = "";}
	            if(retirement_age == null || StringHelper.isEmpty(retirement_age)){retirement_age = "";}
	            if(epf_balance == null || StringHelper.isEmpty(epf_balance)){epf_balance = "";}
	            if(employee_contibution == null || StringHelper.isEmpty(employee_contibution)){employee_contibution = "";}
	            if(employer_contibution == null || StringHelper.isEmpty(employer_contibution)){employer_contibution = "";}
	            if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "";}
	            if(epf_growth_rate == null || StringHelper.isEmpty(epf_growth_rate)){epf_growth_rate = "";}
	            if(pension_fund_balance == null || StringHelper.isEmpty(pension_fund_balance)){pension_fund_balance = "";}
	            
	            current_age = current_age.trim();
	            retirement_age = retirement_age.trim();
	            epf_balance = epf_balance.trim();
	            employee_contibution = employee_contibution.trim();
	            employer_contibution = employer_contibution.trim();
	            epf_growth_rate = epf_growth_rate.trim();
	            interest_rate = interest_rate.trim();
	            pension_fund_balance = pension_fund_balance.trim();
				
	            Integer age = Integer.parseInt(current_age);
	        	Integer RetAge = Integer.parseInt(retirement_age);
	        	Double EPF = Double.parseDouble(epf_balance);
	        	Double EmpC = Double.parseDouble(employee_contibution);
	        	Double EmprC = Double.parseDouble(employer_contibution);
	        	Double GrthRate = Double.parseDouble(epf_growth_rate);
	        	Double Rate = Double.parseDouble(interest_rate);
	        	Double CPF = Double.parseDouble(pension_fund_balance);
	        	
	        	Double clsEPF = 0.0;
	        	Double erCTR = 0.0;
	        	Double eCTR = 0.0;
	        	Double pens = 0.0;
	        	Double pens1 = 0.0;

	            eCTR = EmpC;
	            erCTR = EmprC - 541;
	            Double eprCtr = EmprC;
	            pens1 = (541.0 * 12);
	            pens = (+pens1) + (+CPF);
	            Integer yrs = RetAge - age;
	               
	            for (int i = 1; i <= yrs + 1; i++) 
	        	{
	            	clsEPF = futureValue(((Rate / 100) / 12), 12.0, -eCTR - erCTR, -EPF);
	            	
	            	table = new ApiCalculatorEPFTable();
	            	table.setAge(age);
	            	table.setOpening_epf_balance(EPF);
	            	table.setEmployee_contribution(eCTR);
	            	table.setEmployer_contribution(erCTR);
	            	table.setClosing_epf_balance(clsEPF);
	            	table.setPension_fund_value(pens);
	            	list.add(table);

	                age = age + 1;
	                EPF = clsEPF;
	                eCTR = eCTR * (1 + GrthRate / 100);
	                erCTR = (eprCtr * (1 + GrthRate / 100)) - 541;
	                eprCtr = eprCtr * (1 + GrthRate / 100);
	                pens = (+pens1) + (+pens);     
	            }
	            
	        	result.setStatus(StatusCodesAndMessages.SuccessCode);
	        	result.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
	        	result.setMsg(StatusCodesAndMessages.SuccessMessage);
	        	result.setList(list);            
	            
	            apiresponse = gson.toJson(result);
	    		writer.print(apiresponse);
			    writer.close();
			} 
			catch (Exception ex) 
			{
				ex.printStackTrace();
			}
	}

	@RequestMapping(value="/tools-and-calculators/goal-setting-calculator")
   	public String expenseGoalPlanner(HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{
	 		
	 		String years = request.getParameter("years");
	     	String dream_amount = request.getParameter("dream_amount");
            String inflation_rate = request.getParameter("inflation_rate");
            String expected_return = request.getParameter("expected_return");
            String savings_amount = request.getParameter("savings_amount");
            
			if(years == null || StringHelper.isEmpty(years)){years = "30";}
            if(dream_amount == null || StringHelper.isEmpty(dream_amount)){dream_amount = "10000000";}
            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "8";}
            if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "12";}
            if(savings_amount == null || StringHelper.isEmpty(savings_amount)){savings_amount = "0";}
            
            years = years.trim();
            dream_amount = dream_amount.trim();
            inflation_rate = inflation_rate.trim();
            expected_return = expected_return.trim();
            savings_amount = savings_amount.trim();
	 		
			request.setAttribute("years", years);
			request.setAttribute("dream_amount", dream_amount);
			request.setAttribute("inflation_rate", inflation_rate);
			request.setAttribute("expected_return", expected_return);
			request.setAttribute("savings_amount", savings_amount);
			
			request.setAttribute("menu", "Goal Setting");
			request.setAttribute("page", "tcalc");
			request.setAttribute("jsp", "../calculator/expense-goal-planner.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
 
	@RequestMapping(value="/tools-and-calculators/getGoalSettingCalcResult")
	public void getGoalSettingCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorGoalSetting finalResult = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			finalResult = new ApiCalculatorGoalSetting();
			
			String years = request.getParameter("years");
	     	String dream_amount = request.getParameter("dream_amount");
            String inflation_rate = request.getParameter("inflation_rate");
            String expected_return = request.getParameter("expected_return");
            String savings_amount = request.getParameter("savings_amount");
            
			if(years == null || StringHelper.isEmpty(years)){years = "";}
            if(dream_amount == null || StringHelper.isEmpty(dream_amount)){dream_amount = "";}
            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "";}
            if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "";}
            if(savings_amount == null || StringHelper.isEmpty(savings_amount)){savings_amount = "";}
            
            years = years.trim();
            dream_amount = dream_amount.trim();
            inflation_rate = inflation_rate.trim();
            expected_return = expected_return.trim();
            savings_amount = savings_amount.trim();
			
            HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("years", years);
	 		hashMap.put("dream_amount", dream_amount);
	 		hashMap.put("inflation_rate", inflation_rate);
	 		hashMap.put("expected_return", expected_return);
	 		hashMap.put("savings_amount", savings_amount);
	 		
	 		String formattedUrl, result = "";
	 		 
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getGoalSettingCalcResult, hashMap);
	 		System.out.println("formattedUrl-->"+formattedUrl);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		ApiCalculatorGoalSetting apiCalculatorTargetAmountSIPCalc = new Gson().fromJson(result, ApiCalculatorGoalSetting.class);
            
	 		finalResult.setStatus(StatusCodesAndMessages.SuccessCode);
	 		finalResult.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
	 		finalResult.setMsg(StatusCodesAndMessages.SuccessMessage);
	 		finalResult.setYears(apiCalculatorTargetAmountSIPCalc.getYears());
	 		finalResult.setDream_amount(apiCalculatorTargetAmountSIPCalc.getDream_amount());
	 		finalResult.setInflation_rate(apiCalculatorTargetAmountSIPCalc.getInflation_rate());
	 		finalResult.setExpected_return(apiCalculatorTargetAmountSIPCalc.getExpected_return());
	 		finalResult.setSavings_amount(apiCalculatorTargetAmountSIPCalc.getSavings_amount());
	 		finalResult.setTarget_dream_amount(apiCalculatorTargetAmountSIPCalc.getTarget_dream_amount());
	 		finalResult.setTarget_savings_amount(apiCalculatorTargetAmountSIPCalc.getTarget_savings_amount());
	 		finalResult.setTarget_amount(apiCalculatorTargetAmountSIPCalc.getTarget_amount());
	 		finalResult.setMonthly_savings(apiCalculatorTargetAmountSIPCalc.getMonthly_savings());
	 		finalResult.setInvested_amount(apiCalculatorTargetAmountSIPCalc.getInvested_amount());
	 		finalResult.setTotal_earnings(apiCalculatorTargetAmountSIPCalc.getTotal_earnings());            
            
            apiresponse = gson.toJson(finalResult);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}

	@RequestMapping(value="/tools-and-calculators/composite-financial-goal-planner-calculator")
	public String personalCompositeGoalPlanner(HttpServletRequest request, HttpServletResponse response) 
	{
   	try 
		{
 		
		String child_current_age = request.getParameter("child_current_age");
     	String child_education_age = request.getParameter("child_education_age");
        String education_amount = request.getParameter("education_amount");
        String current_age = request.getParameter("current_age");
        String wealth_age = request.getParameter("wealth_age");
     	String wealth_amount = request.getParameter("wealth_amount");
        String expense_amount = request.getParameter("expense_amount");
        String expense_year = request.getParameter("expense_year");
        String inflation_rate = request.getParameter("inflation_rate");
        String expected_return = request.getParameter("expected_return");
        String savings_amount = request.getParameter("savings_amount");
        
		if(child_current_age == null || StringHelper.isEmpty(child_current_age)){child_current_age = "5";}
        if(child_education_age == null || StringHelper.isEmpty(child_education_age)){child_education_age = "25";}
        if(education_amount == null || StringHelper.isEmpty(education_amount)){education_amount = "2500000";}
        if(current_age == null || StringHelper.isEmpty(current_age)){current_age = "26";}
        if(wealth_age == null || StringHelper.isEmpty(wealth_age)){wealth_age = "60";}
        if(wealth_amount == null || StringHelper.isEmpty(wealth_amount)){wealth_amount = "5000000";}
        if(expense_amount == null || StringHelper.isEmpty(expense_amount)){expense_amount = "1500000";}
        if(expense_year == null || StringHelper.isEmpty(expense_year)){expense_year = "30";}
        if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "8";}
        if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "12";}
        if(savings_amount == null || StringHelper.isEmpty(savings_amount)){savings_amount = "500000";}
        
        child_current_age = child_current_age.trim();
        child_education_age = child_education_age.trim();
        education_amount = education_amount.trim();
        current_age = current_age.trim();
        wealth_age = wealth_age.trim();
        wealth_amount = wealth_amount.trim();
        expense_amount = expense_amount.trim();
        expense_year = expense_year.trim();
        inflation_rate = inflation_rate.trim();
        expected_return = expected_return.trim();
        savings_amount = savings_amount.trim();
        
        request.setAttribute("child_current_age", child_current_age);
		request.setAttribute("child_education_age", child_education_age);
		request.setAttribute("education_amount", education_amount);
		request.setAttribute("current_age", current_age);
		request.setAttribute("wealth_age", wealth_age);
		request.setAttribute("wealth_amount", wealth_amount);
		request.setAttribute("expense_amount", expense_amount);
		request.setAttribute("expense_year", expense_year);
		request.setAttribute("inflation_rate", inflation_rate);
		request.setAttribute("expected_return", expected_return);
		request.setAttribute("savings_amount", savings_amount);
		
		request.setAttribute("menu", "Composite Financial Goal");
		request.setAttribute("page", "tcalc");
		request.setAttribute("jsp", "../calculator/personal_composite_calculator.jsp");
		}
   	catch(Exception ex)
   	{
   		ex.printStackTrace();
   	}
   	return "layout/layout";
	}

	@RequestMapping(value="/tools-and-calculators/getCompositeFinancialGoalPlannerResult")
	public void getCompositeFinancialGoalPlannerResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorCompositePlanner finalResult = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			finalResult = new ApiCalculatorCompositePlanner();
			
			String child_current_age = request.getParameter("child_current_age");
	     	String child_education_age = request.getParameter("child_education_age");
	        String education_amount = request.getParameter("education_amount");
	        String current_age = request.getParameter("current_age");
	        String wealth_age = request.getParameter("wealth_age");
	     	String wealth_amount = request.getParameter("wealth_amount");
	        String expense_amount = request.getParameter("expense_amount");
	        String expense_year = request.getParameter("expense_year");
	        String inflation_rate = request.getParameter("inflation_rate");
	        String expected_return = request.getParameter("expected_return");
	        String savings_amount = request.getParameter("savings_amount");
	        
			if(child_current_age == null || StringHelper.isEmpty(child_current_age)){child_current_age = "";}
	        if(child_education_age == null || StringHelper.isEmpty(child_education_age)){child_education_age = "";}
	        if(education_amount == null || StringHelper.isEmpty(education_amount)){education_amount = "";}
	        if(current_age == null || StringHelper.isEmpty(current_age)){current_age = "";}
	        if(wealth_age == null || StringHelper.isEmpty(wealth_age)){wealth_age = "";}
	        if(wealth_amount == null || StringHelper.isEmpty(wealth_amount)){wealth_amount = "";}
	        if(expense_amount == null || StringHelper.isEmpty(expense_amount)){expense_amount = "";}
	        if(expense_year == null || StringHelper.isEmpty(expense_year)){expense_year = "";}
	        if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "";}
	        if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "";}
	        if(savings_amount == null || StringHelper.isEmpty(savings_amount)){savings_amount = "";}
	        
	        child_current_age = child_current_age.trim();
	        child_education_age = child_education_age.trim();
	        education_amount = education_amount.trim();
	        current_age = current_age.trim();
	        wealth_age = wealth_age.trim();
	        wealth_amount = wealth_amount.trim();
	        expense_amount = expense_amount.trim();
	        expense_year = expense_year.trim();
	        inflation_rate = inflation_rate.trim();
	        expected_return = expected_return.trim();
	        savings_amount = savings_amount.trim();
			
	        HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("child_current_age", child_current_age);
	 		hashMap.put("child_education_age", child_education_age);
	 		hashMap.put("education_amount", education_amount);
	 		hashMap.put("current_age", current_age);
	 		hashMap.put("wealth_age", wealth_age);
	 		hashMap.put("wealth_amount", wealth_amount);
	 		hashMap.put("expense_amount", expense_amount);
	 		hashMap.put("inflation_rate", inflation_rate);
	 		hashMap.put("expected_return", expected_return);
	 		hashMap.put("savings_amount", savings_amount);
	 		hashMap.put("expense_year", expense_year);
	 		
	 		String formattedUrl, result = "";
	 		 
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getCompositeFinancialGoalPlannerResult, hashMap);
	 		System.out.println("formattedUrl-->"+formattedUrl);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		ApiCalculatorCompositePlanner apiCalculatorCompositePlanner = new Gson().fromJson(result, ApiCalculatorCompositePlanner.class);
	        
	 		finalResult.setStatus(StatusCodesAndMessages.SuccessCode);
	 		finalResult.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
	 		finalResult.setMsg(StatusCodesAndMessages.SuccessMessage);
	 		finalResult.setChild_current_age(apiCalculatorCompositePlanner.getChild_current_age());
	 		finalResult.setChild_education_age(apiCalculatorCompositePlanner.getChild_education_age());
	 		finalResult.setEducation_amount(apiCalculatorCompositePlanner.getEducation_amount());
	 		finalResult.setCurrent_age(apiCalculatorCompositePlanner.getCurrent_age());
	 		finalResult.setWealth_age(apiCalculatorCompositePlanner.getWealth_age());
	 		finalResult.setWealth_amount(apiCalculatorCompositePlanner.getWealth_amount());
	 		finalResult.setExpense_amount(apiCalculatorCompositePlanner.getExpense_amount());
	 		finalResult.setExpense_year(apiCalculatorCompositePlanner.getExpense_year());
	 		finalResult.setInflation_rate(apiCalculatorCompositePlanner.getInflation_rate());
	 		finalResult.setExpected_return(apiCalculatorCompositePlanner.getExpected_return());
	 		finalResult.setSavings_amount(apiCalculatorCompositePlanner.getSavings_amount());
	 		finalResult.setTotal_education_amount(apiCalculatorCompositePlanner.getTotal_education_amount());
	 		finalResult.setTotal_wealth_amount(apiCalculatorCompositePlanner.getTotal_wealth_amount());
	 		finalResult.setTotal_expense_amount(apiCalculatorCompositePlanner.getTotal_expense_amount());
	 		finalResult.setTotal_current_value(apiCalculatorCompositePlanner.getTotal_current_value());
	 		finalResult.setFinal_education_year(apiCalculatorCompositePlanner.getFinal_education_year());
	 		finalResult.setFinal_wealth_year(apiCalculatorCompositePlanner.getFinal_wealth_year());
	 		finalResult.setFinal_expense_year(apiCalculatorCompositePlanner.getFinal_expense_year());
	 		finalResult.setEducation_target(apiCalculatorCompositePlanner.getEducation_target());
	 		finalResult.setWealth_target(apiCalculatorCompositePlanner.getWealth_target());
	 		finalResult.setExpense_target(apiCalculatorCompositePlanner.getExpense_target());
	 		finalResult.setTotal_inflation_adjust_value(apiCalculatorCompositePlanner.getTotal_inflation_adjust_value());
	 		finalResult.setEducation_savings_amount(apiCalculatorCompositePlanner.getEducation_savings_amount());
	 		finalResult.setWealth_savings_amount(apiCalculatorCompositePlanner.getWealth_savings_amount());
	 		finalResult.setExpense_savings_amount(apiCalculatorCompositePlanner.getExpense_savings_amount());
	 		finalResult.setTotal_savings_amount(apiCalculatorCompositePlanner.getTotal_savings_amount());
	 		finalResult.setEducation_monthly_savings(apiCalculatorCompositePlanner.getEducation_monthly_savings());
	 		finalResult.setWealth_monthly_savings(apiCalculatorCompositePlanner.getWealth_monthly_savings());
	 		finalResult.setExpense_monthly_savings(apiCalculatorCompositePlanner.getExpense_monthly_savings());
	 		finalResult.setTotal_monthly_savings(apiCalculatorCompositePlanner.getTotal_monthly_savings());
	        
	        apiresponse = gson.toJson(finalResult);
			writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}

	@RequestMapping(value="/tools-and-calculators/children-education-planner")
   	public String educationplanner(HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{
	 		
			String childName1 = request.getParameter("childName1");
	     	String childName2 = request.getParameter("childName2");
            String childAge1 = request.getParameter("childAge1");
            String childAge2 = request.getParameter("childAge2");
            String profEduAge1 = request.getParameter("profEduAge1");
	     	String profEduAge2 = request.getParameter("profEduAge2");
            String eduAmount1 = request.getParameter("eduAmount1");
            String eduAmount2 = request.getParameter("eduAmount2");
            String priceIncRate = request.getParameter("priceIncRate");
            String rateOfReturn = request.getParameter("rateOfReturn");
            String investAmount = request.getParameter("investAmount");
            
			if(childName1 == null || StringHelper.isEmpty(childName1)){childName1 = "Raju";}
            if(childName2 == null || StringHelper.isEmpty(childName2)){childName2 = "Rani";}
            if(childAge1 == null || StringHelper.isEmpty(childAge1)){childAge1 = "10";}
            if(childAge2 == null || StringHelper.isEmpty(childAge2)){childAge2 = "5";}
            if(profEduAge1 == null || StringHelper.isEmpty(profEduAge1)){profEduAge1 = "20";}
            if(profEduAge2 == null || StringHelper.isEmpty(profEduAge2)){profEduAge2 = "20";}
            if(eduAmount1 == null || StringHelper.isEmpty(eduAmount1)){eduAmount1 = "500000";}
            if(eduAmount2 == null || StringHelper.isEmpty(eduAmount2)){eduAmount2 = "500000";}
            if(priceIncRate == null || StringHelper.isEmpty(priceIncRate)){priceIncRate = "5";}
            if(rateOfReturn == null || StringHelper.isEmpty(rateOfReturn)){rateOfReturn = "8";}
            if(investAmount == null || StringHelper.isEmpty(investAmount)){investAmount = "10000";}
            
            childName1 = childName1.trim();
            childName2 = childName2.trim();
            childAge1 = childAge1.trim();
            childAge2 = childAge2.trim();
            profEduAge1 = profEduAge1.trim();
            profEduAge2 = profEduAge2.trim();
            eduAmount1 = eduAmount1.trim();
            eduAmount2 = eduAmount2.trim();
            priceIncRate = priceIncRate.trim();
            rateOfReturn = rateOfReturn.trim();
            investAmount = investAmount.trim();
            
            request.setAttribute("childName1", childName1);
			request.setAttribute("childName2", childName2);
			request.setAttribute("childAge1", childAge1);
			request.setAttribute("childAge2", childAge2);
			request.setAttribute("profEduAge1", profEduAge1);
			request.setAttribute("profEduAge2", profEduAge2);
			request.setAttribute("eduAmount1", eduAmount1);
			request.setAttribute("eduAmount2", eduAmount2);
			request.setAttribute("priceIncRate", priceIncRate);
			request.setAttribute("rateOfReturn", rateOfReturn);
			request.setAttribute("investAmount", investAmount);

			request.setAttribute("menu", "Children Education");
			request.setAttribute("page", "tcalc");
			request.setAttribute("jsp", "../calculator/education-planner.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/tools-and-calculators/future-value-inflation-calculator")
	public String futureValueinFlationCalc(HttpServletRequest request, HttpServletResponse response) 
	{
    	try 
		{	        		
 	 		String current_cost = request.getParameter("current_cost");
 	     	String inflation_rate = request.getParameter("inflation_rate");
            String no_years = request.getParameter("no_years");
             
 			if(current_cost == null || StringHelper.isEmpty(current_cost)){current_cost = "2500000";}
            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "6";}
            if(no_years == null || StringHelper.isEmpty(no_years)){no_years = "10";}
             
            current_cost = current_cost.trim();
            inflation_rate = inflation_rate.trim();
            no_years = no_years.trim();
 			
            request.setAttribute("current_cost", current_cost);
 			request.setAttribute("inflation_rate", inflation_rate);
 			request.setAttribute("no_years", no_years);
 			
 	 		request.setAttribute("page", "calculators");
 			
 			request.setAttribute("menu", "future-value-inflation-calculator");
 			request.setAttribute("calculator", "future-value-inflation-calculator");
 			
 			request.setAttribute("page", "tools-calculators");
			request.setAttribute("subpage", "future-value-inflation-calculator");		
			request.setAttribute("jsp", "../calculator/future-value-inflation-calculator.jsp");

		}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/getFutureValueCalcResult")
	public void getFutureValueCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorFutureValue finalResult = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			finalResult = new ApiCalculatorFutureValue();
			
			String current_cost = request.getParameter("current_cost");
	     	String inflation_rate = request.getParameter("inflation_rate");
            String no_years = request.getParameter("no_years");
            
			if(current_cost == null || StringHelper.isEmpty(current_cost)){current_cost = "";}
            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "";}
            if(no_years == null || StringHelper.isEmpty(no_years)){no_years = "";}
            
            current_cost = current_cost.trim();
            inflation_rate = inflation_rate.trim();
            no_years = no_years.trim();

            HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("current_cost", current_cost);
	 		hashMap.put("inflation_rate", inflation_rate);
	 		hashMap.put("no_years", no_years);
	 		
	 		String formattedUrl, result = "";
	 		 
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getFutureValueCalcResult, hashMap);
	 		System.out.println("formattedUrl-->"+formattedUrl);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		ApiCalculatorFutureValue apiCalculatorCrorepati = new Gson().fromJson(result, ApiCalculatorFutureValue.class); 	
            
	 		finalResult.setStatus(StatusMessage.SuccessCode);
	 		finalResult.setStatus_msg(StatusMessage.SuccessMessage);
	 		finalResult.setMsg(StatusMessage.SuccessMessage);
	 		finalResult.setCurrent_cost(apiCalculatorCrorepati.getCurrent_cost());
	 		finalResult.setInflation_rate(apiCalculatorCrorepati.getInflation_rate());
	 		finalResult.setNo_years(apiCalculatorCrorepati.getNo_years());
	 		finalResult.setFuture_amount(apiCalculatorCrorepati.getFuture_amount());
            
            apiresponse = gson.toJson(finalResult);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	 @RequestMapping(value="/tools-and-calculators/getEducationPlannerResult")
		public void getEducationPlannerResult(HttpServletRequest request, HttpServletResponse response) throws IOException
		{
			PrintWriter writer = null;		
			Gson gson = null;
			String origin = null;
			ApiCalculatorEducationPlanner finalResult = null;
			String apiresponse = "";
			
			try 
			{	
				writer = response.getWriter();
				gson = new Gson();
				response.setContentType("text/html");
				origin = request.getHeader("Origin");
				if(origin == null){origin="";}
				finalResult = new ApiCalculatorEducationPlanner();
				
				String child1_name = request.getParameter("child1_name");
		     	String child2_name = request.getParameter("child2_name");
	            String child1_current_age = request.getParameter("child1_current_age");
	            String child2_current_age = request.getParameter("child2_current_age");
	            String child1_education_age = request.getParameter("child1_education_age");
		     	String child2_education_age = request.getParameter("child2_education_age");
	            String child1_education_amount = request.getParameter("child1_education_amount");
	            String child2_education_amount = request.getParameter("child2_education_amount");
	            String inflation_rate = request.getParameter("inflation_rate");
	            String expected_return = request.getParameter("expected_return");
	            String savings_amount = request.getParameter("savings_amount");
	            
				if(child1_name == null || StringHelper.isEmpty(child1_name)){child1_name = "";}
	            if(child2_name == null || StringHelper.isEmpty(child2_name)){child2_name = "";}
	            if(child1_current_age == null || StringHelper.isEmpty(child1_current_age)){child1_current_age = "";}
	            if(child2_current_age == null || StringHelper.isEmpty(child2_current_age)){child2_current_age = "";}
	            if(child1_education_age == null || StringHelper.isEmpty(child1_education_age)){child1_education_age = "";}
	            if(child2_education_age == null || StringHelper.isEmpty(child2_education_age)){child2_education_age = "";}
	            if(child1_education_amount == null || StringHelper.isEmpty(child1_education_amount)){child1_education_amount = "";}
	            if(child2_education_amount == null || StringHelper.isEmpty(child2_education_amount)){child2_education_amount = "";}
	            if(inflation_rate == null || StringHelper.isEmpty(inflation_rate)){inflation_rate = "";}
	            if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "";}
	            if(savings_amount == null || StringHelper.isEmpty(savings_amount)){savings_amount = "";}
	            
	            child1_name = child1_name.trim();
	            child2_name = child2_name.trim();
	            child1_current_age = child1_current_age.trim();
	            child2_current_age = child2_current_age.trim();
	            child1_education_age = child1_education_age.trim();
	            child2_education_age = child2_education_age.trim();
	            child1_education_amount = child1_education_amount.trim();
	            child2_education_amount = child2_education_amount.trim();
	            inflation_rate = inflation_rate.trim();
	            expected_return = expected_return.trim();
	            savings_amount = savings_amount.trim();
				
	                        
	            HashMap<String, String> hashMap = new HashMap<String, String>();
		 		hashMap.put("child1_name", child1_name);
		 		hashMap.put("child2_name", child2_name);
		 		hashMap.put("child1_current_age", child1_current_age);
		 		hashMap.put("child2_current_age", child2_current_age);
		 		hashMap.put("child1_education_age", child1_education_age);
		 		hashMap.put("child2_education_age", child1_education_age);
		 		hashMap.put("child1_education_amount", child1_education_amount);
		 		hashMap.put("child2_education_amount", child2_education_amount);
		 		hashMap.put("inflation_rate", inflation_rate);
		 		hashMap.put("expected_return", expected_return);
		 		hashMap.put("savings_amount", savings_amount);
		 		
		 		
		 		String formattedUrl, result = "";
		 		 
		 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getEducationPlannerResult, hashMap);
		 		System.out.println("formattedUrl-->"+formattedUrl);
		 		result = HttpPost.SendHttpPost(formattedUrl);
		 		System.out.println("result-->"+result);
		 		ApiCalculatorEducationPlanner apiCalculatorEducationPlanner = new Gson().fromJson(result, ApiCalculatorEducationPlanner.class); 	
	            
		 		finalResult.setStatus(StatusCodesAndMessages.SuccessCode);
		 		finalResult.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
		 		finalResult.setMsg(StatusCodesAndMessages.SuccessMessage);
		 		finalResult.setChild1_name(apiCalculatorEducationPlanner.getChild1_name());
		 		finalResult.setChild2_name(apiCalculatorEducationPlanner.getChild2_name());
		 		finalResult.setChild1_current_age(apiCalculatorEducationPlanner.getChild1_current_age());
		 		finalResult.setChild2_current_age(apiCalculatorEducationPlanner.getChild2_current_age());
		 		finalResult.setChild1_education_age(apiCalculatorEducationPlanner.getChild1_education_age());
		 		finalResult.setChild2_education_age(apiCalculatorEducationPlanner.getChild2_education_age());
		 		finalResult.setChild1_education_amount(apiCalculatorEducationPlanner.getChild1_education_amount());
		 		finalResult.setChild2_education_amount(apiCalculatorEducationPlanner.getChild2_education_amount());
		 		finalResult.setInflation_rate(apiCalculatorEducationPlanner.getInflation_rate());
		 		finalResult.setExpected_return(apiCalculatorEducationPlanner.getExpected_return());
		 		finalResult.setSavings_amount(apiCalculatorEducationPlanner.getSavings_amount());
		 		finalResult.setTotal_education_amount(apiCalculatorEducationPlanner.getTotal_education_amount());
		 		finalResult.setChild1_prof_education_age(apiCalculatorEducationPlanner.getChild1_prof_education_age());
		 		finalResult.setChild2_prof_education_age(apiCalculatorEducationPlanner.getChild2_prof_education_age());
		 		finalResult.setChild1_inflation_adjust_education_amount(apiCalculatorEducationPlanner.getChild1_inflation_adjust_education_amount());
		 		finalResult.setChild2_inflation_adjust_education_amount(apiCalculatorEducationPlanner.getChild2_inflation_adjust_education_amount());
		 		finalResult.setToal_inflation_adjust_education_amount(apiCalculatorEducationPlanner.getToal_inflation_adjust_education_amount());
		 		finalResult.setChild1_savings_amount(apiCalculatorEducationPlanner.getChild1_savings_amount());
		 		finalResult.setChild2_savings_amount(apiCalculatorEducationPlanner.getChild2_savings_amount());
		 		finalResult.setTotal_savings_amount(apiCalculatorEducationPlanner.getTotal_savings_amount());
		 		finalResult.setChild1_monthly_savings(apiCalculatorEducationPlanner.getChild1_monthly_savings());
		 		finalResult.setChild2_monthly_savings(apiCalculatorEducationPlanner.getChild2_monthly_savings());
		 		finalResult.setTotal_monthly_savings(apiCalculatorEducationPlanner.getTotal_monthly_savings());
	        	
	            apiresponse = gson.toJson(finalResult);
	    		writer.print(apiresponse);
			    writer.close();
			} 
			catch (Exception ex) 
			{
				ex.printStackTrace();
			}
	}
	 
	@RequestMapping(value="/tools-and-calculators/goal-based-top-up-sip")
 	public String goal_based_top_up_sip(HttpServletRequest request, HttpServletResponse response) 
 	{
     	try 
 		{

	 	 		String goal_amount = request.getParameter("goal_amount");
	 	    	String expected_rate_of_return = request.getParameter("expected_rate_of_return");
	            String investment_period = request.getParameter("investment_period");
	            String sip_topup_value = request.getParameter("sip_topup_value");
	             
	 			if(goal_amount == null || StringHelper.isEmpty(goal_amount)){goal_amount = "5000000";}
	            if(expected_rate_of_return == null || StringHelper.isEmpty(expected_rate_of_return)){expected_rate_of_return = "12";}
	            if(investment_period == null || StringHelper.isEmpty(investment_period)){investment_period = "30";}
	            if(sip_topup_value == null || StringHelper.isEmpty(sip_topup_value)){sip_topup_value = "10";}
	             
	            goal_amount = goal_amount.trim();
	            expected_rate_of_return = expected_rate_of_return.trim();
	            investment_period = investment_period.trim();
	            sip_topup_value = sip_topup_value.trim();
	 	 		
	 			request.setAttribute("goal_amount", goal_amount);
	 			request.setAttribute("expected_rate_of_return", expected_rate_of_return);
	 			request.setAttribute("investment_period", investment_period);
	 			request.setAttribute("sip_topup_value", sip_topup_value);
	 			
	 			request.setAttribute("menu", "goal based top up");
				request.setAttribute("page", "tcalc");
				request.setAttribute("jsp", "../calculator/goal_based_top_up_sip_calculator.jsp");
	 			
 		}
     	catch(Exception ex)
     	{
     		ex.printStackTrace();
     	}
     	return "layout/layout";
 	}
	
	@RequestMapping(value="/tools-and-calculators/getGoalBasedTopUpSIPResult")
	public void getGoalBasedTopUpSIPResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
    	//source website: http://jagoinvestor.com/calculators/html/Increasing-SIP-Calculator.html
    	//Model design http://www.icicipruamc.com/InvestCorrectly/Basics-of-Mutual-Funds/whats-your-number
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorGoalBasedTopupSIP result = null;
		List<ApiCalculatorSIPStepUpTable> list = null;
		ApiCalculatorSIPStepUpTable sip_table = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			result = new ApiCalculatorGoalBasedTopupSIP();
			list = new ArrayList<ApiCalculatorSIPStepUpTable>();
			
			String goal_amount = request.getParameter("goal_amount");
	    	String expected_rate_of_return = request.getParameter("expected_rate_of_return");
            String investment_period = request.getParameter("investment_period");
            String sip_topup_value = request.getParameter("sip_topup_value");
            
			if(goal_amount == null || StringHelper.isEmpty(goal_amount)){goal_amount = "";}
            if(expected_rate_of_return == null || StringHelper.isEmpty(expected_rate_of_return)){expected_rate_of_return = "";}
            if(investment_period == null || StringHelper.isEmpty(investment_period)){investment_period = "";}
            if(sip_topup_value == null || StringHelper.isEmpty(sip_topup_value)){sip_topup_value = "";}
            
            goal_amount = goal_amount.trim();
            expected_rate_of_return = expected_rate_of_return.trim();
            investment_period = investment_period.trim();
            sip_topup_value = sip_topup_value.trim();
			            
            Integer goalAmount = Integer.parseInt(goal_amount);
        	Double rateofReturn = Double.parseDouble(expected_rate_of_return);
        	Double rate_of_return = Double.parseDouble(expected_rate_of_return);
        	Integer years = Integer.parseInt(investment_period);
        	Double sipTopup = Double.parseDouble(sip_topup_value);

        	rateofReturn = rateofReturn / 100.0;
        	sipTopup = sipTopup / 100.0;
        		
        	if(rateofReturn == sipTopup)
        	{
        		rateofReturn = sipTopup + 0.00001;
        	}
        	
        	Double factor = (Math.pow((1+rateofReturn), years) - Math.pow((1+sipTopup), years))/(rateofReturn - sipTopup);
        	Double value1 = 12 * factor;
        	Integer monthly_savings_amount = (int) Math.round(goalAmount / value1);
        	
        	Integer SIPAmount = (int) Math.round(monthly_savings_amount);
        	Integer total_invest_amount = SIPAmount;
        	Double s = sipTopup;
        	Integer n = years * 12;
        	Double increase_amount = (SIPAmount * (1 + s)) - SIPAmount;
        	Integer yearly_increase_amount = increase_amount.intValue();
                
        	value1 = (rate_of_return / 100) / 12;
        	Double value3 = 1 + value1;
        	Double value4 = Math.pow(value3, n);
        	Double FV = SIPAmount * value4;
            n = n - 1;
            Integer year_count = 1;
            
            while(n > 0)
            {
            	if((n % 12) > 0)
                {
                	total_invest_amount = total_invest_amount + SIPAmount;
                	value4 = Math.pow(value3, n);
                    FV = FV + SIPAmount * value4;
                	n = n - 1;
                }else
                {
                	Integer invest_amount = (int) Math.round(total_invest_amount);
                	Integer yearly_invest_amount = SIPAmount * 12;
                	yearly_invest_amount = (int) Math.round(yearly_invest_amount);
                	SIPAmount = (int) Math.round(SIPAmount);
                	
                	sip_table = new ApiCalculatorSIPStepUpTable();
                	sip_table.setYear("Year"+year_count);
                	sip_table.setSip_amount_per_month(SIPAmount);
                	sip_table.setInvested_amount_per_year(yearly_invest_amount);
                	sip_table.setTotal_invested_amount(invest_amount);
                	list.add(sip_table);
                	year_count++;
                	
                	SIPAmount = SIPAmount + yearly_increase_amount;
                	total_invest_amount = total_invest_amount + SIPAmount;
                	value4 = Math.pow(value3, n);
                    FV = FV + SIPAmount * value4;
                	n = n - 1;
                }
            }
            
            while(FV < goalAmount)
            {
            	year_count = 1;
            	list = new ArrayList<ApiCalculatorSIPStepUpTable>();
                
            	monthly_savings_amount = monthly_savings_amount + 100;
            	SIPAmount = (int) Math.round(monthly_savings_amount);
                total_invest_amount = SIPAmount;
                s = sipTopup;
                n = years * 12;
                increase_amount = (SIPAmount * (1 + s)) - SIPAmount;
                yearly_increase_amount = increase_amount.intValue();
                
                value1 = (rate_of_return / 100) / 12;
                value3 = 1 + value1;
                value4 = Math.pow(value3, n);
                FV = SIPAmount * value4;
                n = n - 1;
                
                while(n > 0)
                {
                	if((n % 12) > 0)
                    {
                    	total_invest_amount = total_invest_amount + SIPAmount;
                    	value4 = Math.pow(value3, n);
                        FV = FV + SIPAmount * value4;
                    	n = n - 1;
                    }else
                    {
                    	Integer invest_amount = (int) Math.round(total_invest_amount);
                    	Integer yearly_invest_amount = SIPAmount * 12;
                    	yearly_invest_amount = (int) Math.round(yearly_invest_amount);
                    	SIPAmount = (int) Math.round(SIPAmount);
                    	
                    	sip_table = new ApiCalculatorSIPStepUpTable();
                    	sip_table.setYear("Year"+year_count);
                    	sip_table.setSip_amount_per_month(SIPAmount);
                    	sip_table.setInvested_amount_per_year(yearly_invest_amount);
                    	sip_table.setTotal_invested_amount(invest_amount);
                    	list.add(sip_table);
                    	year_count++;
                    	
                    	SIPAmount = SIPAmount + yearly_increase_amount;
                    	total_invest_amount = total_invest_amount + SIPAmount;
                    	value4 = Math.pow(value3, n);
                        FV = FV + SIPAmount * value4;
                    	n = n - 1;
                    }
                }
                
            }
            
            
            Integer stepup_maturity_amount = (int) Math.round(FV);
            Integer stepup_invested_amount = (int) Math.round(total_invest_amount);
            Integer stepup_growth_value = stepup_maturity_amount - stepup_invested_amount;
            stepup_growth_value = (int) Math.round(stepup_growth_value);
            Integer yearly_invest_amount = SIPAmount * 12;
            yearly_invest_amount = (int) Math.round(yearly_invest_amount);
            SIPAmount = (int) Math.round(SIPAmount);
        	
        	sip_table = new ApiCalculatorSIPStepUpTable();
        	sip_table.setYear("Year"+year_count);
        	sip_table.setSip_amount_per_month(SIPAmount);
        	sip_table.setInvested_amount_per_year(yearly_invest_amount);
        	sip_table.setTotal_invested_amount(stepup_invested_amount);
        	list.add(sip_table);
            
        	result.setStatus(StatusCodesAndMessages.SuccessCode);
        	result.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
        	result.setMsg(StatusCodesAndMessages.SuccessMessage);
        	result.setGoal_amount(goalAmount);
        	result.setExpected_rate_of_return(rateofReturn);
        	result.setInvestment_period(years);
        	result.setSip_topup_value(sipTopup.intValue());
        	result.setSip_amount(monthly_savings_amount);
        	result.setInvested_amount(stepup_invested_amount);
        	result.setGrowth_value(stepup_growth_value);
        	result.setMaturity_amount(stepup_maturity_amount);
        	result.setList(list);
        	
            apiresponse = gson.toJson(result);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/tools-and-calculators/mutual-fund-sip-calculator-step-up")
	public String mutual_fund_sip_calculator_step_up(HttpServletRequest request, HttpServletResponse response) 
	{
    	try 
		{
 	 		
 	 		String sip_amount = request.getParameter("sip_amount");
 	     	String interest_rate = request.getParameter("interest_rate");
            String period = request.getParameter("period");
            String sip_stepup_value = request.getParameter("sip_stepup_value");
             
 			if(sip_amount == null || StringHelper.isEmpty(sip_amount)){sip_amount = "25000";}
            if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "12.5";}
            if(period == null || StringHelper.isEmpty(period)){period = "120";}
            if(sip_stepup_value == null || StringHelper.isEmpty(sip_stepup_value)){sip_stepup_value = "10";}
             
            sip_amount = sip_amount.trim();
            interest_rate = interest_rate.trim();
            period = period.trim();
            sip_stepup_value = sip_stepup_value.trim();
 			
 			request.setAttribute("sip_amount", sip_amount);
 			request.setAttribute("interest_rate", interest_rate);
 			request.setAttribute("period", period);
 			request.setAttribute("sip_stepup_value", sip_stepup_value);
 			
 			request.setAttribute("page", "tools-calculators");
			request.setAttribute("subpage", "step-up-sip-calculator");		
			request.setAttribute("jsp", "../calculator/step_up_sip_calculator.jsp");
   		}
		catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
		
		return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/getSIPCalcStepUpResult")
	public void getSIPCalcStepUpResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String origin = null;
		ApiCalculatorSIPStepUp finalResult = null;
		List<ApiCalculatorSIPStepUpTable> list = null;
		ApiCalculatorSIPStepUpTable sip_table = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			finalResult = new ApiCalculatorSIPStepUp();
			list = new ArrayList<ApiCalculatorSIPStepUpTable>();
			
			String sip_amount = request.getParameter("sip_amount");
	     	String interest_rate = request.getParameter("interest_rate");
            String period = request.getParameter("period");
            String sip_stepup_value = request.getParameter("sip_stepup_value");
            
			if(sip_amount == null || StringHelper.isEmpty(sip_amount)){sip_amount = "";}
            if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "";}
            if(period == null || StringHelper.isEmpty(period)){period = "";}
            if(sip_stepup_value == null || StringHelper.isEmpty(sip_stepup_value)){sip_stepup_value = "";}
            
            sip_amount = sip_amount.trim();
            interest_rate = interest_rate.trim();
            period = period.trim();
            sip_stepup_value = sip_stepup_value.trim();
            
            HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("sip_amount", sip_amount);
	 		hashMap.put("interest_rate", interest_rate);
	 		hashMap.put("period", period);
	 		hashMap.put("sip_stepup_value", sip_stepup_value);
	 		
	 		
	 		String formattedUrl, result = "";
	 		 
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getSIPCalcStepUpResult, hashMap);
	 		System.out.println("formattedUrl-->"+formattedUrl);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		ApiCalculatorSIPStepUp apiCalculatorSIPStepUp = new Gson().fromJson(result, ApiCalculatorSIPStepUp.class); 
            
	 		finalResult.setStatus(StatusMessage.SuccessCode);
	 		finalResult.setStatus_msg(StatusMessage.SuccessMessage);
	 		finalResult.setMsg(StatusMessage.SuccessMessage);
	 		finalResult.setSip_amount(apiCalculatorSIPStepUp.getSip_amount());
	 		finalResult.setInterest_rate(apiCalculatorSIPStepUp.getInterest_rate());
	 		finalResult.setPeriod(apiCalculatorSIPStepUp.getPeriod());
	 		finalResult.setSip_stepup_value(apiCalculatorSIPStepUp.getSip_stepup_value());
	 		finalResult.setInvested_amount(apiCalculatorSIPStepUp.getInvested_amount());
	 		finalResult.setGrowth_value(apiCalculatorSIPStepUp.getGrowth_value());
	 		finalResult.setMaturity_amount(apiCalculatorSIPStepUp.getMaturity_amount());
	 		finalResult.setStepup_invested_amount(apiCalculatorSIPStepUp.getStepup_invested_amount());
	 		finalResult.setStepup_growth_value(apiCalculatorSIPStepUp.getStepup_growth_value());
	 		finalResult.setStepup_maturity_amount(apiCalculatorSIPStepUp.getStepup_maturity_amount());
	 		finalResult.setList(apiCalculatorSIPStepUp.getList());
            
            apiresponse = gson.toJson(finalResult);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/tools-and-calculators/home-loan-emi-calculator")
	public String calculators(HttpServletRequest request, HttpServletResponse response) 
	{
		try 
		{
			 String loan_amount = request.getParameter("loan_amount");
			 String interest_rate = request.getParameter("interest_rate");
			 String loan_tenure_type = request.getParameter("loan_tenure_type");
			 String loan_tenure = request.getParameter("loan_tenure");
			
			 if(loan_amount == null || StringHelper.isEmpty(loan_amount)){loan_amount = "2500000";}
			 if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "12.5";}
			 if(loan_tenure_type == null || StringHelper.isEmpty(loan_tenure_type)){loan_tenure_type = "year";}
			 if(loan_tenure == null || StringHelper.isEmpty(loan_tenure)){loan_tenure = "20";}
			 
			 loan_amount = loan_amount.trim();
			 interest_rate = interest_rate.trim();
			 loan_tenure_type = loan_tenure_type.trim();
			 loan_tenure = loan_tenure.trim();
			 
			 request.setAttribute("loan_amount", loan_amount);
			 request.setAttribute("interest_rate", interest_rate);
			 request.setAttribute("loan_tenure_type", loan_tenure_type);
			 request.setAttribute("loan_tenure", loan_tenure);
			
			request.setAttribute("page", "calculators");
			request.setAttribute("calculator", "home-loan-emi-calculator");
			request.setAttribute("calculator", "menu");
			request.setAttribute("menu", "home-loan-emi-calculator");
			request.setAttribute("jsp", "../calculator/emi_home_loan_calculator.jsp");
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/personal-loan-emi-calculator")
	public String personalloan(HttpServletRequest request, HttpServletResponse response) 
	{
		try 
		{
			 String loan_amount = request.getParameter("loan_amount");
			 String interest_rate = request.getParameter("interest_rate");
			 String loan_tenure_type = request.getParameter("loan_tenure_type");
			 String loan_tenure = request.getParameter("loan_tenure");
			
			 if(loan_amount == null || StringHelper.isEmpty(loan_amount)){loan_amount = "2500000";}
			 if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "12.5";}
			 if(loan_tenure_type == null || StringHelper.isEmpty(loan_tenure_type)){loan_tenure_type = "year";}
			 if(loan_tenure == null || StringHelper.isEmpty(loan_tenure)){loan_tenure = "20";}
			 
			 loan_amount = loan_amount.trim();
			 interest_rate = interest_rate.trim();
			 loan_tenure_type = loan_tenure_type.trim();
			 loan_tenure = loan_tenure.trim();
			 
			 request.setAttribute("loan_amount", loan_amount);
			 request.setAttribute("interest_rate", interest_rate);
			 request.setAttribute("loan_tenure_type", loan_tenure_type);
			 request.setAttribute("loan_tenure", loan_tenure);
			
			request.setAttribute("page", "calculators");
			request.setAttribute("calculator", "personal-loan-emi-calculator");
			request.setAttribute("calculator", "menu");
			request.setAttribute("menu", "personal-loan-emi-calculator");
			request.setAttribute("jsp", "../calculator/personal_loan_calculator.jsp");
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/education-loan-emi-calculator")
	public String educationloan(HttpServletRequest request, HttpServletResponse response) 
	{
		try 
		{
			 String loan_amount = request.getParameter("loan_amount");
			 String interest_rate = request.getParameter("interest_rate");
			 String loan_tenure_type = request.getParameter("loan_tenure_type");
			 String loan_tenure = request.getParameter("loan_tenure");
			
			 if(loan_amount == null || StringHelper.isEmpty(loan_amount)){loan_amount = "2500000";}
			 if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "12.5";}
			 if(loan_tenure_type == null || StringHelper.isEmpty(loan_tenure_type)){loan_tenure_type = "year";}
			 if(loan_tenure == null || StringHelper.isEmpty(loan_tenure)){loan_tenure = "20";}
			 
			 loan_amount = loan_amount.trim();
			 interest_rate = interest_rate.trim();
			 loan_tenure_type = loan_tenure_type.trim();
			 loan_tenure = loan_tenure.trim();
			 
			 request.setAttribute("loan_amount", loan_amount);
			 request.setAttribute("interest_rate", interest_rate);
			 request.setAttribute("loan_tenure_type", loan_tenure_type);
			 request.setAttribute("loan_tenure", loan_tenure);
			
			request.setAttribute("page", "calculators");
			request.setAttribute("calculator", "education-loan-emi-calculator");
			request.setAttribute("calculator", "menu");
			request.setAttribute("menu", "education-loan-emi-calculator");
			request.setAttribute("jsp", "../calculator/education_loan_calculator.jsp");
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/car-loan-emi-calculator")
	public String carloan(HttpServletRequest request, HttpServletResponse response) 
	{
		try 
		{
			 String loan_amount = request.getParameter("loan_amount");
			 String interest_rate = request.getParameter("interest_rate");
			 String loan_tenure_type = request.getParameter("loan_tenure_type");
			 String loan_tenure = request.getParameter("loan_tenure");
			
			 if(loan_amount == null || StringHelper.isEmpty(loan_amount)){loan_amount = "2500000";}
			 if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "12.5";}
			 if(loan_tenure_type == null || StringHelper.isEmpty(loan_tenure_type)){loan_tenure_type = "year";}
			 if(loan_tenure == null || StringHelper.isEmpty(loan_tenure)){loan_tenure = "20";}
			 
			 loan_amount = loan_amount.trim();
			 interest_rate = interest_rate.trim();
			 loan_tenure_type = loan_tenure_type.trim();
			 loan_tenure = loan_tenure.trim();
			 
			 request.setAttribute("loan_amount", loan_amount);
			 request.setAttribute("interest_rate", interest_rate);
			 request.setAttribute("loan_tenure_type", loan_tenure_type);
			 request.setAttribute("loan_tenure", loan_tenure);
			
			request.setAttribute("page", "calculators");
			request.setAttribute("calculator", "car-loan-emi-calculator");
			request.setAttribute("calculator", "menu");
			request.setAttribute("menu", "car-loan-emi-calculator");
			request.setAttribute("jsp", "../calculator/car_loan_calculator.jsp");
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/getEMICalcResult")
	public void getEMICalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		String ipAddr = null;
		String origin = null;
		ApiCalculatorEMI finalResult = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			origin = request.getHeader("Origin");
			if(origin == null){origin="";}
			finalResult = new ApiCalculatorEMI();
			
			String loan_amount = request.getParameter("loan_amount");
            String interest_rate = request.getParameter("interest_rate");
            String loan_tenure_type = request.getParameter("loan_tenure_type");
            String loan_tenure = request.getParameter("loan_tenure");
            
            if(loan_amount == null || StringHelper.isEmpty(loan_amount)){loan_amount = "";}
            if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "";}
            if(loan_tenure_type == null || StringHelper.isEmpty(loan_tenure_type)){loan_tenure_type = "";}
            if(loan_tenure == null || StringHelper.isEmpty(loan_tenure)){loan_tenure = "";}
            
            loan_amount = loan_amount.trim();
            interest_rate = interest_rate.trim();
            loan_tenure_type = loan_tenure_type.trim();
            loan_tenure = loan_tenure.trim();
			
            HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("loan_amount", loan_amount);
	 		hashMap.put("interest_rate", interest_rate);
	 		hashMap.put("loan_tenure_type", loan_tenure_type);
	 		hashMap.put("loan_tenure", loan_tenure);
	 		
	 		String formattedUrl, result = "";
	 		 
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getEMICalcResult, hashMap);
	 		System.out.println("formattedUrl-->"+formattedUrl);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		ApiCalculatorEMI apiCalculatorEMI = new Gson().fromJson(result, ApiCalculatorEMI.class); 
            
	 		finalResult.setStatus(StatusMessage.SuccessCode);
	 		finalResult.setStatus_msg(StatusMessage.SuccessMessage);
	 		finalResult.setMsg(StatusMessage.SuccessMessage);
	 		finalResult.setLoan_amount(apiCalculatorEMI.getLoan_amount());
	 		finalResult.setInterest_rate(apiCalculatorEMI.getInterest_rate());
	 		finalResult.setLoan_tenure_type(apiCalculatorEMI.getLoan_tenure_type());
	 		finalResult.setLoan_tenure(apiCalculatorEMI.getLoan_tenure());
	 		finalResult.setEmi(apiCalculatorEMI.getEmi());
	 		finalResult.setTotal_interest(apiCalculatorEMI.getTotal_interest());
	 		finalResult.setTotal_amount(apiCalculatorEMI.getTotal_amount());            
            
            apiresponse = gson.toJson(finalResult);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
		
	public Double futureValue(Double rate, Double nper, Double pmt, Double pv) throws Exception
	{
		Double fv_value = 0.0;
	    if (rate == 0)
	    {
	        fv_value = -(pv + (pmt * nper));
	    }else 
		{
	    	Double x = Math.pow(1 + rate, nper);
	        fv_value = -(-pmt + x * pmt + rate * x * pv) / rate;
	    }
	    return fv_value;
	}
	
	@RequestMapping(value="/tools-and-calculators/compounding-calculator")
   	public String compoundingcalculator(HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{
			request.setAttribute("page", "calculators");
			request.setAttribute("menu", "compounding-calculator");
			request.setAttribute("jsp", "../calculator/compounding_calculator.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/tools-and-calculators/getCompoundingResult")
	public void getCompoundingResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		ApiCalculatorCompounding result = null;
		String apirequest = "",apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			result = new ApiCalculatorCompounding();
			
			String principal_amount = request.getParameter("principal_amount");
	     	String interest_rate = request.getParameter("interest_rate");
            String period = request.getParameter("period");
            String compound_interval = request.getParameter("compound_interval");
            
			if(principal_amount == null || StringHelper.isEmpty(principal_amount)){principal_amount = "";}
            if(interest_rate == null || StringHelper.isEmpty(interest_rate)){interest_rate = "";}
            if(period == null || StringHelper.isEmpty(period)){period = "";}
            if(compound_interval == null || StringHelper.isEmpty(compound_interval)){compound_interval = "";}
            
            principal_amount = principal_amount.trim();
            interest_rate = interest_rate.trim();
            period = period.trim();
            compound_interval = compound_interval.trim();

            long principalAmount = Long.parseLong(principal_amount);
        	Double interestRate = Double.parseDouble(interest_rate);
        	Integer years = Integer.parseInt(period);
        	
        	Integer interval_value = 0;
			if(compound_interval.equalsIgnoreCase("Yearly"))
			{
				interval_value = 1;
			}
			else if(compound_interval.equalsIgnoreCase("Half Yearly"))
			{
				interval_value = 2;
			}
			else if(compound_interval.equalsIgnoreCase("Quarterly"))
			{
				interval_value = 4;
			}
			else if(compound_interval.equalsIgnoreCase("Monthly"))
			{
				interval_value = 12;
			}
			
			Double dd = 1+((interestRate / interval_value)/100);
			Double si = principalAmount * Math.pow(dd, interval_value * years);
			long maturity_amount = Math.round(si);
			//Integer total_interest = maturity_amount - principalAmount;
            
        	result.setStatus(StatusMessage.SuccessCode);
        	result.setStatus_msg(StatusMessage.SuccessMessage);
        	result.setMsg(StatusMessage.SuccessMessage);
        	result.setPrincipal_amount(principalAmount);
        	result.setInterest_rate(interestRate);
        	result.setPeriod(years);
        	result.setCompound_interval(compound_interval);
        	result.setMaturity_amount(maturity_amount);
        	
            apiresponse = gson.toJson(result);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}

	 @RequestMapping(value="/tools-and-calculators/save-more-by-spending-less-calculator")
	 public String spendingLessCalc(HttpServletRequest request, HttpServletResponse response) 
	   	{
	       	try 
	   		{			
				request.setAttribute("page", "calculators");
				request.setAttribute("menu", "save-more-by-spending-less-calculator");
				request.setAttribute("jsp", "../calculator/spending_less_calculator.jsp");
	   		}
	       	catch(Exception ex)
	       	{
	       		ex.printStackTrace();
	       	}
	       	return "layout/layout";
	}
	 
	@RequestMapping(value="/tools-and-calculators/future-value-calculator")
   	public String futureValueCalc(HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{			
			request.setAttribute("page", "calculators");
			request.setAttribute("menu", "future-value-calculator");
			request.setAttribute("jsp", "../calculator/future_value_calculator.jsp");
			
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
    	return "layout/layout";
   	}
	
	
	@RequestMapping(value="/tools-and-calculators/human-life-value-calculator")
	public String humanLifeValue(HttpServletRequest request, HttpServletResponse response) 
	{
       	try 
       	{		
			request.setAttribute("page", "calculators");
			request.setAttribute("menu", "human-life-value-calculator");
			request.setAttribute("jsp", "../calculator/human_life_value_calculator.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/getHumanLifeValueCalcResult")
	public void getHumanLifeValueCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		ApiCalculatorHumanLifeValue result = null;
		String apirequest = "",apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			result = new ApiCalculatorHumanLifeValue();
			
			String annual_income_expense = request.getParameter("annual_income_expense");
	     	String expected_increase_income_expense = request.getParameter("expected_increase_income_expense");
            String loan_amount = request.getParameter("loan_amount");
            String no_years = request.getParameter("no_years");
            
			if(annual_income_expense == null || StringHelper.isEmpty(annual_income_expense)){annual_income_expense = "";}
            if(expected_increase_income_expense == null || StringHelper.isEmpty(expected_increase_income_expense)){expected_increase_income_expense = "";}
            if(loan_amount == null || StringHelper.isEmpty(loan_amount)){loan_amount = "";}
            if(no_years == null || StringHelper.isEmpty(no_years)){no_years = "";}
            
            annual_income_expense = annual_income_expense.trim();
            expected_increase_income_expense = expected_increase_income_expense.trim();
            loan_amount = loan_amount.trim();
            no_years = no_years.trim();

            long amount = Long.parseLong(annual_income_expense);
        	Double rate = Double.parseDouble(expected_increase_income_expense);
        	long loanAmount = Long.parseLong(loan_amount);
        	Integer year = Integer.parseInt(no_years);
        	
        	long future_income = Math.round(amount * (Math.pow(1+(rate/100), year)-1 ) / (rate / 100) ) ;   
        	long insurance_cover = future_income + loanAmount; 
            
        	result.setStatus(StatusMessage.SuccessCode);
        	result.setStatus_msg(StatusMessage.SuccessMessage);
        	result.setMsg(StatusMessage.SuccessMessage);
        	result.setAnnual_income_expense(amount);
        	result.setExpected_increase_income_expense(rate);
        	result.setLoan_amount(loanAmount);
        	result.setCumulative_income_expense(future_income);
        	result.setLife_cover_value(insurance_cover);
        	
            apiresponse = gson.toJson(result);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/tools-and-calculators/networth-calculator")
	public String networth(HttpServletRequest request, HttpServletResponse response) 
	{
		try 
		{
			request.setAttribute("page", "calculators");
			request.setAttribute("calculator", "car-loan-emi-calculator");
			request.setAttribute("calculator", "menu");
			request.setAttribute("menu", "networth-calculator");
			request.setAttribute("jsp", "../calculator/networth_calculator.jsp");
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	@RequestMapping(value="/tools-and-calculators/getNetworthCalcResult")
	public void getNetworthCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null;
		ApiCalculatorNetworth result = null;
		String apirequest = "",apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			result = new ApiCalculatorNetworth();
			
			String shares_equity_value = request.getParameter("shares_equity_value");
	     	String fixed_income_value = request.getParameter("fixed_income_value");
            String cash_value = request.getParameter("cash_value");
            String property_value = request.getParameter("property_value");
            String gold_value = request.getParameter("gold_value");
	     	String other_assets_value = request.getParameter("other_assets_value");
            String home_loan_value = request.getParameter("home_loan_value");
            String personal_other_loan_value = request.getParameter("personal_other_loan_value");
            String income_tax_value = request.getParameter("income_tax_value");
	     	String outstanding_bill_value = request.getParameter("outstanding_bill_value");
            String credit_card_due_value = request.getParameter("credit_card_due_value");
            String other_liabilities_value = request.getParameter("other_liabilities_value");
            
			if(shares_equity_value == null || StringHelper.isEmpty(shares_equity_value)){shares_equity_value = "";}
            if(fixed_income_value == null || StringHelper.isEmpty(fixed_income_value)){fixed_income_value = "";}
            if(cash_value == null || StringHelper.isEmpty(cash_value)){cash_value = "";}
            if(property_value == null || StringHelper.isEmpty(property_value)){property_value = "";}
            if(gold_value == null || StringHelper.isEmpty(gold_value)){gold_value = "";}
            if(other_assets_value == null || StringHelper.isEmpty(other_assets_value)){other_assets_value = "";}
            if(home_loan_value == null || StringHelper.isEmpty(home_loan_value)){home_loan_value = "";}
            if(personal_other_loan_value == null || StringHelper.isEmpty(personal_other_loan_value)){personal_other_loan_value = "";}
            if(income_tax_value == null || StringHelper.isEmpty(income_tax_value)){income_tax_value = "";}
            if(outstanding_bill_value == null || StringHelper.isEmpty(outstanding_bill_value)){outstanding_bill_value = "";}
            if(credit_card_due_value == null || StringHelper.isEmpty(credit_card_due_value)){credit_card_due_value = "";}
            if(other_liabilities_value == null || StringHelper.isEmpty(other_liabilities_value)){other_liabilities_value = "";}
            
            shares_equity_value = shares_equity_value.trim();
            fixed_income_value = fixed_income_value.trim();
            cash_value = cash_value.trim();
            property_value = property_value.trim();
            gold_value = gold_value.trim();
            other_assets_value = other_assets_value.trim();
            home_loan_value = home_loan_value.trim();
            personal_other_loan_value = personal_other_loan_value.trim();
            income_tax_value = income_tax_value.trim();
            outstanding_bill_value = outstanding_bill_value.trim();
            credit_card_due_value = credit_card_due_value.trim();
            other_liabilities_value = other_liabilities_value.trim();
            
            long shares_assets = Long.parseLong(shares_equity_value);
        	long fixed_income_assets = Long.parseLong(fixed_income_value);
        	long cash_bank_assets = Long.parseLong(cash_value);
        	long property_assets = Long.parseLong(property_value);
        	long gold_assets = Long.parseLong(gold_value);
        	long others_assets = Long.parseLong(other_assets_value);
        	long home_loan = Long.parseLong(home_loan_value);
        	long personal_loan = Long.parseLong(personal_other_loan_value);
        	long income_tax = Long.parseLong(income_tax_value);
        	long outstanding_bills = Long.parseLong(outstanding_bill_value);
        	long credit_card = Long.parseLong(credit_card_due_value);
        	long other_liabilities = Long.parseLong(other_liabilities_value);
        	
        	long total_assets = shares_assets + fixed_income_assets + cash_bank_assets + property_assets + gold_assets + others_assets;
        	long total_liabillities = home_loan + personal_loan + income_tax + outstanding_bills + credit_card + other_liabilities;
        	long total_networth = total_assets - total_liabillities;
            
        	result.setStatus(StatusMessage.SuccessCode);
        	result.setStatus_msg(StatusMessage.SuccessMessage);
        	result.setMsg(StatusMessage.SuccessMessage);
        	result.setShares_equity_value(shares_assets);
        	result.setFixed_income_value(fixed_income_assets);
        	result.setCash_value(cash_bank_assets);
        	result.setProperty_value(property_assets);
        	result.setGold_value(gold_assets);
        	result.setOther_assets_value(others_assets);
        	result.setHome_loan_value(home_loan);
        	result.setPersonal_other_loan_value(personal_loan);
        	result.setIncome_tax_value(income_tax);
        	result.setOutstanding_bill_value(outstanding_bills);
        	result.setCredit_card_due_value(credit_card);
        	result.setOther_liabilities_value(other_liabilities);
        	result.setTotal_assets(total_assets);
        	result.setTotal_liabillities(total_liabillities);
        	result.setTotal_networth(total_networth);
        	
            apiresponse = gson.toJson(result);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
}
