package com.mf.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.codec.binary.Base64;
import org.apache.http.HttpHeaders;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClientBuilder;
import org.hibernate.internal.util.StringHelper;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.google.gson.Gson;
import com.mf.model.Users;
import com.mf.response.CommonResponse;
import com.mf.utils.MfApiAccessor;
import com.mf.utils.MfApiUrls;
import com.mf.utils.SendEmailUtil;
import com.mf.utils.StatusCodesAndMessages;
import com.mf.utils.StatusMessage;

@Controller
public class CommonController {
	
	@Autowired
	SendEmailUtil sendEmailUtil;
	
	
	@RequestMapping(value="/subscribeForEmail")
	public void subscribeForEmail(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = new Gson();
		CommonResponse commonResponse = new CommonResponse();
		
		try
		{
			String email = request.getParameter("email");
			String page = request.getParameter("page");
			if(email == null){email = "";}
			if(page == null){page = "Website - home";}
			email = email.trim();
			page = page.trim();
			
			if(StringHelper.isNotEmpty(email)){
				updateMailchimpSubscriberAudience(email);
			}
			
			//int id = emailSubscriptionRespository.subscribeForEmail(email, page);
			int id = 0;
			
			if(id == 0)
			{
				commonResponse.setStatus(StatusCodesAndMessages.FailureCode);
				commonResponse.setStatus_msg(StatusCodesAndMessages.FailureMessage);
				commonResponse.setMsg("The email id is already subscribed with us");
        		writer.print(gson.toJson(commonResponse));
    			writer.close();
    			return;
			}
			sendEmailUtil.sendSubscriberEmail(email);
			sendEmailUtil.sendSubscriberConfirmationEmail(email, request.getServletContext());
			commonResponse.setStatus(StatusCodesAndMessages.SuccessCode);
			commonResponse.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
			commonResponse.setMsg("Email id added successfully");
    		writer.print(gson.toJson(commonResponse));
			writer.close();
		}
		catch(Exception ex)
		{
			commonResponse.setStatus(StatusCodesAndMessages.FailureCode);
			commonResponse.setStatus_msg(StatusCodesAndMessages.FailureMessage);
			commonResponse.setMsg(StatusCodesAndMessages.Error);
    		writer.print(gson.toJson(commonResponse));
			writer.close();
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/subscribeForEmailIndustry")
	public void subscribeForEmailIndustry(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = new Gson();
		CommonResponse commonResponse = new CommonResponse();
		
		try
		{
			String email = request.getParameter("email");
			String page = request.getParameter("page");
			String industry = request.getParameter("industry");
			
			if(email == null){email = "";}
			if(page == null){page = "Website - home";}
			email = email.trim();
			page = page.trim();
			industry = industry.trim();
			
			if(StringHelper.isNotEmpty(email)){
				updateMailchimpSubscriberAudience(email);
			}
			
			//int id = emailSubscriptionRespository.subscribeForEmail(email, page);
			int id = 0;
			
			if(id == 0)
			{
				commonResponse.setStatus(StatusCodesAndMessages.FailureCode);
				commonResponse.setStatus_msg(StatusCodesAndMessages.FailureMessage);
				commonResponse.setMsg("The email id is already subscribed with us");
        		writer.print(gson.toJson(commonResponse));
    			writer.close();
    			return;
			}
			sendEmailUtil.sendSubscriberEmailIndustry(email, industry, request.getServletContext());
			sendEmailUtil.sendSubscriberConfirmationEmail(email, request.getServletContext());
			commonResponse.setStatus(StatusCodesAndMessages.SuccessCode);
			commonResponse.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
			commonResponse.setMsg("Email id added successfully");
    		writer.print(gson.toJson(commonResponse));
			writer.close();
		}
		catch(Exception ex)
		{
			commonResponse.setStatus(StatusCodesAndMessages.FailureCode);
			commonResponse.setStatus_msg(StatusCodesAndMessages.FailureMessage);
			commonResponse.setMsg(StatusCodesAndMessages.Error);
    		writer.print(gson.toJson(commonResponse));
			writer.close();
			ex.printStackTrace();
		}
	}
	
	public void updateMailchimpSubscriberAudience(String email) throws Exception
	{		
		try
		{
			//String email = "shajahan@advisorkhoj.com";
			String email_hashcode = "";
			try { 
				  
	            // Static getInstance method is called with hashing MD5 
	            MessageDigest md = MessageDigest.getInstance("MD5"); 
	  
	            // digest() method is called to calculate message digest 
	            //  of an input digest() return array of byte 
	            byte[] messageDigest = md.digest(email.getBytes()); 
	  
	            // Convert byte array into signum representation 
	            BigInteger no = new BigInteger(1, messageDigest); 
	  
	            // Convert message digest into hex value 
	            String hashtext = no.toString(16); 
	            while (hashtext.length() < 32) { 
	                hashtext = "0" + hashtext; 
	            } 
	            email_hashcode = hashtext;
	        }  
	  
	        // For specifying wrong message digest algorithms 
	        catch (NoSuchAlgorithmException e) { 
	            throw new RuntimeException(e); 
	        } 
			
			System.out.println("email_hashcode =>" + email_hashcode);
			
			HttpGet httpget = new HttpGet("https://us19.api.mailchimp.com/3.0/lists/52091cc63b/members/"+email_hashcode);
			String auth = "user" + ":" + "df25874683d758d6978337fab5225944-us19";
			byte[] encodedAuth = Base64.encodeBase64(auth.getBytes(StandardCharsets.ISO_8859_1));
			String authHeader = "Basic " + new String(encodedAuth);
			httpget.setHeader(HttpHeaders.AUTHORIZATION, authHeader);
			 
			HttpClient client = HttpClientBuilder.create().build();
			HttpResponse response2 = client.execute(httpget);
			 
			int statusCode = response2.getStatusLine().getStatusCode();
			System.out.println("statusCode =>" + statusCode);
			
			//ResponseHandler<String> responseHandler = new BasicResponseHandler();
			//String responseBody = client.execute(request, responseHandler);
			//System.out.println("responseBody =>" + responseBody);
			
			if(statusCode == 404) 
			{
				JSONObject subjson = new JSONObject();
				subjson.put("FNAME", "");
				subjson.put("LNAME", "");
				subjson.put("ADDRESS", "");
				subjson.put("PHONE", "");
				subjson.put("BIRTHDAY", "");
				
				JSONObject json = new JSONObject();
				json.put("email_address", email);
				json.put("status", "subscribed");
				json.put("merge_fields", subjson);
				
				System.out.println("Json =>" + json.toString());
				
				HttpPost httppost = new HttpPost("https://us19.api.mailchimp.com/3.0/lists/52091cc63b/members/");
				auth = "user" + ":" + "df25874683d758d6978337fab5225944-us19";
				encodedAuth = Base64.encodeBase64(auth.getBytes(StandardCharsets.ISO_8859_1));
				authHeader = "Basic " + new String(encodedAuth);
				httppost.setHeader(HttpHeaders.AUTHORIZATION, authHeader);
				
				StringEntity strEntity = new StringEntity(json.toString());
				httppost.addHeader("Accept" , "application/json");
				httppost.addHeader("content-type" , "application/json; utf-8");
			    httppost.setEntity(strEntity);
				 
				client = HttpClientBuilder.create().build();
				HttpResponse response3 = client.execute(httppost);
				 
				int statusCode2 = response3.getStatusLine().getStatusCode();
				
				System.out.println("statusCode2 =>" + statusCode2);
				
				if(statusCode2 == 200)
				{
					System.out.println("Your email ID successfully added in Mailchimp list");
				}else
				{
					System.out.println("Your email ID not able to add in Mailchimp. Please try again!");
				}
				
			}else
			{
				System.out.println("Your email ID already subscribed in Mailchimp");
			}
		}
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/clientValidateLogin", method= RequestMethod.POST)
	public void clientValidateLogin(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		Gson gson = new Gson();
		CommonResponse commonResponse = new CommonResponse();
		
		try
		{	
			String mobile_pan =  request.getParameter("txt_pan");
	 		String password = request.getParameter("txt_pass");
	 		String client_name = "vbuildwealth";
	 		
	 		if(mobile_pan == null){mobile_pan= "";}
	 		if(password == null){password= "";}
	 		
	 		mobile_pan = mobile_pan.trim();
	 		password = password.trim();
	 		
	 		
	 		String formattedUrl, result = "";
	        
	     	HashMap<String, String> hashMap = new HashMap<String, String>();
	        hashMap.put("pan_mobile", mobile_pan);
	        hashMap.put("password", password);
	        hashMap.put("key", "32c8f66c-1058-432e-9a63-073f2152d654");
	     	
	        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getValidateLogin, hashMap);
	 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
	 		
			//Users user = mutualFundCommonDAO.validateLogin(mobile_pan, password, client_name);
	 		Users user = commonResponse1.getUser();
	        if(user != null)
	        {         	
	        	Integer active = user.getActive();
	        	String name = user.getName();
	        	if(active == 0)
	        	{
	    			commonResponse.setStatus(StatusMessage.FailureCode);
	    			commonResponse.setStatus_msg(StatusMessage.FailureMessage);
	    			commonResponse.setMsg("Your account has been deactivated. Please contact admin.");
	        		writer.print(gson.toJson(commonResponse));
	    			writer.close();
					return;
	        	}	
	        	
				HashMap<String, String> accountMap =  new HashMap<String, String>();
	        	accountMap.put("firstname", name);
	        	accountMap.put("client_name", client_name);
	        	accountMap.put("mobile", user.getMobile());
	        	accountMap.put("userid", String.valueOf(user.getId()));
	        	accountMap.put("email", user.getEmail());
	        	accountMap.put("pan", user.getPan());
	        	accountMap.put("usertypeid", String.valueOf(user.getType_id()));
	        	
	        	request.getSession().setAttribute("accountMap", accountMap);
	        	
	        	commonResponse.setStatus(StatusMessage.SuccessCode);
    			commonResponse.setStatus_msg(StatusMessage.SuccessMessage);
    			commonResponse.setMsg(gson.toJson(accountMap));
        		writer.print(gson.toJson(commonResponse));
    			writer.close();
				return; 		
	        } else 
	        {

    			commonResponse.setStatus(StatusMessage.FailureCode);
    			commonResponse.setStatus_msg(StatusMessage.FailureMessage);
    			commonResponse.setMsg("Entered password is wrong.");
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
	
	@RequestMapping(value="/logout")
	public String logout(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{
		try
		{	
			
			request.getSession().invalidate();
			
			return "forward:/";
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return "user.home";
	}
	
	@RequestMapping("/services/mutual-fund")
	public String mutual_fund(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "mutual-fund");
		request.setAttribute("jsp", "../common/mutual-fund.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services/health-insurance")
	public String health_insurance(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "health-insurance");
		request.setAttribute("jsp", "../common/health-insurance.jsp");
		return "layout/layout";
	}

	@RequestMapping("/services/life-insurance")
	public String life_insurance(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "life-insurance");
		request.setAttribute("jsp", "../common/life-insurance.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services/stock")
	public String equities_stocks_and_shares(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "stock");
		request.setAttribute("jsp", "../common/stock.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services/fixed-deposit")
	public String fixed_deposit(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "fixed-deposit");
		request.setAttribute("jsp", "../common/fixed-deposit.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services/rbi-bonds")
	public String rbi_bonds(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "rbi-bonds");
		request.setAttribute("jsp", "../common/rbi-bonds.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services/investment-awareness-training-workshops")
	public String investment_awareness_training_workshops(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "investment-awareness-training-workshops");
		request.setAttribute("jsp", "../common/investment-awareness-training-workshops.jsp");
		return "layout/layout";
	}

	@RequestMapping("/services/income-tax-filing")
	public String income_tax_consultancy(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "income-tax-filing");
		request.setAttribute("jsp", "../common/income-tax-filing.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services/succession-planning")
	public String succession_planning(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "succession-planning");
		request.setAttribute("jsp", "../common/succession-planning.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services/portfolio-management-schemes")
	public String portfolio_management_schemes(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "portfolio-management-schemes");
		request.setAttribute("jsp", "../common/portfolio-management-schemes.jsp");
		return "layout/layout";
	}

	@RequestMapping("/services/small-savings")
	public String small_savings(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "small-savings");
		request.setAttribute("jsp", "../common/small-savings.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services/national-pension-scheme")
	public String national_pension_scheme(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "national-pension-scheme");
		request.setAttribute("jsp", "../common/national-pension-scheme.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services/home-and-personal-loans")
	public String home_and_personal_loans(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "home-and-personal-loans");
		request.setAttribute("jsp", "../common/home-and-personal-loans.jsp");
		return "layout/layout";
	}
}
