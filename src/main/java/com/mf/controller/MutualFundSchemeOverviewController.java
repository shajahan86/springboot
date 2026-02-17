package com.mf.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.internal.util.StringHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mf.amfi.model.SchemeBestPerformance;
import com.mf.amfi.model.SchemeCategoryAnnualReturns;
import com.mf.amfi.model.SchemeDailyAum;
import com.mf.amfi.model.SchemeMapping;
import com.mf.amfi.model.SchemePerformances;
import com.mf.amfi.model.SchemePerformancesBenchmark;
import com.mf.amfi.model.SchemeRollingReturns;
import com.mf.amfi.response.ApiCalculatorLumpsum;
import com.mf.amfi.response.ApiCommonResponse;
import com.mf.amfi.response.BenchmarkSIPCalcFinalResponse;
import com.mf.amfi.response.BenchmarkSipCalcApiResponse;
import com.mf.amfi.response.DebtYtmChangePercentResponse;
import com.mf.amfi.response.LumpsumReturnsAPIResponse;
import com.mf.amfi.response.MutualFundSchemeAPIResponse;
import com.mf.amfi.response.RollingReturnsMultipleSchemesAPIResponse;
import com.mf.amfi.response.RollingReturnsSummaryResponse;
import com.mf.amfi.response.SchemeInfoApiResponse;
import com.mf.amfi.response.SchemePortfolioAnalysisApiResponse;
import com.mf.amfi.response.SchemePortfolioAnalysisResponse;
import com.mf.amfi.response.SchemePortfolioResponse;
import com.mf.amfi.response.SchemeSipLumpsumReturnsApiResponse;
import com.mf.response.CommonResponse;
import com.mf.response.PortfolioAnalysisResponse;
import com.mf.utils.CommonUtils;
import com.mf.utils.HttpPost;
import com.mf.utils.MfApiAccessor;
import com.mf.utils.MfApiUrls;
import com.mf.utils.StatusMessage;

@Controller
@RequestMapping(value="/mutual-funds-research")
public class MutualFundSchemeOverviewController 
{
	
	@RequestMapping(value="/{scheme:.+}")
   	public String locateoffice(@PathVariable(value="scheme") String scheme,HttpServletRequest request, HttpServletResponse response) 
   	{
		String scheme_amfi_code = null;
		
		try
		{			
			if(scheme == null || StringHelper.isEmpty(scheme)){scheme = "HDFC Top 100 Fund - Growth Option";}
            scheme = scheme.replaceAll("&amp;", "&");
            scheme = scheme.replaceAll("'", "");
            scheme = scheme.trim();          
            String formattedUrl, result = "";
            
            HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("scheme", scheme);
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getSchemeInfo, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);	 
	 		SchemeInfoApiResponse schemeInfoApiResponse = new Gson().fromJson(result, SchemeInfoApiResponse.class); 		
	 		
	 		SchemeMapping schemeMapping = schemeInfoApiResponse.getSchemeMapping();
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getLatestNavDate, new HashMap<String, String>());
	 		result = HttpPost.SendHttpPost(formattedUrl);	 		
	 		ApiCommonResponse apiCommonResponse = new Gson().fromJson(result, ApiCommonResponse.class);	 		
	 		request.setAttribute("nav_date", apiCommonResponse.getNav_date());
	 		request.setAttribute("schemePerformances", schemeInfoApiResponse.getSchemePerformances());	
	 		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	 		if(schemeInfoApiResponse.getSchemePerformances().getScheme_asset_date() != null) {
	 			request.setAttribute("scheme_aum_date", sdf.parse(schemeInfoApiResponse.getSchemePerformances().getScheme_asset_date()));
	 		}else {
	 			request.setAttribute("scheme_aum_date", "");
	 		}
	 		if(schemeMapping != null)
	 		{
	 			//schemeMapping.setDoubled_in(mfCommonDao.getDoubledIn(schemeMapping));
		 		//schemeMapping.setX4In(mfCommonDao.get4xIn(schemeMapping));
		 		//schemeMapping.setX5In(mfCommonDao.get5xIn(schemeMapping));
		 		//schemeMapping.setX10In(mfCommonDao.get10xIn(schemeMapping));
		 		
	 			scheme_amfi_code = schemeMapping.getScheme_amfi_code();
	 			request.setAttribute("scheme_amfi_code", scheme_amfi_code);
	 			
	 			request.setAttribute("benchmark_returns", schemeInfoApiResponse.getFundPerformanceOverviewAgainstBenchmarkAndCategoryResponse().getSchemePerformancesBenchmark());
	 			
	    		hashMap = new HashMap<String, String>();
		 		hashMap.put("scheme_amfi_common", schemeMapping.getScheme_amfi_common());
		 		
		 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getSchemeMarketCapDistribution, hashMap);
		 		result = HttpPost.SendHttpPost(formattedUrl);
		 		SchemePortfolioResponse schemePortfolioResponse = new Gson().fromJson(result, SchemePortfolioResponse.class); 
		 		request.setAttribute("stocksMapList", schemePortfolioResponse.getStocksMap());
		 		
	    		
	 			hashMap = new HashMap<String, String>();
		 		hashMap.put("scheme_code", scheme_amfi_code);
		 		
