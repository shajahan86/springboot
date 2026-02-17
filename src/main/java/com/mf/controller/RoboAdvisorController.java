package com.mf.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.internal.util.StringHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mf.amfi.model.SchemePerformances;
import com.mf.amfi.model.SchemePerformancesCategory;
import com.mf.amfi.response.CategoryRollingReturnsResponse;
import com.mf.amfi.response.MutualFundCategoryMonitorResponse;
import com.mf.amfi.response.MutualFundSchemeAPIResponse;
import com.mf.amfi.response.RoboRiskProfileAnswer;
import com.mf.amfi.response.SIPReturnsCalculatorAMCWiseAPIResponse;
import com.mf.amfi.response.SIPSchemePerformanceResponse;
import com.mf.model.Users;
import com.mf.model.UsersGoalSavedPlan;
import com.mf.model.UsersPortfolioSchemewise;
import com.mf.response.CommonResponse;
import com.mf.response.InvestorPortfolioResponse;
import com.mf.utils.HttpPost;
import com.mf.utils.MfApiAccessor;
import com.mf.utils.MfApiUrls;
import com.mf.utils.StatusMessage;
import com.mf.utils.UniqueIDProvider;

@SuppressWarnings("unchecked")
@Controller
@RequestMapping(value="/goal")
public class RoboAdvisorController {
	
