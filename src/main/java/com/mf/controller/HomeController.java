package com.mf.controller;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.Format;
import java.time.Year;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.codec.Charsets;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.CookieSpecs;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.hibernate.internal.util.StringHelper;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.ibm.icu.text.DateFormat;
import com.ibm.icu.text.SimpleDateFormat;
import com.mf.amfi.model.SchemePerformances;
import com.mf.amfi.response.ApiTop50FundsResponse;
import com.mf.amfi.response.CategoryRollingReturnsResponse;
import com.mf.amfi.response.MutualFundCategoryReturnsResponse;
import com.mf.amfi.response.MutualFundSIPReturnsAPIResponse;
import com.mf.amfi.response.SipResponseByAmc;
import com.mf.model.BridgePlanSubscription;
import com.mf.model.ContactFeedback;
import com.mf.model.Users;
import com.mf.model.UsersBridgeEmailer;
import com.mf.response.ApiBlogCenterResponse;
import com.mf.response.ApiBlogDetailsWebsiteResponse;
import com.mf.response.ApiBlogsResponse;
import com.mf.response.ApiNewsCenterResponse;
import com.mf.response.ApiNewsDetailsResponse;
import com.mf.response.ApiNewsResponse;
import com.mf.response.CommonResponse;
import com.mf.response.DataResponse;
import com.mf.response.FactsheetAPIResponse;
import com.mf.response.MutualFundPortfolioAPIResponse;
import com.mf.response.SchemeResponse;
import com.mf.response.XMLReponse;
import com.mf.utils.CommonUtils;
import com.mf.utils.HttpPost;
import com.mf.utils.MfApiAccessor;
import com.mf.utils.MfApiUrls;
import com.mf.utils.ProjectUtils;
import com.mf.utils.SendEmailUtil;
import com.mf.utils.StatusCodesAndMessages;
import com.mf.utils.Utils;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

import io.github.bonigarcia.wdm.WebDriverManager;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;


import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.ssl.SSLContexts;

@Controller
public class HomeController 
{
	@Autowired
	SendEmailUtil sendEmailUtil;
	