		 		List<Date> dateMap = new ArrayList<Date>();
		 		
		 		Calendar cal2 = Calendar.getInstance();
		 		cal2.setTime(schemeInfoApiResponse.getScheme_sip_start_date());
		 		cal2.add(Calendar.MONTH, -1);
		 		Date schemeStartDate = cal2.getTime();
		 		dateMap.add(schemeStartDate);
		 		
				if(schemeInfoApiResponse.getScheme_sip_end_date() != null) {
					dateMap.add(schemeInfoApiResponse.getScheme_sip_end_date());
				}
		 		request.setAttribute("dateMap", dateMap);
		 		request.setAttribute("fundPerformanceOverviewAgainstBenchmarkAndCategoryResponse", schemeInfoApiResponse.getFundPerformanceOverviewAgainstBenchmarkAndCategoryResponse());
		 		
		 		hashMap = new HashMap<String, String>();
		 		hashMap.put("scheme_amfi_common", schemeMapping.getScheme_amfi_common());
		 		
		 		if(schemeMapping.getDividend_scheme())
		 		{
		 			request.setAttribute("dividend_list", schemeInfoApiResponse.getDividend_list());
		 		}
		 		Calendar cal = Calendar.getInstance();
		 		cal.add(Calendar.YEAR, -5);
		 		Date rolling_returns_start_date = cal.getTime();
		 		request.setAttribute("rolling_returns_start_date", rolling_returns_start_date);
		 		
		 		request.setAttribute("scheme_benchmark", schemeInfoApiResponse.getScheme_benchmark());
		 		
		 		request.setAttribute("peerComparisonResponse", schemeInfoApiResponse.getPeerComparisonResponse());
		 		
		 		schemeMapping.setOpen_or_closed(schemeMapping.getOpen_or_closed().replace("Schemes", "Scheme"));
		 		
		 		request.setAttribute("schemeMapping", schemeMapping);
		 		
		 		//SchemeMapping bmSchemeMapping = mfCommonDao.setBenchMark(schemeMapping);
		 		//request.setAttribute("bmSchemeMapping", bmSchemeMapping);
		 		
		 		BenchmarkSipCalcApiResponse bmlist = null;
		 		BenchmarkSIPCalcFinalResponse bmcr = null;
		 		Double current_value = 0.0;
		 		Double invested_amount = 0.0;
		 		Double abs_retn = 0.0;
		 		
		 		//SchemePerformancesBenchmark bmark = mfCommonDao.getBenchmarkReturns(bmSchemeMapping.getScheme_benchmark());
		 		SchemePerformancesBenchmark bmark = null;
		 		if(bmark == null) {bmark = new SchemePerformancesBenchmark();}
		 		
		 		hashMap = new HashMap<String, String>();
		 		hashMap = new HashMap<String, String>();
		        //hashMap.put("category", bmSchemeMapping.getScheme_benchmark());
		        hashMap.put("amount", "10000");
		        hashMap.put("start_date", "01-01-2010");
		        hashMap.put("end_date", "31-12-2010");
		        hashMap.put("mode", "Lumpsum");
			     	
		        Gson gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
		        
		     	formattedUrl =  MfApiAccessor.getFormattedUrl(MfApiUrls.getBenchmarkSipCalcReturn, hashMap);
		     	result = HttpPost.SendHttpPost(formattedUrl);
		 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
		 		bmlist = gson.fromJson(result, BenchmarkSipCalcApiResponse.class);
		 		
		 		if( bmlist.getBenchlist() != null && bmlist.getBenchlist().size() > 0 ) 
		 		{
		 			bmcr = bmlist.getBenchlist().get(0);
		 			current_value = bmcr.getCurrent_value();
		 			invested_amount = bmcr.getInvested_amount();
		 			abs_retn = ((current_value - invested_amount) / invested_amount) * 100;
		 			
		 			bmark.setReturns_abs_2007(abs_retn);
		 		} else {
		 			bmark.setReturns_abs_2007(0.0);
		 		}
		 		
				hashMap = new HashMap<String, String>();
		        //hashMap.put("category", bmSchemeMapping.getScheme_benchmark());
		        hashMap.put("amount", "10000");
		        hashMap.put("start_date", "01-01-2011");
		        hashMap.put("end_date", "31-12-2011");
		        hashMap.put("mode", "Lumpsum");
			     	
		     	formattedUrl =  MfApiAccessor.getFormattedUrl(MfApiUrls.getBenchmarkSipCalcReturn, hashMap);
		     	result = HttpPost.SendHttpPost(formattedUrl);
		 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
		 		bmlist = gson.fromJson(result, BenchmarkSipCalcApiResponse.class);
		 		
		 		if( bmlist.getBenchlist() != null && bmlist.getBenchlist().size() > 0 ) 
		 		{
		 			bmcr = bmlist.getBenchlist().get(0);
		 			current_value = bmcr.getCurrent_value();
		 			invested_amount = bmcr.getInvested_amount();
		 			abs_retn = ((current_value - invested_amount) / invested_amount) * 100;
		 			
		 			bmark.setReturns_abs_2008(abs_retn);
		 		} else {
		 			bmark.setReturns_abs_2008(0.0);
		 		}
		 		