	@RequestMapping(value="/grow-money")
	public String goal_grow_money(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{	
		try 
   		{	
	     	String age = request.getParameter("age");
	     	String amount = request.getParameter("amount");
	     	String horizon = request.getParameter("horizon");
	     	String inflation = request.getParameter("inflation");
	     	String risk = request.getParameter("risk");
	     	String goal_name = request.getParameter("goal_name");
			
			if(age == null){age = "";}
			if(amount == null){amount = "";}
			if(horizon == null){horizon = "";}
			if(inflation == null){inflation = "";}
			if(risk == null){risk = "";}
			if(goal_name == null){goal_name = "";}
			
			request.setAttribute("age", age);
			request.setAttribute("amount", amount);
			request.setAttribute("horizon", horizon);
			request.setAttribute("inflation", inflation);
			request.setAttribute("risk", risk);
			request.setAttribute("goal_name", goal_name);
			
			System.out.println("age--->"+age);
			System.out.println("amount--->"+amount);
			System.out.println("horizon--->"+horizon);
			System.out.println("inflation--->"+inflation);
			System.out.println("risk--->"+risk);
			System.out.println("goal_name--->"+goal_name);
			
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String pan = accountMap.get("pan");
            	String name = accountMap.get("firstname");
            	String usertypeid = accountMap.get("usertypeid");
            	
            	if(userid == null){userid = "";}
    			if(pan == null){pan = "";}
    			if(name == null){name = "";}
    			if(usertypeid == null){usertypeid = "";}
    			
    			userid = userid.trim();
    			pan = pan.trim();
    			name = name.trim();
    			usertypeid = usertypeid.trim();
    			
    			request.setAttribute("userid", userid);
    			request.setAttribute("pan", pan);
    			request.setAttribute("name", name);
    			
    			String folio_list_str = "";
    			String scheme_code_list_str = "";
    			
    			String formattedUrl, result = "";
    	        
    	     	HashMap<String, String> hashMap = new HashMap<String, String>();
    	        hashMap.put("user_id", userid);
    	        hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");
    	     	
    	        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getGoalDetails, hashMap);
    	 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
    	 		System.out.println("result-->"+result);
    	 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
    			
    			List<UsersGoalSavedPlan> list = commonResponse1.getGoal_list();
    			
    			if(list != null && list.size() > 0)
    			{
    				List<String> master_folio_list = new ArrayList<String>();
    				List<String> master_scheme_code_list = new ArrayList<String>();
    				
    				for (UsersGoalSavedPlan usersGoalSavedPlan : list) 
    				{
    					String existing_folio = usersGoalSavedPlan.getExisting_folio();
    					String existing_scheme_code = usersGoalSavedPlan.getExisting_scheme_code();
    					
    					if(StringHelper.isNotEmpty(existing_folio))
    					{
    						List<String> folio_list = new ArrayList<String>(Arrays.asList(existing_folio.split(",")));
        					List<String> scheme_code_list = new ArrayList<String>(Arrays.asList(existing_scheme_code.split(",")));
        					
        					master_folio_list.addAll(folio_list);
        					master_scheme_code_list.addAll(scheme_code_list);
    					}
					}
    				folio_list_str = StringUtils.join(master_folio_list, ',');
    				scheme_code_list_str = StringUtils.join(master_scheme_code_list, ',');
    			}
    			request.setAttribute("goal_list", list);
    			request.setAttribute("folio_list", folio_list_str);
				request.setAttribute("scheme_code_list", scheme_code_list_str);
            }
    		request.setAttribute("page", "grow-money");
    		request.setAttribute("jsp", "../goals/grow-money.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/retirement")
	public String goal_retirement(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{	
		try 
   		{	
	     	String current_age = request.getParameter("current_age");
	     	String retire_age = request.getParameter("retire_age");
	     	String life_age = request.getParameter("life_age");
	     	String expense_amount = request.getParameter("expense_amount");
	     	String savings_amount = request.getParameter("savings_amount");
	     	String inflation = request.getParameter("inflation");
	     	String corpus_return = request.getParameter("corpus_return");
	     	String risk = request.getParameter("risk");
	     	String goal_name = request.getParameter("goal_name");
			
			if(current_age == null){current_age = "";}
			if(retire_age == null){retire_age = "";}
			if(life_age == null){life_age = "";}
			if(expense_amount == null){expense_amount = "";}
			if(savings_amount == null){savings_amount = "";}
			if(inflation == null){inflation = "";}
			if(corpus_return == null){corpus_return = "";}
			if(risk == null){risk = "";}
			if(goal_name == null){goal_name = "";}
			
			request.setAttribute("current_age", current_age);
			request.setAttribute("retire_age", retire_age);
			request.setAttribute("life_age", life_age);
			request.setAttribute("expense_amount", expense_amount);
			request.setAttribute("savings_amount", savings_amount);
			request.setAttribute("inflation", inflation);
			request.setAttribute("corpus_return", corpus_return);
			request.setAttribute("risk", risk);
			request.setAttribute("goal_name", goal_name);
			
			System.out.println("current_age--->"+current_age);
			System.out.println("retire_age--->"+retire_age);
			System.out.println("life_age--->"+life_age);
			System.out.println("expense_amount--->"+expense_amount);
			System.out.println("savings_amount--->"+savings_amount);
			System.out.println("inflation--->"+inflation);
			System.out.println("corpus_return--->"+corpus_return);
			System.out.println("risk--->"+risk);
			System.out.println("goal_name--->"+goal_name);
			
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");			
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String pan = accountMap.get("pan");
            	String name = accountMap.get("firstname");
            	String usertypeid = accountMap.get("usertypeid");
            	
            	if(userid == null){userid = "";}
    			if(pan == null){pan = "";}
    			if(name == null){name = "";}
    			if(usertypeid == null){usertypeid = "";}
    			
    			userid = userid.trim();
    			pan = pan.trim();
    			name = name.trim();
    			usertypeid = usertypeid.trim();
    			
    			request.setAttribute("userid", userid);
    			request.setAttribute("pan", pan);
    			request.setAttribute("name", name);
    			
    			String folio_list_str = "";
    			String scheme_code_list_str = "";
    			
    			String formattedUrl, result = "";
				HashMap<String, String> hashMap = new HashMap<String, String>();
    	        hashMap.put("user_id", userid);
    	        hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");
    	     	
    	        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getGoalDetails, hashMap);
    	 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
    	 		System.out.println("result-->"+result);
    	 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
    			
    			List<UsersGoalSavedPlan> list = commonResponse1.getGoal_list();
    			if(list != null && list.size() > 0)
    			{
    				List<String> master_folio_list = new ArrayList<String>();
    				List<String> master_scheme_code_list = new ArrayList<String>();
    				
    				for (UsersGoalSavedPlan usersGoalSavedPlan : list) 
    				{
    					String existing_folio = usersGoalSavedPlan.getExisting_folio();
    					String existing_scheme_code = usersGoalSavedPlan.getExisting_scheme_code();
    					
    					if(StringHelper.isNotEmpty(existing_folio))
    					{
    						List<String> folio_list = new ArrayList<String>(Arrays.asList(existing_folio.split(",")));
        					List<String> scheme_code_list = new ArrayList<String>(Arrays.asList(existing_scheme_code.split(",")));
        					
        					master_folio_list.addAll(folio_list);
        					master_scheme_code_list.addAll(scheme_code_list);
    					}
					}
    				folio_list_str = StringUtils.join(master_folio_list, ',');
    				scheme_code_list_str = StringUtils.join(master_scheme_code_list, ',');
    			}
    			request.setAttribute("goal_list", list);
    			request.setAttribute("folio_list", folio_list_str);
				request.setAttribute("scheme_code_list", scheme_code_list_str);
            }
    		request.setAttribute("page", "retirement");
    		request.setAttribute("jsp", "../goals/retirement.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/emergency")
	public String goal_emergency(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{	
		try 
   		{	
	     	String age = request.getParameter("age");
	     	String amount = request.getParameter("amount");
	     	String inflation = request.getParameter("inflation");
	     	String goal_name = request.getParameter("goal_name");
			
			if(age == null){age = "";}
			if(amount == null){amount = "";}
			if(inflation == null){inflation = "";}
			if(goal_name == null){goal_name = "";}
			
			request.setAttribute("age", age);
			request.setAttribute("amount", amount);
			request.setAttribute("inflation", inflation);
			request.setAttribute("goal_name", goal_name);
			
			System.out.println("age--->"+age);
			System.out.println("amount--->"+amount);
			System.out.println("inflation--->"+inflation);
			System.out.println("goal_name--->"+goal_name);
			
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String pan = accountMap.get("pan");
            	String name = accountMap.get("firstname");
            	String usertypeid = accountMap.get("usertypeid");
            	
            	if(userid == null){userid = "";}
    			if(pan == null){pan = "";}
    			if(name == null){name = "";}
    			if(usertypeid == null){usertypeid = "";}
    			
    			userid = userid.trim();
    			pan = pan.trim();
    			name = name.trim();
    			usertypeid = usertypeid.trim();
    			
    			request.setAttribute("userid", userid);
    			request.setAttribute("pan", pan);
    			request.setAttribute("name", name);
    			
    			String folio_list_str = "";
    			String scheme_code_list_str = "";
    			
    			String formattedUrl, result = "";
				HashMap<String, String> hashMap = new HashMap<String, String>();
    	        hashMap.put("user_id", userid);
    	        hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");
    	     	
    	        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getGoalDetails, hashMap);
    	 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
    	 		System.out.println("result-->"+result);
    	 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
    			
    			List<UsersGoalSavedPlan> list = commonResponse1.getGoal_list();
    			if(list != null && list.size() > 0)
    			{
    				List<String> master_folio_list = new ArrayList<String>();
    				List<String> master_scheme_code_list = new ArrayList<String>();
    				
    				for (UsersGoalSavedPlan usersGoalSavedPlan : list) 
    				{
    					String existing_folio = usersGoalSavedPlan.getExisting_folio();
    					String existing_scheme_code = usersGoalSavedPlan.getExisting_scheme_code();
    					
    					if(StringHelper.isNotEmpty(existing_folio))
    					{
    						List<String> folio_list = new ArrayList<String>(Arrays.asList(existing_folio.split(",")));
        					List<String> scheme_code_list = new ArrayList<String>(Arrays.asList(existing_scheme_code.split(",")));
        					
        					master_folio_list.addAll(folio_list);
        					master_scheme_code_list.addAll(scheme_code_list);
    					}
					}
    				folio_list_str = StringUtils.join(master_folio_list, ',');
    				scheme_code_list_str = StringUtils.join(master_scheme_code_list, ',');
    			}
    			request.setAttribute("goal_list", list);
    			request.setAttribute("folio_list", folio_list_str);
				request.setAttribute("scheme_code_list", scheme_code_list_str);
            }
    		request.setAttribute("page", "emergency");
    		request.setAttribute("jsp", "../goals/emergency.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/home")
	public String goal_home(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{	
		try 
   		{	
	     	String amount = request.getParameter("amount");
	     	String horizon = request.getParameter("horizon");
	     	String inflation = request.getParameter("inflation");
	     	String risk = request.getParameter("risk");
	     	String goal_name = request.getParameter("goal_name");
			
			if(amount == null){amount = "";}
			if(horizon == null){horizon = "";}
			if(inflation == null){inflation = "";}
			if(risk == null){risk = "";}
			if(goal_name == null){goal_name = "";}
			
			request.setAttribute("amount", amount);
			request.setAttribute("horizon", horizon);
			request.setAttribute("inflation", inflation);
			request.setAttribute("risk", risk);
			request.setAttribute("goal_name", goal_name);
			
			System.out.println("amount--->"+amount);
			System.out.println("horizon--->"+horizon);
			System.out.println("inflation--->"+inflation);
			System.out.println("risk--->"+risk);
			System.out.println("goal_name--->"+goal_name);
			
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String pan = accountMap.get("pan");
            	String name = accountMap.get("firstname");
            	String usertypeid = accountMap.get("usertypeid");
            	
            	if(userid == null){userid = "";}
    			if(pan == null){pan = "";}
    			if(name == null){name = "";}
    			if(usertypeid == null){usertypeid = "";}
    			
    			userid = userid.trim();
    			pan = pan.trim();
    			name = name.trim();
    			usertypeid = usertypeid.trim();
    			
    			request.setAttribute("userid", userid);
    			request.setAttribute("pan", pan);
    			request.setAttribute("name", name);
    			
    			String folio_list_str = "";
    			String scheme_code_list_str = "";
    			
    			String formattedUrl, result = "";
    	        
    	     	HashMap<String, String> hashMap = new HashMap<String, String>();
    	        hashMap.put("user_id", userid);
    	        hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");
    	     	
    	        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getGoalDetails, hashMap);
    	 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
    	 		System.out.println("result-->"+result);
    	 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
    			
    			List<UsersGoalSavedPlan> list = commonResponse1.getGoal_list();
    			if(list != null && list.size() > 0)
    			{
    				List<String> master_folio_list = new ArrayList<String>();
    				List<String> master_scheme_code_list = new ArrayList<String>();
    				
    				for (UsersGoalSavedPlan usersGoalSavedPlan : list) 
    				{
    					String existing_folio = usersGoalSavedPlan.getExisting_folio();
    					String existing_scheme_code = usersGoalSavedPlan.getExisting_scheme_code();
    					
    					if(StringHelper.isNotEmpty(existing_folio))
    					{
    						List<String> folio_list = new ArrayList<String>(Arrays.asList(existing_folio.split(",")));
        					List<String> scheme_code_list = new ArrayList<String>(Arrays.asList(existing_scheme_code.split(",")));
        					
        					master_folio_list.addAll(folio_list);
        					master_scheme_code_list.addAll(scheme_code_list);
    					}
					}
    				folio_list_str = StringUtils.join(master_folio_list, ',');
    				scheme_code_list_str = StringUtils.join(master_scheme_code_list, ',');
    			}
    			request.setAttribute("goal_list", list);
    			request.setAttribute("folio_list", folio_list_str);
				request.setAttribute("scheme_code_list", scheme_code_list_str);
            }
    		request.setAttribute("page", "home");
    		request.setAttribute("jsp", "../goals/home.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/child-education")
	public String goal_child_education(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{	
		try 
   		{	
			String amount = request.getParameter("amount");
	     	String horizon = request.getParameter("horizon");
	     	String inflation = request.getParameter("inflation");
	     	String risk = request.getParameter("risk");
	     	String goal_name = request.getParameter("goal_name");
			
			if(amount == null){amount = "";}
			if(horizon == null){horizon = "";}
			if(inflation == null){inflation = "";}
			if(risk == null){risk = "";}
			if(goal_name == null){goal_name = "";}
			
			request.setAttribute("amount", amount);
			request.setAttribute("horizon", horizon);
			request.setAttribute("inflation", inflation);
			request.setAttribute("risk", risk);
			request.setAttribute("goal_name", goal_name);
			
			System.out.println("amount--->"+amount);
			System.out.println("horizon--->"+horizon);
			System.out.println("inflation--->"+inflation);
			System.out.println("risk--->"+risk);
			System.out.println("goal_name--->"+goal_name);
			
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String pan = accountMap.get("pan");
            	String name = accountMap.get("firstname");
            	String usertypeid = accountMap.get("usertypeid");
            	
            	if(userid == null){userid = "";}
    			if(pan == null){pan = "";}
    			if(name == null){name = "";}
    			if(usertypeid == null){usertypeid = "";}
    			
    			userid = userid.trim();
    			pan = pan.trim();
    			name = name.trim();
    			usertypeid = usertypeid.trim();
    			
    			request.setAttribute("userid", userid);
    			request.setAttribute("pan", pan);
    			request.setAttribute("name", name);
    			
    			String folio_list_str = "";
    			String scheme_code_list_str = "";
    			
    			String formattedUrl, result = "";
				HashMap<String, String> hashMap = new HashMap<String, String>();
    	        hashMap.put("user_id", userid);
    	        hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");
    	     	
    	        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getGoalDetails, hashMap);
    	 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
    	 		System.out.println("result-->"+result);
    	 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
    			
    			List<UsersGoalSavedPlan> list = commonResponse1.getGoal_list();
    			
    			if(list != null && list.size() > 0)
    			{
    				List<String> master_folio_list = new ArrayList<String>();
    				List<String> master_scheme_code_list = new ArrayList<String>();
    				
    				for (UsersGoalSavedPlan usersGoalSavedPlan : list) 
    				{
    					String existing_folio = usersGoalSavedPlan.getExisting_folio();
    					String existing_scheme_code = usersGoalSavedPlan.getExisting_scheme_code();
    					
    					if(StringHelper.isNotEmpty(existing_folio))
    					{
    						List<String> folio_list = new ArrayList<String>(Arrays.asList(existing_folio.split(",")));
        					List<String> scheme_code_list = new ArrayList<String>(Arrays.asList(existing_scheme_code.split(",")));
        					
        					master_folio_list.addAll(folio_list);
        					master_scheme_code_list.addAll(scheme_code_list);
    					}
					}
    				folio_list_str = StringUtils.join(master_folio_list, ',');
    				scheme_code_list_str = StringUtils.join(master_scheme_code_list, ',');
    			}
    			request.setAttribute("goal_list", list);
    			request.setAttribute("folio_list", folio_list_str);
				request.setAttribute("scheme_code_list", scheme_code_list_str);
            }
    		request.setAttribute("page", "child-education");
    		request.setAttribute("jsp", "../goals/child-education.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/child-wedding")
	public String goal_child_wedding(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{	
		try 
   		{	
			String amount = request.getParameter("amount");
	     	String horizon = request.getParameter("horizon");
	     	String inflation = request.getParameter("inflation");
	     	String risk = request.getParameter("risk");
	     	String goal_name = request.getParameter("goal_name");
			
			if(amount == null){amount = "";}
			if(horizon == null){horizon = "";}
			if(inflation == null){inflation = "";}
			if(risk == null){risk = "";}
			if(goal_name == null){goal_name = "";}
			
			request.setAttribute("amount", amount);
			request.setAttribute("horizon", horizon);
			request.setAttribute("inflation", inflation);
			request.setAttribute("risk", risk);
			request.setAttribute("goal_name", goal_name);
			
			System.out.println("amount--->"+amount);
			System.out.println("horizon--->"+horizon);
			System.out.println("inflation--->"+inflation);
			System.out.println("risk--->"+risk);
			System.out.println("goal_name--->"+goal_name);
			
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String pan = accountMap.get("pan");
            	String name = accountMap.get("firstname");
            	String usertypeid = accountMap.get("usertypeid");
            	
            	if(userid == null){userid = "";}
    			if(pan == null){pan = "";}
    			if(name == null){name = "";}
    			if(usertypeid == null){usertypeid = "";}
    			
    			userid = userid.trim();
    			pan = pan.trim();
    			name = name.trim();
    			usertypeid = usertypeid.trim();
    			
    			request.setAttribute("userid", userid);
    			request.setAttribute("pan", pan);
    			request.setAttribute("name", name);
    			
    			String folio_list_str = "";
    			String scheme_code_list_str = "";
    			
    			String formattedUrl, result = "";
				HashMap<String, String> hashMap = new HashMap<String, String>();
    	        hashMap.put("user_id", userid);
    	        hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");
    	     	
    	        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getGoalDetails, hashMap);
    	 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
    	 		System.out.println("result-->"+result);
    	 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
    			
    			List<UsersGoalSavedPlan> list = commonResponse1.getGoal_list();
    			if(list != null && list.size() > 0)
    			{
    				List<String> master_folio_list = new ArrayList<String>();
    				List<String> master_scheme_code_list = new ArrayList<String>();
    				
    				for (UsersGoalSavedPlan usersGoalSavedPlan : list) 
    				{
    					String existing_folio = usersGoalSavedPlan.getExisting_folio();
    					String existing_scheme_code = usersGoalSavedPlan.getExisting_scheme_code();
    					
    					if(StringHelper.isNotEmpty(existing_folio))
    					{
    						List<String> folio_list = new ArrayList<String>(Arrays.asList(existing_folio.split(",")));
        					List<String> scheme_code_list = new ArrayList<String>(Arrays.asList(existing_scheme_code.split(",")));
        					
        					master_folio_list.addAll(folio_list);
        					master_scheme_code_list.addAll(scheme_code_list);
    					}
					}
    				folio_list_str = StringUtils.join(master_folio_list, ',');
    				scheme_code_list_str = StringUtils.join(master_scheme_code_list, ',');
    			}
    			request.setAttribute("goal_list", list);
    			request.setAttribute("folio_list", folio_list_str);
				request.setAttribute("scheme_code_list", scheme_code_list_str);
            }
    		request.setAttribute("page", "child-wedding");
    		request.setAttribute("jsp", "../goals/child-wedding.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/robo-sip")
	public String roboSip(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{	
		try 
   		{	
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String pan = accountMap.get("pan");
            	String name = accountMap.get("firstname");
            	String usertypeid = accountMap.get("usertypeid");
            	
            	if(userid == null){userid = "";}
    			if(pan == null){pan = "";}
    			if(name == null){name = "";}
    			if(usertypeid == null){usertypeid = "";}
    			
    			userid = userid.trim();
    			pan = pan.trim();
    			name = name.trim();
    			usertypeid = usertypeid.trim();
    			
    			request.setAttribute("userid", userid);
    			request.setAttribute("pan", pan);
    			request.setAttribute("name", name);
            }
            
			request.setAttribute("jsp", "../goals/robo-sip.jsp");
			request.setAttribute("page", "sip-robo-advisor");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/robo-advisor")
	public String roboAdvisor(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{	
		try 
   		{	
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String pan = accountMap.get("pan");
            	String name = accountMap.get("firstname");
            	String usertypeid = accountMap.get("usertypeid");
            	
            	if(userid == null){userid = "";}
    			if(pan == null){pan = "";}
    			if(name == null){name = "";}
    			if(usertypeid == null){usertypeid = "";}
    			
    			userid = userid.trim();
    			pan = pan.trim();
    			name = name.trim();
    			usertypeid = usertypeid.trim();
    			
    			request.setAttribute("userid", userid);
    			request.setAttribute("pan", pan);
    			request.setAttribute("name", name);
            }
            
			request.setAttribute("jsp", "../goals/robo-lumpsum.jsp");
			request.setAttribute("page", "robo-advisor");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
    	return "layout/layout";
	}
	
	@RequestMapping(value="/getPortfolioDetails")
	public void getPortfolioDetails(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		Gson gson = new Gson();
		
		try 
		{
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String pan = accountMap.get("pan");
            	String name = accountMap.get("firstname");
            	String usertypeid = accountMap.get("usertypeid");
            	
            	if(userid == null){userid = "";}
    			if(pan == null){pan = "";}
    			if(name == null){name = "";}
    			if(usertypeid == null){usertypeid = "";}
    			
    			userid = userid.trim();
    			pan = pan.trim();
    			name = name.trim();
    			usertypeid = usertypeid.trim();
    			
    			List<UsersPortfolioSchemewise> mutualfund_list = new ArrayList<UsersPortfolioSchemewise>();
    			
    			String client_name = "bridge";
    			Integer user_id = Integer.parseInt(userid);
    			
    			String formattedUrl, result = "";
    	        
    	     	HashMap<String, String> hashMap = new HashMap<String, String>();
    	        hashMap.put("user_id", userid);
    	        hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");
    	     	
    	        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getInvestorPortfolio, hashMap);
    	 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
    	 		System.out.println("result-->"+result);
    	 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
    	 		mutualfund_list = commonResponse1.getUsersPortfolioSchemewiseList();

	    		writer.print(gson.toJson(mutualfund_list));
				writer.close();
				return;
            }
            else
            {
        		writer.print(gson.toJson(null));
    			writer.close();
    			return;
            }
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/getFundRatingBasedSchemes")
	public void getFundRatingBasedSchemes(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{		
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		Gson gson = new Gson();
		
    	try 
   		{
    		String category =  request.getParameter("category");
    		String scheme_code =  request.getParameter("scheme_code");
	 		String max_count =  request.getParameter("max_count");
	 		
	 		if(category == null || StringHelper.isEmpty(category)){category= "Equity: Large Cap";}
	 		if(scheme_code == null){scheme_code= "";}
	 		if(max_count == null || StringHelper.isEmpty(max_count)){max_count= "1";}
	 		
	 		category = category.trim();
	 		scheme_code = scheme_code.trim();
	 		max_count = max_count.trim();
	 		
			/*
			 * System.out.println("category-->"+category);
			 * System.out.println("scheme_code-->"+scheme_code);
			 * System.out.println("max_count-->"+max_count);
			 */
	 		
	 		int count = Integer.parseInt(max_count);
	 		
	 		String formattedUrl, result = "";
	     	
	     	HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("category", category);
            hashMap.put("max_count", String.valueOf(count));
	     	
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getFundRatingBasedSchemesPerformance, hashMap);
			result = HttpPost.SendHttpPost(formattedUrl, "");
			System.out.println("amfi--->"+result);
			gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
			MutualFundSchemeAPIResponse mutualFundSchemeAPIResponse = gson.fromJson(result, MutualFundSchemeAPIResponse.class);
			//System.out.println("mutualFundSchemeAPIResponse-->"+mutualFundSchemeAPIResponse);
			List<SchemePerformances> schemePerformances = mutualFundSchemeAPIResponse.getList();
			//System.out.println("schemePerformances-->"+schemePerformances.size());
	 		
			List<SchemePerformances> list = new ArrayList<SchemePerformances>();
			
			if(!scheme_code.isEmpty()) 
 			{
				if(schemePerformances != null && schemePerformances.size() > 0)
		 		{
		 			for (SchemePerformances schemePerformances2 : schemePerformances) 
			 		{
			 			String scheme_amfi_code = schemePerformances2.getScheme_amfi_code();
			 			if(scheme_code.equalsIgnoreCase(scheme_amfi_code)) 
			 			{
			 				continue;
			 			}
			 			list.add(schemePerformances2);
					}
		 		}
 			}else
 			{
 				if(schemePerformances != null && schemePerformances.size() > 0)
		 		{
 					list.addAll(schemePerformances);
		 		}
 			}
			
	 		writer.print(gson.toJson(list));
			writer.close();
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
	}

	@RequestMapping(value="/saveGoalWithOutLogin")
	public void saveGoalWithOutLogin(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{		
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		CommonResponse commonResponse = new CommonResponse();
		Gson gson = new Gson();
		
    	try 
   		{
        	String target_goal = request.getParameter("target_goal");
        	String goal_name = request.getParameter("goal_name");
        	String amount = request.getParameter("amount");
        	String horizon = request.getParameter("horizon");
        	String inflation = request.getParameter("inflation");
			String risk = request.getParameter("risk");
			String target_amount = request.getParameter("target_amount");
			String sip_amount = request.getParameter("sip_amount");
			String scheme_array = request.getParameter("scheme_array");
			String category_array = request.getParameter("category_array");
			String percentage_array = request.getParameter("percentage_array");
			String amount_array = request.getParameter("amount_array"); 
			String existing_folio = request.getParameter("existing_folio"); 
			String existing_scheme = request.getParameter("existing_scheme"); 
			String existing_scheme_code = request.getParameter("existing_scheme_code"); 
			String existing_scheme_sip = request.getParameter("existing_scheme_sip"); 
			String existing_scheme_current_value = request.getParameter("existing_scheme_current_value");
			String current_age = request.getParameter("current_age");
			String retire_age = request.getParameter("retire_age");
			String life_age = request.getParameter("life_age");
			
			if(target_goal == null){target_goal = "";};
			if(goal_name == null){goal_name = "";};
			if(amount == null){amount = "";};
			if(horizon == null){horizon = "";};
			if(inflation == null){inflation = "";};
			if(risk == null){risk = "";};
			if(target_amount == null){target_amount = "";};
			if(sip_amount == null){sip_amount = "";};
			if(scheme_array == null){scheme_array = "";};
			if(category_array == null){category_array = "";};
			if(percentage_array == null){percentage_array = "";};
			if(amount_array == null){amount_array = "";};
			if(existing_folio == null){existing_folio = "";};
			if(existing_scheme == null){existing_scheme = "";};
			if(existing_scheme_code == null){existing_scheme_code = "";};
			if(existing_scheme_sip == null){existing_scheme_sip = "";};
			if(existing_scheme_current_value == null){existing_scheme_current_value = "";};
			if(current_age == null){current_age = "";};
			if(retire_age == null){retire_age = "";};
			if(life_age == null){life_age = "";};
			
			
			target_goal = target_goal.trim();
			goal_name = goal_name.trim();
			amount = amount.trim();
			horizon = horizon.trim();
			inflation = inflation.trim();
			risk = risk.trim();
			target_amount = target_amount.trim();
			sip_amount = sip_amount.trim();
			scheme_array = scheme_array.trim();
			category_array = category_array.trim();
			percentage_array = percentage_array.trim();
			amount_array = amount_array.trim();
			existing_folio = existing_folio.trim();
			existing_scheme = existing_scheme.trim();
			existing_scheme_code = existing_scheme_code.trim();
			existing_scheme_sip = existing_scheme_sip.trim();
			existing_scheme_current_value = existing_scheme_current_value.trim();
			current_age = current_age.trim();
			retire_age = retire_age.trim();
			life_age = life_age.trim();
			
			//String auth_code = UniqueIDProvider.generateUniquePin(6);
			
			String formattedUrl, result = "";
	        
			HashMap<String, String> hashMap = new HashMap<String, String>();
			hashMap.put("userid", "");
			hashMap.put("target_goal", target_goal);
			hashMap.put("goal_name", goal_name);
			hashMap.put("amount", amount);
			hashMap.put("horizon", horizon);
			hashMap.put("inflation", inflation);
			hashMap.put("risk", risk);
			hashMap.put("target_amount", target_amount);
			hashMap.put("sip_amount", sip_amount);
			hashMap.put("scheme_array", scheme_array);
			hashMap.put("category_array", category_array);
			hashMap.put("percentage_array", percentage_array);
			hashMap.put("amount_array", amount_array);
			hashMap.put("existing_folio", existing_folio);
			hashMap.put("existing_scheme", existing_scheme);
			hashMap.put("existing_scheme_code", existing_scheme_code);
			hashMap.put("existing_scheme_sip", existing_scheme_sip);
			hashMap.put("existing_scheme_current_value", existing_scheme_current_value);
			hashMap.put("current_age", current_age);
			hashMap.put("retire_age", retire_age);
			hashMap.put("life_age", life_age);
			hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");

			formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.saveGoalDetails, hashMap);
			result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
			System.out.println("result-->"+result);
			CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
			
			commonResponse.setStatus(commonResponse1.getStatus());
			commonResponse.setStatus_msg(commonResponse1.getStatus_msg());
			commonResponse.setMsg(""+commonResponse1.msg);
    		writer.print(gson.toJson(commonResponse));
			writer.close();
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
	}
	
	@RequestMapping(value="/getRiskProfile")
	public void getRiskProfile(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = null;		
		Gson gson = null; 
		RoboRiskProfileAnswer result = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			result = new RoboRiskProfileAnswer();
			
			String answer1 = request.getParameter("answer1");
		 	String answer2 = request.getParameter("answer2");
		    String answer3 = request.getParameter("answer3");
		    String answer4 = request.getParameter("answer4");
		    String answer5 = request.getParameter("answer5");
		    String answer6 = request.getParameter("answer6");
		    /*String answer7 = request.getParameter("answer7");
		    String answer8 = request.getParameter("answer8");*/
		    
			if(answer1 == null || StringHelper.isEmpty(answer1)){answer1 = "1";}
		    if(answer2 == null || StringHelper.isEmpty(answer2)){answer2 = "1";}
		    if(answer3 == null || StringHelper.isEmpty(answer3)){answer3 = "1";}
		    if(answer4 == null || StringHelper.isEmpty(answer4)){answer4 = "1";}
		    if(answer5 == null || StringHelper.isEmpty(answer5)){answer5 = "1";}
		    if(answer6 == null || StringHelper.isEmpty(answer6)){answer6 = "1";}
		    /*if(answer7 == null || StringHelper.isEmpty(answer7)){answer7 = "1";}
		    if(answer8 == null || StringHelper.isEmpty(answer8)){answer8 = "1";}*/
		    
		    answer1 = answer1.trim();
		    answer2 = answer2.trim();
		    answer3 = answer3.trim();
		    answer4 = answer4.trim();
		    answer5 = answer5.trim();
		    answer6 = answer6.trim();
		    /*answer7 = answer7.trim();
		    answer8 = answer8.trim();*/
		    
            //if()
            {    
        	   Integer ans1 = Integer.parseInt(answer1);
        	   Integer ans2 = Integer.parseInt(answer2);
        	   Integer ans3 = Integer.parseInt(answer3);
        	   Integer ans4 = Integer.parseInt(answer4);
        	   Integer ans5 = Integer.parseInt(answer5);
        	   Integer ans6 = Integer.parseInt(answer6);
        	   /*Integer ans7 = Integer.parseInt(answer7);
        	   Integer ans8 = Integer.parseInt(answer8);*/
        	   
        	   Integer total_points = ans1 + ans2 + ans3 + ans4 + ans5 + ans6;
        	   
        	   String risk_profile = "";
        	    
        	    if(total_points <= 6)
        	    {
        	    	risk_profile = "Conservative";
        	    }else if(total_points <= 12)
        	    {
        	    	risk_profile = "Moderately Conservative";
        	    }else if(total_points <= 16)
        	    {
        	    	risk_profile = "Moderate";
        	    }else if(total_points <= 20)
        	    {
        	    	risk_profile = "Moderately Aggressive";
        	    }else
        	    {
        	    	risk_profile = "Aggressive";
        	    }
        		
            	result.setStatus(StatusMessage.SuccessCode);
            	result.setStatus_msg(StatusMessage.SuccessMessage);
            	result.setMsg(StatusMessage.SuccessMessage);
            	result.setAnswer_1(ans1); 		
            	result.setAnswer_2(ans2);
            	result.setAnswer_3(ans3);
            	result.setAnswer_4(ans4);
            	result.setAnswer_5(ans5);
            	result.setAnswer_6(ans6);
/*            	result.setAnswer_7(ans7);
            	result.setAnswer_7(ans7);
            	result.setAnswer_8(ans8);*/
            	result.setRisk_profile(risk_profile);
            }
            apiresponse = gson.toJson(result);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/getSipHistoricalReturnsByCategory")
	public void getSipHistoricalReturnsByCategory(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{		
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		Gson gson = new Gson();
		
    	try 
   		{
    		String categoryList = request.getParameter("category");
			if(categoryList == null || StringHelper.isEmpty(categoryList)){categoryList="Equity: Large Cap";}
			categoryList = categoryList.trim();
			
			//System.out.println("categoryList-->"+categoryList);
						
			List<String> category_list = new ArrayList<String>(Arrays.asList(categoryList.split(",")));
			List<CategoryRollingReturnsResponse> return_list = new ArrayList<CategoryRollingReturnsResponse>();
			
			//System.out.println("category_list-->"+category_list.size());
			
			String formattedUrl, result = "";
			
			formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getCategoryPerformance, new HashMap<String, String>());
	 		result = HttpPost.SendHttpPost(formattedUrl, "");
	 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
	 		MutualFundCategoryMonitorResponse mutualFundCategoryMonitorResponse = gson.fromJson(result, MutualFundCategoryMonitorResponse.class);
	 		//System.out.println("status-->"+mutualFundCategoryMonitorResponse.getStatus_msg());
			List<SchemePerformancesCategory> list = mutualFundCategoryMonitorResponse.getList();
			
			//System.out.println("list-->"+list.size());
			
			if(list != null && list.size() > 0)
			{
				for (SchemePerformancesCategory schemePerformancesCategory : list) 
				{
					String category = schemePerformancesCategory.getSector();
					Double one_year_return = schemePerformancesCategory.getReturns_abs_1year();
					Double three_year_return = schemePerformancesCategory.getReturns_cmp_3year();
					Double five_year_return = schemePerformancesCategory.getReturns_cmp_5year();
					//Double ten_year_return = schemePerformancesCategory.getReturns_cmp_10year();
					
					//System.out.println("category-->"+category+"--one_year_return-->"+one_year_return+"--three_year_return-->"+three_year_return+"--five_year_return-->"+five_year_return);
					
					if(category_list.contains("Debt: Short Duration") && category.equalsIgnoreCase("Debt: Short Duration"))
					{
						CategoryRollingReturnsResponse returnsResponse = new CategoryRollingReturnsResponse();
						returnsResponse.setCategory("Debt: Short Duration");
						returnsResponse.setMedian_rolling_returns(one_year_return);
						return_list.add(returnsResponse);
					}
					if(category_list.contains("Hybrid: Arbitrage") && category.equalsIgnoreCase("Hybrid: Arbitrage"))
					{
						CategoryRollingReturnsResponse returnsResponse = new CategoryRollingReturnsResponse();
						returnsResponse.setCategory("Hybrid: Arbitrage");
						returnsResponse.setMedian_rolling_returns(three_year_return);
						return_list.add(returnsResponse);
					}
					if(category_list.contains("Hybrid: Conservative") && category.equalsIgnoreCase("Hybrid: Conservative"))
					{
						CategoryRollingReturnsResponse returnsResponse = new CategoryRollingReturnsResponse();
						returnsResponse.setCategory("Hybrid: Conservative");
						returnsResponse.setMedian_rolling_returns(three_year_return);
						return_list.add(returnsResponse);
					}
					if(category_list.contains("Hybrid: Aggressive") && category.equalsIgnoreCase("Hybrid: Aggressive"))
					{
						CategoryRollingReturnsResponse returnsResponse = new CategoryRollingReturnsResponse();
						returnsResponse.setCategory("Hybrid: Aggressive");
						returnsResponse.setMedian_rolling_returns(five_year_return);
						return_list.add(returnsResponse);
					}
					if(category_list.contains("Equity: Large Cap") && category.equalsIgnoreCase("Equity: Large Cap"))
					{
						CategoryRollingReturnsResponse returnsResponse = new CategoryRollingReturnsResponse();
						returnsResponse.setCategory("Equity: Large Cap");
						returnsResponse.setMedian_rolling_returns(five_year_return);
						return_list.add(returnsResponse);
					}
					if(category_list.contains("Equity: Large and Mid Cap") && category.equalsIgnoreCase("Equity: Large and Mid Cap"))
					{
						CategoryRollingReturnsResponse returnsResponse = new CategoryRollingReturnsResponse();
						returnsResponse.setCategory("Equity: Large and Mid Cap");
						returnsResponse.setMedian_rolling_returns(five_year_return);
						return_list.add(returnsResponse);
					}
					if(category_list.contains("Equity: Mid Cap") && category.equalsIgnoreCase("Equity: Mid Cap"))
					{
						CategoryRollingReturnsResponse returnsResponse = new CategoryRollingReturnsResponse();
						returnsResponse.setCategory("Equity: Mid Cap");
						returnsResponse.setMedian_rolling_returns(five_year_return);
						return_list.add(returnsResponse);
					}
					if(category_list.contains("Equity: Multi Cap") && category.equalsIgnoreCase("Equity: Multi Cap"))
					{
						CategoryRollingReturnsResponse returnsResponse = new CategoryRollingReturnsResponse();
						returnsResponse.setCategory("Equity: Multi Cap");
						returnsResponse.setMedian_rolling_returns(five_year_return);
						return_list.add(returnsResponse);
					}
					if(category_list.contains("Equity: Small Cap") && category.equalsIgnoreCase("Equity: Small Cap"))
					{
						CategoryRollingReturnsResponse returnsResponse = new CategoryRollingReturnsResponse();
						returnsResponse.setCategory("Equity: Small Cap");
						returnsResponse.setMedian_rolling_returns(five_year_return);
						return_list.add(returnsResponse);
					}
					//System.out.println("return_list-->"+return_list.size());
				}
			}
			
			//System.out.println("Final return_list-->"+return_list.size());
			
	 		writer.print(gson.toJson(return_list));
			writer.close();
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
	}
	
	@RequestMapping(value="/saveGoal")
	public void saveGoal(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{		
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		CommonResponse commonResponse = new CommonResponse();
		Gson gson = new Gson();
		
    	try 
   		{
    		HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
    		
    		if(accountMap == null) 
    		{
	    		String sessionid = request.getParameter("sessionid");
				
				if(sessionid == null){sessionid = "";}
				
				request.setAttribute("sessionid", sessionid);
				
				accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
				if(StringHelper.isNotEmpty(sessionid) && accountMap == null)
				{
					String client_name = "bridge";
					Integer user_id = Integer.parseInt(sessionid);
					
					String formattedUrl, result = "";
			        
			     	HashMap<String, String> hashMap = new HashMap<String, String>();
			        hashMap.put("user_id", sessionid);
			        hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");
			     	
			        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getValidateLogin, hashMap);
			 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
			 		System.out.println("result23-->"+result);
			 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
					Users user = commonResponse1.getUser();
					
					String name = user.getName();
					String pan = user.getPan();
					String mobile = user.getMobile();
					String email = user.getEmail();
					String type_id = String.valueOf(user.getType_id());
					
		        	accountMap =  new HashMap<String, String>();
		        	accountMap.put("userid", String.valueOf(user_id));
		        	accountMap.put("firstname", name);
		        	accountMap.put("mobile", mobile);
		        	accountMap.put("email", email);
		        	accountMap.put("pan", pan );
		        	accountMap.put("client_name", client_name);
		        	accountMap.put("usertypeid", type_id);
		    		request.getSession().setAttribute("accountMap", accountMap);
				}
				request.setAttribute("accountMap", accountMap);
    		}
    		
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String name = accountMap.get("firstname");
            	String pan = accountMap.get("pan");
            	String email = accountMap.get("email");
            	
            	String target_goal = request.getParameter("target_goal");
            	String goal_name = request.getParameter("goal_name");
            	String amount = request.getParameter("amount");
            	String horizon = request.getParameter("horizon");
            	String inflation = request.getParameter("inflation");
    			String risk = request.getParameter("risk");
    			String target_amount = request.getParameter("target_amount");
    			String sip_amount = request.getParameter("sip_amount");
    			String scheme_array = request.getParameter("scheme_array");
    			String category_array = request.getParameter("category_array");
    			String percentage_array = request.getParameter("percentage_array");
    			String amount_array = request.getParameter("amount_array"); 
    			String existing_folio = request.getParameter("existing_folio"); 
    			String existing_scheme = request.getParameter("existing_scheme"); 
    			String existing_scheme_code = request.getParameter("existing_scheme_code"); 
    			String existing_scheme_sip = request.getParameter("existing_scheme_sip");
    			String existing_scheme_current_value = request.getParameter("existing_scheme_current_value");
    			
    			String current_age = request.getParameter("current_age");
    			String retire_age = request.getParameter("retire_age");
    			String life_age = request.getParameter("life_age");

    			
    			if(userid == null){userid = "";};
    			if(name == null){name = "";};
    			if(pan == null){pan = "";};
    			if(email == null){email = "";};
    			if(target_goal == null){target_goal = "";};
    			if(goal_name == null){goal_name = "";};
    			if(amount == null){amount = "";};
    			if(horizon == null){horizon = "";};
    			if(inflation == null){inflation = "";};
    			if(risk == null){risk = "";};
    			if(target_amount == null){target_amount = "";};
    			if(sip_amount == null){sip_amount = "";};
    			if(scheme_array == null){scheme_array = "";};
    			if(category_array == null){category_array = "";};
    			if(percentage_array == null){percentage_array = "";};
    			if(amount_array == null){amount_array = "";};
    			if(existing_folio == null){existing_folio = "";};
    			if(existing_scheme == null){existing_scheme = "";};
    			if(existing_scheme_code == null){existing_scheme_code = "";};
    			if(existing_scheme_sip == null){existing_scheme_sip = "";};
    			if(existing_scheme_current_value == null){existing_scheme_current_value = "";};
    			if(current_age == null){current_age = "";};
    			if(retire_age == null){retire_age = "";};
    			if(life_age == null){life_age = "";};
    			
    			userid = userid.trim();
    			name = name.trim();
    			pan = pan.trim();
    			email = email.trim();
    			target_goal = target_goal.trim();
    			goal_name = goal_name.trim();
    			amount = amount.trim();
    			horizon = horizon.trim();
    			inflation = inflation.trim();
    			risk = risk.trim();
    			target_amount = target_amount.trim();
    			sip_amount = sip_amount.trim();
    			scheme_array = scheme_array.trim();
    			category_array = category_array.trim();
    			percentage_array = percentage_array.trim();
    			amount_array = amount_array.trim();
    			existing_folio = existing_folio.trim();
    			existing_scheme = existing_scheme.trim();
    			existing_scheme_code = existing_scheme_code.trim();
    			existing_scheme_sip = existing_scheme_sip.trim();
    			existing_scheme_current_value = existing_scheme_current_value.trim();
    			current_age = current_age.trim();
    			retire_age = retire_age.trim();
    			life_age = life_age.trim();
    			
    			UsersGoalSavedPlan savePlan = new UsersGoalSavedPlan();
    			savePlan.setUser_id(userid);
    			savePlan.setName(name);
    			savePlan.setPan(pan);
    			savePlan.setEmail(email);
    			savePlan.setGoal(target_goal);
    			savePlan.setGoal_name(goal_name);
    			savePlan.setAmount(amount);
    			savePlan.setHorizon(horizon);
    			savePlan.setInflation(inflation);
    			savePlan.setRisk(risk);
    			savePlan.setTarget_amount(target_amount);
    			savePlan.setAchieved_amount("0");
    			savePlan.setSip_amount(sip_amount);
    			savePlan.setLumpsum_amount("0");
    			savePlan.setScheme_array(scheme_array);
    			savePlan.setCategory_array(category_array);
    			savePlan.setPercentage_array(percentage_array);
    			savePlan.setAmount_array(amount_array);
    			savePlan.setExisting_folio(existing_folio);
    			savePlan.setExisting_scheme(existing_scheme);
    			savePlan.setExisting_scheme_code(existing_scheme_code);
    			savePlan.setExisting_scheme_sip(existing_scheme_sip);
    			savePlan.setExisting_scheme_current_value(existing_scheme_current_value);
    			savePlan.setAuth_code("");
    			savePlan.setType("Goal Based Robo Advisor");
    			savePlan.setOnline_invest("Progress");
    			savePlan.setCreated_date(new Date());
    			savePlan.setClient_name("bridge");
    			//commonDao.saveGoalPlan(savePlan);
    			
    			String formattedUrl, result = "";
    	        
    			HashMap<String, String> hashMap = new HashMap<String, String>();
    			hashMap.put("userid", userid);
    			hashMap.put("target_goal", target_goal);
    			hashMap.put("goal_name", goal_name);
    			hashMap.put("amount", amount);
				hashMap.put("horizon", horizon);
				hashMap.put("inflation", inflation);
				hashMap.put("risk", risk);
				hashMap.put("target_amount", target_amount);
				hashMap.put("sip_amount", sip_amount);
				hashMap.put("scheme_array", scheme_array);
				hashMap.put("category_array", category_array);
				hashMap.put("percentage_array", percentage_array);
				hashMap.put("amount_array", amount_array);
				hashMap.put("existing_folio", existing_folio);
				hashMap.put("existing_scheme", existing_scheme);
				hashMap.put("existing_scheme_code", existing_scheme_code);
				hashMap.put("existing_scheme_sip", existing_scheme_sip);
				hashMap.put("existing_scheme_current_value", existing_scheme_current_value);
				hashMap.put("current_age", current_age);
				hashMap.put("retire_age", retire_age);
				hashMap.put("life_age", life_age);
    			hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");

    			formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.saveGoalDetails, hashMap);
    			result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
    			System.out.println("result-->"+result);
    			CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
    			
    			commonResponse.setStatus(commonResponse1.getStatus());
				commonResponse.setStatus_msg(commonResponse1.getStatus_msg());
				commonResponse.setMsg(""+commonResponse1.msg);
	    		writer.print(gson.toJson(commonResponse));
				writer.close();
				return;
            }
            else
            {
            	commonResponse.setStatus(StatusMessage.FailureCode);
        		commonResponse.setStatus_msg(StatusMessage.FailureMessage);
        		commonResponse.setMsg("Your session expired. Please login again.");
        		writer.print(gson.toJson(commonResponse));
    			writer.close();
    			return;
            }
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
	}
	
	@RequestMapping(value="/saveRoboPlanWithoutLogin")
	public void saveRoboPlanWithoutLogin(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{		
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		CommonResponse commonResponse = new CommonResponse();
		Gson gson = new Gson();
		
    	try 
   		{
    		String age = request.getParameter("age");
			String risk = request.getParameter("risk");
			String amount = request.getParameter("amount");
			String horizon = request.getParameter("horizon");
			String tax = request.getParameter("tax");
			String type = request.getParameter("type");
			String inflation = request.getParameter("inflation");
			String goal = request.getParameter("goal");
			String sip_amount = request.getParameter("sip_amount");
			String scheme_array = request.getParameter("scheme_array");
			String category_array = request.getParameter("category_array");
			String percentage_array = request.getParameter("percentage_array");
			String amount_array = request.getParameter("amount_array"); 
			
			if(age == null){age = "0";};
			if(risk == null){risk = "";};
			if(amount == null){amount = "0";};
			if(horizon == null){horizon = "0";};
			if(tax == null){tax = "0";};
			if(type == null){type = "";};
			if(inflation == null){inflation = "0";};
			if(goal == null){goal = "";};
			if(sip_amount == null){sip_amount = "0";};
			if(scheme_array == null){scheme_array = "";};
			if(category_array == null){category_array = "";};
			if(percentage_array == null){percentage_array = "";};
			if(amount_array == null){amount_array = "0";};
			
			age = age.trim();
			risk = risk.trim();
			amount = amount.trim();
			horizon = horizon.trim();
			tax = tax.trim();
			type = type.trim();
			inflation = inflation.trim();
			goal = goal.trim();
			sip_amount = sip_amount.trim();
			scheme_array = scheme_array.trim();
			category_array = category_array.trim();
			percentage_array = percentage_array.trim();
			amount_array = amount_array.trim();
			
			String auth_code = UniqueIDProvider.generateUniquePin(6);
			
			UsersGoalSavedPlan savePlan = new UsersGoalSavedPlan();
			savePlan.setUser_id("");
			savePlan.setName("");
			savePlan.setPan("");
			savePlan.setEmail("");
			savePlan.setAge(age);
			savePlan.setRisk(risk);
			savePlan.setAmount(amount);
			savePlan.setTarget_amount(amount);
			savePlan.setHorizon(horizon);
			savePlan.setTax(tax);
			savePlan.setGoal(goal);
			savePlan.setInflation(inflation);
			savePlan.setSip_amount(sip_amount);
			savePlan.setScheme_array(scheme_array);
			savePlan.setCategory_array(category_array);
			savePlan.setPercentage_array(percentage_array);
			savePlan.setAmount_array(amount_array);
			savePlan.setGoal_name("");
			savePlan.setAchieved_amount("0");
			savePlan.setLumpsum_amount("0");
			savePlan.setExisting_folio("");
			savePlan.setExisting_scheme("");
			savePlan.setExisting_scheme_code("");
			savePlan.setExisting_scheme_sip("0");
			savePlan.setExisting_scheme_current_value("0");
			savePlan.setAuth_code(auth_code);
			savePlan.setType(type);
			savePlan.setOnline_invest("Progress");
			savePlan.setCreated_date(new Date());
			savePlan.setClient_name("bridge");
			//commonDao.saveGoalPlan(savePlan);
			
			commonResponse.setStatus(StatusMessage.SuccessCode);
			commonResponse.setStatus_msg(StatusMessage.SuccessMessage);
			commonResponse.setMsg(auth_code);
    		writer.print(gson.toJson(commonResponse));
			writer.close();
			return;
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
	}
	
	@RequestMapping(value="/saveRoboPlan")
	public void saveRoboPlan(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{		
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		CommonResponse commonResponse = new CommonResponse();
		Gson gson = new Gson();
		
    	try 
   		{
    		HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
    		
    		if(accountMap == null) 
    		{
	    		String sessionid = request.getParameter("sessionid");
				
				if(sessionid == null){sessionid = "";}
				
				request.setAttribute("sessionid", sessionid);
				
				accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
				if(StringHelper.isNotEmpty(sessionid) && accountMap == null)
				{
					String client_name = "bridge";
					Integer user_id = Integer.parseInt(sessionid);
					
					//Users user = commonDao.getUserDetails(user_id, client_name);
					Users user = null;
					String name = user.getName();
					String pan = user.getPan();
					String mobile = user.getMobile();
					String email = user.getEmail();
					String type_id = String.valueOf(user.getType_id());
					
		        	accountMap =  new HashMap<String, String>();
		        	accountMap.put("userid", String.valueOf(user_id));
		        	accountMap.put("firstname", name);
		        	accountMap.put("mobile", mobile);
		        	accountMap.put("email", email);
		        	accountMap.put("pan", pan );
		        	accountMap.put("client_name", client_name);
		        	accountMap.put("usertypeid", type_id);
		    		request.getSession().setAttribute("accountMap", accountMap);
				}
				request.setAttribute("accountMap", accountMap);
    		}
    		
            if(accountMap != null)
            {   
            	String userid = accountMap.get("userid");
            	String name = accountMap.get("firstname");
            	String pan = accountMap.get("pan");
            	String email = accountMap.get("email");
            	
            	String age = request.getParameter("age");
    			String risk = request.getParameter("risk");
    			String amount = request.getParameter("amount");
    			String horizon = request.getParameter("horizon");
    			String tax = request.getParameter("tax");
    			String type = request.getParameter("type");
    			String inflation = request.getParameter("inflation");
    			String goal = request.getParameter("goal");
    			String sip_amount = request.getParameter("sip_amount");
    			String scheme_array = request.getParameter("scheme_array");
    			String category_array = request.getParameter("category_array");
    			String percentage_array = request.getParameter("percentage_array");
    			String amount_array = request.getParameter("amount_array"); 
    			
    			if(userid == null){userid = "";};
    			if(name == null){name = "";};
    			if(email == null){email = "";};
    			if(pan == null){pan = "";};
    			if(age == null){age = "0";};
    			if(risk == null){risk = "";};
    			if(amount == null){amount = "0";};
    			if(horizon == null){horizon = "0";};
    			if(tax == null){tax = "0";};
    			if(type == null){type = "";};
    			if(inflation == null){inflation = "0";};
    			if(goal == null){goal = "";};
    			if(sip_amount == null){sip_amount = "0";};
    			if(scheme_array == null){scheme_array = "";};
    			if(category_array == null){category_array = "";};
    			if(percentage_array == null){percentage_array = "";};
    			if(amount_array == null){amount_array = "0";};
    			
    			userid = userid.trim();
    			name = name.trim();
    			pan = pan.trim();
    			email = email.trim();
    			age = age.trim();
    			risk = risk.trim();
    			amount = amount.trim();
    			horizon = horizon.trim();
    			tax = tax.trim();
    			type = type.trim();
    			inflation = inflation.trim();
    			goal = goal.trim();
    			sip_amount = sip_amount.trim();
    			scheme_array = scheme_array.trim();
    			category_array = category_array.trim();
    			percentage_array = percentage_array.trim();
    			amount_array = amount_array.trim();
    			
    			UsersGoalSavedPlan savePlan = new UsersGoalSavedPlan();
    			savePlan.setUser_id(userid);
    			savePlan.setName(name);
    			savePlan.setPan(pan);
    			savePlan.setEmail(email);
    			savePlan.setAge(age);
    			savePlan.setRisk(risk);
    			savePlan.setAmount(amount);
    			savePlan.setTarget_amount(amount);
    			savePlan.setHorizon(horizon);
    			savePlan.setTax(tax);
    			savePlan.setGoal(goal);
    			savePlan.setInflation(inflation);
    			savePlan.setSip_amount(sip_amount);
    			savePlan.setScheme_array(scheme_array);
    			savePlan.setCategory_array(category_array);
    			savePlan.setPercentage_array(percentage_array);
    			savePlan.setAmount_array(amount_array);
    			savePlan.setGoal_name("");
    			savePlan.setAchieved_amount("0");
    			savePlan.setLumpsum_amount("0");
    			savePlan.setExisting_folio("");
    			savePlan.setExisting_scheme("");
    			savePlan.setExisting_scheme_code("");
    			savePlan.setExisting_scheme_sip("0");
    			savePlan.setExisting_scheme_current_value("0");
    			savePlan.setAuth_code("");
    			savePlan.setType(type);
    			savePlan.setOnline_invest("Progress");
    			savePlan.setCreated_date(new Date());
    			savePlan.setClient_name("bridge");
    			//commonDao.saveGoalPlan(savePlan);
    			
    			commonResponse.setStatus(StatusMessage.SuccessCode);
				commonResponse.setStatus_msg(StatusMessage.SuccessMessage);
				commonResponse.setMsg(""+savePlan.getId());
	    		writer.print(gson.toJson(commonResponse));
				writer.close();
				return;
            }
            else
            {
            	commonResponse.setStatus(StatusMessage.FailureCode);
        		commonResponse.setStatus_msg(StatusMessage.FailureMessage);
        		commonResponse.setMsg("Your session expired. Please login again.");
        		writer.print(gson.toJson(commonResponse));
    			writer.close();
    			return;
            }
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
	}	
	
	@RequestMapping(value="/getReturnsFDAndGold")
	public void getReturnsFDAndGold(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = new Gson();
		
		try 
		{
			String year = request.getParameter("year");
    		String amount = request.getParameter("amount");
			
			if(year == null || StringHelper.isEmpty(year) || !year.matches("[0-9]+")){year = "2005";}
			if(amount == null || StringHelper.isEmpty(amount) || !amount.matches("[0-9]+")){amount = "10000";}
            
            year = year.trim();
            amount = amount.trim();
            
            int year_int = Integer.parseInt(year);
            Double amount_int = Double.parseDouble(amount);
	 		
            String formattedUrl, result = "";
	     	
            HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("year", String.valueOf(year_int));
            hashMap.put("amount", String.valueOf(amount_int));

            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getReturnsFDAndGold, hashMap);
            result = HttpPost.SendHttpPost(formattedUrl, "");
            gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
            SIPReturnsCalculatorAMCWiseAPIResponse sipReturnsCalculatorAMCWiseAPIResponse = gson.fromJson(result, SIPReturnsCalculatorAMCWiseAPIResponse.class);
            List<SIPSchemePerformanceResponse> returns_list = sipReturnsCalculatorAMCWiseAPIResponse.getList();
					
			writer.print(gson.toJson(returns_list));
		    writer.close();
		    return;
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
}