	@RequestMapping({"", "/", "/home"})
	public String welcome(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{
		try
		{	
			String sessionid = request.getParameter("sessionid");
			
			if(sessionid == null){sessionid = "";}
			
			request.setAttribute("sessionid", sessionid);
			
			System.out.println("sessionid--->"+sessionid);
			
			HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
			if(StringHelper.isNotEmpty(sessionid) && accountMap == null)
			{
				String client_name = "bridge";
				Integer user_id = Integer.parseInt(sessionid);
				
				String formattedUrl, result = "";
		        
		     	HashMap<String, String> hashMap = new HashMap<String, String>();
		        hashMap.put("user_id", sessionid);
		        hashMap.put("key", "6edfe7d5-c527-4998-bed6-7f7286a0e0e9");
		     	
		        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getValidateLogin, hashMap);
		 		result = com.mf.utils.HttpPost.SendHttpPost(formattedUrl);
		 		System.out.println("result23-->"+result);
		 		CommonResponse commonResponse1 = new Gson().fromJson(result, CommonResponse.class);
				//Users user = commonDao.getUserDetails(user_id, client_name);
				Users user = commonResponse1.getUser();
				String name = user.getName();
				String pan = user.getPan();
				String mobile = user.getMobile();
				String email = user.getEmail();
				String type_id = String.valueOf(user.getType_id());
				
				System.out.println("name--->"+name);
				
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
			
			String category = request.getParameter("category");
			if(category == null){category = "";}
			
			String pageid = request.getParameter("pageid");
			if(pageid == null || pageid.isEmpty() || !NumberUtils.isCreatable(pageid)){pageid = "1";}
			request.setAttribute("pageid", pageid);
	        int page_id = Integer.parseInt(pageid);
	        
	        String formattedUrl, result = "";
	        
	     	HashMap<String, String> hashMap = new HashMap<String, String>();
	        hashMap.put("pageid", String.valueOf(page_id));
	        hashMap.put("category", "All");
	        hashMap.put("key", "6edfe7d5-c527-4998-bed6-7f7286a0e0e9");
	     	
	        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getAllBlogs, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("result-->"+result);
	 		ApiBlogCenterResponse apiBlogCenterResponse = new Gson().fromJson(result, ApiBlogCenterResponse.class);
	 		System.out.println("Count--->"+apiBlogCenterResponse.getPageCount());
	 		System.out.println("listSize--->"+apiBlogCenterResponse.getList().size());
	      
	 		request.setAttribute("blogsPageCount", apiBlogCenterResponse.getPageCount());

		    List<ApiBlogsResponse> blogsList = apiBlogCenterResponse.getList();
		    blogsList = blogsList.stream().limit(3).collect(Collectors.toList());
			request.setAttribute("blogsList", blogsList);
			
            
           	hashMap = new HashMap<String, String>();
            hashMap.put("pageid", pageid);
            hashMap.put("category", "Mutual Fund");
           	
            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getAllNews, hashMap);
       		result = HttpPost.SendHttpPost(formattedUrl);
       		System.out.println("result-->"+result);
       		ApiNewsCenterResponse apiNewsCenterResponse = new Gson().fromJson(result, ApiNewsCenterResponse.class);
            
       		System.out.println("size-->"+apiNewsCenterResponse.getCategory());
            List<ApiNewsResponse> news = apiNewsCenterResponse.getList();
            news = news.stream().limit(3).collect(Collectors.toList());
            request.setAttribute("newslist", news);
			
	     	request.setAttribute("page", "home");
	     	request.setAttribute("jsp", "../common/home.jsp");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return "layout/layout";
	}
	
	
	@RequestMapping(value="/getSipInvestmentReturnsByCategory")
	public void getSipInvestmentReturnsByCategory(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("text/Html");
		Gson gson = new Gson();
		try 
		{
			String category = request.getParameter("category");
            
            String formattedUrl, result = "";
            HashMap<String, String> hashMap = new HashMap<String, String>();
            
            category = URLDecoder.decode(category, StandardCharsets.UTF_8.name());
            
            List<SipResponseByAmc> sipList = new ArrayList<SipResponseByAmc>();
	     	MutualFundSIPReturnsAPIResponse mutualFundSIPReturnsAPIResponse = null;
	     	String category_str = "Equity: Large Cap,Equity: Large and Mid Cap,Equity: Mid Cap,Equity: Small Cap,Equity: Multi Cap";
	     	
	     	if(category.equalsIgnoreCase("Equity Popular"))
	     		category_str = "Equity: Large Cap,Equity: Large and Mid Cap,Equity: Mid Cap,Equity: Small Cap,Equity: Multi Cap";
	     	if(category.equalsIgnoreCase("Equity Others"))
	     		category_str = "Equity: Focused,Equity: Value,Equity: Sectoral-Infrastructure,Equity: Sectoral-Banking and Financial Services,Equity: Thematic-MNC,Equity: Thematic-Consumption";
	     	if(category.equalsIgnoreCase("Tax Saving"))
	     		category_str = "Equity: ELSS";
	     	if(category.equalsIgnoreCase("Hybrid"))
	     		category_str = "Hybrid: Aggressive,Hybrid: Conservative,Hybrid: Dynamic Asset Allocation";
	     	if(category.equalsIgnoreCase("Debt Long Term"))
	     		category_str = "Debt: Medium Duration,Debt: Medium to Long Duration,Debt: Long Duration,Debt: Dynamic Bond,Debt: Banking and PSU";
	     	
	     	hashMap = new HashMap<String, String>();
	 		hashMap.put("amc",  "All");
	 		hashMap.put("category", category_str);
	 		hashMap.put("amount", "10000");
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getSipValuesByAmcByCategory, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
	 		mutualFundSIPReturnsAPIResponse = gson.fromJson(result, MutualFundSIPReturnsAPIResponse.class);
	 		sipList.addAll(mutualFundSIPReturnsAPIResponse.getSipList());
	 		
	 		List<SipResponseByAmc> tempSchemes = new ArrayList<SipResponseByAmc>();
	 		Map<String, List<SipResponseByAmc>> schemesMap = new HashMap<String, List<SipResponseByAmc>>();
	 		List<String> cat_sel_list = Arrays.asList(category_str.split("\\s*,\\s*"));
	 		
	 		for(String cat : cat_sel_list) {
	 			tempSchemes = new ArrayList<SipResponseByAmc>();
				tempSchemes = sipList.stream().filter( sch -> sch.getScheme_category().equalsIgnoreCase(cat))
														 .collect(Collectors.toList());
				tempSchemes.sort((SipResponseByAmc s1, SipResponseByAmc s2)->s2.getReturns_cmp_5year().compareTo(s1.getReturns_cmp_5year()));
				if(category.equalsIgnoreCase("Debt Long Term"))
					tempSchemes.sort((SipResponseByAmc s1, SipResponseByAmc s2)->s2.getReturns_cmp_3year().compareTo(s1.getReturns_cmp_3year()));
				
				tempSchemes = tempSchemes.stream().limit(5).collect(Collectors.toList());
				
				schemesMap.put(cat, tempSchemes);
	 		}
	 		
	     	writer.print(gson.toJson(schemesMap));
	 	    writer.close();
		} catch (Exception ex) 
		{
			writer.print("Error");
			writer.close();
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/mutual-fund-category-returns-api")
	public void mutual_funds_category_returns_api(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("text/Html");
		Gson gson = new Gson();
		try 
		{
			String period = request.getParameter("period");
			String broad_category = request.getParameter("broad_category");
			
			if(period == null || StringHelper.isEmpty(period)){period="1y";}
			if(broad_category == null || StringHelper.isEmpty(broad_category)){broad_category="Equity:";}
			
			period = period.trim();
			
			request.setAttribute("period", period);
			
            String formattedUrl, result = "";
            
	     	HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("period", period);
	     	
            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getMutualFundsCategoryReturns, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		MutualFundCategoryReturnsResponse list = new Gson().fromJson(result, MutualFundCategoryReturnsResponse.class);
	     	
	 		List<CategoryRollingReturnsResponse> catList = new ArrayList<CategoryRollingReturnsResponse>();
	 		
	 		for(CategoryRollingReturnsResponse catResponse : list.getList()) {
	 			if(catResponse.getCategory().toLowerCase().contains(broad_category.toLowerCase())) {
	 				catList.add(catResponse);
	 			}
	 		}
	 		Collections.sort(catList, Comparator.comparingDouble(CategoryRollingReturnsResponse::getMax_rolling_returns).reversed());
	 		
	 		writer.print(gson.toJson(catList.stream().limit(10).collect(Collectors.toList())));
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	} 
	
	
	@RequestMapping("/contactus")
	public String contactus(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "contactus");
		request.setAttribute("jsp", "../common/contact-us.jsp");
		return "layout/layout";
	}
	
	@RequestMapping(value="/saveContactUs")
	public void saveContactUs(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		
		PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = new Gson();
		CommonResponse commonResponse = new CommonResponse();
		
		try
		{	
			String name = request.getParameter("name");
			String email = request.getParameter("email");
			String subject = request.getParameter("subject");
			String message = request.getParameter("message");
			String company = request.getParameter("company");
			String phone =  request.getParameter("mobile");
			String support_email = request.getParameter("support_email");
			
			if(name == null){name = "";}
			if(email == null){email = "";}
			if(subject == null){subject = "";}
			if(message == null){message = "";}
			if(support_email == null){support_email = "";}
	
			
			name = name.trim();
			email = email.trim();
			subject = subject.trim();
			message = message.trim();
			support_email = support_email.trim();
			
			ContactFeedback  savefeedback = new ContactFeedback();
			savefeedback.setName(name);
		    savefeedback.setEmail(email);
			savefeedback.setSubject(subject);
			savefeedback.setMessage(message);
			savefeedback.setCompany(company);
			savefeedback.setMobile(phone);
			savefeedback.setClient_name("bridge");
			//contactFeedbackRepository.saveContactUs(savefeedback);
	      
			sendEmailUtil.sendContactDetails(name,email,subject,message,support_email,company,phone);
			
			//sendEmailUtil.sendUserContactConformation(name,email,support_email);
			
	        commonResponse.setStatus(StatusCodesAndMessages.SuccessCode);
	        commonResponse.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
	        commonResponse.setMsg("Contact details added successfully");
	 		writer.println(gson.toJson(commonResponse));
	 		writer.close();
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping("/blog")
	public String blog(HttpServletRequest request, HttpServletResponse response) {
		
		String category = request.getParameter("category");
		if(category == null){category = "";}
		
		String pageid = request.getParameter("pageid");
		if(pageid == null || pageid.isEmpty() || !NumberUtils.isCreatable(pageid)){pageid = "1";}
		request.setAttribute("pageid", pageid);
        int page_id = Integer.parseInt(pageid);
        
        String formattedUrl, result = "";
        
     	HashMap<String, String> hashMap = new HashMap<String, String>();
     	hashMap.put("pageid", String.valueOf(page_id));
        hashMap.put("category", "All");
        hashMap.put("key", "6edfe7d5-c527-4998-bed6-7f7286a0e0e9");
     	
        formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getAllBlogs, hashMap);
 		result = HttpPost.SendHttpPost(formattedUrl);
 		System.out.println("result-->"+result);
 		ApiBlogCenterResponse apiBlogCenterResponse = new Gson().fromJson(result, ApiBlogCenterResponse.class);
 		System.out.println("Count--->"+apiBlogCenterResponse.getPageCount());
 		System.out.println("listSize--->"+apiBlogCenterResponse.getList().size());
      
 		request.setAttribute("blogsPageCount", apiBlogCenterResponse.getPageCount());

	    List<ApiBlogsResponse> blogsList = apiBlogCenterResponse.getList();
		request.setAttribute("blogsList", blogsList);
	    
	    List<Integer> paginator =  ProjectUtils.paginator(page_id, apiBlogCenterResponse.getPageCount());
	    int beginPaginatorId = 1;
	    if(paginator.get(0) != 0) {
	    	beginPaginatorId = paginator.get(0); 
	    }
        int endPaginatorId = paginator.get(1);
        System.out.println("endPaginatorId"+endPaginatorId);
        request.setAttribute("beginPaginatorId", beginPaginatorId);
        request.setAttribute("endPaginatorId", endPaginatorId);
        
        request.setAttribute("page", "blog");
        request.setAttribute("jsp", "../common/blog.jsp");
	    
		return "layout/layout";
	}
	
	@RequestMapping(value="/blog/{blogid}")
	public String blogdetails(HttpServletRequest request, HttpServletResponse response,@PathVariable(value="blogid") String blogID) throws Exception 
	{
		try
		{	
		    String pageid = request.getParameter("pageid");
			if(pageid == null){pageid = "1";}
            String formattedUrl, result = "";
            
         	HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("id", blogID);
            hashMap.put("key", "6edfe7d5-c527-4998-bed6-7f7286a0e0e9");
         	
            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getBlogByIdWebsite, hashMap);
     		result = HttpPost.SendHttpPost(formattedUrl);
     		System.out.println("result-->"+result);
     		ApiBlogDetailsWebsiteResponse apiBlogDetailsWebsiteResponse = new Gson().fromJson(result, ApiBlogDetailsWebsiteResponse.class);
     		
     		System.out.println("name-->"+apiBlogDetailsWebsiteResponse.getAuthor_name());
     		request.setAttribute("blogs", apiBlogDetailsWebsiteResponse); 
     		
     		request.setAttribute("page", "blog-title");
			request.setAttribute("jsp", "../common/blog-details.jsp");
			    
			return "layout/layout";
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	@RequestMapping("/aboutus")
	public String aboutus(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "aboutus");
		request.setAttribute("jsp", "../common/about-us.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/team")
	public String team(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "team");
		request.setAttribute("jsp", "../common/team.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services")
	public String services(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "service");
		request.setAttribute("jsp", "../common/services.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/services-detail")
	public String services_detail(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "service-detail");
		request.setAttribute("jsp", "../common/services-detail.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/faq")
	public String faq(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "faq");
		request.setAttribute("jsp", "../common/mutual-funds-faq.jsp");
		return "layout/layout";
	}
	
	@RequestMapping(value = { "/faq/mutual-funds" }) 
	public String mfq(HttpServletRequest request, HttpServletResponse response) throws Exception {
		request.setAttribute("page", "mutual-funds-faq");
		request.setAttribute("jsp", "../common/mutual-funds-faq.jsp");
		return "layout/layout";
	}
	@RequestMapping(value = { "/faq/financial-planning" })
	public String financial_faq(HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			request.setAttribute("page", "financial-planning");
			request.setAttribute("jsp", "../common/financial-planning.jsp");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	@RequestMapping(value = { "/faq/nri-corner" })
	public String nri(HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			request.setAttribute("page", "nri-corner");
			request.setAttribute("jsp", "../common/nri-corner.jsp");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	@RequestMapping("/plan-a-goal")
	public String plan_a_goal(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "plan-a-goal");
		request.setAttribute("jsp", "../common/plan-a-goal.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/our-offices")
	public String our_offices(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "our-offices");
		request.setAttribute("jsp", "../common/our-offices.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/mission-values")
	public String mission_values(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "mission-values");
		request.setAttribute("jsp", "../common/mission-values.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/testimonials")
	public String testimonials(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "testimonials");
		request.setAttribute("jsp", "../common/testimonials.jsp");
		return "layout/layout";
	}
	
	@RequestMapping(value="/news")
   	public String news(@RequestParam(value="pageid",required=false) String pageid, HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{            
            if(pageid == null || pageid.equalsIgnoreCase("") || !NumberUtils.isNumber(pageid))
    		{
    			pageid = "1";
    		}
            
            String category = "all";
            
            category = category.trim();
        	category = category.replaceAll("-", " ");
        	
        	request.setAttribute("category_name", category);
        	request.setAttribute("pageid", pageid);
        	
        	String formattedUrl, result = "";
              
           	HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("pageid", pageid);
            hashMap.put("category", "Mutual Fund");
           	
            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getAllNews, hashMap);
       		result = HttpPost.SendHttpPost(formattedUrl);
       		System.out.println("result-->"+result);
       		ApiNewsCenterResponse apiNewsCenterResponse = new Gson().fromJson(result, ApiNewsCenterResponse.class);
            
       		System.out.println("size-->"+apiNewsCenterResponse.getCategory());
            List<ApiNewsResponse> news = apiNewsCenterResponse.getList();
            System.out.println("size1-->"+news.size());
            request.setAttribute("newslist", news);

            request.setAttribute("newsPageCount", apiNewsCenterResponse.getPageCount());
            
            //int next_page_id = Integer.parseInt(pageid);
            /*if(next_page_id == newsPageCount || newsPageCount==0){
            	next_page_id = 0;
            }*/

            List<Integer> paginator = Utils.paginator(Integer.parseInt(pageid), apiNewsCenterResponse.getPageCount());
            int beginPaginatorId = paginator.get(0);  
            int endPaginatorId = paginator.get(1);
            
            request.setAttribute("beginPaginatorId", beginPaginatorId);
            request.setAttribute("endPaginatorId", endPaginatorId);     
  
            request.setAttribute("page", "news");   
            request.setAttribute("jsp", "../common/news.jsp");
    		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/news/{category}")
	public String news1(@PathVariable(value="category") String category,@RequestParam(value="pageid",required=false) String pageid,
			HttpServletRequest request, HttpServletResponse response) throws Exception 
	{
		try
		{
        	if(pageid == null || pageid.equalsIgnoreCase("") || !NumberUtils.isNumber(pageid))
     		{
     			pageid = "1";
     		}
 			
            if(category == null)
 	        {
 	        	category = "all";
 	        }
                
            category = category.trim();
         	category = category.replaceAll("-", " ");
         	
 			request.setAttribute("category_name", category);
 			request.setAttribute("pageid", pageid);
                 
 			//List<News> news = newsRepository.getAllNews(category,Integer.parseInt(pageid) - 1);
            //request.setAttribute("newslist", news);
             
 			//int newsPageCount = newsRepository.getNewsPageCount(category);
             //request.setAttribute("newsPageCount", newsPageCount);
             
             //int next_page_id = Integer.parseInt(pageid);
             /*if(next_page_id == newsPageCount || newsPageCount==0){
             	next_page_id = 0;
             }*/
             
            //List<Blogs> recommandBlogList = blogRepository.getRecommandBlogs("All");
 			//request.setAttribute("recommandArticleList", recommandBlogList);
        	
        	//List<Integer> paginator = Utils.paginator(Integer.parseInt(pageid), newsPageCount);
            //int beginPaginatorId = paginator.get(0);  
            //int endPaginatorId = paginator.get(1);
            
            //request.setAttribute("beginPaginatorId", beginPaginatorId);
            //request.setAttribute("endPaginatorId", endPaginatorId);
            
            request.setAttribute("page", "news");    
            request.setAttribute("jsp", "../common/news.jsp");
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	 @RequestMapping(value="/news/{category}/{title}")
	 public String news_details(@PathVariable(value="category") String category,
			 @PathVariable(value="title") String title,HttpServletRequest request, HttpServletResponse response) throws Exception 
   	 {		
       	try 
   		{
       		if(category == null)
 	        {
 	        	category = "all";
 	        }
       		
       		title = title.trim();
       		title = title.replaceAll("-", " "); 
       		category = category.trim();
        	category = category.replaceAll("-", " ");
       		
       		request.setAttribute("title_name", title);
       		request.setAttribute("category_name", category);
       		
       		System.out.println("Testing-->"+category);
       		
       		String formattedUrl, result = "";
            
           	HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("title", title);
           	
            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getNewsByTitle, hashMap);
       		result = HttpPost.SendHttpPost(formattedUrl);
       		System.out.println("result-->"+result);
       		ApiNewsDetailsResponse apiNewsCenterResponse = new Gson().fromJson(result, ApiNewsDetailsResponse.class);
		    
            request.setAttribute("news", apiNewsCenterResponse);
            
            //List<Blogs> recommandBlogList = blogRepository.getRecommandBlogs("All");
			//request.setAttribute("recommandArticleList", recommandBlogList);
            
			/*if(news != null)
        	{
        		int id = news.getId();
        		List<News> prevAndNextNews = newsRepository.getPrevAndNextNews(id);
        		request.setAttribute("prevAndNextNews", prevAndNextNews);
        	}*/
			
			request.setAttribute("page", "news-title");    
			request.setAttribute("jsp", "../common/news-details.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/mutual-funds")
   	public String mutual_funds_questions(HttpServletRequest request, HttpServletResponse response)		
   	{
       	try 
   		{    	
       		//List<MutualFunds> list = commonDao.getAllMutualFunds();
            //request.setAttribute("list", list);    
			
			request.setAttribute("page","mutual-funds");
			request.setAttribute("jsp", "../common/mutual-funds.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/post-your-queries")
   	public String queriess(HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{
        	
            //List<AnsweredPostQueries> answeredPostQueries = commonDao.getAnsweredPostQueriesAssign("all");
            //request.setAttribute("answeredPostQueries", answeredPostQueries);
			
			request.setAttribute("page", "queries");
			request.setAttribute("jsp", "../common/queries.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping("/financial-planning")
	public String financial_planning(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "financial-planning");
		request.setAttribute("jsp", "../common/financial-planning.jsp");
		return "layout/layout";
	}
	
	/*@RequestMapping("/fp-offerings")
	public String fp_offerings(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "fp-offerings");
		request.setAttribute("jsp", "../common/fp-offerings.jsp");
		return "layout/layout";
	}*/
	
	@RequestMapping("/private-wealth-clients")
	public String private_wealth_clients(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "private-wealth-clients");
		request.setAttribute("jsp", "../common/private-wealth-clients.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/we-can-help-you")
	public String we_can_help_you(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "we-can-help-you");
		request.setAttribute("jsp", "../common/we-can-help-you.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/how-we-invest")
	public String how_we_invest(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "how-we-invest");
		request.setAttribute("jsp", "../common/how-we-invest.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/our-story")
	public String our_story(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "our-story");
		request.setAttribute("jsp", "../common/our-story.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/info-graphics/find-the-best-80c-investment")
	public String infographics(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "infographics");
		request.setAttribute("jsp", "../common/infographics.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/commission-disclosures")
	public String commission_disclosures(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "commission-disclosures");
		request.setAttribute("jsp", "../common/commission-disclosures.jsp");
		return "layout/layout";
	}
	@RequestMapping("/disclosures")
	public String disclaimer(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "corporate-disclosures");
		request.setAttribute("jsp", "../common/corporate-disclosures.jsp");
		return "layout/layout";
	}
	@RequestMapping("/privacy-policy")
	public String client_privacy_policy(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "/client-privacy-policy");
		request.setAttribute("jsp", "../common/client-privacy-policy.jsp");
		return "layout/layout";
	}
	@RequestMapping("/terms-and-conditions")
	public String terms_and_conditions(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "/terms-and-conditions");
		request.setAttribute("jsp", "../common/terms-and-conditions.jsp");
		return "layout/layout";
	}
	@RequestMapping(value="/associate-registration")
	public String associate_registration(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{
		try{	
			request.setAttribute("page", "associate-registration");
			request.setAttribute("jsp", "../common/associate-registration.jsp");
		}
		catch(Exception ex){
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	@RequestMapping("/overview")
	public String overview(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "risk-protection");
		request.setAttribute("jsp", "../common/overview.jsp");
		return "layout/layout";
	}
	@RequestMapping("/risk-protection")
	public String risk_protection(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "risk-protection");
		request.setAttribute("jsp", "../common/risk-protection.jsp");
		return "layout/layout";
	}
	@RequestMapping("/wealth-management")
	public String wealth_management(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "wealth-management");
		request.setAttribute("jsp", "../common/wealth-management.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/real-estate")
	public String real_estate(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "real-estate");
		request.setAttribute("jsp", "../common/real-estate.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/mortgages")
	public String mortgages(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "mortgages");
		request.setAttribute("jsp", "../common/mortgages.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/meet-plutus")
	public String meet_plutus(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "meet-plutus");
		request.setAttribute("jsp", "../common/meet-plutus.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/plutus-top50-funds")
	public String top100_funds(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "plutus-top50-funds"); 
		
		List<String> scheme_amfi_code_list = new ArrayList<String>();
		scheme_amfi_code_list = CommonUtils.getTop50FundsSchemeCode();
				
		//List<SchemePerformances> list = commonDao.getTop100Funds(scheme_amfi_code_list,"Equity: Large Cap");
		//request.setAttribute("list", list);
		request.setAttribute("sidemenu", "Equity: Large Cap");
		
		request.setAttribute("jsp", "../common/top100-funds.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/getPlutusRecommendedFunds")
	public void getPlutusRecommendedFunds(HttpServletRequest request, HttpServletResponse response)  throws IOException
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("text/Html");
		Gson gson = new Gson();
		
		ApiTop50FundsResponse apiTop50FundsResponse = new ApiTop50FundsResponse();
		try 
		{
			String category = request.getParameter("category");
			
			if(category == null || StringHelper.isEmpty(category)) 
			{
				apiTop50FundsResponse.setStatus(StatusCodesAndMessages.FailureCode);
				apiTop50FundsResponse.setStatus_msg(StatusCodesAndMessages.FailureMessage);
				apiTop50FundsResponse.setMsg("Invalid / Empty Category");
			} else {
				List<String> scheme_amfi_code_list = new ArrayList<String>();
				scheme_amfi_code_list = CommonUtils.getTop50FundsSchemeCode();
				
				//List<SchemePerformances> list = commonDao.getTop100Funds(scheme_amfi_code_list,category);
				List<SchemePerformances> list = null;
				if(list != null && list.size() > 0) 
				{
					String scheme_name = "";
					String icon = "birla.jpg";
					for(SchemePerformances schemePerformance : list) 
					{
						scheme_name = schemePerformance.getScheme_amfi();
					    if(scheme_name.toLowerCase().contains("axis")){
					    	icon = "axis.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("baroda")){
					    	icon = "baroda.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("birla")){
					    	icon = "birla.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("bnp")){
					    	icon = "bnp.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("boi")){
					    	icon = "boi.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("canara")){
					    	icon = "canara.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("dsp")){
					    	icon = "dsp.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("franklin")){
					    	icon = "franklin.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("hdfc")){
					    	icon = "hdfc.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("icici")){
					    	icon = "icici.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("idbi")){
					    	icon = "idbi.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("idfc")){
					    	icon = "idfc.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("jm")){
					    	icon = "jm.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("jm")){
					    	icon = "jm.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("kotak")){
					    	icon = "kotak.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("lic")){
					    	icon = "lic.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("principal")){
					    	icon = "principal.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("nippon")){
					    	icon = "nippon.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("sbi")){
					    	icon = "sbi.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("sundaram")){
					    	icon = "sundaram.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("tata")){
					    	icon = "tata.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("uti")){
					    	icon = "uti.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("pgim")){
					    	icon = "pgim.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("edelweiss")){
					    	icon = "edelweiss.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("hsbc")){
					    	icon = "hsbc.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("invesco")){
					    	icon = "invesco.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("l&t")){
					    	icon = "l&t.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("mahindra")){
					    	icon = "mahindra.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("mirae")){
					    	icon = "mirae.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("motilal")){
					    	icon = "motilal.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("essel")){
					    	icon = "essel.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("quant")){
					    	icon = "quantum.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("taurus")){
					    	icon = "taurus.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("union")){
					    	icon = "union.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("union")){
					    	icon = "union.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("iifl")){
					    	icon = "iifl.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("indiabulls")){
					    	icon = "indiabulls.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("parag")){
					    	icon = "ppfas.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("shriram")){
					    	icon = "shriram.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("yes")){
					    	icon = "yes.jpg";
					    }
					    else if(scheme_name.toLowerCase().contains("iti")){
					    	icon = "iti.jpg";
					    }
					    schemePerformance.setIcon("https://mfapi.advisorkhoj.com/resources/images/amc-icon/"+icon);				    
					    schemePerformance.setScheme_assets(Double.parseDouble(String.format("%.2f",schemePerformance.getScheme_assets() / 10)));
					}
					apiTop50FundsResponse.setStatus(StatusCodesAndMessages.SuccessCode);
					apiTop50FundsResponse.setStatus_msg(StatusCodesAndMessages.SuccessMessage);
					apiTop50FundsResponse.setList(list);
				} else {
					apiTop50FundsResponse.setStatus(StatusCodesAndMessages.FailureCode);
					apiTop50FundsResponse.setStatus_msg(StatusCodesAndMessages.FailureMessage);
					apiTop50FundsResponse.setMsg("There are no schemes for the selected category");
				}
			}
			
		 	writer.println(gson.toJson(apiTop50FundsResponse));
		 	writer.close();
		}
       	catch(Exception ex)
       	{
       		apiTop50FundsResponse.setStatus(StatusCodesAndMessages.FailureCode);
			apiTop50FundsResponse.setStatus_msg(StatusCodesAndMessages.FailureMessage);
			apiTop50FundsResponse.setMsg("Something went wrong");
       		ex.printStackTrace();
       	}
		writer.println(gson.toJson(apiTop50FundsResponse));
	 	writer.close();
	}
	
	@RequestMapping("/become-a-plutus-partner")
	public String become_a_plutus_partner(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "become-a-plutus-partner");
		request.setAttribute("jsp", "../common/become-a-plutus-partner.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/payment")
	public String payment(HttpServletRequest request, HttpServletResponse response)
	{
		try
		{
			String plan = request.getParameter("plan");
		
			String email = request.getParameter("email");
			String mobile = request.getParameter("mobile");
			String name = request.getParameter("name");
		
			if(email == null || StringHelper.isEmpty(email)) { email = "" ; }
			if(mobile == null || StringHelper.isEmpty(mobile)) { mobile = "" ; }
			if(name == null || StringHelper.isEmpty(name)) { name = "" ; }
				
			Integer amount = 0;
		
			if(plan.equalsIgnoreCase("Basic"))
			amount = 2999 * 100;
			if(plan.equalsIgnoreCase("Advanced"))
			amount = 6499 * 100;
			if(plan.equalsIgnoreCase("Comprehensive"))
			amount = 11999 * 100;		
			
			if(!name.isEmpty() && !email.isEmpty() && !mobile.isEmpty())
			{
				// Test Mode
				// RazorpayClient razorpayClient = new RazorpayClient("rzp_test_jTOx6a9el6PFrI", "I2jYEnCLbmRsfL4YYHAdFp0i");
				
				// Live Mode
				RazorpayClient razorpayClient = new RazorpayClient("rzp_live_TzF2xqHLFoPOAF", "JfOlzssAI3ZtZWCY2Ua9hWxG");
				
				JSONObject orderRequest = new JSONObject();
				orderRequest.put("amount", amount); // amount in the smallest currency unit
				orderRequest.put("currency", "INR");
				orderRequest.put("receipt", "order_rcptid_11");
				orderRequest.put("payment_capture", false);
			
				Order order = razorpayClient.Orders.create(orderRequest);
				
				System.out.println("json obj -->"+ new Gson().toJson(order));
								
				String razorpay = "<script src='https://checkout.razorpay.com/v1/checkout.js' "
				+ "data-key='rzp_live_TzF2xqHLFoPOAF' data-amount='" + amount + "' "
				+ "data-currency='INR' data-order_id='" + order.get("id") + "' "
				+ "data-buttontext='Make Payment' data-name='" + plan + "' data-description='Meetplutus' "
				+ "data-image='https://www.meetplutus.com/img/logo.png' data-prefill.name='" + name + "' "
				+ "data-prefill.email='" + email + "' data-prefill.contact='" + mobile + "' "
				+ "data-theme.color='#283178' id='paymentScript' ></script>";
				request.setAttribute("razorpay", razorpay);
				
				request.setAttribute("name", name);
				request.setAttribute("email", email);
				request.setAttribute("mobile", mobile);
				
				request.setAttribute("orderId", order.get("id"));
				request.setAttribute("amount", amount);
			}
			request.setAttribute("pgAmount", (amount / 100));
			request.setAttribute("plan", plan);
			
			request.setAttribute("page", "payment");
			request.setAttribute("jsp", "../common/payment.jsp");
	
		} catch (Exception e) {
			e.printStackTrace();
		}


	return "layout/layout";
	}
	
	/*@RequestMapping("/payment")
	public String payment(HttpServletRequest request, HttpServletResponse response)
	{
		try 
		{
		  String plan = request.getParameter("plan");
		  
		  if(plan == null || StringHelper.isEmpty(plan)) { plan = "Basic" ; }
		  
		  
		  Integer amount = 0;
		  
		  if(plan.equalsIgnoreCase("Basic"))
			  amount = 2999;
		  if(plan.equalsIgnoreCase("Advanced"))
			  amount = 6499;
		  if(plan.equalsIgnoreCase("Comprehensive"))
			  amount = 11999;
		  
		  
		  RazorpayClient razorpayClient = new RazorpayClient("rzp_test_jTOx6a9el6PFrI", "I2jYEnCLbmRsfL4YYHAdFp0i");
		  
		  JSONObject orderRequest = new JSONObject();
		  orderRequest.put("amount", amount); // amount in the smallest currency unit
		  orderRequest.put("currency", "INR");
		  orderRequest.put("receipt", "order_rcptid_11");
		  orderRequest.put("payment_capture", false);

		  Order order = razorpayClient.Orders.create(orderRequest);
		  
		  BridgePlanSubscription bps = new BridgePlanSubscription();
		  
		  bps.setAmount(amount);
		  bps.setPlan(plan);
		  bps.setRazorpay_order_id(order.get("id"));
		  commonDao.saveBridgePlanSubscription(bps);
		  			  
		  System.out.println("json obj -->"+ new Gson().toJson(order));
		  
		  request.setAttribute("orderId", order.get("id"));
		  request.setAttribute("pgAmount", amount);
		  request.setAttribute("amount", amount);
		  request.setAttribute("plan", plan);
		  
		  request.setAttribute("page", "payment");
		  request.setAttribute("jsp", "../common/payment.jsp");
		  
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "layout/layout";
	}*/
	
	
	@RequestMapping("/payment-success")
	public String payment_success(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{
		String razorpay_order_id = request.getParameter("razorpay_order_id");
		String razorpay_payment_id = request.getParameter("razorpay_payment_id");
		String razorpay_signature = request.getParameter("razorpay_signature");
		String name =  request.getParameter("name");
		String email =  request.getParameter("email");
		String mobile =  request.getParameter("mobile");
		String plan = request.getParameter("plan");
		
		System.out.println("razorpay_order_id --> "+razorpay_order_id);
		System.out.println("razorpay_payment_id --> "+razorpay_payment_id);
		System.out.println("razorpay_signature --> "+razorpay_signature);
		System.out.println("name --> "+name);
		System.out.println("email --> "+email);
		System.out.println("mobile --> "+mobile);
		System.out.println("plan --> "+plan);
		
		Integer amount = 0;
		
		if(plan.equalsIgnoreCase("Basic"))
			amount = 2999;
		if(plan.equalsIgnoreCase("Advanced"))
			amount = 6499;
		if(plan.equalsIgnoreCase("Comprehensive"))
			amount = 11999;
			
		BridgePlanSubscription bps = new BridgePlanSubscription();
			
		System.out.println("amount --> "+amount);
		
		bps.setAmount(amount);
		bps.setPlan(plan);
		bps.setName(name);
		bps.setEmail(email);
		bps.setMobile(mobile);
		bps.setRazorpay_order_id(razorpay_order_id);
		bps.setRazorpay_payment_id(razorpay_payment_id);
		bps.setRazorpay_signature(razorpay_signature);
		bps.setPayment_date(new Date());
		//commonDao.saveBridgePlanSubscription(bps);
		  
		sendEmailUtil.sendPaymentSuccessEmail(email, name, amount, mobile, plan, razorpay_order_id, razorpay_payment_id);
		request.setAttribute("bps", bps);
		
		/*Enumeration<String> params = request.getParameterNames();
		while(params.hasMoreElements()){
		String paramName = params.nextElement();
		System.out.println("Parameter Name - "+paramName+", Value - "+request.getParameter(paramName));
		}
		
		Enumeration<String> headerNames = request.getHeaderNames();
		while(headerNames.hasMoreElements()) {
		String headerName = headerNames.nextElement();
		System.out.println("Header Name - " + headerName + ", Value - " + request.getHeader(headerName));
		}
		
		String bodyContent = IOUtils.toString(request.getReader());
		System.out.println("Body Content - "+bodyContent);*/
		
		request.setAttribute("page", "payment-success");
		request.setAttribute("jsp", "../common/payment-success.jsp");
		return "layout/layout";
	}
	
	@RequestMapping("/payment-failure")
	public String payment_failure(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		
		Enumeration<String> params = request.getParameterNames();
		while(params.hasMoreElements()){
		String paramName = params.nextElement();
		System.out.println("Parameter Name - "+paramName+", Value - "+request.getParameter(paramName));
		}
		
		Enumeration<String> headerNames = request.getHeaderNames();
		while(headerNames.hasMoreElements()) {
		String headerName = headerNames.nextElement();
		System.out.println("Header Name - " + headerName + ", Value - " + request.getHeader(headerName));
		}
		
		String bodyContent = IOUtils.toString(request.getReader());
		System.out.println("Body Content - "+bodyContent);
		
		request.setAttribute("page", "payment-success");
		request.setAttribute("jsp", "../common/payment-success.jsp");
		return "layout/layout";
	}
	
	
	@RequestMapping(value="/send-welcome-letter")
	public void send_welcome_letter(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{
		try
		{	
			//List<UsersBridgeEmailer> list = commonDao.getAllUsersBridgeEmailer();
			List<UsersBridgeEmailer> list = null;
			for (UsersBridgeEmailer user : list)
			{
				String name = user.getName();
				String pan = user.getPan();
				String password = user.getUser_password();
				String alias = user.getAlias();
				String email = user.getEmail();
				String mobile = user.getMobile();
				String rm_name = user.getRm_name();
				String rm_email = user.getRm_email();
				String rm_mobile = user.getRm_mobile();
									
				sendEmailUtil.sendWelcomeLetterForExistingClients(name,pan,password,alias,email,mobile,rm_name,rm_email,rm_mobile);					
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/sumo-success")
	public String sumoSuccess(HttpServletRequest request, HttpServletResponse response, String sql) throws Exception
	{		
		try
		{
			String email = request.getParameter("email");
			
			if(email == null){email = "";}
			
			email = email.trim();
			
			if(StringHelper.isEmpty(email))
	 		{
				
	 		}
			else
			{
				sendEmailUtil.sendSumoSubscriberEmail(email);
				request.setAttribute("jsp", "../common/sumo_success_parameter.jsp");
				return "layout/layout";
			}
		}
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
		
		request.setAttribute("jsp", "../common/sumo_failure_parameter.jsp");
		return "layout/layout";
	}
	
	
	@RequestMapping(value="/factsheet/{amc}/{year}")
	public String factsheet(@PathVariable(value="amc") String amc, @PathVariable(value="year") String year, 
			HttpServletRequest request, HttpServletResponse response) throws Exception
	{		
		try
		{
			if(amc == null){amc = "Axis-Mutual-Fund";}
			if(year == null){year = "2021";}
			
			List<String> amcList = new ArrayList<String>();
			amcList.add("Aditya Birla Sun Life Mutual Fund");
			amcList.add("Axis Mutual Fund");
			amcList.add("Baroda Mutual Fund");
			amcList.add("BNP Paribas Mutual Fund");
			amcList.add("BOI AXA Mutual fund");
			amcList.add("Canara Robeco");
			amcList.add("DSP Mutual Fund");
			amcList.add("Edelweiss Mutual Fund");
			amcList.add("Essel Mutual Fund");
			amcList.add("Franklin Templeton Mutual Fund");
			amcList.add("HDFC Mutual Fund");
			amcList.add("HSBC Mutual Fund");
			amcList.add("ICICI Prudential Mutual Fund");
			amcList.add("IDBI Mutual Fund");
			amcList.add("IDFC Mutual Fund");
			amcList.add("IIFL Mutual Fund");
			amcList.add("Indiabulls Mutual Fund");
			amcList.add("Invesco Mutual Fund");
			amcList.add("ITI Mutual Fund");
			amcList.add("JM Financial Mutual Fund");
			amcList.add("Kotak Asset Management");
			amcList.add("L&amp;T Mutual Fund");
			amcList.add("LIC Nomura Mutual Fund");
			amcList.add("Mahindra Mutual Fund");
			amcList.add("Mirae Asset Mutual Fund");
			amcList.add("Motilal Oswal Mutual Fund");
			amcList.add("Mutual Fund");
			amcList.add("Nippon India Mutual Fund");
			amcList.add("PGIM India Mutual Fund");
			amcList.add("PPFAS Mutual Fund");
			amcList.add("Principal Mutual Fund");
			amcList.add("Quant Mutual Fund");
			amcList.add("Quantum Mutual Fund");
			amcList.add("SAHARA Mutual Fund");
			amcList.add("SBI Mutual Fund");
			amcList.add("Shriram Mutual Fund");
			amcList.add("Sundaram Mutual Fund");
			amcList.add("TAURUS Mutual Fund");
			amcList.add("Union Mutual Fund");
			amcList.add("UTI Mutual Fund");
			
			List<String> yearList = new ArrayList<String>();
			yearList.add(Year.now().toString());
			yearList.add(Year.now().minusYears(1).toString());

			HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("amc", amc);
	 		hashMap.put("year", year);
	 		
	 		String formattedUrl, result = "";
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getFactsheet, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		FactsheetAPIResponse factsheetAPIResponse = new Gson().fromJson(result, FactsheetAPIResponse.class); 
	 		//request.setAttribute("amcList", factsheetAPIResponse.getAmcList());
	 		//request.setAttribute("yearList", factsheetAPIResponse.getYear_list());
	 		request.setAttribute("factsheetList", factsheetAPIResponse.getFactsheet_list());
	 		
	 		request.setAttribute("amcList", amcList);
	 		request.setAttribute("yearList", yearList);
	 		
	 		System.out.println(amc.replace('-', ' '));
	 		request.setAttribute("camc", amc.replace('-', ' '));
	 		request.setAttribute("cyear", year);
	 		request.setAttribute("amcname", factsheetAPIResponse.getAmc_name());

		}
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
		
		request.setAttribute("jsp", "../common/fact-sheet.jsp");
		return "layout/layout";
	}
	
	@RequestMapping(value="/mutual-fund-portfolio/{amc}/{year}")
	public String mutual_fund_portfolio(@PathVariable(value="amc") String amc, @PathVariable(value="year") String year, 
			HttpServletRequest request, HttpServletResponse response) throws Exception
	{		
		try
		{
			if(amc == null){amc = "Axis-Mutual-Fund";}
			if(year == null){year = "2021";}
			
			System.out.println(amc);
			
			List<String> amcList = new ArrayList<String>();
			amcList.add("Aditya Birla Sun Life Mutual Fund");
			amcList.add("Axis Mutual Fund");
			amcList.add("Baroda Mutual Fund");
			amcList.add("BNP Paribas Mutual Fund");
			amcList.add("BOI AXA Mutual fund");
			amcList.add("Canara Robeco");
			amcList.add("DSP Mutual Fund");
			amcList.add("Edelweiss Mutual Fund");
			amcList.add("Essel Mutual Fund");
			amcList.add("Franklin Templeton Mutual Fund");
			amcList.add("HDFC Mutual Fund");
			amcList.add("HSBC Mutual Fund");
			amcList.add("ICICI Prudential Mutual Fund");
			amcList.add("IDBI Mutual Fund");
			amcList.add("IDFC Mutual Fund");
			amcList.add("IIFL Mutual Fund");
			amcList.add("Indiabulls Mutual Fund");
			amcList.add("Invesco Mutual Fund");
			amcList.add("ITI Mutual Fund");
			amcList.add("JM Financial Mutual Fund");
			amcList.add("Kotak Asset Management");
			amcList.add("L&amp;T Mutual Fund");
			amcList.add("LIC Nomura Mutual Fund");
			amcList.add("Mahindra Mutual Fund");
			amcList.add("Mirae Asset Mutual Fund");
			amcList.add("Motilal Oswal Mutual Fund");
			amcList.add("Mutual Fund");
			amcList.add("Nippon India Mutual Fund");
			amcList.add("PGIM India Mutual Fund");
			amcList.add("PPFAS Mutual Fund");
			amcList.add("Principal Mutual Fund");
			amcList.add("Quant Mutual Fund");
			amcList.add("Quantum Mutual Fund");
			amcList.add("SAHARA Mutual Fund");
			amcList.add("SBI Mutual Fund");
			amcList.add("Shriram Mutual Fund");
			amcList.add("Sundaram Mutual Fund");
			amcList.add("TAURUS Mutual Fund");
			amcList.add("Union Mutual Fund");
			amcList.add("UTI Mutual Fund");
			
			List<String> yearList = new ArrayList<String>();
			yearList.add(Year.now().toString());
			yearList.add(Year.now().minusYears(1).toString());

			HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("amc", amc.replace('-', ' '));
	 		hashMap.put("year", year);
	 		
	 		String formattedUrl, result = "";
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getMutualFundPortfolio, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		System.out.println("URL-->"+result);
	 		MutualFundPortfolioAPIResponse mutualFundPortfolioAPIResponse = new Gson().fromJson(result, MutualFundPortfolioAPIResponse.class); 
	 		//request.setAttribute("amcList", factsheetAPIResponse.getAmcList());
	 		//request.setAttribute("yearList", factsheetAPIResponse.getYear_list());
	 		request.setAttribute("factsheetList", mutualFundPortfolioAPIResponse.getPortfolio_list());
	 		
	 		System.out.println("ttt->"+mutualFundPortfolioAPIResponse.getAmc_name());
	 		
	 		request.setAttribute("amcList", amcList);
	 		request.setAttribute("yearList", yearList);
	 		
	 		System.out.println(amc.replace('-', ' '));
	 		request.setAttribute("camc", amc.replace('-', ' '));
	 		request.setAttribute("cyear", year);
	 		request.setAttribute("amcname", mutualFundPortfolioAPIResponse.getAmc_name());

		}
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
		
		request.setAttribute("jsp", "../common/mutualfundportfolio.jsp");
		return "layout/layout";
	}
	
	@RequestMapping(value="/.well-known/pki-validation/godaddy.html")
	public String asdsadsadsada(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{
		try
		{	
	
		}
		catch(Exception ex)
		{
		ex.printStackTrace();
		}
	
		return "common/godaddy";
	}
	
	@RequestMapping("/broking-accounts")
	public String broking_accounts(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "broking-accounts");
		request.setAttribute("jsp", "../common/broking-accounts.jsp");
		return "layout/layout";
	}
	
	@RequestMapping(value="/podcasts")
   	public String podcasts(@RequestParam(value="pageid",required=false) String pageid, HttpServletRequest request, HttpServletResponse response) 
   	{
       	try 
   		{            
            request.setAttribute("page", "podcasts");   
            request.setAttribute("jsp", "../common/podcasts.jsp");
    		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/curltest")
   	public String crultest(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{            
       		String url = "https://fundsnet.camsonline.com/ecrms/index.aspx";
       		URL obj = new URL(url);
       		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
       		// optional request header
       		con.setRequestProperty("User-Agent", "Mozilla/5.0");
       		int responseCode = con.getResponseCode();
       		//System.out.println("Response code: " + responseCode);
       		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
       		String inputLine;
       		StringBuilder response = new StringBuilder();
       		while ((inputLine = in.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in.close();
       		String html = response.toString();
       		
       		
       		String EVENTTARGET = "";
       		String EVENTARGUMENT = "";
       		String VIEWSTATE = "";
       		String VIEWSTATEGENERATOR = "";
       		String VIEWSTATEENCRYPTED = "";
       		String hdnGUID = "";
       		String hdnPwd = "";
       		String hdnPassphrase = "";
       		String path = "";
       		Document doc = Jsoup.parse(html);
       		Elements links = doc.select("input[type=hidden]");
       		for (Element link : links) {
       			if(link.attr("name").equals("__EVENTTARGET")) {
       				EVENTTARGET = link.attr("value");
       			}
       			if(link.attr("name").equals("__EVENTARGUMENT")) {
       				EVENTARGUMENT = link.attr("value");
       			}
       			if(link.attr("name").equals("__VIEWSTATE")) {
       				VIEWSTATE = link.attr("value");
       			}
       			if(link.attr("name").equals("__VIEWSTATEGENERATOR")) {
       				VIEWSTATEGENERATOR = link.attr("value");
       			}
       			if(link.attr("name").equals("__VIEWSTATEENCRYPTED")) {
       				VIEWSTATEENCRYPTED = link.attr("value");
       			}
       			if(link.attr("name").equals("hdnGUID")) {
       				hdnGUID = link.attr("value");
       			}
       			if(link.attr("name").equals("hdnPwd")) {
       				hdnPwd = link.attr("value");
       			}
       			if(link.attr("name").equals("hdnPassphrase")) {
       				hdnPassphrase = link.attr("value");
       			}	
       		}
       		
       		doc = Jsoup.parse(html);
       	    links = doc.select("img[id=imgCaptcha]");
       		for (Element link : links) {
       			path = link.attr("src").replace("./LogIn", "/LogIn");
       		}
       		
       		System.out.println("captcha1-->"+ "https://fundsnet.camsonline.com/ecrms"+path);
       		System.out.println("EVENTTARGET-->"+EVENTTARGET);
       		System.out.println("EVENTARGUMENT-->"+EVENTARGUMENT);
       		System.out.println("VIEWSTATE-->"+VIEWSTATE);
       		System.out.println("VIEWSTATEGENERATOR-->"+VIEWSTATEGENERATOR);
       		System.out.println("VIEWSTATEENCRYPTED-->"+VIEWSTATEENCRYPTED);
       		System.out.println("hdnGUID-->"+hdnGUID);
       		System.out.println("hdnPwd-->"+hdnPwd);
       		System.out.println("hdnPassphrase-->"+hdnPassphrase);
       		
       		map.put("EVENTTARGET", EVENTTARGET);
       		map.put("EVENTARGUMENT", EVENTARGUMENT);
       		map.put("VIEWSTATE", VIEWSTATE);
       		map.put("VIEWSTATEGENERATOR", VIEWSTATEGENERATOR);
       		map.put("VIEWSTATEENCRYPTED", VIEWSTATEENCRYPTED);
       		map.put("hdnGUID", hdnGUID);
       		map.put("hdnPwd", hdnPwd);
       		map.put("hdnPassphrase", hdnPassphrase);

       		request.setAttribute("salt", RandomStringUtils.randomAlphanumeric(5).toUpperCase());
       		request.getSession().setAttribute("accountMap", map);
       		request.setAttribute("path", "https://fundsnet.camsonline.com/ecrms"+path);

       		request.setAttribute("jsp", "../common/curlindex.jsp");
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/curlform")
   	public String curlform(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
		String charset = StandardCharsets.UTF_8.name();
       	try 
   		{   
       		String captcha = request.getParameter("captcha");
       		String passphrase = request.getParameter("passphrase");
       		String pwd = request.getParameter("pwd");
       		
       		HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("accountMap");
       	    if(accountMap != null)
       	    {   
       	    	String EVENTTARGET = accountMap.get("EVENTTARGET");
       	    	String EVENTARGUMENT = accountMap.get("EVENTARGUMENT");
       	    	String VIEWSTATE = accountMap.get("VIEWSTATE");
       	    	String VIEWSTATEGENERATOR = accountMap.get("VIEWSTATEGENERATOR");
       	    	String VIEWSTATEENCRYPTED = accountMap.get("VIEWSTATEENCRYPTED");
       	    	String hdnGUID = accountMap.get("hdnGUID");
       	    	String hdnPwd = pwd;
       	    	String hdnPassphrase = passphrase;

       	    	/*********************** Login Start ***********************/
           		String UserCode = "FSFF";
           		String UserPwd = pwd;


           		HttpClient httpclient = HttpClientBuilder.create() 
                //.setRedirectStrategy(new LaxRedirectStrategy())
                .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
           		//.setDefaultCookieStore(cookieStore)
                .build();
           		
           		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://fundsnet.camsonline.com/eCRMS/Login/fnCrmsAuthenticate.aspx");
           		// Request parameters and other properties.
           		List<NameValuePair> params = new ArrayList<NameValuePair>(2);
           		params.add(new BasicNameValuePair("__EVENTARGUMENT", EVENTARGUMENT));
           		params.add(new BasicNameValuePair("__VIEWSTATE", VIEWSTATE));
           		params.add(new BasicNameValuePair("__VIEWSTATEGENERATOR", VIEWSTATEGENERATOR));
           		params.add(new BasicNameValuePair("__VIEWSTATEENCRYPTED", VIEWSTATEENCRYPTED));
           		params.add(new BasicNameValuePair("hdnGUID", hdnGUID));
           		params.add(new BasicNameValuePair("hdnPwd", hdnPwd));
           		params.add(new BasicNameValuePair("hdnPassphrase", hdnPassphrase));
           		params.add(new BasicNameValuePair("txtCaptcha", captcha));
           		params.add(new BasicNameValuePair("UserCode", UserCode));
           		params.add(new BasicNameValuePair("UserPwd", UserPwd));
           		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
           		httppost.setHeader("X-HTTP-Method-Override", "PATCH");
           		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 
           		
           		System.out.println("EVENTARGUMENT5--->"+EVENTARGUMENT);
           		System.out.println("VIEWSTATE5--->"+VIEWSTATE);
           		System.out.println("VIEWSTATEGENERATOR5--->"+VIEWSTATEGENERATOR);
           		System.out.println("VIEWSTATEENCRYPTED5--->"+VIEWSTATEENCRYPTED);
           		System.out.println("hdnGUID5--->"+hdnGUID);
           		System.out.println("hdnPwd5--->"+hdnPwd);
           		System.out.println("hdnPassphrase5--->"+hdnPassphrase);
           		System.out.println("captcha5--->"+captcha);
           		System.out.println("UserCode5--->"+UserCode);
           		System.out.println("UserPwd5--->"+UserPwd);

           		//Execute and get the response.
           		HttpResponse response = httpclient.execute(httppost);
           		
           		//System.out.println("Code-->"+response.getStatusLine().getStatusCode());  
           		
           		
           		
           		String questionPath = "";
           		String setcookie = "";
           		Header[] headers = response.getAllHeaders();
           	    for (Header header : headers) {
           	        //System.out.println("Key : " + header.getName()  + " ,Value : " + header.getValue());
           	        if(header.getName().equals("Location")) {
           	        	questionPath =  header.getValue();
           	        }
           	        if(header.getName().equals("Set-Cookie")) {
           	        	setcookie =  header.getValue();
           	        }
           	    }
           	 System.out.println("questionPath99-->"+questionPath);
           	    String string = setcookie;
           	    String[] parts = string.split(";");
           	    String part1 = parts[0];
           	    
           	    String url = "https://fundsnet.camsonline.com"+questionPath;
	     		URL obj = new URL(url);
	     		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
	     		con.setRequestMethod("GET");
	     		con.setRequestProperty("User-Agent", "Mozilla/5.0");
	     		con.setRequestProperty("Cookie", part1);
	     		con.setRequestProperty("Referer", "https://fundsnet.camsonline.com/eCRMS/index.aspx");
	     		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
	     		String inputLine;
	     		StringBuilder response12 = new StringBuilder();
	     		while ((inputLine = in.readLine()) != null) {
	     			response12.append(inputLine);
	     		}
	     		in.close();
	     		String html = response12.toString();
           	    
           	    /*********************** Login End ***********************/

           	    /*********** get  answer Start *******************/
           		VIEWSTATE = "";
           		VIEWSTATEGENERATOR = "";
           		VIEWSTATEENCRYPTED = "";
           		String hidAllStr = "";
           		String hidSessionId = "";
           		String hidpwdexp = "";
           		String hidQid1 = "";
           		String hidQid2 = "";
           		Document doc = Jsoup.parse(html);
           		Elements links = doc.select("input[type=hidden]");
           		for (Element link : links) {
           			if(link.attr("name").equals("__VIEWSTATE")) {
           				VIEWSTATE = link.attr("value");
           			}
           			if(link.attr("name").equals("__VIEWSTATEGENERATOR")) {
           				VIEWSTATEGENERATOR = link.attr("value");
           			}
           			if(link.attr("name").equals("__VIEWSTATEENCRYPTED")) {
           				VIEWSTATEENCRYPTED = link.attr("value");
           			}
           			if(link.attr("name").equals("hidAllStr")) {
           				hidAllStr = link.attr("value");
           			}
           			if(link.attr("name").equals("hidSessionId")) {
           				hidSessionId = link.attr("value");
           			}
           			if(link.attr("name").equals("hidpwdexp")) {
           				hidpwdexp = link.attr("value");
           			}	
           			if(link.attr("name").equals("hidQid1")) {
           				hidQid1 = link.attr("value");
           			}	
           			if(link.attr("name").equals("hidQid2")) {
           				hidQid2 = link.attr("value");
           			}	
           		}
           		
           		String action = "";
           		links = doc.select("form[name=form1]");
           		for (Element link : links) {
           			action = link.attr("action").replace("./fnCrmsSecurityQuestions.aspx", "/fnCrmsSecurityQuestions.aspx");
           		}

	 			httpclient = HttpClientBuilder.create() 
                .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
                .build();

	 			httppost = new org.apache.http.client.methods.HttpPost("https://fundsnet.camsonline.com/eCRMS/Login"+action);
           		// Request parameters and other properties.
           		params = new ArrayList<NameValuePair>(2);
           		params.add(new BasicNameValuePair("__VIEWSTATE", VIEWSTATE));
           		params.add(new BasicNameValuePair("__VIEWSTATEGENERATOR", VIEWSTATEGENERATOR));
           		params.add(new BasicNameValuePair("__VIEWSTATEENCRYPTED", VIEWSTATEENCRYPTED));
           		params.add(new BasicNameValuePair("hidAllStr", hidAllStr));
           		params.add(new BasicNameValuePair("hidSessionId", hidSessionId));
           		params.add(new BasicNameValuePair("hidpwdexp", hidpwdexp));
           		params.add(new BasicNameValuePair("hidQid1", hidQid1));
           		params.add(new BasicNameValuePair("hidQid2", hidQid2));
           		params.add(new BasicNameValuePair("txtQes1", "a"));
           		params.add(new BasicNameValuePair("txtQes2", "a"));
           		params.add(new BasicNameValuePair("btnSubmit", "Submit"));
 
           		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
           		httppost.setHeader("X-HTTP-Method-Override", "PATCH");
           		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

           		//Execute and get the response.
           		response = httpclient.execute(httppost);
           		
           		System.out.println("Code-->"+response.getStatusLine().getStatusCode());
				 
           		String blankPath = "";
           		setcookie = "";
           		headers = response.getAllHeaders();
           	    for (Header header : headers) {
           	        //System.out.println("Key : " + header.getName()  + " ,Value : " + header.getValue());
           	        if(header.getName().equals("Location")) {
           	        	blankPath =  header.getValue();
           	        }
           	        if(header.getName().equals("Set-Cookie")) {
           	        	setcookie =  header.getValue();
           	        }
           	    }
           	    
           	    string = setcookie;
           	    parts = string.split(";");
           	    part1 = parts[0];
           	    
           	    //System.out.println("ttt-> https://fundsnet.camsonline.com"+blankPath);
           	    
           	    url = "https://fundsnet.camsonline.com"+blankPath;
	     		obj = new URL(url);
	     		con = (HttpURLConnection) obj.openConnection();
	     		con.setRequestMethod("GET");
	     		con.setRequestProperty("User-Agent", "Mozilla/5.0");
	     		con.setRequestProperty("Cookie", part1);
	     		con.setRequestProperty("Referer", "https://fundsnet.camsonline.com/eCRMS/Login"+action);
	     		in = new BufferedReader(new InputStreamReader(con.getInputStream()));
	     		StringBuilder responseblack = new StringBuilder();
	     		while ((inputLine = in.readLine()) != null) {
	     			responseblack.append(inputLine);
	     		}
	     		in.close();
	     		html = responseblack.toString();
           		/*********** get Securitey answer End *******************/

           	    /********************* Direct access Start ****************/
           	    String directaccesspath = "";
           	    doc = Jsoup.parse(html);
           	    links = doc.select(".mnu1_Menu1_2 > tbody > tr > td:first-child > table > tbody > tr > td > a"); 
	           	for (Element link : links) {
	               directaccesspath = link.attr("href").replace("../BrokerOnlineSite", "/BrokerOnlineSite");
	            }
           	    
	           	url = "https://fundsnet.camsonline.com/eCRMS"+directaccesspath;
	     		obj = new URL(url);
	     		con = (HttpURLConnection) obj.openConnection();
	     		con.setRequestMethod("GET");
	     		con.setRequestProperty("User-Agent", "Mozilla/5.0");
	     		con.setRequestProperty("Cookie", part1);
	     		con.setRequestProperty("Referer", "https://fundsnet.camsonline.com/"+blankPath);
	     		in = new BufferedReader(new InputStreamReader(con.getInputStream()));
	     		StringBuilder responseaccess = new StringBuilder();
	     		while ((inputLine = in.readLine()) != null) {
	     			responseaccess.append(inputLine);
	     		}
	     		in.close();
	     		html = responseaccess.toString();
	     		
	     		//System.out.println(html);
           	    /********************* Direct access End ****************/
	     		
	     		/********************* Request action Start ***************/
	     		
	     		VIEWSTATE = "";
           		VIEWSTATEGENERATOR = "";
           		String rdolist = "";
           		String txtFolionoloc = "";
           		String drpfundfolio = "";
           		String btnGofolio = "";
           		hidAllStr = "";
           		hidSessionId = "";
           		String hidAllStr1 = "";
           		
           		doc = Jsoup.parse(html);
           		links = doc.select("input[type=hidden]");
           		for (Element link : links) {
           			if(link.attr("name").equals("__VIEWSTATE")) {
           				VIEWSTATE = link.attr("value");
           			}
           			if(link.attr("name").equals("__VIEWSTATEGENERATOR")) {
           				VIEWSTATEGENERATOR = link.attr("value");
           			}
           			if(link.attr("name").equals("hidAllStr")) {
           				hidAllStr = link.attr("value");
           			}
           			if(link.attr("name").equals("hidSessionId")) {
           				hidSessionId = link.attr("value");
           			}
           			if(link.attr("name").equals("hidAllStr1")) {
           				hidAllStr1 = link.attr("value");
           			}
           		}
	     		
           		String frmInvLoc_action = "";
           		links = doc.select("form[name=frmInvLoc]");
           		for (Element link : links) {
           			frmInvLoc_action = link.attr("action").replace("./BOL_InvLocate.aspx", "/BOL_InvLocate.aspx");
           		}
           		
           		//System.out.println("frmInvLoc_action-->"+frmInvLoc_action);
           		//System.out.println("frmInvLoc_action-->"+frmInvLoc_action);
           		//System.out.println("VIEWSTATE-->"+VIEWSTATE);
           		//System.out.println("VIEWSTATEGENERATOR-->"+VIEWSTATEGENERATOR);
           		//System.out.println("hidAllStr-->"+hidAllStr);
           		//System.out.println("hidSessionId-->"+hidSessionId);
           		//System.out.println("hidAllStr1-->"+hidAllStr1);
           		
	 			httpclient = HttpClientBuilder.create() 
                .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
                .build();

	 			httppost = new org.apache.http.client.methods.HttpPost("https://fundsnet.camsonline.com/eCRMS/BrokerOnlineSite/BrokerOnline"+frmInvLoc_action);
           		// Request parameters and other properties.
           		params = new ArrayList<NameValuePair>(2);
           		params.add(new BasicNameValuePair("__VIEWSTATE", VIEWSTATE));
           		params.add(new BasicNameValuePair("__VIEWSTATEGENERATOR", VIEWSTATEGENERATOR));
           		params.add(new BasicNameValuePair("hidAllStr", hidAllStr));
           		params.add(new BasicNameValuePair("hidSessionId", hidSessionId));
           		params.add(new BasicNameValuePair("hidAllStr1", hidAllStr1));
           		params.add(new BasicNameValuePair("rdolist", "rdoFolio"));
           		params.add(new BasicNameValuePair("txtFolionoloc", "1039548236"));
           		params.add(new BasicNameValuePair("drpfundfolio", "B"));
           		params.add(new BasicNameValuePair("btnGofolio", "Go"));
           		
 
           		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
           		httppost.setHeader("X-HTTP-Method-Override", "PATCH");
           		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

           		//Execute and get the response.
           		response = httpclient.execute(httppost);
           		
           		System.out.println("Code-->"+response.getStatusLine().getStatusCode());
           		
           		in = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
	     		StringBuilder responseInvestor = new StringBuilder();
	     		while ((inputLine = in.readLine()) != null) {
	     			responseInvestor.append(inputLine);
	     		}
	     		in.close();
	     		html = responseInvestor.toString();

	     		String qrySession = "";
           	    Pattern exp = Pattern.compile("qry = \'([^\"]*)\'");
           		Matcher matcher = exp.matcher(html);
           		if(matcher.find())
           		{
           			qrySession = matcher.group(0).replace("qry = '", "https://fundsnet.camsonline.com/eCRMS/BrokerOnlineSite/BrokerOnline/");
           		}
	           	//System.out.println("URL->"+qrySession);
	            qrySession = qrySession.replace("'", "");
	            //System.out.println("qrySession-->"+qrySession);
	           	
	        	url = qrySession;
	     		obj = new URL(url);
	     		con = (HttpURLConnection) obj.openConnection();
	     		con.setRequestMethod("GET");
	     		con.setRequestProperty("User-Agent", "Mozilla/5.0");
	     		//con.setRequestProperty("Cookie", part1);
	     		//con.setRequestProperty("Referer", "https://fundsnet.camsonline.com/"+blankPath);
	     		in = new BufferedReader(new InputStreamReader(con.getInputStream()));
	     		StringBuilder responseactsta = new StringBuilder();
	     		while ((inputLine = in.readLine()) != null) {
	     			responseactsta.append(inputLine);
	     		}
	     		in.close();
	     		html = responseactsta.toString();
	     		
	     		//System.out.println(html);
           		
	     		/******************** Request action End **********************/
	     		
	     		String secondcaptchpath = "";
	     		doc = Jsoup.parse(html);
	       	    links = doc.select("img[id=imgCaptcha]");
	       		for (Element link : links) {
	       			secondcaptchpath = link.attr("src").replace("../../LogIn", "/LogIn");
	       		}
	       		
	       		request.setAttribute("secondcaptchpath", "https://fundsnet.camsonline.com/ecrms"+secondcaptchpath);
	     		
	     		/************** final result start **********/
	     		HashMap<String,String> maplast=new HashMap<String,String>();//Creating HashMap 
	     		doc = Jsoup.parse(html);
           		links = doc.select("input[type=hidden]");
           		for (Element link : links) {
           			if(!link.attr("name").equalsIgnoreCase("stattype")) {
           				maplast.put(link.attr("name"), link.attr("value"));
           			}
           		}
           		maplast.put("rdStmtType", "FULL");
           		maplast.put("stattype", "FULL");
           		
           		/*for(Map.Entry entry:maplast.entrySet()){
           		    System.out.print(entry.getKey() + " : " + entry.getValue());
           		    System.out.print("\n");
           		}*/
           		request.getSession().setAttribute("maplast", maplast);
	     		/************** final result End **********/
	     		
           		request.setAttribute("jsp", "../common/curlindex2.jsp");
       	    }
       		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	
    	
	@RequestMapping(value="/curlform1")
   	public String curlform1(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
		String charset = StandardCharsets.UTF_8.name();
       	try 
   		{   
       		String captcha = request.getParameter("captcha");
       		
       		HashMap<String, String> accountMap = (HashMap<String, String>) request.getSession().getAttribute("maplast");
       	    if(accountMap != null)
       	    {   
       	    	HttpClient httpclient = HttpClientBuilder.create() 
                .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
                .build();
           		
           		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://fundsnet.camsonline.com/Acctstmt/GenerateSOA.aspx");
           		// Request parameters and other properties.
           		List<NameValuePair> params = new ArrayList<NameValuePair>(2);
           		for(Map.Entry entry:accountMap.entrySet()){
           			System.out.print(entry.getKey() + " : " + entry.getValue() + "\n");
           		    params.add(new BasicNameValuePair(entry.getKey().toString(), entry.getValue().toString()));
           		}
           		params.add(new BasicNameValuePair("txtCaptcha", captcha));
           		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
           		httppost.setHeader("X-HTTP-Method-Override", "PATCH");
           		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

           		//Execute and get the response.
           		HttpResponse response = httpclient.execute(httppost);
           		System.out.println("code-->"+response.getStatusLine().getStatusCode()); 

           		
           		InputStream is = response.getEntity().getContent();
           		String filePath = "D:/Projects/ProjectTemplate/Project7/ROOT/src/main/resources/static/download/sample.pdf";
           		FileOutputStream fos = new FileOutputStream(new File(filePath));
           		int inByte;
           		while((inByte = is.read()) != -1)
           		     fos.write(inByte);
           		is.close();
           		fos.close();

       	    }
       		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/kfintech")
   	public String kfintech(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{       
       		
       		/********* Home page Start ********************/
       		String url = "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx";
       		URL obj = new URL(url);
       		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
       		// optional request header
       		con.setRequestProperty("User-Agent", "Mozilla/5.0");
       		int responseCode = con.getResponseCode();
       		//System.out.println("Response code: " + responseCode);
       		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
       		String inputLine;
       		StringBuilder response = new StringBuilder();
       		while ((inputLine = in.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in.close();
       		String html = response.toString();
       		
       		/********* Home page End ********************/
       		
       		/******************* Login page Start***********************/
       		String[] source = new String[] { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0" };
       		
       		Double a = Math.floor(Math.random() * source.length);
       		Double b = Math.floor(Math.random() * source.length);
       		Double c = Math.floor(Math.random() * source.length);
       		Double f = Math.floor(Math.random() * 9) + 1;
       		Double g = Math.floor(Math.random() * 9) + 1;
       		
       		String code = source[a.intValue()]+source[b.intValue()]+source[c.intValue()]+source[f.intValue()]+source[g.intValue()];
       		
       		System.out.println("Code-->"+code);
       		
       		//String a = source[];
       		
       		Document doc = Jsoup.parse(html);
       		Elements links = doc.select("input[type=hidden]");
   			List<NameValuePair> params = new ArrayList<NameValuePair>(2);
       		for (Element link : links) {
           		if(link.attr("name").equals("txtcapthca$captcha")) {
           			params.add(new BasicNameValuePair(link.attr("name"), code));
           			params.add(new BasicNameValuePair("txtcapthca$txtcptcha", code));
           		}
           		else {
           			params.add(new BasicNameValuePair(link.attr("name"), link.attr("value")));
           		}
       		}
       		params.add(new BasicNameValuePair("txtUserId", "rkandoi1"));
       		params.add(new BasicNameValuePair("txtPassword", "87654321"));
       		params.add(new BasicNameValuePair("btnSubmit", "Sign In"));
       		
       		HttpClient httpclient = HttpClientBuilder.create() 
       			//.setRedirectStrategy(new LaxRedirectStrategy())
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://mfs.kfintech.com/mfs/distributor/distributor_Login.aspx");
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		HttpResponse response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		
       	    String questionPath = "";
    		String setcookie = "";
    		Header[] headers = response12.getAllHeaders();
    	    for (Header header : headers) {
    	        //System.out.println("Key : " + header.getName()  + " ,Value : " + header.getValue());
    	        if(header.getName().equals("Location")) {
    	        	questionPath =  header.getValue();
    	        }
    	        if(header.getName().equals("Set-Cookie")) {
    	        	setcookie =  header.getValue();
    	        }
    	    }
    	    
    	    String string = setcookie;
    	    String[] parts = string.split(";");
    	    String part1 = parts[0];
    	    
    	    /******************* Login page End***********************/

    	    /******************* Login page Start***********************/
    	    String url1 = "https://mfs.kfintech.com/"+questionPath;
     		URL obj1 = new URL(url1);
     		
     		HttpURLConnection con1 = (HttpURLConnection) obj1.openConnection();
     		con1.setRequestMethod("GET");
     		con1.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con1.setRequestProperty("Cookie", part1);
     		con1.setRequestProperty("Referer", "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx");
     		String cookies = "";
     		String referer = "";
     		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
     		//System.out.println("cookies-->"+cookies);
     		//System.out.println("referer-->"+referer);
     		
     		
     		
     		/*****************************Start **********************************************/
     		String url2 = "https://mfs.kfintech.com/mfs/distributor/Query/QueryNew.aspx";
      		URL obj2 = new URL(url2);
      		HttpURLConnection con2 = (HttpURLConnection) obj2.openConnection();
     		con2.setRequestMethod("GET");
     		con2.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con2.setRequestProperty("Cookie", cookies);
     		con2.setRequestProperty("Referer", referer);
     		responseCode = con2.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		BufferedReader in1 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in1.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in1.close();
       		html = response.toString();
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       		/*****************************End **********************************************/
       		
       		/*****************************Start **********************************************/
       		JSONObject json = new JSONObject();
       		json.put("fund", "117");
       		json.put("searchoption", "ACNO");
       		json.put("searchtext", "7012738076");
       		json.put("chkinc", "");
       		json.put("brokercode", "ARN-79064");
       		json.put("Pageno", "1");
       		
       		httpclient = HttpClientBuilder.create() 
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		StringEntity params1 = new StringEntity(json.toString());
       		System.out.println("Entity->"+params1.toString());
       		httppost = new org.apache.http.client.methods.HttpPost("https://mfs.kfintech.com/mfs/distributor/Query/QueryNew.aspx/SearchResult");
       		httppost.setHeader("Content-type", "application/json; charset=UTF-8");
       		httppost.setHeader("cookie", cookies);
       		httppost.setEntity(params1); 

       		response12 = httpclient.execute(httppost);
       		BufferedReader in2 = new BufferedReader(new InputStreamReader(response12.getEntity().getContent()));
       		response = new StringBuilder();
       		
       		questionPath = "";
    		setcookie = "";
    		headers = response12.getAllHeaders();
    	    for (Header header : headers) {
    	        //System.out.println("Key : " + header.getName()  + " ,Value : " + header.getValue());
    	        if(header.getName().equals("Location")) {
    	        	questionPath =  header.getValue();
    	        }
    	        if(header.getName().equals("Set-Cookie")) {
    	        	setcookie =  header.getValue();
    	        }
    	    }

       		while ((inputLine = in2.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in2.close();
       		html = response.toString();
       		
       		JSONObject jObject  = new JSONObject(html); // json
       		String projectname = jObject.getString("d");

       		String encacno = "";
       		String enFund = "";
       		JSONArray array = new JSONArray(projectname);  
       		for(int i=0; i < array.length(); i++)   
       		{  
       			JSONObject object = array.getJSONObject(i);  
       			encacno = object.getString("encacno");  
       			enFund = object.getString("enFund");
       		}  
  		

       		url2 = "https://mfs.kfintech.com/mfs/distributor/Query/Accountstatementnew.aspx?accNo="+encacno+"&fund="+enFund;
      		obj2 = new URL(url2);
      		con2 = (HttpURLConnection) obj2.openConnection();
     		con2.setRequestMethod("GET");
     		con2.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con2.setRequestProperty("Cookie", cookies);
     		//con2.setRequestProperty("Referer", referer);
     		responseCode = con2.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		BufferedReader in3 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in3.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in3.close();
       		html = response.toString();
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       		
       		
       		//System.out.println(html);
       		
       		/*****************************End **********************************************/
       		
       		doc = Jsoup.parse(html);
       		links = doc.select("input[type=hidden]");
   			params = new ArrayList<NameValuePair>(2);
       		for (Element link : links) {
           		if(link.attr("name").equals("__VIEWSTATE")) {
           			params.add(new BasicNameValuePair("__VIEWSTATE", link.attr("value")));
           		}
           		if(link.attr("name").equals("__VIEWSTATEGENERATOR")) {
           			params.add(new BasicNameValuePair("__VIEWSTATEGENERATOR", link.attr("value")));
           		}
           		if(link.attr("name").equals("__SCROLLPOSITIONX")) {
           			params.add(new BasicNameValuePair("__SCROLLPOSITIONX", link.attr("value")));
           		}
           		if(link.attr("name").equals("__SCROLLPOSITIONY")) {
           			params.add(new BasicNameValuePair("__SCROLLPOSITIONY", link.attr("value")));
           		}
           		if(link.attr("name").equals("__PREVIOUSPAGE")) {
           			params.add(new BasicNameValuePair("__PREVIOUSPAGE", link.attr("value")));
           		}
           		if(link.attr("name").equals("__EVENTVALIDATION")) {
           			params.add(new BasicNameValuePair("__EVENTVALIDATION", link.attr("value")));
           		}
       		}
       		params.add(new BasicNameValuePair("scriptmanager1", "updatepanel1|btnViewAndPrint"));
       		params.add(new BasicNameValuePair("__EVENTTARGET", "btnViewAndPrint"));
       		params.add(new BasicNameValuePair("rblstmttype", "Detailed"));
       		params.add(new BasicNameValuePair("txtAccountNo", "7012738076"));
       		params.add(new BasicNameValuePair("txtFromDate", "01/01/1990"));
       		links = doc.select("input[name=txtToDate]");
       		for (Element link : links) {
       			params.add(new BasicNameValuePair("txtToDate", link.attr("value")));
       		}
       		params.add(new BasicNameValuePair("dgrdSchemes$ctl02$chkItemChecked", "on"));
       		params.add(new BasicNameValuePair("hidName", ""));
       		params.add(new BasicNameValuePair("hdnAcno", "7012738076"));
       		params.add(new BasicNameValuePair("__EVENTARGUMENT", ""));
       		params.add(new BasicNameValuePair("__VIEWSTATEENCRYPTED", ""));
       		params.add(new BasicNameValuePair("__ASYNCPOST", "true"));
       		
       		for(NameValuePair pa: params) {
       			 //System.out.println(pa.getName()+":"+pa.getValue()); 
       		}
       		
       		httpclient = HttpClientBuilder.create() 
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		String urls = "https://mfs.kfintech.com/mfs/distributor/Query/Accountstatementnew.aspx?accNo="+encacno+"&fund="+enFund;
       		httppost = new org.apache.http.client.methods.HttpPost(urls);
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded; charset=UTF-8");
       		httppost.setHeader("User-Agent", "Mozilla/5.0");
       		httppost.setHeader("Cookie", cookies);
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		BufferedReader in4 = new BufferedReader(new InputStreamReader(response12.getEntity().getContent()));
       		response = new StringBuilder();
       		while ((inputLine = in4.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in4.close();
       		html = response.toString();
       		
       		System.out.println(html);
       		
       		doc = Jsoup.parse(html);
       		Element iframe = doc.select("iframe").first();
       		String iframeSrc = iframe.attr("src");
       		
       		System.out.println("https://mfs.kfintech.com/mfs/distributor/Query/"+iframeSrc);
       		
       		URL pdfUrl = new URL("https://mfs.kfintech.com/mfs/distributor/Query/"+iframeSrc);
            byte[] ba1 = new byte[1024];
            int baLength;
            try (FileOutputStream fos1 = new FileOutputStream("D:/Projects/ProjectTemplate/Project7/ROOT/src/main/resources/static/download/kfin.pdf")) {
                URLConnection urlConn = pdfUrl.openConnection();
                System.out.println("The content type is: " + urlConn.getContentType());

                try {
                    InputStream is1 = pdfUrl.openStream();
                    while ((baLength = is1.read(ba1)) != -1) {
                        fos1.write(ba1, 0, baLength);
                    }
                    fos1.flush();
                    fos1.close();
                    is1.close();


                } catch (ConnectException ce) {
                    System.out.println("FAILED.\n[" + ce.getMessage() + "]\n");
                }
            }
	  		/******************* Login page Start***********************/
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/camsonline")
   	public String camsonline(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{       
       		
       		/********* Home page Start ********************/
       		String url = "https://edge360.camsonline.com/signin";
       		URL obj = new URL(url);
       		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
       		// optional request header
       		con.setRequestProperty("User-Agent", "Mozilla/5.0");
       		int responseCode = con.getResponseCode();
       		//System.out.println("Response code: " + responseCode);
       		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
       		String inputLine;
       		StringBuilder response = new StringBuilder();
       		while ((inputLine = in.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in.close();
       		String html = response.toString();
       		System.out.println(html);
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/kfintechTransactionReport")
   	public String kfintechTransactionReport(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{       
       		
       		/********* Home page Start ********************/
       		String url = "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx";
       		URL obj = new URL(url);
       		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
       		// optional request header
       		con.setRequestProperty("User-Agent", "Mozilla/5.0");
       		int responseCode = con.getResponseCode();
       		//System.out.println("Response code: " + responseCode);
       		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
       		String inputLine;
       		StringBuilder response = new StringBuilder();
       		while ((inputLine = in.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in.close();
       		String html = response.toString();
       		
       		/********* Home page End ********************/
       		
       		/******************* Login page Start***********************/
       		String[] source = new String[] { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0" };
       		
       		Double a = Math.floor(Math.random() * source.length);
       		Double b = Math.floor(Math.random() * source.length);
       		Double c = Math.floor(Math.random() * source.length);
       		Double f = Math.floor(Math.random() * 9) + 1;
       		Double g = Math.floor(Math.random() * 9) + 1;
       		
       		String code = source[a.intValue()]+source[b.intValue()]+source[c.intValue()]+source[f.intValue()]+source[g.intValue()];
       		
       		System.out.println("Code-->"+code);
       		
       		//String a = source[];
       		
       		Document doc = Jsoup.parse(html);
       		Elements links = doc.select("input[type=hidden]");
   			List<NameValuePair> params = new ArrayList<NameValuePair>(2);
       		for (Element link : links) {
           		if(link.attr("name").equals("txtcapthca$captcha")) {
           			params.add(new BasicNameValuePair(link.attr("name"), code));
           			params.add(new BasicNameValuePair("txtcapthca$txtcptcha", code));
           		}
           		else {
           			params.add(new BasicNameValuePair(link.attr("name"), link.attr("value")));
           		}
       		}
       		params.add(new BasicNameValuePair("txtUserId", "anandmusic"));
       		params.add(new BasicNameValuePair("txtPassword", "@Mutual321"));
       		params.add(new BasicNameValuePair("btnSubmit", "Sign In"));
       		
       		HttpClient httpclient = HttpClientBuilder.create() 
       			//.setRedirectStrategy(new LaxRedirectStrategy())
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://mfs.kfintech.com/mfs/distributor/distributor_Login.aspx");
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		HttpResponse response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		
       	    String questionPath = "";
    		String setcookie = "";
    		Header[] headers = response12.getAllHeaders();
    	    for (Header header : headers) {
    	        //System.out.println("Key : " + header.getName()  + " ,Value : " + header.getValue());
    	        if(header.getName().equals("Location")) {
    	        	questionPath =  header.getValue();
    	        }
    	        if(header.getName().equals("Set-Cookie")) {
    	        	setcookie =  header.getValue();
    	        }
    	    }
    	    
    	    String string = setcookie;
    	    String[] parts = string.split(";");
    	    String part1 = parts[0];
    	    
    	    /******************* Login page End***********************/

    	    /******************* Login page Start***********************/
    	    String url1 = "https://mfs.kfintech.com/"+questionPath;
     		URL obj1 = new URL(url1);
     		
     		HttpURLConnection con1 = (HttpURLConnection) obj1.openConnection();
     		con1.setRequestMethod("GET");
     		con1.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con1.setRequestProperty("Cookie", part1);
     		con1.setRequestProperty("Referer", "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx");
     		String cookies = "";
     		String referer = "";
     		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
     		//System.out.println("cookies-->"+cookies);
     		//System.out.println("referer-->"+referer);
     		
     		
     		
     		/*****************************Start **********************************************/
     		String url2 = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_Console.aspx";
      		URL obj2 = new URL(url2);
      		HttpURLConnection con2 = (HttpURLConnection) obj2.openConnection();
     		con2.setRequestMethod("GET");
     		con2.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con2.setRequestProperty("Cookie", cookies);
     		con2.setRequestProperty("Referer", referer);
     		responseCode = con2.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		BufferedReader in1 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in1.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in1.close();
       		html = response.toString();
       		
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       		/*****************************End **********************************************/
       		
       		
       		/*****************************Start **********************************************/
     		String url3 = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_TransactionReport.aspx";
      		URL obj3 = new URL(url3);
      		HttpURLConnection con3 = (HttpURLConnection) obj3.openConnection();
      		con3.setRequestMethod("GET");
      		con3.setRequestProperty("User-Agent", "Mozilla/5.0");
      		con3.setRequestProperty("Cookie", cookies);
      		con3.setRequestProperty("Referer", referer);
     		responseCode = con3.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		BufferedReader in2 = new BufferedReader(new InputStreamReader(con3.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in2.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in2.close();
       		html = response.toString();
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       		/*****************************End **********************************************/
       		
       		/*****************************Start **********************************************/
       		
       		doc = Jsoup.parse(html);
       		links = doc.select("input[type=hidden]");
   			params = new ArrayList<NameValuePair>(2);
       		for (Element link : links) {
           		if(link.attr("name").equals("__EVENTTARGET")) {
           			params.add(new BasicNameValuePair("__EVENTTARGET", link.attr("value")));
           		}
           		if(link.attr("name").equals("__EVENTARGUMENT")) {
           			params.add(new BasicNameValuePair("__EVENTARGUMENT", link.attr("value")));
           		}
           		if(link.attr("name").equals("__LASTFOCUS")) {
           			params.add(new BasicNameValuePair("__LASTFOCUS", link.attr("value")));
           		}
           		if(link.attr("name").equals("__VIEWSTATE")) {
           			params.add(new BasicNameValuePair("__VIEWSTATE", link.attr("value")));
           		}
           		
           		if(link.attr("name").equals("__VIEWSTATEGENERATOR")) {
           			params.add(new BasicNameValuePair("__VIEWSTATEGENERATOR", link.attr("value")));
           		}
           		if(link.attr("name").equals("__SCROLLPOSITIONX")) {
           			params.add(new BasicNameValuePair("__SCROLLPOSITIONX", link.attr("value")));
           		}
           		if(link.attr("name").equals("__SCROLLPOSITIONY")) {
           			params.add(new BasicNameValuePair("__SCROLLPOSITIONY", link.attr("value")));
           		}
           		if(link.attr("name").equals("__VIEWSTATEENCRYPTED")) {
           			params.add(new BasicNameValuePair("__VIEWSTATEENCRYPTED", link.attr("value")));
           		}
           		if(link.attr("name").equals("__PREVIOUSPAGE")) {
           			params.add(new BasicNameValuePair("__PREVIOUSPAGE", link.attr("value")));
           		}
           		if(link.attr("name").equals("__EVENTVALIDATION")) {
           			params.add(new BasicNameValuePair("__EVENTVALIDATION", link.attr("value")));
           		}
           		
           		if(link.attr("name").equals("ctl00$MiddleContent$FundsSchemes1$hidFundsCnt")) {
           			params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$hidFundsCnt", link.attr("value")));
           		}
           		if(link.attr("name").equals("ctl00$MiddleContent$FundsSchemes1$hidSchsCnt")) {
           			params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$hidSchsCnt", link.attr("value")));
           		}
           		if(link.attr("name").equals("ctl00$MiddleContent$hidRptName")) {
           			params.add(new BasicNameValuePair("ctl00$MiddleContent$hidRptName", link.attr("value")));
           		}
           		if(link.attr("name").equals("ctl00$MiddleContent$SummaryCtrl1$hidReload")) {
           			params.add(new BasicNameValuePair("ctl00$MiddleContent$SummaryCtrl1$hidReload", link.attr("value")));
           		}
       		}
       		
       		Format formatter = new SimpleDateFormat("dd/MM/yyyy");
       		String today = formatter.format(new Date());
       		System.out.println(today);
       		
       		Calendar cal = Calendar.getInstance();
       		cal = Calendar.getInstance();
       		cal.add(Calendar.DATE, -3);
       		System.out.println(formatter.format(cal.getTime()));
       		
       		params.add(new BasicNameValuePair("ctl00$ScriptManager1", "ctl00$MiddleContent$up3|ctl00$MiddleContent$BtnReq"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtDate", formatter.format(cal.getTime())));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtToDt", today));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$selFunds$0", "on"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$txtFundVal", "128,107,116,101,129,118,130,114,135,125,120,105,102,117,127,103,123,RMF,113,104,108"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$txtSchVal", ""));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$W1", "rdWithLoad"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$selTrType", "ALL"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$rblfileformat", "3"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$rblfiletype", "Z"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$txtZipPwd", "87654321"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$txtconfirmzippwd", "87654321"));
       		params.add(new BasicNameValuePair("__ASYNCPOST", "true"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$BtnReq", "Submit"));
       		links = doc.select("input#chkmailid0");
       		for (Element link : links) {
       			System.out.println("Emial-->"+link.attr("value"));
       			params.add(new BasicNameValuePair("ctl00$MiddleContent$hidEmails", link.attr("value")));
       		}
       		
       		httpclient = HttpClientBuilder.create() 
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		String urls = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_TransactionReport.aspx";
       		httppost = new org.apache.http.client.methods.HttpPost(urls);
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
       		httppost.setHeader("User-Agent", "Mozilla/5.0");
       		httppost.setHeader("Cookie", cookies);
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		BufferedReader in5 = new BufferedReader(new InputStreamReader(response12.getEntity().getContent()));
       		response = new StringBuilder();
       		while ((inputLine = in5.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in5.close();
       		html = response.toString();
       		System.out.println("html-->"+html);
       		
       		//doc = Jsoup.parse(html);
 
       		
       		//params.add(new BasicNameValuePair("ctl00$MiddleContent$hidEmails", ""));
       		/*****************************End **********************************************/
       		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/camsTransactionReport")
   	public String camsTransactionReport(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{       
       		
       		/********* Home page Start ********************/
       		String url = "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx";
       		URL obj = new URL(url);
       		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
       		// optional request header
       		con.setRequestProperty("User-Agent", "Mozilla/5.0");
       		int responseCode = con.getResponseCode();
       		//System.out.println("Response code: " + responseCode);
       		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
       		String inputLine;
       		StringBuilder response = new StringBuilder();
       		while ((inputLine = in.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in.close();
       		String html = response.toString();
       		
       		/********* Home page End ********************/
       		
       		/******************* Login page Start***********************/
       		String[] source = new String[] { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0" };
       		
       		Double a = Math.floor(Math.random() * source.length);
       		Double b = Math.floor(Math.random() * source.length);
       		Double c = Math.floor(Math.random() * source.length);
       		Double f = Math.floor(Math.random() * 9) + 1;
       		Double g = Math.floor(Math.random() * 9) + 1;
       		
       		String code = source[a.intValue()]+source[b.intValue()]+source[c.intValue()]+source[f.intValue()]+source[g.intValue()];
       		
       		System.out.println("Code-->"+code);
       		
       		//String a = source[];
       		
       		Document doc = Jsoup.parse(html);
       		Elements links = doc.select("input[type=hidden]");
   			List<NameValuePair> params = new ArrayList<NameValuePair>(2);
       		for (Element link : links) {
           		if(link.attr("name").equals("txtcapthca$captcha")) {
           			params.add(new BasicNameValuePair(link.attr("name"), code));
           			params.add(new BasicNameValuePair("txtcapthca$txtcptcha", code));
           		}
           		else {
           			params.add(new BasicNameValuePair(link.attr("name"), link.attr("value")));
           		}
       		}
       		params.add(new BasicNameValuePair("txtUserId", "anandmusic"));
       		params.add(new BasicNameValuePair("txtPassword", "@Mutual321"));
       		params.add(new BasicNameValuePair("btnSubmit", "Sign In"));
       		
       		HttpClient httpclient = HttpClientBuilder.create() 
       			//.setRedirectStrategy(new LaxRedirectStrategy())
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://mfs.kfintech.com/mfs/distributor/distributor_Login.aspx");
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		HttpResponse response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		
       	    String questionPath = "";
    		String setcookie = "";
    		Header[] headers = response12.getAllHeaders();
    	    for (Header header : headers) {
    	        //System.out.println("Key : " + header.getName()  + " ,Value : " + header.getValue());
    	        if(header.getName().equals("Location")) {
    	        	questionPath =  header.getValue();
    	        }
    	        if(header.getName().equals("Set-Cookie")) {
    	        	setcookie =  header.getValue();
    	        }
    	    }
    	    
    	    String string = setcookie;
    	    String[] parts = string.split(";");
    	    String part1 = parts[0];
    	    
    	    /******************* Login page End***********************/

    	    /******************* Login page Start***********************/
    	    String url1 = "https://mfs.kfintech.com/"+questionPath;
     		URL obj1 = new URL(url1);
     		
     		HttpURLConnection con1 = (HttpURLConnection) obj1.openConnection();
     		con1.setRequestMethod("GET");
     		con1.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con1.setRequestProperty("Cookie", part1);
     		con1.setRequestProperty("Referer", "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx");
     		String cookies = "";
     		String referer = "";
     		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
     		//System.out.println("cookies-->"+cookies);
     		//System.out.println("referer-->"+referer);
     		
     		
     		
     		/*****************************Start **********************************************/
     		String url2 = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_Console.aspx";
      		URL obj2 = new URL(url2);
      		HttpURLConnection con2 = (HttpURLConnection) obj2.openConnection();
     		con2.setRequestMethod("GET");
     		con2.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con2.setRequestProperty("Cookie", cookies);
     		con2.setRequestProperty("Referer", referer);
     		responseCode = con2.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		BufferedReader in1 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in1.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in1.close();
       		html = response.toString();
       		
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       		/*****************************End **********************************************/
       		
       		
       		/*****************************Start **********************************************/
     		String url3 = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_TransactionReport.aspx";
      		URL obj3 = new URL(url3);
      		HttpURLConnection con3 = (HttpURLConnection) obj3.openConnection();
      		con3.setRequestMethod("GET");
      		con3.setRequestProperty("User-Agent", "Mozilla/5.0");
      		con3.setRequestProperty("Cookie", cookies);
      		con3.setRequestProperty("Referer", referer);
     		responseCode = con3.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		BufferedReader in2 = new BufferedReader(new InputStreamReader(con3.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in2.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in2.close();
       		html = response.toString();
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       		/*****************************End **********************************************/
       		
       		/*****************************Start **********************************************/
       		
       		doc = Jsoup.parse(html);
       		links = doc.select("input[type=hidden]");
   			params = new ArrayList<NameValuePair>(2);
       		for (Element link : links) {
           		if(link.attr("name").equals("__EVENTTARGET")) {
           			params.add(new BasicNameValuePair("__EVENTTARGET", link.attr("value")));
           		}
           		if(link.attr("name").equals("__EVENTARGUMENT")) {
           			params.add(new BasicNameValuePair("__EVENTARGUMENT", link.attr("value")));
           		}
           		if(link.attr("name").equals("__LASTFOCUS")) {
           			params.add(new BasicNameValuePair("__LASTFOCUS", link.attr("value")));
           		}
           		if(link.attr("name").equals("__VIEWSTATE")) {
           			params.add(new BasicNameValuePair("__VIEWSTATE", link.attr("value")));
           		}
           		
           		if(link.attr("name").equals("__VIEWSTATEGENERATOR")) {
           			params.add(new BasicNameValuePair("__VIEWSTATEGENERATOR", link.attr("value")));
           		}
           		if(link.attr("name").equals("__SCROLLPOSITIONX")) {
           			params.add(new BasicNameValuePair("__SCROLLPOSITIONX", link.attr("value")));
           		}
           		if(link.attr("name").equals("__SCROLLPOSITIONY")) {
           			params.add(new BasicNameValuePair("__SCROLLPOSITIONY", link.attr("value")));
           		}
           		if(link.attr("name").equals("__VIEWSTATEENCRYPTED")) {
           			params.add(new BasicNameValuePair("__VIEWSTATEENCRYPTED", link.attr("value")));
           		}
           		if(link.attr("name").equals("__PREVIOUSPAGE")) {
           			params.add(new BasicNameValuePair("__PREVIOUSPAGE", link.attr("value")));
           		}
           		if(link.attr("name").equals("__EVENTVALIDATION")) {
           			params.add(new BasicNameValuePair("__EVENTVALIDATION", link.attr("value")));
           		}
           		
           		if(link.attr("name").equals("ctl00$MiddleContent$FundsSchemes1$hidFundsCnt")) {
           			params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$hidFundsCnt", link.attr("value")));
           		}
           		if(link.attr("name").equals("ctl00$MiddleContent$FundsSchemes1$hidSchsCnt")) {
           			params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$hidSchsCnt", link.attr("value")));
           		}
           		if(link.attr("name").equals("ctl00$MiddleContent$hidRptName")) {
           			params.add(new BasicNameValuePair("ctl00$MiddleContent$hidRptName", link.attr("value")));
           		}
           		if(link.attr("name").equals("ctl00$MiddleContent$SummaryCtrl1$hidReload")) {
           			params.add(new BasicNameValuePair("ctl00$MiddleContent$SummaryCtrl1$hidReload", link.attr("value")));
           		}
       		}
       		
       		Format formatter = new SimpleDateFormat("dd/MM/yyyy");
       		String today = formatter.format(new Date());
       		System.out.println(today);
       		
       		Calendar cal = Calendar.getInstance();
       		cal = Calendar.getInstance();
       		cal.add(Calendar.DATE, -3);
       		System.out.println(formatter.format(cal.getTime()));
       		
       		params.add(new BasicNameValuePair("ctl00$ScriptManager1", "ctl00$MiddleContent$up3|ctl00$MiddleContent$BtnReq"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtDate", formatter.format(cal.getTime())));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtToDt", today));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$selFunds$0", "on"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$txtFundVal", "128,107,116,101,129,118,130,114,135,125,120,105,102,117,127,103,123,RMF,113,104,108"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$txtSchVal", ""));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$W1", "rdWithLoad"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$selTrType", "ALL"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$rblfileformat", "3"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$rblfiletype", "Z"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$txtZipPwd", "87654321"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$txtconfirmzippwd", "87654321"));
       		params.add(new BasicNameValuePair("__ASYNCPOST", "true"));
       		params.add(new BasicNameValuePair("ctl00$MiddleContent$BtnReq", "Submit"));
       		links = doc.select("input#chkmailid0");
       		for (Element link : links) {
       			System.out.println("Emial-->"+link.attr("value"));
       			params.add(new BasicNameValuePair("ctl00$MiddleContent$hidEmails", link.attr("value")));
       		}
       		
       		httpclient = HttpClientBuilder.create() 
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		String urls = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_TransactionReport.aspx";
       		httppost = new org.apache.http.client.methods.HttpPost(urls);
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
       		httppost.setHeader("User-Agent", "Mozilla/5.0");
       		httppost.setHeader("Cookie", cookies);
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		BufferedReader in5 = new BufferedReader(new InputStreamReader(response12.getEntity().getContent()));
       		response = new StringBuilder();
       		while ((inputLine = in5.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in5.close();
       		html = response.toString();
       		System.out.println("html-->"+html);
       		
       		//doc = Jsoup.parse(html);
 
       		
       		//params.add(new BasicNameValuePair("ctl00$MiddleContent$hidEmails", ""));
       		/*****************************End **********************************************/
       		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	
	@RequestMapping(value="/kfin-transaction")
   	public String kfintechTransaction(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{       
       		
       		/********* Home page Start ********************/
       		String url = "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx";
       		URL obj = new URL(url);
       		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
       		// optional request header
       		con.setRequestProperty("User-Agent", "Mozilla/5.0");
       		int responseCode = con.getResponseCode();
       		//System.out.println("Response code: " + responseCode);
       		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
       		String inputLine;
       		StringBuilder response = new StringBuilder();
       		while ((inputLine = in.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in.close();
       		String html = response.toString();
       		
       		/********* Home page End ********************/
       		
       		/******************* Login page Start***********************/
       		String[] source = new String[] { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0" };
       		
       		Double a = Math.floor(Math.random() * source.length);
       		Double b = Math.floor(Math.random() * source.length);
       		Double c = Math.floor(Math.random() * source.length);
       		Double f = Math.floor(Math.random() * 9) + 1;
       		Double g = Math.floor(Math.random() * 9) + 1;
       		
       		String code = source[a.intValue()]+source[b.intValue()]+source[c.intValue()]+source[f.intValue()]+source[g.intValue()];
       		
       		System.out.println("Code-->"+code);
       		
       		//String a = source[];
       		
       		Document doc = Jsoup.parse(html);
       		Elements links = doc.select("input[type=hidden]");
   			List<NameValuePair> params = new ArrayList<NameValuePair>(2);
       		for (Element link : links) {
           		if(link.attr("name").equals("txtcapthca$captcha")) {
           			params.add(new BasicNameValuePair(link.attr("name"), code));
           			params.add(new BasicNameValuePair("txtcapthca$txtcptcha", code));
           		}
           		else {
           			params.add(new BasicNameValuePair(link.attr("name"), link.attr("value")));
           		}
       		}
       		params.add(new BasicNameValuePair("txtUserId", "Mtsk281"));
       		params.add(new BasicNameValuePair("txtPassword", "Task1902"));
       		params.add(new BasicNameValuePair("btnSubmit", "Sign In"));
       		
       		HttpClient httpclient = HttpClientBuilder.create() 
       			//.setRedirectStrategy(new LaxRedirectStrategy())
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://mfs.kfintech.com/mfs/distributor/distributor_Login.aspx");
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		HttpResponse response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		
       	    String questionPath = "";
    		String setcookie = "";
    		Header[] headers = response12.getAllHeaders();
    	    for (Header header : headers) {
    	        //System.out.println("Key : " + header.getName()  + " ,Value : " + header.getValue());
    	        if(header.getName().equals("Location")) {
    	        	questionPath =  header.getValue();
    	        }
    	        if(header.getName().equals("Set-Cookie")) {
    	        	setcookie =  header.getValue();
    	        }
    	    }
    	    
    	    String string = setcookie;
    	    String[] parts = string.split(";");
    	    String part1 = parts[0];
    	    
    	    /******************* Login page End***********************/

    	    /******************* Login page Start***********************/
    	    String url1 = "https://mfs.kfintech.com/"+questionPath;
     		URL obj1 = new URL(url1);
     		
     		HttpURLConnection con1 = (HttpURLConnection) obj1.openConnection();
     		con1.setRequestMethod("GET");
     		con1.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con1.setRequestProperty("Cookie", part1);
     		con1.setRequestProperty("Referer", "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx");
     		
     		String cookies = "";
     		String referer = "";
     		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
     		//System.out.println("cookies-->"+cookies);
     		//System.out.println("referer-->"+referer);
     		
     		/*****************************Start **********************************************/
     		String url2 = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_Console.aspx";
      		URL obj2 = new URL(url2);
      		HttpURLConnection con2 = (HttpURLConnection) obj2.openConnection();
     		con2.setRequestMethod("GET");
     		con2.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con2.setRequestProperty("Cookie", cookies);
     		con2.setRequestProperty("Referer", referer);
     		responseCode = con2.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		BufferedReader in1 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in1.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in1.close();
       		html = response.toString();
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       	    //System.out.println(html);
       		/*****************************End **********************************************/
       		
       		/*****************************Start **********************************************/
     		url2 = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_TransactionReport.aspx";
      		obj2 = new URL(url2);
      		con2 = (HttpURLConnection) obj2.openConnection();
     		con2.setRequestMethod("GET");
     		con2.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con2.setRequestProperty("Cookie", cookies);
     		con2.setRequestProperty("Referer", referer);
     		responseCode = con2.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		in1 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in1.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in1.close();
       		html = response.toString();
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       		
       		doc = Jsoup.parse(html);
    		links = doc.select("input[type=hidden]");
			params = new ArrayList<NameValuePair>(2);
    		for (Element link : links) {
    			if(link.attr("name").equals("__EVENTTARGET")) {
        			params.add(new BasicNameValuePair("__EVENTTARGET", link.attr("value")));
        		}
        		if(link.attr("name").equals("__EVENTARGUMENT")) {
        			params.add(new BasicNameValuePair("__EVENTARGUMENT", link.attr("value")));
        		}
        		if(link.attr("name").equals("__LASTFOCUS")) {
        			params.add(new BasicNameValuePair("__LASTFOCUS", link.attr("value")));
        		}
        		if(link.attr("name").equals("__VIEWSTATE")) {
        			params.add(new BasicNameValuePair("__VIEWSTATE", link.attr("value")));
        		}
        		if(link.attr("name").equals("__VIEWSTATEGENERATOR")) {
        			params.add(new BasicNameValuePair("__VIEWSTATEGENERATOR", link.attr("value")));
        		}
        		if(link.attr("name").equals("__SCROLLPOSITIONX")) {
        			params.add(new BasicNameValuePair("__SCROLLPOSITIONX", link.attr("value")));
        		}
        		if(link.attr("name").equals("__SCROLLPOSITIONY")) {
        			params.add(new BasicNameValuePair("__SCROLLPOSITIONY", link.attr("value")));
        		}
        		if(link.attr("name").equals("__VIEWSTATEENCRYPTED")) {
        			params.add(new BasicNameValuePair("__VIEWSTATEENCRYPTED", link.attr("value")));
        		}
        		if(link.attr("name").equals("__PREVIOUSPAGE")) {
        			params.add(new BasicNameValuePair("__PREVIOUSPAGE", link.attr("value")));
        		}
        		if(link.attr("name").equals("__EVENTVALIDATION")) {
        			params.add(new BasicNameValuePair("__EVENTVALIDATION", link.attr("value")));
        		}
        		if(link.attr("name").equals("ctl00$MiddleContent$FundsSchemes1$hidFundsCnt")) {
        			params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$hidFundsCnt", link.attr("value")));
        		}
        		if(link.attr("name").equals("ctl00$MiddleContent$FundsSchemes1$hidSchsCnt")) {
        			params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$hidSchsCnt", link.attr("value")));
        		}
        		if(link.attr("name").equals("ctl00$MiddleContent$hidRptName")) {
        			params.add(new BasicNameValuePair("ctl00$MiddleContent$hidRptName", link.attr("value")));
        		}
        		if(link.attr("name").equals("ctl00$MiddleContent$SummaryCtrl1$hidReload")) {
        			params.add(new BasicNameValuePair("ctl00$MiddleContent$SummaryCtrl1$hidReload", link.attr("value")));
        		}
    		}
    		
    		links = doc.select("input[type=checkbox]");
       		for (Element link : links) {
       			if(link.attr("id").equalsIgnoreCase("chkmailid0"))
       			{
       				params.add(new BasicNameValuePair("ctl00$MiddleContent$hidEmails", link.attr("value")+","));
       			}
       		}
    		
    		String txtToDt = new SimpleDateFormat("dd/MM/yyyy").format(Calendar.getInstance().getTime());
    		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    		Calendar c1 = Calendar.getInstance();
    		c1.add(Calendar.DATE, -5);

    		//params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtDate", dateFormat.format(c1.getTime())));
    		params.add(new BasicNameValuePair("ctl00$ScriptManager1", "ctl00$MiddleContent$up3|ctl00$MiddleContent$BtnReq"));
    		//params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtDate", "10/01/2024"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtDate", dateFormat.format(c1.getTime())));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtToDt", txtToDt));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$selFunds$0", "on"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$txtFundVal", "128,107,116,101,129,118,130,114,135,125,120,105,102,117,127,103,123,RMF,113,104,108"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$FundsSchemes1$txtSchVal", ""));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$W1", "rdWithLoad"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$selTrType", "ALL"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$rblfileformat", "3"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$rblfiletype", "Z"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$txtZipPwd", "87654321"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$txtconfirmzippwd", "87654321"));
    		params.add(new BasicNameValuePair("__ASYNCPOST", "true"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$BtnReq", "Submit"));
       		/*****************************End **********************************************/
       	    
    		/*for(NameValuePair n: params)
    		{
    			System.out.println(n.getName()+": "+n.getValue());   
    		}*/
    		
    		httpclient = HttpClientBuilder.create() 
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		String urls = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_TransactionReport.aspx";
       		httppost = new org.apache.http.client.methods.HttpPost(urls);
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded; charset=UTF-8");
       		httppost.setHeader("User-Agent", "Mozilla/5.0");
       		httppost.setHeader("Cookie", cookies);
       		httppost.setHeader("Referer", referer);
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		BufferedReader in4 = new BufferedReader(new InputStreamReader(response12.getEntity().getContent()));
       		response = new StringBuilder();
       		while ((inputLine = in4.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in4.close();
       		html = response.toString();
       		
       		System.out.println(html);
     		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/kfin-master")
   	public String kfintechTransactionmaster(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{       
       		
       		/********* Home page Start ********************/
       		String url = "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx";
       		URL obj = new URL(url);
       		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
       		// optional request header
       		con.setRequestProperty("User-Agent", "Mozilla/5.0");
       		int responseCode = con.getResponseCode();
       		//System.out.println("Response code: " + responseCode);
       		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
       		String inputLine;
       		StringBuilder response = new StringBuilder();
       		while ((inputLine = in.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in.close();
       		String html = response.toString();
       		
       		/********* Home page End ********************/
       		
       		/******************* Login page Start***********************/
       		String[] source = new String[] { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0" };
       		
       		Double a = Math.floor(Math.random() * source.length);
       		Double b = Math.floor(Math.random() * source.length);
       		Double c = Math.floor(Math.random() * source.length);
       		Double f = Math.floor(Math.random() * 9) + 1;
       		Double g = Math.floor(Math.random() * 9) + 1;
       		
       		String code = source[a.intValue()]+source[b.intValue()]+source[c.intValue()]+source[f.intValue()]+source[g.intValue()];
       		
       		System.out.println("Code-->"+code);
       		
       		//String a = source[];
       		
       		Document doc = Jsoup.parse(html);
       		Elements links = doc.select("input[type=hidden]");
   			List<NameValuePair> params = new ArrayList<NameValuePair>(2);
       		for (Element link : links) {
           		if(link.attr("name").equals("txtcapthca$captcha")) {
           			params.add(new BasicNameValuePair(link.attr("name"), code));
           			params.add(new BasicNameValuePair("txtcapthca$txtcptcha", code));
           		}
           		else {
           			params.add(new BasicNameValuePair(link.attr("name"), link.attr("value")));
           		}
       		}
       		params.add(new BasicNameValuePair("txtUserId", "ARN-248080"));
       		params.add(new BasicNameValuePair("txtPassword", "Wealth6crore@"));
       		params.add(new BasicNameValuePair("btnSubmit", "Sign In"));
       		
       		HttpClient httpclient = HttpClientBuilder.create() 
       			//.setRedirectStrategy(new LaxRedirectStrategy())
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://mfs.kfintech.com/mfs/distributor/distributor_Login.aspx");
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		HttpResponse response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		
       	    String questionPath = "";
    		String setcookie = "";
    		Header[] headers = response12.getAllHeaders();
    	    for (Header header : headers) {
    	        //System.out.println("Key : " + header.getName()  + " ,Value : " + header.getValue());
    	        if(header.getName().equals("Location")) {
    	        	questionPath =  header.getValue();
    	        }
    	        if(header.getName().equals("Set-Cookie")) {
    	        	setcookie =  header.getValue();
    	        }
    	    }
    	    
    	    String string = setcookie;
    	    String[] parts = string.split(";");
    	    String part1 = parts[0];
    	    
    	    /******************* Login page End***********************/

    	    /******************* Login page Start***********************/
    	    String url1 = "https://mfs.kfintech.com/"+questionPath;
     		URL obj1 = new URL(url1);
     		
     		HttpURLConnection con1 = (HttpURLConnection) obj1.openConnection();
     		con1.setRequestMethod("GET");
     		con1.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con1.setRequestProperty("Cookie", part1);
     		con1.setRequestProperty("Referer", "https://mfs.kfintech.com/mfs/distributor/Distributor_Login.aspx");
     		
     		String cookies = "";
     		String referer = "";
     		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
     		//System.out.println("cookies-->"+cookies);
     		//System.out.println("referer-->"+referer);
     		
     		/*****************************Start **********************************************/
     		String url2 = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_Console.aspx";
      		URL obj2 = new URL(url2);
      		HttpURLConnection con2 = (HttpURLConnection) obj2.openConnection();
     		con2.setRequestMethod("GET");
     		con2.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con2.setRequestProperty("Cookie", cookies);
     		con2.setRequestProperty("Referer", referer);
     		responseCode = con2.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		BufferedReader in1 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in1.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in1.close();
       		html = response.toString();
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       	    //System.out.println(html);
       		/*****************************End **********************************************/
       		
       		/*****************************Start **********************************************/
     		url2 = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_InvestorMasterInfo.aspx";
      		obj2 = new URL(url2);
      		con2 = (HttpURLConnection) obj2.openConnection();
     		con2.setRequestMethod("GET");
     		con2.setRequestProperty("User-Agent", "Mozilla/5.0");
     		con2.setRequestProperty("Cookie", cookies);
     		con2.setRequestProperty("Referer", referer);
     		responseCode = con2.getResponseCode();
       		System.out.println("Response code: " + responseCode);
     		in1 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
       		response = new StringBuilder();
       		while ((inputLine = in1.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in1.close();
       		html = response.toString();
       		for (Map.Entry<String, List<String>> entries : con1.getRequestProperties().entrySet()) {    
     		    String values = "";
     		    for (String value : entries.getValue()) {
     		        values += value;
     		    }
     		    if(entries.getKey() == "Cookie")
     		    	cookies = values;
     		    if(entries.getKey() == "Referer")
     		    	referer = values;
     		    //System.out.println("Request-->"+ entries.getKey() + " - " +  values );
     		}
       		
       		doc = Jsoup.parse(html);
    		links = doc.select("input[type=hidden]");
			params = new ArrayList<NameValuePair>(2);
    		for (Element link : links) {
    			if(link.attr("name").equals("__EVENTTARGET")) {
        			params.add(new BasicNameValuePair("__EVENTTARGET", link.attr("value")));
        		}
        		if(link.attr("name").equals("__EVENTARGUMENT")) {
        			params.add(new BasicNameValuePair("__EVENTARGUMENT", link.attr("value")));
        		}
        		if(link.attr("name").equals("__VIEWSTATE")) {
        			params.add(new BasicNameValuePair("__VIEWSTATE", link.attr("value")));
        		}
        		if(link.attr("name").equals("__VIEWSTATEGENERATOR")) {
        			params.add(new BasicNameValuePair("__VIEWSTATEGENERATOR", link.attr("value")));
        		}
        		if(link.attr("name").equals("__SCROLLPOSITIONX")) {
        			params.add(new BasicNameValuePair("__SCROLLPOSITIONX", link.attr("value")));
        		}
        		if(link.attr("name").equals("__SCROLLPOSITIONY")) {
        			params.add(new BasicNameValuePair("__SCROLLPOSITIONY", link.attr("value")));
        		}
        		if(link.attr("name").equals("__VIEWSTATEENCRYPTED")) {
        			params.add(new BasicNameValuePair("__VIEWSTATEENCRYPTED", link.attr("value")));
        		}
        		if(link.attr("name").equals("__PREVIOUSPAGE")) {
        			params.add(new BasicNameValuePair("__PREVIOUSPAGE", link.attr("value")));
        		}
        		if(link.attr("name").equals("__EVENTVALIDATION")) {
        			params.add(new BasicNameValuePair("__EVENTVALIDATION", link.attr("value")));
        		}
        		if(link.attr("name").equals("ctl00$MiddleContent$Funds1$hidFundsCnt")) {
        			params.add(new BasicNameValuePair("ctl00$MiddleContent$Funds1$hidFundsCnt", link.attr("value")));
        		}
        		if(link.attr("name").equals("ctl00$MiddleContent$Funds1$hidSchsCnt")) {
        			params.add(new BasicNameValuePair("ctl00$MiddleContent$Funds1$hidSchsCnt", link.attr("value")));
        		}
        		if(link.attr("name").equals("ctl00$MiddleContent$hidRptName")) {
        			params.add(new BasicNameValuePair("ctl00$MiddleContent$hidRptName", link.attr("value")));
        		}
        		if(link.attr("name").equals("ctl00$MiddleContent$SummaryCtrl1$hidReload")) {
        			params.add(new BasicNameValuePair("ctl00$MiddleContent$SummaryCtrl1$hidReload", link.attr("value")));
        		}
    		}
    		
    		links = doc.select("input[type=checkbox]");
       		for (Element link : links) {
       			if(link.attr("id").equalsIgnoreCase("chkmailid0"))
       			{
       				params.add(new BasicNameValuePair("ctl00$MiddleContent$hidEmails", link.attr("value")+","));
       			}
       		}
    		
    		String txtToDt = new SimpleDateFormat("dd/MM/yyyy").format(Calendar.getInstance().getTime());
    		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    		Calendar c1 = Calendar.getInstance();
    		c1.add(Calendar.DATE, -5);
    		
    		System.out.println("from-->"+dateFormat.format(c1.getTime()));
    		System.out.println("from-->"+txtToDt);
    		
    		params.add(new BasicNameValuePair("ctl00$ScriptManager1", "ctl00$MiddleContent$up3|ctl00$MiddleContent$BtnReq"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$Funds1$selFunds$0", "on"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$Funds1$txtFundVal", "128,107,116,101,129,118,130,114,135,125,120,105,102,117,127,103,123,RMF,113,104,108"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$Funds1$txtSchVal", ""));
    		//params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtDate", dateFormat.format(c1.getTime())));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtDate", "09/01/2024"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$fromdatetodate1$txtToDt", txtToDt));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$rblfileformat", "3"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$rblfiletype", "Z"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$txtZipPwd", "87654321"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$filefrmt$txtconfirmzippwd", "87654321"));
    		params.add(new BasicNameValuePair("__ASYNCPOST", "true"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$BtnReq", "Submit"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$W1", "rdWithLoad"));
    		params.add(new BasicNameValuePair("ctl00$MiddleContent$selTrType", "ALL"));
    		
       		/*****************************End **********************************************/
       	    
    		httpclient = HttpClientBuilder.create() 
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		String urls = "https://mfs.kfintech.com/mfs/distributor/Requests/Req_InvestorMasterInfo.aspx";
       		httppost = new org.apache.http.client.methods.HttpPost(urls);
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded; charset=UTF-8");
       		httppost.setHeader("User-Agent", "Mozilla/5.0");
       		httppost.setHeader("Cookie", cookies);
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		response12 = httpclient.execute(httppost);
       		System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		BufferedReader in4 = new BufferedReader(new InputStreamReader(response12.getEntity().getContent()));
       		response = new StringBuilder();
       		while ((inputLine = in4.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in4.close();
       		html = response.toString();
       		
       		System.out.println(html);
     		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/cams-transaction")
	public String camsTransaction(HttpServletRequest request, HttpServletResponse response1) 
	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
		try 
		{       
			Document doc = Jsoup.connect("https://www.camsonline.com/Distributors/Service-Requests/Distributor-Mailback-Services/Request-Mailback").get();
			String elements = doc.html();
			System.out.println(elements);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	
	@RequestMapping(value="/amfitest")
   	public String amfitest(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{            
       		
       		String id = request.getParameter("id");
       		
       		List<NameValuePair> params = new ArrayList<NameValuePair>(2);
       		params.add(new BasicNameValuePair("ID", id));
       		
       		HttpClient httpclient = HttpClientBuilder.create() 
       			//.setRedirectStrategy(new LaxRedirectStrategy())
       	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       	    .build();
       		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://www.amfiindia.com/modules/FetchSchemeFromMFID?ID=20");
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
       		httppost.setHeader("X-Requested-With", "XMLHttpRequest");
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		HttpResponse response12 = httpclient.execute(httppost);
       	
       		HttpEntity entity = response12.getEntity();
       		Header encodingHeader = entity.getContentEncoding();
       		Charset encoding = encodingHeader == null ? StandardCharsets.UTF_8 : 
       		Charsets.toCharset(encodingHeader.getValue());
       		String json = EntityUtils.toString(entity, StandardCharsets.UTF_8);
       		//System.out.println(json);
       		JSONArray array = new JSONArray(json);  
       		System.out.println(array.length());
       		Random rand = new Random();
       		for(int i=0; i < array.length(); i++)   
       		{  
       			JSONObject object = array.getJSONObject(i);  
       			String schemename = object.getString("Text");  
       			schemename = schemename.replaceAll(" ", "_").toLowerCase();
       			String schemeno = object.getString("Value");
       			
           		params = new ArrayList<NameValuePair>(2);
           		params.add(new BasicNameValuePair("strMfID", id));
           		params.add(new BasicNameValuePair("strScID", object.getString("Value")));
           		params.add(new BasicNameValuePair("strScText", object.getString("Text")));
           		
           		RequestConfig config = RequestConfig.custom()
           			    .setConnectTimeout(50000)
           			    .setConnectionRequestTimeout(50000)
           			    .setSocketTimeout(50000)
           			    .build();
           		
           		CloseableHttpClient client = HttpClients.createDefault();
           		//httppost = new org.apache.http.client.methods.HttpPost("https://www.amfiindia.com/modules/SchemeDetails");
           		//httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
           		//httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 
           		

           		//response12 = httpclient.execute(httppost);
           		
           		int maxRetries = 3;
           		String responseString = "";
           		for (int attempt = 1; attempt <= maxRetries; attempt++) {
           		    try {
           		    	httppost = new org.apache.http.client.methods.HttpPost("https://www.amfiindia.com/modules/SchemeDetails");
                   		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
                   		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 
                   		httppost.setConfig(config);
           		        try (CloseableHttpResponse response = client.execute(httppost)) {
           		        	responseString = new BasicResponseHandler().handleResponse(response);
           		            break; // success
           		        }
           		    } catch (IOException e) {
           		        if (attempt == maxRetries) throw e; // fail after max retries
           		        Thread.sleep(1000 * attempt); // exponential backoff
           		    }
           		}
           		
           		
           		
           		System.out.println(responseString);
           		
           		Document doc = Jsoup.parse(responseString);
           		Elements links = doc.select("a");
           		String xlsLink = "";
           		Boolean flag = false;
           		for (Element link : links) {
           			if(FilenameUtils.isExtension(link.attr("href"),"xml")){
           				System.out.println(link.attr("href"));
           				xlsLink = link.attr("href");
           				flag = true;
           			}
           		}
           		//System.out.println("link-->"+xlsLink);
           		String schmeid = object.getString("Value");
           		if(flag)
           		{
           			int rand_int1 = rand.nextInt(1000);
	           		URL pdfUrl = new URL(xlsLink);
	                byte[] ba1 = new byte[1024];
	                int baLength;
	                try (FileOutputStream fos1 = new FileOutputStream("D:/Projects/ProjectTemplate/Project7/ROOT/src/main/resources/static/download/amfi_"+id+"_"+schmeid+".xml")) {
	                    URLConnection urlConn = pdfUrl.openConnection();
	                    System.out.println("The content type is: " + urlConn.getContentType());
	
	                    try {
	                        InputStream is1 = pdfUrl.openStream();
	                        while ((baLength = is1.read(ba1)) != -1) {
	                            fos1.write(ba1, 0, baLength);
	                        }
	                        fos1.flush();
	                        fos1.close();
	                        is1.close();
	
	
	                    } catch (ConnectException ce) {
	                        System.out.println("FAILED.\n[" + ce.getMessage() + "]\n");
	                    }
	                }
           		}

       		}  
       		
       		System.out.println("**************************************************************************");
       		System.out.println("****************Excuted successfully**************************************");
       		System.out.println("**************************************************************************");
       		//System.out.println(o.length());
       		

       		
       		//System.out.println("Coderr-->"+response12.getStatusLine().getStatusCode());
       		
       		//response12.getStatusLint
       	    /*String questionPath = "";
    		String setcookie = "";
    		Header[] headers = response12.getAllHeaders();
    	    for (Header header : headers) {
    	        //System.out.println("Key : " + header.getName()  + " ,Value : " + header.getValue());
    	        if(header.getName().equals("Location")) {
    	        	questionPath =  header.getValue();
    	        }
    	        if(header.getName().equals("Set-Cookie")) {
    	        	setcookie =  header.getValue();
    	        }
    	    }*/
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/amfitest_bluk")
   	public String amfitest_bluk(HttpServletRequest request, HttpServletResponse response1) 
   	{
       	try 
   		{            
       		HashMap<String, String> map = new HashMap<>();
       		map.put("62","360 ONE Mutual Fund");
       		map.put("3","Aditya Birla Sun Life Mutual Fund");
       		map.put("80","Angel One Mutual Fund");
       		map.put("53","Axis Mutual Fund");
       		map.put("75","Bajaj Finserv Mutual Fund");
       		map.put("48","Bandhan Mutual Fund");
       		map.put("46","Bank of India Mutual Fund");
       		map.put("4","Baroda BNP Paribas Mutual Fund");
       		map.put("32","Canara Robeco Mutual Fund");
       		map.put("27","Franklin Templeton Mutual Fund");
       		map.put("63","Groww Mutual Fund");
       		map.put("9","HDFC Mutual Fund");
       		map.put("76","Helios Mutual Fund");
       		map.put("37","HSBC Mutual Fund");
       		map.put("20","ICICI Prudential Mutual Fund");
       		map.put("42","Invesco Mutual Fund");
       		map.put("70","ITI Mutual Fund");
       		map.put("16","JM Financial Mutual Fund");
       		map.put("17","Kotak Mahindra Mutual Fund");
       		map.put("18","LIC Mutual Fund");
       		map.put("69","Mahindra Manulife Mutual Fund");
       		map.put("45","Mirae Asset Mutual Fund");
       		map.put("55","Motilal Oswal Mutual Fund");
       		map.put("54","Navi Mutual Fund");
       		map.put("21","Nippon India Mutual Fund");
       		map.put("73","NJ Mutual Fund");
       		map.put("78","Old Bridge Mutual Fund");
       		map.put("58","PGIM India Mutual Fund");
       		map.put("64","PPFAS Mutual Fund");
       		map.put("13","quant Mutual Fund");
       		map.put("41","Quantum Mutual Fund");
       		map.put("74","Samco Mutual Fund");
       		map.put("22","SBI Mutual Fund");
       		map.put("67","Shriram Mutual Fund");
       		map.put("33","Sundaram Mutual Fund");
       		map.put("25","Tata Mutual Fund");
       		map.put("26","Taurus Mutual Fund");
       		map.put("72","Trust Mutual Fund");
       		map.put("79","Unifi Mutual Fund");
       		map.put("61","Union Mutual Fund");
       		map.put("28","UTI Mutual Fund");
       		map.put("71","WhiteOak Capital Mutual Fund");
       		map.put("77","Zerodha Mutual Fund");
       		map.put("6","DSP Mutual Fund");
       		map.put("47","Edelweiss Mutual Fund");

       		for (Map.Entry<String, String> entry : map.entrySet()) 
       		{
       			System.out.println(entry.getKey() + ": " + entry.getValue());
       			
           		String id = entry.getKey();
           		
           		List<NameValuePair> params = new ArrayList<NameValuePair>(2);
           		params.add(new BasicNameValuePair("ID", id));
           		
           		HttpClient httpclient = HttpClientBuilder.create() 
           			//.setRedirectStrategy(new LaxRedirectStrategy())
           	    .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
           	    .build();
           		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://www.amfiindia.com/modules/FetchSchemeFromMFID?ID=20");
           		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
           		httppost.setHeader("X-Requested-With", "XMLHttpRequest");
           		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

           		HttpResponse response12 = httpclient.execute(httppost);
           	
           		HttpEntity entity = response12.getEntity();
           		Header encodingHeader = entity.getContentEncoding();
           		Charset encoding = encodingHeader == null ? StandardCharsets.UTF_8 : 
           		Charsets.toCharset(encodingHeader.getValue());
           		String json = EntityUtils.toString(entity, StandardCharsets.UTF_8);
           		//System.out.println(json);
           		JSONArray array = new JSONArray(json);  
           		System.out.println(array.length());
           		Random rand = new Random();
           		for(int i=0; i < array.length(); i++)   
           		{  
           			JSONObject object = array.getJSONObject(i);  
           			String schemename = object.getString("Text");  
           			schemename = schemename.replaceAll(" ", "_").toLowerCase();
           			String schemeno = object.getString("Value");
           			
               		params = new ArrayList<NameValuePair>(2);
               		params.add(new BasicNameValuePair("strMfID", id));
               		params.add(new BasicNameValuePair("strScID", object.getString("Value")));
               		params.add(new BasicNameValuePair("strScText", object.getString("Text")));
               		
               		RequestConfig config = RequestConfig.custom()
               			    .setConnectTimeout(50000)
               			    .setConnectionRequestTimeout(50000)
               			    .setSocketTimeout(50000)
               			    .build();
               		
               		CloseableHttpClient client = HttpClients.createDefault();
               		//httppost = new org.apache.http.client.methods.HttpPost("https://www.amfiindia.com/modules/SchemeDetails");
               		//httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
               		//httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 
               		

               		//response12 = httpclient.execute(httppost);
               		
               		int maxRetries = 3;
               		String responseString = "";
               		for (int attempt = 1; attempt <= maxRetries; attempt++) {
               		    try {
               		    	httppost = new org.apache.http.client.methods.HttpPost("https://www.amfiindia.com/modules/SchemeDetails");
                       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
                       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 
                       		httppost.setConfig(config);
               		        try (CloseableHttpResponse response = client.execute(httppost)) {
               		        	responseString = new BasicResponseHandler().handleResponse(response);
               		            break; // success
               		        }
               		    } catch (IOException e) {
               		        if (attempt == maxRetries) throw e; // fail after max retries
               		        Thread.sleep(1000 * attempt); // exponential backoff
               		    }
               		}
               		
               		
               		
               		System.out.println(responseString);
               		
               		Document doc = Jsoup.parse(responseString);
               		Elements links = doc.select("a");
               		String xlsLink = "";
               		Boolean flag = false;
               		for (Element link : links) {
               			if(FilenameUtils.isExtension(link.attr("href"),"xml")){
               				System.out.println(link.attr("href"));
               				xlsLink = link.attr("href");
               				flag = true;
               			}
               		}
               		//System.out.println("link-->"+xlsLink);
               		String schmeid = object.getString("Value");
               		if(flag)
               		{
               			int rand_int1 = rand.nextInt(1000);
    	           		URL pdfUrl = new URL(xlsLink);
    	                byte[] ba1 = new byte[1024];
    	                int baLength;
    	                
    	                String dirPath = "D:/Projects/ProjectTemplate/Project7/ROOT/src/main/resources/static/download/"+entry.getValue();
    	                File directory = new File(dirPath);
    	                if (!directory.exists()){
    	                    directory.mkdir();
    	                }
    	                
    	                try (FileOutputStream fos1 = new FileOutputStream("D:/Projects/ProjectTemplate/Project7/ROOT/src/main/resources/static/download/"+entry.getValue()+"/amfi_"+id+"_"+schmeid+".xml")) {
    	                    URLConnection urlConn = pdfUrl.openConnection();
    	                    System.out.println("The content type is: " + urlConn.getContentType());
    	
    	                    try {
    	                        InputStream is1 = pdfUrl.openStream();
    	                        while ((baLength = is1.read(ba1)) != -1) {
    	                            fos1.write(ba1, 0, baLength);
    	                        }
    	                        fos1.flush();
    	                        fos1.close();
    	                        is1.close();
    	
    	
    	                    } catch (ConnectException ce) {
    	                        System.out.println("FAILED.\n[" + ce.getMessage() + "]\n");
    	                    }
    	                }
               		}

           		}  
           		
           		System.out.println("**************************************************************************");
           		System.out.println("****************Excuted successfully**************************************");
           		System.out.println("**************************************************************************");
           		//System.out.println(o.length());
       		}
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/amfitest_folder")
   	public String amfitest_folder(HttpServletRequest request, HttpServletResponse response1) 
   	{
       	try 
   		{            
       		HashMap<String, String> map = new HashMap<>();
       		map.put("62","360 ONE Mutual Fund");
       		map.put("3","Aditya Birla Sun Life Mutual Fund");
       		map.put("80","Angel One Mutual Fund");
       		map.put("53","Axis Mutual Fund");
       		map.put("75","Bajaj Finserv Mutual Fund");
       		map.put("48","Bandhan Mutual Fund");
       		map.put("46","Bank of India Mutual Fund");
       		map.put("4","Baroda BNP Paribas Mutual Fund");
       		map.put("32","Canara Robeco Mutual Fund");
       		map.put("27","Franklin Templeton Mutual Fund");
       		map.put("63","Groww Mutual Fund");
       		map.put("9","HDFC Mutual Fund");
       		map.put("76","Helios Mutual Fund");
       		map.put("37","HSBC Mutual Fund");
       		map.put("20","ICICI Prudential Mutual Fund");
       		map.put("42","Invesco Mutual Fund");
       		map.put("70","ITI Mutual Fund");
       		map.put("16","JM Financial Mutual Fund");
       		map.put("17","Kotak Mahindra Mutual Fund");
       		map.put("18","LIC Mutual Fund");
       		map.put("69","Mahindra Manulife Mutual Fund");
       		map.put("45","Mirae Asset Mutual Fund");
       		map.put("55","Motilal Oswal Mutual Fund");
       		map.put("54","Navi Mutual Fund");
       		map.put("21","Nippon India Mutual Fund");
       		map.put("73","NJ Mutual Fund");
       		map.put("78","Old Bridge Mutual Fund");
       		map.put("58","PGIM India Mutual Fund");
       		map.put("64","PPFAS Mutual Fund");
       		map.put("13","quant Mutual Fund");
       		map.put("41","Quantum Mutual Fund");
       		map.put("74","Samco Mutual Fund");
       		map.put("22","SBI Mutual Fund");
       		map.put("67","Shriram Mutual Fund");
       		map.put("33","Sundaram Mutual Fund");
       		map.put("25","Tata Mutual Fund");
       		map.put("26","Taurus Mutual Fund");
       		map.put("72","Trust Mutual Fund");
       		map.put("79","Unifi Mutual Fund");
       		map.put("61","Union Mutual Fund");
       		map.put("28","UTI Mutual Fund");
       		map.put("71","WhiteOak Capital Mutual Fund");
       		map.put("77","Zerodha Mutual Fund");

       		for (Map.Entry<String, String> entry : map.entrySet()) 
       		{
	       		 String dirPath = "D:/Projects/ProjectTemplate/Project7/ROOT/src/main/resources/static/download/"+entry.getValue();
	             File directory = new File(dirPath);
	             if (!directory.exists()){
	                 directory.mkdir();
	             }
       		}
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/kfin-details")
   	public String kfintechDetails(HttpServletRequest request, HttpServletResponse response1) 
   	{
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{       
       		/********* Home page Start ********************/
       		String url = "https://mfs.kfintech.com/investor/General/ConsolidatedAccountStatement";
       		URL obj = new URL(url);
       		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
       		// optional request header
       		con.setRequestProperty("User-Agent", "Mozilla/5.0");
       		int responseCode = con.getResponseCode();
       		//System.out.println("Response code: " + responseCode);
       		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
       		String inputLine;
       		StringBuilder response = new StringBuilder();
       		while ((inputLine = in.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in.close();
       		String html = response.toString();
       		/********* Home page End ********************/
       		
       		System.out.println("html-->"+html);
       		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	
	@RequestMapping("/bsestarmf")
	public String bsestarmf(HttpServletRequest request, HttpServletResponse response) 
	{
		request.setAttribute("page", "contactus");
		request.setAttribute("jsp", "../common/bse-star.jsp");
		return "layout/layout";
	}
	
	@RequestMapping(value="/bsestarmfApi")
   	public String bsestarmfApi(HttpServletRequest request, HttpServletResponse response1) throws IOException 
   	{
		PrintWriter writer = response1.getWriter();
		response1.setContentType("text/Html");
		Gson gson = new Gson();
		HashMap<String,String> map=new HashMap<String,String>();//Creating HashMap    
       	try 
   		{       
       		
       		/********* Home page Start ********************/
       		String url = "https://bsestarmf.in/index.aspx";
       		URL obj = new URL(url);
       		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
       		// optional request header
       		con.setRequestProperty("User-Agent", "Mozilla/5.0");
       		int responseCode = con.getResponseCode();
       		//System.out.println("Response code: " + responseCode);
       		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
       		String inputLine;
       		StringBuilder response = new StringBuilder();
       		while ((inputLine = in.readLine()) != null) {
       			response.append(inputLine);
       		}
       		in.close();
       		String html = response.toString();
       		//System.out.println(html);
       		
       		String html2 = "";
       		Document doc = Jsoup.parse(html);
       		Elements links = doc.select("input[type=hidden]");
       		List<NameValuePair> params = new ArrayList<NameValuePair>(2);
       		for (Element link : links) {
       			//params.add(new BasicNameValuePair(link.attr("name"), link.attr("value")));
       			html2 += "<input type='hidden' name='"+link.attr("name")+"' value='"+link.attr("value")+"'/>";
       		}
       		html2 += "<input type='hidden' name='txtUserId' value='1466401'/>";
       		html2 += "<input type='hidden' name='txtMemberId' value='14664'/>";
       		html2 += "<input type='hidden' name='txtPassword' value='Mohan@58'/>";
       		html2 += "<input type='hidden' name='btnLogin' value='Log-in'/>";
       		html2 += "<input type='hidden' name='txtMobileNo' value=''/>";
       		html2 += "<input type='hidden' name='txtOTP' value=''/>";
       		//params.add(new BasicNameValuePair("txtUserId", "1466401"));
       		//params.add(new BasicNameValuePair("txtMemberId", "14664"));
       		//params.add(new BasicNameValuePair("txtPassword", "Mohan@58"));
       		//params.add(new BasicNameValuePair("btnLogin", "Log-in"));
       		//params.add(new BasicNameValuePair("txtMobileNo", ""));
       		//params.add(new BasicNameValuePair("txtOTP", ""));
       		
       		
       		String targetUrl = "https://bsestarmf.in/index.aspx";
       		
       		String html1 = "<html><body>";
       		html1 += "<form id='bseid' method='POST' action='" + targetUrl + "' target='_blank' onload='document.forms[0].submit()'>";
       		html1 += html2;
       		//html1 += "<input type='submit' name='btnLogin' value='Log-in' onclick='javascript:WebForm_DoPostBackWithOptions(new WebForm_PostBackOptions(&quot;btnLogin&quot;, &quot;&quot;, true, &quot;&quot;, &quot;&quot;, false, false))' id='btnLogin' class='glbBtnQ'>";
       		html1 += "</form></body></html>";

       		
       		/*HttpClient httpclient = HttpClientBuilder.create() 
       		.setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
       		.build();
       		org.apache.http.client.methods.HttpPost httppost = new org.apache.http.client.methods.HttpPost("https://bsestarmf.in/index.aspx");
       		httppost.setHeader("Content-type", "application/x-www-form-urlencoded");
       		httppost.setEntity(new UrlEncodedFormEntity(params, "UTF-8")); 

       		HttpResponse response12 = httpclient.execute(httppost);
       		response1.sendRedirect("https://bsestarmf.in/index.aspx");*/
       		//System.out.println("Code-->"+response12.getStatusLine().getStatusCode());
       		//html = EntityUtils.toString(response12.getEntity(), "UTF-8");
       		//System.out.println(html);
       		
       		/*doc = Jsoup.parse(html);
       		String stringHtml = "";
       		Element mainDiv = doc.getElementById("divOTP");
       		if (mainDiv != null) {
       			stringHtml =  mainDiv.outerHtml();
            }*/
       		
       		writer.print(html1);
	 	    writer.close();
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	@RequestMapping(value="/camsonlinenew25")
   	public String camsonlinenew25(HttpServletRequest request, HttpServletResponse response1) throws IOException 
   	{
		try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
            );
            Page page = browser.newPage();

            // Step 1: Navigate to the page
            page.navigate("https://www.camsonline.com/Distributors/Service-Requests/Distributor-Mailback-Services/Request-Mailback");


            // Step 2: Fill in the Email field (by ID or formControlName)
            page.waitForSelector("input[formcontrolname='email']");
            page.fill("input[formcontrolname='email']", "idealmfd4u@gmail.com");

            // Step 3: Click the Submit button
            page.click("input.check-now-btn");

            // Step 4: Wait for confirmation or next page/section
            // Use a unique selector that appears AFTER submission
            page.waitForSelector("div.success-message, div.report-section, div.download-link", 
                new Page.WaitForSelectorOptions().setTimeout(10000));

            System.out.println("Form submitted and next page or section loaded!");

            browser.close();
        }
		return "layout/layout";
   	}
	
	
	@RequestMapping(value="/amfitest_bluk_new")
   	public String amfitest_bluk_new(HttpServletRequest request, HttpServletResponse response1) 
   	{
       	try 
   		{            
       		HashMap<String, String> map = new HashMap<>();
       		map.put("62","360 ONE Mutual Fund");
       		map.put("3","Aditya Birla Sun Life Mutual Fund");
       		map.put("80","Angel One Mutual Fund");
       		map.put("53","Axis Mutual Fund");
       		map.put("75","Bajaj Finserv Mutual Fund");
       		map.put("48","Bandhan Mutual Fund");
       		map.put("46","Bank of India Mutual Fund");
       		map.put("4","Baroda BNP Paribas Mutual Fund");
       		map.put("32","Canara Robeco Mutual Fund");
       		map.put("27","Franklin Templeton Mutual Fund");
       		map.put("63","Groww Mutual Fund");
       		map.put("9","HDFC Mutual Fund");
       		map.put("76","Helios Mutual Fund");
       		map.put("37","HSBC Mutual Fund");
       		map.put("20","ICICI Prudential Mutual Fund");
       		map.put("42","Invesco Mutual Fund");
       		map.put("70","ITI Mutual Fund");
       		map.put("16","JM Financial Mutual Fund");
       		map.put("17","Kotak Mahindra Mutual Fund");
       		map.put("18","LIC Mutual Fund");
       		map.put("69","Mahindra Manulife Mutual Fund");
       		map.put("45","Mirae Asset Mutual Fund");
       		map.put("55","Motilal Oswal Mutual Fund");
       		map.put("54","Navi Mutual Fund");
       		map.put("21","Nippon India Mutual Fund");
       		map.put("73","NJ Mutual Fund");
       		map.put("78","Old Bridge Mutual Fund");
       		map.put("58","PGIM India Mutual Fund");
       		map.put("64","PPFAS Mutual Fund");
       		map.put("13","quant Mutual Fund");
       		map.put("41","Quantum Mutual Fund");
       		map.put("74","Samco Mutual Fund");
       		map.put("22","SBI Mutual Fund");
       		map.put("67","Shriram Mutual Fund");
       		map.put("33","Sundaram Mutual Fund");
       		map.put("25","Tata Mutual Fund");
       		map.put("26","Taurus Mutual Fund");
       		map.put("72","Trust Mutual Fund");
       		map.put("79","Unifi Mutual Fund");
       		map.put("61","Union Mutual Fund");
       		map.put("28","UTI Mutual Fund");
       		map.put("71","WhiteOak Capital Mutual Fund");
       		map.put("77","Zerodha Mutual Fund");
       		map.put("6","DSP Mutual Fund");
       		map.put("47","Edelweiss Mutual Fund");

       		for (Map.Entry<String, String> entry : map.entrySet()) 
       		{
       			System.out.println(entry.getKey() + ": " + entry.getValue());
       			
           		String id = entry.getKey();
           	
           		String url = "https://www.amfiindia.com/api/populate-scheme?MF_ID="+id;
           		HttpClient httpclient = HttpClientBuilder.create()
                        .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
                        .build();
                HttpGet httpget = new HttpGet(url);
                httpget.setHeader("Content-type", "application/x-www-form-urlencoded");
                httpget.setHeader("X-Requested-With", "XMLHttpRequest");
                HttpResponse response = httpclient.execute(httpget);
                HttpEntity entity = response.getEntity();
                String json = EntityUtils.toString(entity, StandardCharsets.UTF_8);
                //System.out.println(json);
                Random rand = new Random();
                
                Gson gson = new Gson();
                Type listType = new TypeToken<List<SchemeResponse>>() {}.getType();
                List<SchemeResponse> schemes = gson.fromJson(json, listType);
                
                RequestConfig config = RequestConfig.custom()
           			    .setConnectTimeout(150000)
           			    .setConnectionRequestTimeout(150000)
           			    .setSocketTimeout(150000)
           			    .build();
                
                for (SchemeResponse s : schemes) {
                    //System.out.println(s.getScheme_name());
                    //System.out.println(s.getScheme_id());
                    
                    String url1 = "https://www.amfiindia.com/api/schemes/"+s.getScheme_id()+"/documents";
               		HttpClient httpclient1 = HttpClientBuilder.create()
                            .setDefaultRequestConfig(RequestConfig.custom().setCookieSpec(CookieSpecs.STANDARD).build())
                            .build();
                    HttpGet httpget1 = new HttpGet(url1);
                    httpget1.setHeader("Content-type", "application/x-www-form-urlencoded");
                    httpget1.setHeader("X-Requested-With", "XMLHttpRequest");
                    httpget1.setConfig(config);
                    
                    HttpResponse response3 = null;
                    int retries = 3;
                    for (int i = 0; i < retries; i++) {
                        try {
                        	response3 = httpclient1.execute(httpget1);
                        	break;
                        } catch (SocketTimeoutException e) {
                            if (i == retries - 1) throw e;
                            System.out.println("Timeout, retrying " + (i+1) + "...");
                            Thread.sleep(2000);
                        }
                    }
                    HttpEntity entity1 = response3.getEntity();
                    String json1 = EntityUtils.toString(entity1, StandardCharsets.UTF_8);
                    //System.out.println(json1);
                    
                    gson = new Gson();
                    if (json1 != null && (json1.trim().startsWith("{") || json1.trim().startsWith("["))) {
                        try {
                        	XMLReponse root = gson.fromJson(json1, XMLReponse.class);
                            for (DataResponse d : root.getData()) {
                                System.out.println("SchemeId: " + d.getSchemeId());
                                System.out.println("Info PDF: " + d.getSummaryXmlUrl());
                                System.out.println("**********************************");
                                
                                if (d.getSummaryXmlUrl() != null) {
                                	//System.out.println(d.getSummaryXmlUrl());

                                	int rand_int1 = rand.nextInt(1000);
                	           		URL pdfUrl = new URL(d.getSummaryXmlUrl());
                	                byte[] ba1 = new byte[1024];
                	                int baLength;
                	                
                	                String dirPath = "D:/Projects/ProjectTemplate/Project7/ROOT/src/main/resources/static/download/"+entry.getValue();
                	                File directory = new File(dirPath);
                	                if (!directory.exists()){
                	                    directory.mkdir();
                	                }
                	                
                	                try (FileOutputStream fos1 = new FileOutputStream("D:/Projects/ProjectTemplate/Project7/ROOT/src/main/resources/static/download/"+entry.getValue()+"/amfi_"+id+"_"+d.getSchemeId()+".xml")) {
                	                    URLConnection urlConn = pdfUrl.openConnection();
                	                    System.out.println("The content type is: " + urlConn.getContentType());
                	
                	                    try {
                	                        InputStream is1 = pdfUrl.openStream();
                	                        while ((baLength = is1.read(ba1)) != -1) {
                	                            fos1.write(ba1, 0, baLength);
                	                        }
                	                        fos1.flush();
                	                        fos1.close();
                	                        is1.close();
                	
                	
                	                    } catch (ConnectException ce) {
                	                        System.out.println("FAILED.\n[" + ce.getMessage() + "]\n");
                	                    }
                	                }
                                	
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Skipping invalid JSON (parse error): " + e.getMessage());
                        }
                    } else {
                        System.out.println("Skipping invalid JSON (not object/array): " + json1);
                    }

                }

           		System.out.println("**************************************************************************");
           		System.out.println("****************Excuted successfully**************************************");
           		System.out.println("**************************************************************************");
           		//System.out.println(o.length());
       		}
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	
	
	/***********test**************/
	
	// ================= TRUST-ALL HTTP CLIENT =================
    private CloseableHttpClient getUnsafeHttpClient() throws Exception {

        SSLContext sslContext = SSLContexts.custom()
                .loadTrustMaterial(null, (X509Certificate[] chain, String authType) -> true)
                .build();

        SSLConnectionSocketFactory socketFactory =
                new SSLConnectionSocketFactory(
                        sslContext,
                        NoopHostnameVerifier.INSTANCE);

        return HttpClients.custom()
                .setSSLSocketFactory(socketFactory)
                .build();
    }

    // ================= MAIN API =================
    @RequestMapping(value = "/amfitest_bluk_new1")
    public String amfitest_bluk_new1(HttpServletRequest request, HttpServletResponse response1) {

        try {

            HashMap<String, String> map = new HashMap<>();
            map.put("62", "360 ONE Mutual Fund");
            map.put("3", "Aditya Birla Sun Life Mutual Fund");
            map.put("6", "DSP Mutual Fund");
            map.put("47", "Edelweiss Mutual Fund");

            Gson gson = new Gson();

            for (Map.Entry<String, String> entry : map.entrySet()) {

                String id = entry.getKey();
                String baseDir =
                        "D:/Projects/ProjectTemplate/Project7/ROOT/src/main/resources/static/download/"
                                + entry.getValue();

                new File(baseDir).mkdirs();

                // ---------- STEP 1 : GET SCHEME LIST ----------
                String url = "https://www.amfiindia.com/api/populate-scheme?MF_ID=" + id;

                CloseableHttpClient client = getUnsafeHttpClient();
                HttpGet get = new HttpGet(url);
                get.setHeader("User-Agent", "Mozilla/5.0");
                get.setHeader("X-Requested-With", "XMLHttpRequest");

                HttpResponse res = client.execute(get);
                String json = EntityUtils.toString(res.getEntity(), StandardCharsets.UTF_8);

                Type listType = new TypeToken<List<SchemeResponse>>() {}.getType();
                List<SchemeResponse> schemes = gson.fromJson(json, listType);

                // ---------- STEP 2 : LOOP SCHEMES ----------
                for (SchemeResponse s : schemes) {

                    String docUrl =
                            "https://www.amfiindia.com/api/schemes/"
                                    + s.getScheme_id() + "/documents";

                    CloseableHttpClient client2 = getUnsafeHttpClient();
                    HttpGet get2 = new HttpGet(docUrl);
                    get2.setHeader("User-Agent", "Mozilla/5.0");
                    get2.setHeader("X-Requested-With", "XMLHttpRequest");

                    RequestConfig cfg = RequestConfig.custom()
                            .setConnectTimeout(15000)
                            .setSocketTimeout(15000)
                            .setCookieSpec(CookieSpecs.STANDARD)
                            .build();
                    get2.setConfig(cfg);

                    HttpResponse res2 = client2.execute(get2);
                    String json2 = EntityUtils.toString(res2.getEntity(), StandardCharsets.UTF_8);

                    XMLReponse root = gson.fromJson(json2, XMLReponse.class);
                    if (root == null || root.getData() == null) continue;

                    // ---------- STEP 3 : DOWNLOAD XML ----------
                    for (DataResponse d : root.getData()) {

                        if (d.getSummaryXmlUrl() == null) continue;

                        downloadXml(
                                d.getSummaryXmlUrl(),
                                baseDir + "/amfi_" + id + "_" + d.getSchemeId() + ".xml"
                        );
                    }
                }

                System.out.println("Completed MF ID : " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "layout/layout";
    }

    // ================= XML DOWNLOAD =================
    private void downloadXml(String urlStr, String filePath) {

        try {
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "Mozilla/5.0");
            conn.setRequestProperty("Accept", "*/*");
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);

            int status = conn.getResponseCode();
            if (status != HttpURLConnection.HTTP_OK) {
                System.out.println("Skipping XML (HTTP " + status + "): " + urlStr);
                return;
            }

            try (InputStream is = conn.getInputStream();
                 FileOutputStream fos = new FileOutputStream(filePath)) {

                byte[] buffer = new byte[4096];
                int len;
                while ((len = is.read(buffer)) != -1) {
                    fos.write(buffer, 0, len);
                }
            }

        } catch (Exception e) {
            System.out.println("Download failed: " + urlStr + " -> " + e.getMessage());
        }
    }

	
	
	@RequestMapping(value="/kfintech-react")
   	public String kfintech_react(HttpServletRequest request, HttpServletResponse response1) 
   	{
       	try 
   		{            
       		WebDriverManager.chromedriver().setup();
       		
       		ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");         // Run without UI
            options.addArguments("--disable-gpu");      // Optional: For Windows
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            
            WebDriver driver = new ChromeDriver(options);

            driver.get("https://dss.kfintech.com/dssweb/");
            System.out.println("Title: " + driver.getTitle());
            
            // wait until any canvas is visible
            WebDriverWait wait = new WebDriverWait(driver, 10);
            WebElement canvas = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("canvas"))
            );
            
            Thread.sleep(500);
            
            // try to extract via toDataURL()
            JavascriptExecutor js = (JavascriptExecutor) driver;
            String base64 = (String) js.executeScript(
                "var c=document.querySelector('canvas');" +
                "if(!c) return null;" +
                "try { return c.toDataURL('image/png').substring(22); } catch(e){ return null; }"
            );

            System.out.println("base64--->"+base64);
            
            byte[] imageBytes = Base64.getDecoder().decode(base64);
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(imageBytes));
            
            ITesseract tesseract = new Tesseract();
            tesseract.setDatapath("D:/testdata");  // path where eng.traineddata is
            tesseract.setLanguage("eng");
            
            String result = tesseract.doOCR(image);
            System.out.println("Extracted Text: " + result.trim());

            
            
            driver.quit();
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	
	@RequestMapping(value="/kfintech-react1")
   	public String kfintech_react1(HttpServletRequest request, HttpServletResponse response1) 
   	{
       	try 
   		{            
       		String url = "https://dss.kfintech.com/dssweb/";
            String usernameValue = "REAlth3574";   // replace with your username
            String passwordValue = "reach@5369";    // replace with your password
            String tesseractDataPath = "D:/testdata"; // path containing tessdata

            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");            // use new headless mode if available
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            // If canvas rendering breaks in headless, optionally remove headless while debugging.

            WebDriver driver = new ChromeDriver(options);
            WebDriverWait wait = new WebDriverWait(driver, 15);

            try {
                driver.get(url);
                System.out.println("Title: " + driver.getTitle());

                // wait for canvas to appear (or change selector to a more specific one)
                WebElement canvas = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("canvas")));
                Thread.sleep(300); // allow some rendering time

                // 1) Try to get base64 via toDataURL()
                String base64 = null;
                try {
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    Object res = js.executeScript(
                        "var c = document.querySelector('canvas');" +
                        "if(!c) return null;" +
                        "try { return c.toDataURL('image/png').substring(c.toDataURL('image/png').indexOf(',')+1); } catch(e) { return null; }"
                    );
                    if (res != null) base64 = res.toString();
                } catch (JavascriptException je) {
                    // toDataURL() may throw if canvas is tainted (cross-origin)
                    base64 = null;
                }

                BufferedImage captchaImage = null;

                // If toDataURL returned a value -> decode it
                if (base64 != null && !base64.isEmpty()) {
                    System.out.println("Got base64 from toDataURL()");
                    byte[] imageBytes = Base64.getDecoder().decode(base64);
                    try (InputStream in = new ByteArrayInputStream(imageBytes)) {
                        captchaImage = ImageIO.read(in);
                    }
                } else {
                    // Fallback: use element screenshot (works even if canvas is tainted)
                    System.out.println("toDataURL() failed or returned null — falling back to element screenshot.");
                    // Selenium 4: WebElement has getScreenshotAs
                    byte[] imageBytes = canvas.getScreenshotAs(OutputType.BYTES);
                    try (InputStream in = new ByteArrayInputStream(imageBytes)) {
                        captchaImage = ImageIO.read(in);
                    }
                }

                if (captchaImage == null) {
                    throw new RuntimeException("Failed to obtain captcha image (both toDataURL and element screenshot failed).");
                }

                // (Optional) Save the image locally for debugging
                File outFile = new File("captcha_debug.png");
                ImageIO.write(captchaImage, "png", outFile);
                System.out.println("Saved captcha to " + outFile.getAbsolutePath());

                // OCR with Tesseract (Tess4J)
                ITesseract tesseract = new Tesseract();
                tesseract.setDatapath(tesseractDataPath);
                tesseract.setLanguage("eng");
                // Tesseract tuning - try PSM 7 (single text line) - adjust if needed
                tesseract.setTessVariable("user_defined_dpi", "300");
                tesseract.setPageSegMode(7);

                String ocrResult;
                try {
                    ocrResult = tesseract.doOCR(captchaImage).trim();
                } catch (TesseractException te) {
                    throw new RuntimeException("Tesseract OCR failed: " + te.getMessage(), te);
                }

                System.out.println("Raw OCR result: \"" + ocrResult + "\"");

                // Simple cleaning heuristics (adjust to your captcha format)
                String cleaned = ocrResult.replaceAll("[^A-Za-z0-9]", ""); // keep alphanumerics only
                cleaned = cleaned.trim();
                System.out.println("Cleaned OCR: \"" + cleaned + "\"");

                // Now fill the form and submit
                // adjust selectors to the actual form fields on the page
                WebElement userField = wait.until(ExpectedConditions.elementToBeClickable(By.name("userName")));
                WebElement passField = wait.until(ExpectedConditions.elementToBeClickable(By.name("password")));
                // captcha selector might be name="captcha" or an input near the canvas. Adjust if necessary.
                WebElement captchaField = wait.until(ExpectedConditions.elementToBeClickable(By.name("captcha")));

                userField.clear();
                userField.sendKeys(usernameValue);
                passField.clear();
                passField.sendKeys(passwordValue);
                captchaField.clear();
                captchaField.sendKeys(cleaned);

                // submit button: change selector if needed
                // try a button[type=submit] or a specific id
                try {
                    WebElement submitBtn = driver.findElement(By.cssSelector("button[type='submit'], input[type='submit']"));
                    submitBtn.click();
                } catch (NoSuchElementException nse) {
                    // fallback: submit the form via JS if button not found
                    ((JavascriptExecutor) driver).executeScript(
                        "var f = document.querySelector('form'); if(f) f.submit();"
                    );
                }

                // Wait for next page / login result
                Thread.sleep(2000);
                System.out.println("After submit - current URL: " + driver.getCurrentUrl());
                System.out.println("Page title: " + driver.getTitle());

            } finally {
                driver.quit();
            }
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
	
	
	@RequestMapping(value="/karvy_new_version")
   	public String karvy_new_version(HttpServletRequest request, HttpServletResponse response1) 
   	{
		Gson gson = new Gson();
       	try 
   		{            

       		//step1
       		String url = "https://dss.kfintech.com/TaskmfCommonAPI/TaskmfCommonAPI/Security/token";
       		CloseableHttpClient client = getUnsafeHttpClient();
       		org.apache.http.client.methods.HttpPost post = new org.apache.http.client.methods.HttpPost(url);
       		post.setHeader("User-Agent", "Mozilla/5.0");
       		post.setHeader("X-Requested-With", "XMLHttpRequest");
       		HttpResponse res = client.execute(post);
       		String json = EntityUtils.toString(res.getEntity(), StandardCharsets.UTF_8);
       		
       		
       		url = "https://dss.kfintech.com/dssapisoa/GetGeneric";
       		client = getUnsafeHttpClient();
       		post = new org.apache.http.client.methods.HttpPost(url);
       		post.setHeader("User-Agent", "Mozilla/5.0");
       		post.setHeader("X-Requested-With", "XMLHttpRequest");
       		post.setHeader("Content-Type", "application/json");
       		post.setHeader("Authorization", "Bearer " + json);
       		String jsonBody = "{"
       		        + "\"fund\":\"117\","
       		        + "\"actionName\":\"Get_Refno\","
       		        + "\"pageId\":\"109\","
       		        + "\"fundspecific\":\"0\""
       		        + "}";
       		post.setEntity(new StringEntity(jsonBody, StandardCharsets.UTF_8));
       		res = client.execute(post);
       		json = EntityUtils.toString(res.getEntity(), StandardCharsets.UTF_8);
       		System.out.println(json);
       		
       		ObjectMapper mapper = new ObjectMapper();
       		JsonNode root = mapper.readTree(json);
       		String refNo = root.path("data").get(0).path("RefNo").toString();
       		System.out.println(refNo);
       		
       		
       		//step2
       		url = "https://dss.kfintech.com/TaskmfCommonAPI/TaskmfCommonAPI/Security/token";
       		client = getUnsafeHttpClient();
       		post = new org.apache.http.client.methods.HttpPost(url);
       		post.setHeader("User-Agent", "Mozilla/5.0");
       		post.setHeader("X-Requested-With", "XMLHttpRequest");
       		res = client.execute(post);
       		json = EntityUtils.toString(res.getEntity(), StandardCharsets.UTF_8);
       		
       		
       		url = "https://dss.kfintech.com/dssapisoa/GetGeneric";
       		client = getUnsafeHttpClient();
       		post = new org.apache.http.client.methods.HttpPost(url);
       		post.setHeader("User-Agent", "Mozilla/5.0");
       		post.setHeader("X-Requested-With", "XMLHttpRequest");
       		post.setHeader("Content-Type", "application/json");
       		post.setHeader("Authorization", "Bearer " + json);
       		jsonBody = "{"
       		        + "\"fund\":\"117\","
       		        + "\"actionName\":\"Insert_Acst\","
       		        + "\"pageId\":\"110\","
       		        + "\"fundspecific\":\"117\","
       		        + "\"accountNumber\":\"77753711475\","
       		        + "\"Scheme\":\"EB\","
       		        + "\"Plan\":\"RG\","
       		        + "\"opt\":\"G\","
       		        + "\"distUid\":\"MILAN1751511\","
       		        + "\"fromDate\":\"04/01/2025\","
       		        + "\"toDate\":\"02/17/2026\","
       		        + "\"fdt\":\"04/01/2025\","
       		        + "\"tdt\":\"02/16/2026\","
       		        + "\"remarks\":\"ARN-175151\","
       		        + "\"load\":\"N\","
       		        + "\"refno\":\""+refNo+"\","
       		        + "\"username\":\"KarvyMFS\","
       		        + "\"numofrec\":\"\","
       		        + "\"language\":\"English\","
       		        + "\"SOAtype\":\"Normal SOA\""
       		        + "}";
       		
       		System.out.println("jsonBody55-->"+jsonBody);
       		
       		post.setEntity(new StringEntity(jsonBody, StandardCharsets.UTF_8));
       		res = client.execute(post);
       		json = EntityUtils.toString(res.getEntity(), StandardCharsets.UTF_8);
       		System.out.println(json);
       		
       		//step3
       		url = "https://dss.kfintech.com/TaskmfCommonAPI/TaskmfCommonAPI/Security/token";
       		client = getUnsafeHttpClient();
       		post = new org.apache.http.client.methods.HttpPost(url);
       		post.setHeader("User-Agent", "Mozilla/5.0");
       		post.setHeader("X-Requested-With", "XMLHttpRequest");
       		res = client.execute(post);
       		json = EntityUtils.toString(res.getEntity(), StandardCharsets.UTF_8);
       		

       		url = "https://dss.kfintech.com/dssapisoa/smallfundssvc";
       		client = getUnsafeHttpClient();
       		post = new org.apache.http.client.methods.HttpPost(url);
       		post.setHeader("User-Agent", "Mozilla/5.0");
       		post.setHeader("X-Requested-With", "XMLHttpRequest");
       		post.setHeader("Content-Type", "application/json");
       		post.setHeader("Authorization", "Bearer " + json);
       		jsonBody = "{"
       		        + "\"Fund\":\"117\","
       		        + "\"RefNo\":\""+refNo+"\","
       		        + "\"ToDate\":\"02/17/2026\","
       		        + "\"StmtFrom\":\"KMFS\","
       		        + "\"UserName\":\"MILAN1751511\","
       		        + "\"Branch\":\"HY03\","
       		        + "\"StrBranchConfirm\":\"N\","
       		        + "\"LogoFlag\":true,"
       		        + "\"LicTermFlag\":false,"
       		        + "\"LanguageType\":\"English\","
       		        + "\"DetailFlag\":false,"
       		        + "\"pwd\":\"\","
       		        + "\"Scheme\":\"\","
       		        + "\"Plan\":\"\","
       		        + "\"filename\":\"test\""
       		        + "}";
       		
       		System.out.println(jsonBody);
       		
       		post.setEntity(new StringEntity(jsonBody, StandardCharsets.UTF_8));
       		res = client.execute(post);
       		json = EntityUtils.toString(res.getEntity(), StandardCharsets.UTF_8);
       		byte[] decodedBytes = Base64.getDecoder().decode(json);
            FileOutputStream fos = new FileOutputStream("C:/Users/basha/OneDrive/Desktop/output.pdf");
            fos.write(decodedBytes);
            fos.close();
            System.out.println("PDF file created successfully!");
       		
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
       	return "layout/layout";
   	}
	
}