		 		hashMap = new HashMap<String, String>();
		        //hashMap.put("category", bmSchemeMapping.getScheme_benchmark());
		        hashMap.put("amount", "10000");
		        hashMap.put("start_date", "01-01-2012");
		        hashMap.put("end_date", "31-12-2012");
		        hashMap.put("mode", "Lumpsum");
			     	
		     	formattedUrl =  MfApiAccessor.getFormattedUrl(MfApiUrls.getBenchmarkSipCalcReturn, hashMap);
		     	result = HttpPost.SendHttpPost(formattedUrl);
		 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
		 		bmlist = gson.fromJson(result, BenchmarkSipCalcApiResponse.class);
		 		
		 		if( bmlist.getBenchlist() != null && bmlist.getBenchlist().size() > 0 ) 
		 		{
		 			bmcr = bmlist.getBenchlist().get(0);
		 			current_value = bmcr.getCurrent_value();
		 			invested_amount = bmcr.getInvested_amount();
		 			abs_retn = ((current_value - invested_amount) / invested_amount) * 100;
		 			
		 			bmark.setReturns_abs_2009(abs_retn);
		 		} else {
		 			bmark.setReturns_abs_2009(0.0);
		 		}
		 		
		 		hashMap = new HashMap<String, String>();
		        //hashMap.put("category", bmSchemeMapping.getScheme_benchmark());
		        hashMap.put("amount", "10000");
		        hashMap.put("start_date", "01-01-2013");
		        hashMap.put("end_date", "31-12-2013");
		        hashMap.put("mode", "Lumpsum");
			     	
		     	formattedUrl =  MfApiAccessor.getFormattedUrl(MfApiUrls.getBenchmarkSipCalcReturn, hashMap);
		     	result = HttpPost.SendHttpPost(formattedUrl);
		 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
		 		bmlist = gson.fromJson(result, BenchmarkSipCalcApiResponse.class);
		 		
		 		if( bmlist.getBenchlist() != null && bmlist.getBenchlist().size() > 0 ) 
		 		{
		 			bmcr = bmlist.getBenchlist().get(0);
		 			current_value = bmcr.getCurrent_value();
		 			invested_amount = bmcr.getInvested_amount();
		 			abs_retn = ((current_value - invested_amount) / invested_amount) * 100;
		 			
		 			bmark.setReturns_abs_2010(abs_retn);
		 		} else {
		 			bmark.setReturns_abs_2010(0.0);
		 		}
		 		
		 		hashMap = new HashMap<String, String>();
		        //hashMap.put("category", bmSchemeMapping.getScheme_benchmark());
		        hashMap.put("amount", "10000");
		        hashMap.put("start_date", "01-01-2014");
		        hashMap.put("end_date", "31-12-2014");
		        hashMap.put("mode", "Lumpsum");
			     	
		     	formattedUrl =  MfApiAccessor.getFormattedUrl(MfApiUrls.getBenchmarkSipCalcReturn, hashMap);
		     	result = HttpPost.SendHttpPost(formattedUrl);
		 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
		 		bmlist = gson.fromJson(result, BenchmarkSipCalcApiResponse.class);
		 		
		 		if( bmlist.getBenchlist() != null && bmlist.getBenchlist().size() > 0 ) 
		 		{
		 			bmcr = bmlist.getBenchlist().get(0);
		 			current_value = bmcr.getCurrent_value();
		 			invested_amount = bmcr.getInvested_amount();
		 			abs_retn = ((current_value - invested_amount) / invested_amount) * 100;
		 			
		 			bmark.setReturns_abs_2011(abs_retn);
		 		} else {
		 			bmark.setReturns_abs_2011(0.0);
		 		}
		 		
		 		request.setAttribute("bmark", bmark);
		 		
		 		//List<SchemeCategoryAnnualReturns> category_returns = mfCommonDao.getSchemeCategoryAnnualReturns(schemeMapping.getScheme_advisorkhoj_category());
		 		//request.setAttribute("category_returns", category_returns);
		 		
		 		if(schemeMapping.getScheme_broad_category().equalsIgnoreCase("Debt Schemes")) 
		 		{
		 			//Map<String, Double> issuerMap = mfCommonDao.getIssuerNameWithCount(schemeMapping.getScheme_amfi_common());
		 			//request.setAttribute("issuerMap", issuerMap);
		 			
		 			//Map<String, Double> assetMap = mfCommonDao.getAssetClassWithCount(schemeMapping.getScheme_amfi_common());
		 			//request.setAttribute("assetMap", assetMap);
		 			
		 			//Map<String, String> ratingMap = mfCommonDao.getRatingWithCount(schemeMapping.getScheme_amfi_common());
		 			//request.setAttribute("ratingMap", ratingMap);
		 			
		 			//DebtYtmChangePercentResponse debtPercent = mfCommonDao.getDebtYtmChangePercentResponse(scheme);
		 			//request.setAttribute("debtPercent", debtPercent);
		 			
		 			//SchemeBestPerformance schemeBestPerformance = mfCommonDao.getSchemeBestPerformance(scheme);
		 			//request.setAttribute("schemeBestPerformance", schemeBestPerformance);
		 			
		 			String month_worst_color = "red";
		 			String quarter_worst_color = "red";
		 			String annual_worst_color = "red";
			 		/*if((Double.parseDouble(schemeBestPerformance.getWorstrtns_monthly()) * 100) >= 0) {
			 			month_worst_color = "green";
			 		}
			 		if((Double.parseDouble(schemeBestPerformance.getWorstrtns_quarterly()) * 100) >= 0) {
			 			quarter_worst_color = "green";
			 		}
			 		if((Double.parseDouble(schemeBestPerformance.getWorstrtns_annually()) * 100) >= 0) {
			 			annual_worst_color = "green";
			 		}*/
			 		request.setAttribute("month_worst_color", month_worst_color);
			 		request.setAttribute("quarter_worst_color", quarter_worst_color);
			 		request.setAttribute("annual_worst_color", annual_worst_color);
			 		
		 			dateMap = new ArrayList<Date>();
			 		
			 		cal2 = Calendar.getInstance();
			 		cal2.setTime(schemeInfoApiResponse.getScheme_sip_start_date());
			 		cal2.add(Calendar.MONTH, -1);
			 		schemeStartDate = cal2.getTime();
			 		dateMap.add(schemeStartDate);
			 		
					if(schemeInfoApiResponse.getScheme_sip_end_date() != null) {
						dateMap.add(schemeInfoApiResponse.getScheme_sip_end_date());
					}
			 		request.setAttribute("debtDateMap", dateMap);
		 		}
		 		
	 		}
	 		else
	 		{
	 			return "forward:/mutual-funds-research";
	 		}
	 		
	 		request.setAttribute("scheme", scheme);
	 		
			
	     	request.setAttribute("page", "scheme-overview");
	     	request.setAttribute("jsp", "../amfi/scheme-overview.jsp");
	     	
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
		return "layout/scheme-layout";
   	}
	
	@RequestMapping(value="/getSIPReturnsTable")
	public void getSIPReturnsTable(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
    	PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = new Gson();
	
		try 
		{	
    		String fund = request.getParameter("scheme_amfi_name");
    		String amount = request.getParameter("amount");
    		String frequency = request.getParameter("frequency");
    		String startDate = request.getParameter("startDate");
    		String endDate = request.getParameter("endDate");

    		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.DATE, -1);
            String end_date_str = sdf.format(cal1.getTime());
			cal1.add(Calendar.YEAR, -1);
			cal1.add(Calendar.MONTH, 1);
			String start_date_str = sdf.format(cal1.getTime());
    		
    		if(fund == null || StringHelper.isEmpty(fund)){fund= "HDFC Equity Fund - Growth Option";}
	 		if(amount == null || StringHelper.isEmpty(amount) || !amount.matches("[0-9]+")){amount= "3000";}
	 		if(frequency == null || StringHelper.isEmpty(frequency)){frequency= "Monthly";}
	 		if(startDate == null || StringHelper.isEmpty(startDate) || !startDate.matches("([0-9]{2})-([0-9]{2})-([0-9]{4})")){startDate = start_date_str;}
	 		if(endDate == null || StringHelper.isEmpty(endDate) || !endDate.matches("([0-9]{2})-([0-9]{2})-([0-9]{4})")){endDate = end_date_str;}
	 		
	 		fund = fund.trim();
	 		amount = amount.trim();
	 		frequency = frequency.trim();
	 		startDate = startDate.trim();
	 		endDate = endDate.trim();
    		
    		String scheme_amfi_name = fund;
            scheme_amfi_name = scheme_amfi_name.replaceAll("&amp;", "&");
			
            HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("scheme_name", fund);
	 		hashMap.put("frequency", frequency);
	 		hashMap.put("startDate", startDate);
	 		hashMap.put("amount",amount);
	 		hashMap.put("endDate",endDate);
	 		
	 		String formattedUrl, result = "";
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getSchemeSipReturns, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);	
	 		SchemeSipLumpsumReturnsApiResponse mutualFundSchemeAPIResponse = new Gson().fromJson(result, SchemeSipLumpsumReturnsApiResponse.class); 		
	 		request.setAttribute("schemePerformances", mutualFundSchemeAPIResponse.getSipSchemePerformanceResponse());
	 		
			writer.print(gson.toJson(mutualFundSchemeAPIResponse.getSipSchemePerformanceResponse()));
		    writer.close();
		} 
		catch (Exception ex) 
		{
		    writer.close();
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/getSIPReturnsForFundOverview")
	public void getSIPReturnsForFundOverview(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		
		try 
		{
			String fund = request.getParameter("scheme_amfi_name");
    		String amount = request.getParameter("amount");
    		String frequency = request.getParameter("frequency");
    		String startDate = request.getParameter("startDate");
    		String endDate = request.getParameter("endDate");
    		
    		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.DATE, -1);
            String end_date_str = sdf.format(cal1.getTime());
			cal1.add(Calendar.YEAR, -1);
			cal1.add(Calendar.MONTH, 1);
			String start_date_str = sdf.format(cal1.getTime());
    		
    		if(fund == null || StringHelper.isEmpty(fund)){fund= "HDFC Equity Fund - Growth Option||false";}
	 		if(amount == null || StringHelper.isEmpty(amount) || !amount.matches("[0-9]+")){amount= "3000";}
	 		if(frequency == null || StringHelper.isEmpty(frequency)){frequency= "Monthly";}
	 		if(startDate == null || StringHelper.isEmpty(startDate) || !startDate.matches("([0-9]{2})-([0-9]{2})-([0-9]{4})")){startDate= start_date_str;}
	 		if(endDate == null || StringHelper.isEmpty(endDate) || !endDate.matches("([0-9]{2})-([0-9]{2})-([0-9]{4})")){endDate= end_date_str;}
	 		
	 		fund = fund.trim();
	 		amount = amount.trim();
	 		frequency = frequency.trim();
	 		startDate = startDate.trim();
	 		endDate = endDate.trim();
	 		
	 		fund = URLDecoder.decode(fund, "UTF-8");
	 		
    		String scheme_amfi_name = null;
            String parameters[] = null;
            //Boolean isOnlyAmountInvested = false;
			parameters = fund.split("[\\||]+");			
			
			scheme_amfi_name = parameters[0];
			//isOnlyAmountInvested = Boolean.parseBoolean(parameters[1]);	
			
			HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("scheme_name", scheme_amfi_name);
	 		hashMap.put("amount", amount);
	 		hashMap.put("frequency", frequency);
	 		hashMap.put("startDate",startDate);
	 		hashMap.put("endDate",endDate);
	 		
	 		String formattedUrl, result = "";
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getSIPReturnsForFundOverview, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);	 		
	 		
	 		//String result = mutualFundOverviewDAO.getSIPReturnsGraph(scheme_amfi_name, frequency, sip_amount, startDate, endDate);
    		if(StringHelper.isEmpty(result))
    		{
    			result = "null";
    		}
    		writer.print(result);
		    writer.close();
		} 
		catch (Exception ex) 
		{
		    writer.close();
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/getPortfolioAnalysis")
	public void getPortfolioAnalysis(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
    	PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = null;
		try 
		{	
			gson = new Gson();
			
    		String scheme_amfi = request.getParameter("scheme_amfi");  
    		PortfolioAnalysisResponse analysisResponse = new PortfolioAnalysisResponse();
    		
 			//SchemeAssets schemeAssets = mutualFundOverviewDAO.getSchemeAsset(scheme_amfi_code);
 			//analysisResponse.setSchemeAssets(schemeAssets);
    		
    		HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("scheme_name", scheme_amfi);
	 		 		
	 		String formattedUrl, result = "";
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getPortfolioAnalysis, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);	
	 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
	 		SchemePortfolioAnalysisApiResponse mutualFundSchemeAPIResponse = gson.fromJson(result, SchemePortfolioAnalysisApiResponse.class); 		
	 		//SchemePortfolioAnalysisResponse schemePortfolioAnalysisResponse = mutualFundOverviewDAO.getPortfolioAnalysisReportForFundOverview(scheme_amfi_code);
	 		SchemePortfolioAnalysisResponse schemePortfolioAnalysisResponse = mutualFundSchemeAPIResponse.getSchemePortfolioAnalysisResponse();
	 		if(schemePortfolioAnalysisResponse.getSectorAllocationMap() != null)
	 			schemePortfolioAnalysisResponse.setSectorAllocationMap((HashMap<String, Double>) CommonUtils.sortByValuesDescending(schemePortfolioAnalysisResponse.getSectorAllocationMap()));
	 		analysisResponse.setSchemePortfolioAnalysisResponse(schemePortfolioAnalysisResponse);
	 		
    		
    		writer.print(gson.toJson(analysisResponse));
		    writer.close();
		    return;
		} 
		catch (Exception ex) 
		{
		    writer.close();
			ex.printStackTrace();
		}
	}

	@RequestMapping(value="/getLumpSumReturnsTable")
	public void getLumpSumReturnsAndSipReturnsTable(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
    	PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = new Gson();
		
		try 
		{	
			String scheme_amfi_name = request.getParameter("scheme_amfi_name");
    		String lumpSumAmount = request.getParameter("amount");
    		String startDate = request.getParameter("startDate");
    		
    		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.DATE, -1);
			cal1.add(Calendar.YEAR, -1);
			cal1.add(Calendar.MONTH, 1);
			String start_date_str = sdf.format(cal1.getTime());
    		
    		if(scheme_amfi_name == null || StringHelper.isEmpty(scheme_amfi_name)){scheme_amfi_name= "HDFC Equity Fund - Growth Option";}
	 		if(lumpSumAmount == null || StringHelper.isEmpty(lumpSumAmount) || !lumpSumAmount.matches("[0-9]+")){lumpSumAmount= "3000";}
	 		if(startDate == null || StringHelper.isEmpty(startDate) || !startDate.matches("([0-9]{2})-([0-9]{2})-([0-9]{4})")){startDate = start_date_str;}
	 		
	 		scheme_amfi_name = scheme_amfi_name.trim();
	 		lumpSumAmount = lumpSumAmount.trim();
	 		startDate = startDate.trim();
    		
    		scheme_amfi_name = scheme_amfi_name.replaceAll("&amp;", "&");
    		
    		HashMap<String, String> hashMap = new HashMap<String, String>();
    		String formattedUrl, result = "";
    		
            hashMap.put("scheme", scheme_amfi_name);
            hashMap.put("amount", lumpSumAmount);
            hashMap.put("start_date", startDate);
            
            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getLumpSumReturns, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		LumpsumReturnsAPIResponse list = new Gson().fromJson(result, LumpsumReturnsAPIResponse.class);
	 		
    		//SIPSchemePerformanceResponse result = mutualFundOverviewDAO.getLumpsumReturns(scheme_amfi_name,Double.parseDouble(lumpSumAmount),startDate);
    		writer.print(gson.toJson(list.getSipSchemePerformanceResponse()));
		    writer.close();
		} 
		catch (Exception ex) 
		{
		    writer.close();
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/getLumpSumReturnsForFundOverview")
	public void getLumpSumReturnsForFundOverview(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
    	PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		
		try 
		{	
			String scheme_amfi_name = request.getParameter("scheme_amfi_name");
    		String lumpSumAmount = request.getParameter("amount");
    		String startDate = request.getParameter("startDate");
    		
    		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.DATE, -1);
			cal1.add(Calendar.YEAR, -1);
			cal1.add(Calendar.MONTH, 1);
			String start_date_str = sdf.format(cal1.getTime());
    		
    		if(scheme_amfi_name == null || StringHelper.isEmpty(scheme_amfi_name)){scheme_amfi_name= "HDFC Equity Fund - Growth Option";}
	 		if(lumpSumAmount == null || StringHelper.isEmpty(lumpSumAmount) || !lumpSumAmount.matches("[0-9]+")){lumpSumAmount= "3000";}
	 		if(startDate == null || StringHelper.isEmpty(startDate) || !startDate.matches("([0-9]{2})-([0-9]{2})-([0-9]{4})")){startDate = start_date_str;}
	 		
	 		scheme_amfi_name = scheme_amfi_name.trim();
	 		lumpSumAmount = lumpSumAmount.trim();
	 		startDate = startDate.trim();
    		
	 		scheme_amfi_name = URLDecoder.decode(scheme_amfi_name, "UTF-8");
    		
	 		HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("scheme_name", scheme_amfi_name);
	 		hashMap.put("amount", lumpSumAmount);
	 		hashMap.put("startDate", startDate);
	 		
	 		String formattedUrl, result = "";
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getLumpSumReturnsForFundOverview, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);	 		
	 		//String mutualFundSchemeAPIResponse = new Gson().fromJson(result, String.class); 		
	 		
    		//String result = mutualFundOverviewDAO.getLumpSumReturnsForFundOverview(scheme_amfi_name, Double.parseDouble(lumpSumAmount), startDate);
    		writer.print(result);
		    writer.close();
		    return;
		} 
		catch (Exception ex) 
		{
		    writer.close();
			ex.printStackTrace();
		}
	}

	@RequestMapping(value="/getRollingReturns")
	public void getRollingReturns(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = null;
		
		try 
		{
			String category = request.getParameter("category");
			String schemes = request.getParameter("schemes");
			String start_date = request.getParameter("start_date");
			String period = request.getParameter("period");
			
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.DATE, -1);
			cal1.add(Calendar.YEAR, -5);
			cal1.add(Calendar.MONTH, 1);
			String start_date_str = sdf.format(cal1.getTime());
			
			if(category == null || StringHelper.isEmpty(category)){category="Equity: Multi Cap";}
			if(schemes == null || StringHelper.isEmpty(schemes)){schemes="Aditya Birla Sun Life Equity Fund - Growth - Regular Plan";}
			if(start_date == null || StringHelper.isEmpty(start_date) || !start_date.matches("([0-9]{2})-([0-9]{2})-([0-9]{4})")){start_date=start_date_str;}
			if(period == null || StringHelper.isEmpty(period)){period="3 Year";}
			
			category = category.trim();
			schemes = schemes.trim();
			start_date = start_date.trim();
			period = period.trim();
			
			schemes = URLDecoder.decode(schemes, "UTF-8");
			
            String formattedUrl, result = "";
	     	
	     	HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("category", category);
            hashMap.put("schemes", schemes);
            hashMap.put("isin", "");
            hashMap.put("start_date", start_date);
            hashMap.put("period", period);
	     	
            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getRollingReturnsMultipleSchemes, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
	 		RollingReturnsMultipleSchemesAPIResponse list = gson.fromJson(result, RollingReturnsMultipleSchemesAPIResponse.class);
			List<List<SchemeRollingReturns>> rollingReturnsList = list.getList();
			
			gson = new Gson();
			writer.print(gson.toJson(rollingReturnsList));
		    writer.close();
		    return;
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}

	@RequestMapping(value="/getCompleteNavReportForFundOverview")
	public void getCompleteNavReportForFundOverview(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
    	PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		
		try 
		{	
			String scheme_amfi_name = request.getParameter("scheme_amfi_name");   		
    		scheme_amfi_name = URLDecoder.decode(scheme_amfi_name, "UTF-8");
    		
    		//getNavMovementGraph
    		
    		HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("scheme_amfi_name",scheme_amfi_name);
	 		
	 		String formattedUrl, result = "";
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getNavMovementGraph, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);	 		
	 		CommonResponse commonAPIResponse = new Gson().fromJson(result, CommonResponse.class); 		
	 		
    		//String result = mutualFundOverviewDAO.getCompleteNavReportForFundOverview(scheme_amfi_name);
    		writer.print(commonAPIResponse.getMsg());
		    writer.close();
		    return;
		} 
		catch (Exception ex) 
		{
		    writer.close();
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/isValidFundName", method= RequestMethod.POST)
	public void isValidFundName(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
    	PrintWriter writer = response.getWriter();
		response.setContentType("text/Html");
		Gson gson = new Gson();
        String fund = null;
		try 
		{
            fund = request.getParameter("fund");
            if(fund == null || StringHelper.isEmpty(fund))
            {
        		writer.print(gson.toJson(false));
    		    writer.close();
    		    return;
            }
            fund = fund.trim();
            fund = URLDecoder.decode(fund, "UTF-8");
            
	 		String formattedUrl, result = "";
	 		
	 		HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("scheme", fund);
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.isValidFundName, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);	 		
	 		ApiCommonResponse apiCommonResponse = new Gson().fromJson(result, ApiCommonResponse.class); 
	 		boolean value = apiCommonResponse.isValidScheme();
            
    		writer.print(gson.toJson(value));
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/getLumpsumCalcResult")
	public void getLumpsumCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		//source website: http://jagoinvestor.com/calculators/html/Increasing-SIP-Calculator.html
		//Model design http://www.icicipruamc.com/InvestCorrectly/Basics-of-Mutual-Funds/whats-your-number
		PrintWriter writer = null;		
		Gson gson = null;
		ApiCalculatorLumpsum result = null;
		String apiresponse = "";
		
		try 
		{	
			writer = response.getWriter();
			gson = new Gson();
			response.setContentType("text/html");
			result = new ApiCalculatorLumpsum();
			
			String lumpsum_amount = request.getParameter("lumpsum_amount");
	     	String years = request.getParameter("years");
            String expected_return = request.getParameter("expected_return");
            
			if(lumpsum_amount == null || StringHelper.isEmpty(lumpsum_amount)){lumpsum_amount = "";}
            if(years == null || StringHelper.isEmpty(years)){years = "";}
            if(expected_return == null || StringHelper.isEmpty(expected_return)){expected_return = "";}
            
            lumpsum_amount = lumpsum_amount.trim();
            years = years.trim();
            expected_return = expected_return.trim();
			
            long present_amount = Long.parseLong(lumpsum_amount);
        	Double rateofReturn = Double.parseDouble(expected_return);
        	Double lumpsum_year = Double.parseDouble(years);
        	
        	Double value1 = 1 + (rateofReturn / 100);
        	Double value2 = Math.pow(value1, lumpsum_year);
        	Double FV = present_amount * value2;
            
        	Double FV1 = Math.ceil(FV);
        	long future_value_amount = Math.round(FV1);
        	//Integer total_earnings = future_value_amount - present_amount;
            
        	result.setStatus(StatusMessage.SuccessCode);
        	result.setStatus_msg(StatusMessage.SuccessMessage);
        	result.setMsg(StatusMessage.SuccessMessage);
        	result.setLumpsum_amount(present_amount);
        	result.setExpected_return(rateofReturn);
        	result.setYears(lumpsum_year);
        	result.setFuture_amount(future_value_amount);
        	
            apiresponse = gson.toJson(result);
    		writer.print(apiresponse);
		    writer.close();
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
	
	@RequestMapping(value="/getSchemeDailyAum")
	public void getSchemeDailyAum(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
    	PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		try 
		{	
			String scheme_amfi_common = request.getParameter("scheme_amfi_common");  
    		
    		//List<SchemeDailyAum> dailyAumList = mfCommonDao.getSchemeDailyAum(scheme_amfi_common);
    		List<SchemeDailyAum> dailyAumList = null;
 			
    		String aumJson = "[";
    		
    		if(dailyAumList != null && dailyAumList.size() > 0) {
    			for(SchemeDailyAum aum : dailyAumList) {
    				aumJson += "["+aum.getAum_date().getTime()+","+aum.getAum()+"],";
        		}
        		aumJson += "]";
    		}
    		else
    			aumJson = "";
    		
    		int lastIndex = aumJson.lastIndexOf(","); 
    		
    		if(lastIndex != -1)
    		 {
    			String beginString = aumJson.substring(0, lastIndex);
    		 	String endString = aumJson.substring(lastIndex + 1);
    		 	aumJson = beginString + endString;
    		 }
    	    
    		writer.print(aumJson);
		    writer.close();
		    return;
		} 
		catch (Exception ex) 
		{
		    writer.close();
			ex.printStackTrace();
		}
	}

	@RequestMapping(value="/getRelatedfunds")
	public void getRelatedfunds(HttpServletRequest request, HttpServletResponse response) throws Exception 
	{		 
		PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = new Gson();
    	try 
   		{          
	 		String category =  request.getParameter("category");
	 		
	 		if(category == null){category= "Equity: Multi Cap";}
	 		
	 		category = category.trim();
	 		
	 		HashMap<String, String> hashMap = new HashMap<String, String>();
	 		hashMap.put("period", "3y");
	 		hashMap.put("category", category);
	 		hashMap.put("type", "Open");
	 		hashMap.put("maxno","1000");
	 		hashMap.put("mode","Growth");
	 		
	 		String formattedUrl, result = "";
	 		
	 		formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getSchemePerformanceReturns, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);	 		
	 		MutualFundSchemeAPIResponse mutualFundSchemeAPIResponse = new Gson().fromJson(result, MutualFundSchemeAPIResponse.class); 		
	 		request.setAttribute("benchmark_returns", mutualFundSchemeAPIResponse.getBenchmark_returns());	
	 		
	 		request.setAttribute("schemePerformances", mutualFundSchemeAPIResponse.getList());	 		
	 		request.setAttribute("category_returns", mutualFundSchemeAPIResponse.getCategory_returns());
	 		
	 		List<SchemePerformances> schemeList = mutualFundSchemeAPIResponse.getList().stream().limit(10).collect(Collectors.toList());
	 		writer.print(gson.toJson(schemeList));
		    writer.close();
   		}
       	catch(Exception ex)
       	{
       		ex.printStackTrace();
       	}
	}
	@RequestMapping(value="/rolling-return-vs-benchmark")
	public String rolling_return_vs_benchmark(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		try 
		{	
			String scheme = request.getParameter("scheme");
			String start_date = request.getParameter("start_date");
			String period = request.getParameter("period");
			
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.DATE, -1);
			cal1.add(Calendar.YEAR, -5);
			cal1.add(Calendar.MONTH, 1);
			String start_date_str = sdf.format(cal1.getTime());
			
			if(scheme == null || StringHelper.isEmpty(scheme)){scheme="ICICI Prudential Bluechip Fund - Growth";}
			if(start_date == null || StringHelper.isEmpty(start_date)){start_date=start_date_str;}
			if(period == null || StringHelper.isEmpty(period)){period="3 Year";}
			
			scheme = scheme.trim();
			start_date = start_date.trim();
			period = period.trim();
			
			request.setAttribute("scheme", scheme);
			request.setAttribute("start_date", start_date);
			request.setAttribute("period", period);
			
			String formattedUrl, result = "";
	     	
	     	HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("scheme_name", scheme);
            hashMap.put("start_date", start_date);
            hashMap.put("period", period);
	     	
            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getRollingReturnsVsBenchmark, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);
	 		Gson gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
	 		RollingReturnsMultipleSchemesAPIResponse list = gson.fromJson(result, RollingReturnsMultipleSchemesAPIResponse.class);					
			
			List<RollingReturnsSummaryResponse> rollingReturnsSummaryList = list.getRollingReturnsTable();
			request.setAttribute("rollingReturnsSummaryList", rollingReturnsSummaryList);
	     	
	     	request.setAttribute("menu", "Tools");
	     	request.setAttribute("submenu", "Rolling Return vs Benchmark");
	     	
	     	request.setAttribute("headermenu", "mutual-funds");
	     	request.setAttribute("page", "rolling-return-vs-benchmark");
	     	request.setAttribute("jsp", "../amfi/rolling-return-vs-benchmark.jsp");
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
		return "layout/layout";
	}
	
	@RequestMapping(value="/getRollingReturnVsBenchmark")
	public void getRollingReturnVsBenchmark(HttpServletRequest request, HttpServletResponse response) throws IOException 
	{
		PrintWriter writer = response.getWriter();
		response.setContentType("application/json");
		Gson gson = null;
		
		try 
		{
			String scheme = request.getParameter("scheme");
			String start_date = request.getParameter("start_date");
			String period = request.getParameter("period");
			
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Calendar cal1 = Calendar.getInstance();
            cal1.add(Calendar.DATE, -1);
			cal1.add(Calendar.YEAR, -5);
			cal1.add(Calendar.MONTH, 1);
			String start_date_str = sdf.format(cal1.getTime());
			
			if(scheme == null || StringHelper.isEmpty(scheme)){scheme="ICICI Prudential Bluechip Fund - Growth";}
			if(start_date == null || StringHelper.isEmpty(start_date) || !start_date.matches("([0-9]{2})-([0-9]{2})-([0-9]{4})")){start_date=start_date_str;}
			if(period == null || StringHelper.isEmpty(period)){period="3 Year";}
			
			scheme = scheme.trim();
			start_date = start_date.trim();
			period = period.trim();
			
			scheme = URLDecoder.decode(scheme, "UTF-8");
			
            String formattedUrl, result = "";
	     	
	     	HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("scheme_name", scheme);
            hashMap.put("start_date", start_date);
            hashMap.put("period", period);
	     	
            formattedUrl = MfApiAccessor.getFormattedUrl(MfApiUrls.getRollingReturnsVsBenchmark, hashMap);
	 		result = HttpPost.SendHttpPost(formattedUrl);	 		
	 		gson = new GsonBuilder().setDateFormat("dd-MM-yyyy").create();
	 		RollingReturnsMultipleSchemesAPIResponse list = gson.fromJson(result, RollingReturnsMultipleSchemesAPIResponse.class);
			List<List<SchemeRollingReturns>> rollingReturnsResponse = list.getList();	
			
			
			
			gson = new Gson();
			writer.print(gson.toJson(rollingReturnsResponse));
		    writer.close();
		    return;
		} 
		catch (Exception ex) 
		{
			ex.printStackTrace();
		}
	}
}
