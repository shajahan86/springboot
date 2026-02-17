package com.mf.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.StringReader;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.annotations.common.util.StringHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.itextpdf.text.Anchor;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.html.simpleparser.HTMLWorker;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.mf.utils.Utils;


@Controller
@RequestMapping(value="/tools-and-calculators")
public class FinancialCalculatorController 
{  
	@Value("${hostDomainUrl}")
	private String hostDomainUrl;
	
	@RequestMapping(value="/downloadCrorepatiCalcResult")
   	public void downloadCrorepatiCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
   	{		
   		try 
   		{
   			String requestUrl = request.getRequestURL().toString();
   	 		if(!Utils.isValidUrl(requestUrl, "downloadCrorepatiCalcResult"))
   	 		{
   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
       			return;
   	 		}
      	   	String wealth_amount = request.getParameter("wealth_amount");
   	   		String current_age = request.getParameter("current_age");
   	   		String wealth_age = request.getParameter("wealth_age");
      	   	String price_increase_rate = request.getParameter("price_increase_rate");
      	   	String rate_of_return = request.getParameter("rate_of_return");
   	   		String savings_amount = request.getParameter("savings_amount");
   	   		
   	   		String target_wealth = request.getParameter("target_wealth");
   	   		String target_savings = request.getParameter("target_savings");
   	   		String target_amount = request.getParameter("target_amount");
      	   	String years = request.getParameter("years");
      	   	String monthly_savings = request.getParameter("monthly_savings");
   	   		String invested_amount = request.getParameter("invested_amount");
   	   		String total_earnings = request.getParameter("total_earnings");
   	   		String url = request.getParameter("url");
   	   		
   	   		String wealth_amount_str = request.getParameter("wealth_amount");
   	   		wealth_amount = wealth_amount.replaceAll(",", "");
   	   		
   			if(wealth_amount == null){wealth_amount = "";}
   			if(current_age == null){current_age = "";}
   			if(wealth_age == null){wealth_age = "";}
   			if(price_increase_rate == null){price_increase_rate = "";}
   			if(rate_of_return == null){rate_of_return = "";}
   			if(savings_amount == null){savings_amount = "";}
   			
   			if(target_wealth == null){target_wealth = "";}
   			if(target_savings == null){target_savings = "";}
   			if(target_amount == null){target_amount = "";}
   			if(years == null){years = "";}
   			if(monthly_savings == null){monthly_savings = "";}
   			if(invested_amount == null){invested_amount = "";}
   			if(total_earnings == null){total_earnings = "";}
   			
   			wealth_amount = wealth_amount.trim();
   			current_age = current_age.trim();
   			wealth_age = wealth_age.trim();
   			price_increase_rate = price_increase_rate.trim();
   			rate_of_return = rate_of_return.trim();
   			savings_amount = savings_amount.trim();
   			
   			target_wealth = target_wealth.trim();
   			target_savings = target_savings.trim();
   			target_amount = target_amount.trim();
   			years = years.trim();
   			monthly_savings = monthly_savings.trim();
   			invested_amount = invested_amount.trim();
   			total_earnings = total_earnings.trim();
   			
   			String html_content = "";
   			html_content += "<html><body>";
   			html_content += "<br/><br/><h4><b>Your Input Values</b></h4><br/>";
   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
   			html_content += "<tr><td>How many Crores (at current value) you would need to consider yourself wealthy (Rs)</td><td>Rs. "+wealth_amount_str+"</td></tr>";
   			html_content += "<tr><td>Your current age (in years)</td><td>"+current_age+" Years</td></tr>";
   			html_content += "<tr><td>The age when you want to become a Crorepati (in years)</td><td>"+wealth_age+" Years</td></tr>";
   			html_content += "<tr><td>The expected rate of inflation over the years (% per annum)</td><td>"+price_increase_rate+"%</td></tr>";
   			html_content += "<tr><td>What rate of return would you expect your SIP investment to generate (% per annum)</td><td>"+rate_of_return+"%</td></tr>";
   			html_content += "<tr><td>How much savings you have now (Rs)</td><td>Rs. "+savings_amount+"</td></tr>";
   			html_content += "</table><br/><br/>";
   			html_content += "<h4><b>Result</b></h4><br/>";
   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
   			html_content += "<tr><td>Your targeted Wealth Amount (Inflation adjusted)</td><td>Rs. "+target_wealth+"</td></tr>";
   			html_content += "<tr><td>Growth of your Savings Amount ("+rate_of_return+"% per annum)</td><td>Rs. "+target_savings+"</td></tr>";
   			html_content += "<tr><td>Final Targeted Amount (Minus growth of your saving amount)</td><td>Rs. "+target_amount+"</td></tr>";
   			html_content += "<tr><td>Number of Years</td><td>"+years+" Years</td></tr>";
   			html_content += "<tr><td>Monthly SIP investment required to become Crorepati</td><td>Rs. "+monthly_savings+"</td></tr>";
   			html_content += "<tr><td>Total Amount Invested through SIP in "+years+" years</td><td>Rs. "+invested_amount+"</td></tr>";
   			html_content += "<tr><td>Total Growth Amount</td><td>Rs. "+total_earnings+"</td></tr>";
   			html_content += "</table></body></html>";
   			
   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "Become-A-Crorepati-Calculator.pdf";

   			OutputStream file = new FileOutputStream(FILE);
               Document document = new Document(PageSize.A4);
               PdfWriter.getInstance(document, file);
               document.open();
               
               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
	            //System.out.println("logo---->"+logo);
				
				Image img = Image.getInstance(logo);
				
				Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
				Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
				Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
				Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
				SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
				Calendar cal = Calendar.getInstance();
				Date today_date = cal.getTime(); 
				
				PdfPTable insideTable = new PdfPTable(3);
				insideTable.setWidthPercentage(100);
				
				PdfPTable tablezz = new PdfPTable(1);
				tablezz.setWidthPercentage(100);
				PdfPCell cell1 = new PdfPCell(img, true);
				cell1.setBorder(0);
				tablezz.addCell(cell1);
		        tablezz.completeRow();
				
				cell1 = new PdfPCell(tablezz);
				cell1.setBorder(0);
				insideTable.addCell(cell1);
				
				cell1 = new PdfPCell();
				cell1.setBorder(0);
				Paragraph paragraph =  new Paragraph("", fontNormal);
				cell1.addElement(paragraph);
				insideTable.addCell(cell1);
				
				
				cell1 = new PdfPCell();
				cell1.setBorder(0);
				paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
				paragraph.setAlignment(Element.ALIGN_RIGHT);
				cell1.addElement(paragraph);
				insideTable.addCell(cell1);
				
				insideTable.completeRow();
				document.add(insideTable);
				
		        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
		        //paragraph.setSpacingBefore(10);
	            paragraph.setSpacingAfter(5);
	            document.add(paragraph);
	            
	            paragraph = new Paragraph("Become A Crorepati",headerBold);
	            paragraph.setAlignment(Element.ALIGN_CENTER);
	            paragraph.setSpacingAfter(20);
				document.add(paragraph);
                
             
                
               //BaseColor myColor = WebColors.getRGBColor("#A00000");
               BaseColor base = new BaseColor(255,255,255);
               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
               font.setColor(base.BLUE);
               
              	paragraph = new Paragraph("URL",headerBold1);
	            paragraph.setAlignment(Element.ALIGN_LEFT);
	            paragraph.setSpacingAfter(5);
				document.add(paragraph);
				
               Anchor anchor = new Anchor(url,font);
               anchor.setReference(url);
               paragraph = new Paragraph();
               paragraph.add(anchor);
               document.add(paragraph);
               
               HTMLWorker hw = new HTMLWorker(document);
   				hw.parse(new StringReader(html_content));
               
               document.close();
               file.close();
   			
               File f = new File(FILE);
    			FileInputStream fin = new FileInputStream(f);
    			ServletOutputStream outStream = response.getOutputStream();
    			response.setContentType("application/pdf");
    			response.setHeader("Content-Disposition", "attachment;filename=Become-A-Crorepati-Calculator.pdf");
        		byte[] buffer = new byte[1024];
        		int n = 0;
        		while ((n = fin.read(buffer)) != -1) 
        		{
        			outStream.write(buffer, 0, n);
        		}
        		outStream.flush();
        		fin.close();
        		outStream.close();
   		}
   		catch (Exception ex) 
   		{
   			ex.printStackTrace();
   		}
   	}
	
	@RequestMapping(value="/downloadSIPCalcResult")
   	public void downloadSIPCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
   	{		
   		try 
   		{
   			String requestUrl = request.getRequestURL().toString();
   	 		if(!Utils.isValidUrl(requestUrl, "downloadSIPCalcResult"))
   	 		{
   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
       			return;
   	 		}
      	   	String sipamount = request.getParameter("sipamount");
   	   		String sipinterest = request.getParameter("sipinterest");
   	   		String sipmonth = request.getParameter("sipmonth");
   	   		
   	   		String invest_amount = request.getParameter("invest_amount");
   	   		String interest_total = request.getParameter("interest_total");
   	   		String final_amount = request.getParameter("final_amount");
   	   		String url = request.getParameter("url");
   	   		
   	   		String sipamount_str = request.getParameter("sipamount");
   	   		sipamount = sipamount.replaceAll(",", "");
   	    	String invest_amount_str = request.getParameter("invest_amount");
   	    	invest_amount = invest_amount.replaceAll(",", "");
   	    	String interest_total_str = request.getParameter("interest_total");
   		    interest_total = interest_total.replaceAll(",", "");
   		    String final_amount_str = request.getParameter("final_amount");
   	    	final_amount = final_amount.replaceAll(",", "");
   	   	 	   		
   			if(sipamount == null){sipamount = "";}
   			if(sipinterest == null){sipinterest = "";}
   			if(sipmonth == null){sipmonth = "";}
   			
   			if(invest_amount == null){invest_amount = "";}
   			if(interest_total == null){interest_total = "";}
   			if(final_amount == null){final_amount = "";}
   			
   			sipamount = sipamount.trim();
   			sipinterest = sipinterest.trim();
   			sipmonth = sipmonth.trim();
   			
   			invest_amount = invest_amount.trim();
   			interest_total = interest_total.trim();
   			final_amount = final_amount.trim();
   			
   			String html_content = "";
   			html_content += "<html><body>";
   			html_content += "<br></br><h4><b>Your Input Values</b></h4><br/>";
   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
   			html_content += "<tr><td>How much you can invest through monthly SIP? (Rs)</td><td>Rs. "+sipamount_str+"</td></tr>";
   			html_content += "<tr><td>How many months will you continue the SIP?</td><td>"+sipmonth+" Months</td></tr>";
   			html_content += "<tr><td>What rate of return do you expect? (% per annum)</td><td>"+sipinterest+"%</td></tr>";
   			html_content += "</table><br/><br/>";
   			html_content += "<h4><b>Result</b></h4><br/>";
   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
   			html_content += "<tr><td>Total SIP Amount Invested</td><td>Rs. "+invest_amount_str+"</td></tr>";
   			html_content += "<tr><td>Total Growth</td><td>Rs. "+interest_total_str+"</td></tr>";
   			html_content += "<tr><td>Total Future Value (Your SIP Investment Amount + Growth)</td><td>Rs. "+final_amount_str+"</td></tr>";
   			html_content += "</table></body></html>";
   			
   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "SIP-Calculator.pdf";
   			
   			   OutputStream file = new FileOutputStream(FILE);
               Document document = new Document(PageSize.A4);
               PdfWriter.getInstance(document, file);
               document.open();
                
               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
	            //System.out.println("logo---->"+logo);
				
				Image img = Image.getInstance(logo);
				
				Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
				Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
				Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
				Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
				SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
				Calendar cal = Calendar.getInstance();
				Date today_date = cal.getTime(); 
				
				PdfPTable insideTable = new PdfPTable(3);
				insideTable.setWidthPercentage(100);
				
				PdfPTable tablezz = new PdfPTable(1);
				tablezz.setWidthPercentage(100);
				PdfPCell cell1 = new PdfPCell(img, true);
				cell1.setBorder(0);
				tablezz.addCell(cell1);
		        tablezz.completeRow();
				
				cell1 = new PdfPCell(tablezz);
				cell1.setBorder(0);
				insideTable.addCell(cell1);
				
				cell1 = new PdfPCell();
				cell1.setBorder(0);
				Paragraph paragraph =  new Paragraph("", fontNormal);
				cell1.addElement(paragraph);
				insideTable.addCell(cell1);
				
				cell1 = new PdfPCell();
				cell1.setBorder(0);
				paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
				paragraph.setAlignment(Element.ALIGN_RIGHT);
				cell1.addElement(paragraph);
				insideTable.addCell(cell1);
				
				insideTable.completeRow();
				document.add(insideTable);
				
		        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
		        //paragraph.setSpacingBefore(10);
	            paragraph.setSpacingAfter(5);
	            document.add(paragraph);
	            
	            paragraph = new Paragraph("SIP Calculator",headerBold);
	            paragraph.setAlignment(Element.ALIGN_CENTER);
	            paragraph.setSpacingAfter(20);
				document.add(paragraph);
               
              
                
               //BaseColor myColor = WebColors.getRGBColor("#A00000");
               BaseColor base = new BaseColor(255,255,255);
               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
               font.setColor(base.BLUE);
               
              	paragraph = new Paragraph("URL",headerBold1);
	            paragraph.setAlignment(Element.ALIGN_LEFT);
	            paragraph.setSpacingAfter(5);
				document.add(paragraph);
				
               Anchor anchor = new Anchor(url,font);
               anchor.setReference(url);
               paragraph = new Paragraph();
               paragraph.add(anchor);
               document.add(paragraph);

            
               
               HTMLWorker hw = new HTMLWorker(document);
   			   hw.parse(new StringReader(html_content));
               
               document.close();
               file.close();
   			
               File f = new File(FILE);
    			FileInputStream fin = new FileInputStream(f);
    			ServletOutputStream outStream = response.getOutputStream();
    			response.setContentType("application/pdf");
    			response.setHeader("Content-Disposition", "attachment;filename=SIP-Calculator.pdf");
        		byte[] buffer = new byte[1024];
        		int n = 0;
        		while ((n = fin.read(buffer)) != -1) 
        		{
        			outStream.write(buffer, 0, n);
        		}
        		outStream.flush();
        		fin.close();
        		outStream.close();
   		}
   		catch (Exception ex) 
   		{
   			ex.printStackTrace();
   		}
   	}
	
	@RequestMapping(value="/downloadRetirementPlanningCalcResult")
   	public void downloadRetirementPlanningCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
   	{		
   		try 
   		{
   			String requestUrl = request.getRequestURL().toString();
   	 		if(!Utils.isValidUrl(requestUrl, "downloadRetirementPlanningCalcResult"))
   	 		{
   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
       			return;
   	 		}
   	 		
      	   	String current_age = request.getParameter("current_age");
   	   		String retire_age = request.getParameter("retire_age");
   	   		String life_age = request.getParameter("life_age");	
   	   		String amount = request.getParameter("amount");
      	   	String savings_amount = request.getParameter("savings_amount");
   	   		String interest = request.getParameter("interest");
   	   		String inc_rate = request.getParameter("inc_rate");
   	   		String corpus_return = request.getParameter("corpus_return");
   	   		
   	   		String retire_target = request.getParameter("retire_target");
   	   		String current_savings_target = request.getParameter("current_savings_target");
   	   		String target_amount = request.getParameter("target_amount");
   	   		String years = request.getParameter("years");
   	   		String required_monthly_target = request.getParameter("required_monthly_target");
   	   		String invest_amount = request.getParameter("invest_amount");
   	   		String interest_total = request.getParameter("interest_total");
   	   		String url = request.getParameter("url");
   	   		
   	   		
   			if(current_age == null){current_age = "";}
   			if(retire_age == null){retire_age = "";}
   			if(life_age == null){life_age = "";}
   			if(amount == null){amount = "";}
   			if(savings_amount == null){savings_amount = "";}
   			if(interest == null){interest = "";}
   			if(inc_rate == null){inc_rate = "";}
   			if(corpus_return == null){corpus_return = "";}
   			
   			if(retire_target == null){retire_target = "";}
   			if(current_savings_target == null){current_savings_target = "";}
   			if(target_amount == null){target_amount = "";}
   			if(years == null){years = "";}
   			if(required_monthly_target == null){required_monthly_target = "";}
   			if(invest_amount == null){invest_amount = "";}
   			if(interest_total == null){interest_total = "";}
   			
   			current_age = current_age.trim();
   			retire_age = retire_age.trim();
   			life_age = life_age.trim();
   			amount = amount.trim();
   			savings_amount = savings_amount.trim();
   			interest = interest.trim();
   			inc_rate = inc_rate.trim();
   			corpus_return = corpus_return.trim();
   			
   			retire_target = retire_target.trim();
   			current_savings_target = current_savings_target.trim();
   			target_amount = target_amount.trim();
   			years = years.trim();
   			required_monthly_target = required_monthly_target.trim();
   			invest_amount = invest_amount.trim();
   			interest_total = interest_total.trim();
   			
   			String html_content = "";
   			html_content += "<html><body>";
   			html_content += "<br/><br/><h4><b>Your Input Values</b></h4><br/>";
   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
   			html_content += "<tr><td>Your age today (in years)</td><td>"+current_age+" Years</td></tr>";
   			html_content += "<tr><td>Age you plan to retire (in years)</td><td>"+retire_age+" Years</td></tr>";
   			html_content += "<tr><td>Your current monthly household expenses</td><td>Rs. "+amount+"</td></tr>";
   			html_content += "<tr><td>The expected rate of inflation over the years (% per annum)</td><td>"+inc_rate+"%</td></tr>";
   			html_content += "<tr><td>The expected rate of return on your investments (% per annum)</td><td>"+interest+"%</td></tr>";
   			html_content += "<tr><td>Your Current savings (Rs)</td><td>Rs. "+savings_amount+"</td></tr>";
   			html_content += "</table><br/><br/>";
   			html_content += "<h4><b>Result</b></h4><br/>";
   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
   			
   			html_content += "<tr><td>Your current monthly household expenses</td><td>Rs. "+amount+"</td></tr>";
   			html_content += "<tr><td>Your future monthly household expenses</td><td>Rs. "+retire_target+" (Your monthly expenses will increase annually by "+inc_rate+"%)</td></tr>";
   			html_content += "<tr><td>Your current investment amount</td><td>Rs. "+savings_amount+"</td></tr>";
   			html_content += "<tr><td>Future value of your current investments</td><td>Rs. "+current_savings_target+"</td></tr>";
   			html_content += "<tr><td>Future corpus amount needed to meet expenses</td><td>Rs. "+interest_total+" - Rs. "+current_savings_target+" (Future value of your current investments) = Rs."+target_amount+"</td></tr>";
   			html_content += "<tr><td>Number of years you need to save</td><td>"+years+" Years</td></tr>";
   			html_content += "<tr><td>Lumpsum amount you need to invest</td><td>Rs. "+invest_amount+"</td></tr>";
   			html_content += "<tr><td>SIP amount you need to invest</td><td>Rs. "+required_monthly_target+"</td></tr>";
   			html_content += "</table></body></html>";
   					
   			
   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "Retirement-Planning-Calculator.pdf";
   			
   			OutputStream file = new FileOutputStream(FILE);
               Document document = new Document(PageSize.A4);
               PdfWriter.getInstance(document, file);
               document.open();
                
               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
	            //System.out.println("logo---->"+logo);
				
				Image img = Image.getInstance(logo);
				
				Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
				Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
				Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
				Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
				SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
				Calendar cal = Calendar.getInstance();
				Date today_date = cal.getTime(); 
				
				PdfPTable insideTable = new PdfPTable(3);
				insideTable.setWidthPercentage(100);
				
				PdfPTable tablezz = new PdfPTable(1);
				tablezz.setWidthPercentage(100);
				PdfPCell cell1 = new PdfPCell(img, true);
				cell1.setBorder(0);
				tablezz.addCell(cell1);
		        tablezz.completeRow();
				
				cell1 = new PdfPCell(tablezz);
				cell1.setBorder(0);
				insideTable.addCell(cell1);
				
				cell1 = new PdfPCell();
				cell1.setBorder(0);
				Paragraph paragraph =  new Paragraph("", fontNormal);
				cell1.addElement(paragraph);
				insideTable.addCell(cell1);
				
				cell1 = new PdfPCell();
				cell1.setBorder(0);
				paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
				paragraph.setAlignment(Element.ALIGN_RIGHT);
				cell1.addElement(paragraph);
				insideTable.addCell(cell1);
				
				insideTable.completeRow();
				document.add(insideTable);
				
		        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
		        //paragraph.setSpacingBefore(10);
	            paragraph.setSpacingAfter(5);
	            document.add(paragraph);
	            
	            paragraph = new Paragraph("Retirement Planning",headerBold);
	            paragraph.setAlignment(Element.ALIGN_CENTER);
	            paragraph.setSpacingAfter(20);
				document.add(paragraph);
               
               
            
                
               //BaseColor myColor = WebColors.getRGBColor("#A00000");
               BaseColor base = new BaseColor(255,255,255);
               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
               font.setColor(base.BLUE);
              	paragraph = new Paragraph("URL",headerBold1);
	            paragraph.setAlignment(Element.ALIGN_LEFT);
	            paragraph.setSpacingAfter(5);
				document.add(paragraph);
				
               Anchor anchor = new Anchor(url,font);
               anchor.setReference(url);
               paragraph = new Paragraph();
               paragraph.add(anchor);
               document.add(paragraph);
               
               HTMLWorker hw = new HTMLWorker(document);
   			hw.parse(new StringReader(html_content));
               
               document.close();
               file.close();
   			
               File f = new File(FILE);
    			FileInputStream fin = new FileInputStream(f);
    			ServletOutputStream outStream = response.getOutputStream();
    			response.setContentType("application/pdf");
    			response.setHeader("Content-Disposition", "attachment;filename=Retirement-Planning-Calculator.pdf");
        		byte[] buffer = new byte[1024];
        		int n = 0;
        		while ((n = fin.read(buffer)) != -1) 
        		{
        			outStream.write(buffer, 0, n);
        		}
        		outStream.flush();
        		fin.close();
        		outStream.close();
   		}
   		catch (Exception ex) 
   		{
   			ex.printStackTrace();
   		}

   	}
	
	 @RequestMapping(value="/downloadEMICalcResult")
	   	public void downloadEMICalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
	   	{		
	   		try 
	   		{
	   			String requestUrl = request.getRequestURL().toString();
	   	 		if(!Utils.isValidUrl(requestUrl, "downloadEMICalcResult"))
	   	 		{
	   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
	       			return;
	   	 		}
	      	   	String loanamount = request.getParameter("loanamount");
	   	   		String interest = request.getParameter("interest");
	   	   		String period = request.getParameter("period");
	      	   	
				
	   	   		
	   	   		String emi = request.getParameter("emi");
	   	   		String totalinterest = request.getParameter("totalinterest");
	   	   		String totalamount = request.getParameter("totalamount");

	      	   	
	   	   		String url = request.getParameter("url");
	   	   		
	   	   		String loanamount_str = request.getParameter("loanamount");
	   	   		loanamount = loanamount.replaceAll(",", "");
	   	   		
	   			if(loanamount == null){loanamount = "";}
	   			if(interest == null){interest = "";}
	   			if(period == null){period = "";}
	   			
	   			
	   			if(emi == null){emi = "";}
	   			if(totalinterest == null){totalinterest = "";}
	   			if(totalamount == null){totalamount = "";}
	   			
	   			
	   			
	   			loanamount = loanamount.trim();
	   			interest = interest.trim();
	   			period = period.trim();
	   			
	   			
	   			emi = emi.trim();
	   			totalinterest = totalinterest.trim();
	   			totalamount = totalamount.trim();
	   			
	   			
	   			
	   			String html_content = "";
	   			html_content += "<html><body>";
	   			html_content += "<br/><br/><h4><b>Your Input Values</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>Home Loan Amount (Rs)</td><td>Rs. "+loanamount_str+"</td></tr>";
	   			html_content += "<tr><td>Interest Rate (% per annum)</td><td>"+interest+"</td></tr>";
	   			html_content += "<tr><td>Loan Tenure</td><td>"+period+" Years</td></tr>";
	   			
	   			html_content += "</table><br/><br/>";
	   			html_content += "<h4><b>Result</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>Monthly Payment (EMI)</td><td>Rs. "+emi+"</td></tr>";
	   			html_content += "<tr><td>Total Interest Payable</td><td>Rs. "+totalinterest+"</td></tr>";
	   			html_content += "<tr><td>Total Payment (Principal + Interest)</td><td>Rs. "+totalamount+"</td></tr>";
	   		
	   			html_content += "</table></body></html>";
	   			
	   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "EMI-Calculator.pdf";
	   			
	   			OutputStream file = new FileOutputStream(FILE);
	               Document document = new Document(PageSize.A4);
	               PdfWriter.getInstance(document, file);
	               document.open();
	               
	               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
		            //System.out.println("logo---->"+logo);
					
					Image img = Image.getInstance(logo);
					
					Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
					Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
					Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
					Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
					SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
					Calendar cal = Calendar.getInstance();
					Date today_date = cal.getTime(); 
					
					PdfPTable insideTable = new PdfPTable(3);
					insideTable.setWidthPercentage(100);
					
					PdfPTable tablezz = new PdfPTable(1);
					tablezz.setWidthPercentage(100);
					PdfPCell cell1 = new PdfPCell(img, true);
					cell1.setBorder(0);
					tablezz.addCell(cell1);
			        tablezz.completeRow();
					
					cell1 = new PdfPCell(tablezz);
					cell1.setBorder(0);
					insideTable.addCell(cell1);
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					Paragraph paragraph =  new Paragraph("", fontNormal);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
					paragraph.setAlignment(Element.ALIGN_RIGHT);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					insideTable.completeRow();
					document.add(insideTable);
					
			        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
			        //paragraph.setSpacingBefore(10);
		            paragraph.setSpacingAfter(5);
		            document.add(paragraph);
		            
		            paragraph = new Paragraph("EMICalculator",headerBold);
		            paragraph.setAlignment(Element.ALIGN_CENTER);
		            paragraph.setSpacingAfter(20);
					document.add(paragraph);
	                
	             
	                
	               //BaseColor myColor = WebColors.getRGBColor("#A00000");
	               BaseColor base = new BaseColor(255,255,255);
	               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
	               font.setColor(base.BLUE);
	               
	              	paragraph = new Paragraph("URL",headerBold1);
		            paragraph.setAlignment(Element.ALIGN_LEFT);
		            paragraph.setSpacingAfter(5);
					document.add(paragraph);
					
	               Anchor anchor = new Anchor(url,font);
	               anchor.setReference(url);
	               paragraph = new Paragraph();
	               paragraph.add(anchor);
	               document.add(paragraph);
	               
	               HTMLWorker hw = new HTMLWorker(document);
	   				hw.parse(new StringReader(html_content));
	               
	               document.close();
	               file.close();
	   			
	               File f = new File(FILE);
	    			FileInputStream fin = new FileInputStream(f);
	    			ServletOutputStream outStream = response.getOutputStream();
	    			response.setContentType("application/pdf");
	    			response.setHeader("Content-Disposition", "attachment;filename=EMICalculator.pdf");
	        		byte[] buffer = new byte[1024];
	        		int n = 0;
	        		while ((n = fin.read(buffer)) != -1) 
	        		{
	        			outStream.write(buffer, 0, n);
	        		}
	        		outStream.flush();
	        		fin.close();
	        		outStream.close();
	   		}
	   		catch (Exception ex) 
	   		{
	   			ex.printStackTrace();
	   		}
	   	}
	 
	 @RequestMapping(value="/downloadGoalSettingCalcResult")
	   	public void downloadGoalSettingCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
	   	{		
	   		try 
	   		{
	   			String requestUrl = request.getRequestURL().toString();
	   	 		if(!Utils.isValidUrl(requestUrl, "downloadGoalSettingCalcResult"))
	   	 		{
	   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
	       			return;
	   	 		}
	      	   	String amount = request.getParameter("amount");
	   	   		String years = request.getParameter("years");
	   	   		String inc_rate = request.getParameter("inc_rate");
	   	   		String interest = request.getParameter("interest");
	      	   	String savings_amount = request.getParameter("savings_amount");
	      	   	
	      	   	String res_dream_amount = request.getParameter("res_dream_amount");
	   	   		String res_savings_amount = request.getParameter("res_savings_amount");
	   	   		String res_target_amount = request.getParameter("res_target_amount");
	   	   	    String res_years = request.getParameter("res_years");
	   	        String res_monthly_amount = request.getParameter("res_monthly_amount");
	   	        String res_invest_amount = request.getParameter("res_invest_amount");
	         	String res_earning_amount = request.getParameter("res_earning_amount");
	   	   		
	   	   		String url = request.getParameter("url");
	   	   		
	   			if(amount == null){amount = "";}
	   			if(years == null){years = "";}
	   			if(inc_rate == null){inc_rate = "";}
	   			if(interest == null){interest = "";}
	   			if(savings_amount == null){savings_amount = "";}
	   			
	   			
	   			if(res_dream_amount == null){res_dream_amount = "";}
	   			if(res_savings_amount == null){res_savings_amount = "";}
	   			if(res_target_amount == null){res_target_amount = "";}
	   			if(res_years == null){res_years = "";}
	   			if(res_monthly_amount == null){res_monthly_amount = "";}
	   			if(res_invest_amount == null){res_invest_amount = "";}
	   			if(res_earning_amount == null){res_earning_amount = "";}
	   			
	   			
	   			amount = amount.trim();
	   			years = years.trim();
	   			inc_rate = inc_rate.trim();
	   			interest = interest.trim();
	   			savings_amount = savings_amount.trim();
	   			
	   			
	   			res_dream_amount = res_dream_amount.trim();
	   			res_savings_amount = res_savings_amount.trim();
	   			res_target_amount = res_target_amount.trim();
	   			res_years = res_years.trim();
	   			res_monthly_amount = res_monthly_amount.trim();
	   			res_invest_amount = res_invest_amount.trim();
	   			res_earning_amount = res_earning_amount.trim();

	   			String html_content = "";
	   			html_content += "<html><body>";
	   			html_content += "<br/><br/><h4><b>Your Input Values</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>What is the amount that you would like to spend on buying an item you dream - a big car or a foreign holiday or a house (Rs)</td><td>Rs. "+amount+"</td></tr>";
	   			html_content += "<tr><td>>Afer how many years away would you need this amount?</td><td>"+years+"</td></tr>";
	   			html_content += "<tr><td>The expected rate of inflation over the years (% per annum)</td><td>"+inc_rate+"%</td></tr>";
	   			html_content += "<tr><td>What rate of return would you expect from your investment (% per annum)</td><td>Rs. "+interest+"</td></tr>";
	   			html_content += "<tr><td>How much savings you have now? (Rs)</td><td>Rs. "+savings_amount+"</td></tr>";
	   			
	   			html_content += "</table><br/><br/>";
	   			html_content += "<h4><b>Result</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>Your targeted Dream Amount (Inflation adjusted)</td><td>Rs. "+res_dream_amount+"</td></tr>";
	   			html_content += "<tr><td>Growth of your Savings Amount</td><td>"+res_savings_amount+"</td></tr>";
	   			html_content += "<tr><td>Final Targeted Amount (Minus growth of your savings amount)</td><td>"+res_target_amount+"</td></tr>";
	   			html_content += "<tr><td>Number of years to achieve your goal</td><td>"+res_years+"</td></tr>";
	   			html_content += "<tr><td>Monthly Savings required</td><td>"+res_monthly_amount+"</td></tr>";
	   			html_content += "<tr><td>Total Amount Invested in</td><td>"+res_invest_amount+"</td></tr>";
	   			html_content += "<tr><td>Total Growth Amount</td><td>"+res_earning_amount+"</td></tr>";
	   			
	   			html_content += "</table></body></html>";
	   			
	   			
	   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "Goal-Setting-Calculator.pdf";
	   			
	   			   OutputStream file = new FileOutputStream(FILE);
	               Document document = new Document(PageSize.A4);
	               PdfWriter.getInstance(document, file);
	               document.open();
	                
	               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
		            //System.out.println("logo---->"+logo);
					
					Image img = Image.getInstance(logo);
					
					Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
					Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
					Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
					Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
					SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
					Calendar cal = Calendar.getInstance();
					Date today_date = cal.getTime(); 
					
					
					PdfPTable insideTable = new PdfPTable(3);
					insideTable.setWidthPercentage(100);
					
					PdfPTable tablezz = new PdfPTable(1);
					tablezz.setWidthPercentage(100);
					PdfPCell cell1 = new PdfPCell(img, true);
					cell1.setBorder(0);
					tablezz.addCell(cell1);
			        tablezz.completeRow();
					
					cell1 = new PdfPCell(tablezz);
					cell1.setBorder(0);
					insideTable.addCell(cell1);
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					Paragraph paragraph =  new Paragraph("", fontNormal);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
					paragraph.setAlignment(Element.ALIGN_RIGHT);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					insideTable.completeRow();
					document.add(insideTable);
					
			        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
			        //paragraph.setSpacingBefore(10);
		            paragraph.setSpacingAfter(5);
		            document.add(paragraph);
		            
		            paragraph = new Paragraph("Goal Setting Calculator",headerBold);
		            paragraph.setAlignment(Element.ALIGN_CENTER);
		            paragraph.setSpacingAfter(20);
					document.add(paragraph);
	               
	               
	            
	                
	               //BaseColor myColor = WebColors.getRGBColor("#A00000");
	               BaseColor base = new BaseColor(255,255,255);
	               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
	               font.setColor(base.BLUE);
	               
	           	paragraph = new Paragraph("URL",headerBold1);
	            paragraph.setAlignment(Element.ALIGN_LEFT);
	            paragraph.setSpacingAfter(5);
				document.add(paragraph);
				
	           Anchor anchor = new Anchor(url,font);
	           anchor.setReference(url);
	           paragraph = new Paragraph();
	           paragraph.add(anchor);
	           document.add(paragraph);
	               
	               HTMLWorker hw = new HTMLWorker(document);
	   			   hw.parse(new StringReader(html_content));
	               
	               document.close();
	               file.close();
	   			
	                File f = new File(FILE);
	    			FileInputStream fin = new FileInputStream(f);
	    			ServletOutputStream outStream = response.getOutputStream();
	    			response.setContentType("application/pdf");
	    			response.setHeader("Content-Disposition", "attachment;filename=Goal-Setting-Calculator.pdf");
	        		byte[] buffer = new byte[1024];
	        		int n = 0;
	        		while ((n = fin.read(buffer)) != -1) 
	        		{
	        			outStream.write(buffer, 0, n);
	        		}
	        		outStream.flush();
	        		fin.close();
	        		outStream.close();
	   		}
	   		catch (Exception ex) 
	   		{
	   			ex.printStackTrace();
	   		}
	   	}
	 
	 @RequestMapping(value="/downloadCompositeGoalPlannerCalcResult")
	   	public void downloadCompositeGoalPlannerCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
	   	{		
	   		try 
	   		{
	   			String requestUrl = request.getRequestURL().toString();
	   	 		if(!Utils.isValidUrl(requestUrl, "downloadCompositeGoalPlannerCalcResult"))
	   	 		{
	   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
	       			return;
	   	 		}
	      	   	String edu_amount = request.getParameter("edu_amount");
	   	   		String wel_amount = request.getParameter("wel_amount");
	   	   		String expense_amount = request.getParameter("expense_amount");
	   	   		String current_age = request.getParameter("current_age");
	      	   	String wealth_age = request.getParameter("wealth_age");
	      	    String child_age = request.getParameter("child_age");
	      	    String child_edu_age = request.getParameter("child_edu_age");
	      	    String expense_year = request.getParameter("expense_year");
	      	    String inc_rate = request.getParameter("inc_rate");
	      	    String interest = request.getParameter("interest");
	      	    String savings_amount = request.getParameter("savings_amount");
	      	   	
	      	    String txtResEduAmt = request.getParameter("txtResEduAmt");
		   		String txtResWelAmt = request.getParameter("txtResWelAmt");
		   		String txtResDreAmt = request.getParameter("txtResDreAmt");
		   		String txtResTotalAmt = request.getParameter("txtResTotalAmt");
		   		
		   		String txtResEduYear = request.getParameter("txtResEduYear");
		   		String txtResWelYear = request.getParameter("txtResWelYear");
		   		String txtResDreYear = request.getParameter("txtResDreYear");
		   		
		   		String txtResRate1 = request.getParameter("txtResRate1");
		   		String txtResRate2 = request.getParameter("txtResRate2");
		   		String txtResRate3 = request.getParameter("txtResRate3");
		   		
		   		String txtResIncEduAmt = request.getParameter("txtResIncEduAmt");
		   		String txtResIncWelAmt = request.getParameter("txtResIncWelAmt");
		   		String txtResIncDreAmt = request.getParameter("txtResIncDreAmt");
		   		String txtResIncTotalAmt = request.getParameter("txtResIncTotalAmt");
		   		
		   		String txtResInvestEduAmt = request.getParameter("txtResInvestEduAmt");
		   		String txtResInvestWelAmt = request.getParameter("txtResInvestWelAmt");
		   		String txtResInvestDreAmt = request.getParameter("txtResInvestDreAmt");
		   		String txtResInvestTotalAmt = request.getParameter("txtResInvestTotalAmt");
		   		
		   		String txtResMonEduAmt = request.getParameter("txtResMonEduAmt");
		   		String txtResMonWelAmt = request.getParameter("txtResMonWelAmt");
		   		String txtResMonDreAmt = request.getParameter("txtResMonDreAmt");
		   		String txtResMonTotalAmt = request.getParameter("txtResMonTotalAmt");
		   		
		   		String url = request.getParameter("url");
	   	   		
	   	   		
	   			if(edu_amount == null){edu_amount = "";}
	   			if(wel_amount == null){wel_amount = "";}
	   			if(expense_amount == null){expense_amount = "";}
	   			if(current_age == null){current_age = "";}
	   			if(wealth_age == null){wealth_age = "";}
	   			if(child_age == null){child_age = "";}
	   			if(child_edu_age == null){child_edu_age = "";}
	   			if(expense_year == null){expense_year = "";}
	   			if(inc_rate == null){inc_rate = "";}
	   			if(interest == null){interest = "";}
	   			if(savings_amount == null){savings_amount = "";}

	   			
	   			edu_amount = edu_amount.trim();
	   			wel_amount = wel_amount.trim();
	   			expense_amount = expense_amount.trim();
	   			current_age = current_age.trim();
	   			wealth_age = wealth_age.trim();
	   			child_age = child_age.trim();
	   			child_edu_age =child_edu_age.trim();
	   			expense_year = expense_year.trim();
	   			inc_rate = inc_rate.trim();
	   			interest = interest.trim();
	   			savings_amount = savings_amount.trim();
	   			


	   			String html_content = "";
	   			html_content += "<html><body>";
	   			html_content += "<br/><br/><h1>Personal Composite Goal Planner</h1><br/><br/><h4><b>Your Input Values</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>What is the amount you would need to fulfil your child educational need at today's cost (Rs)</td><td>Rs. "+edu_amount+"</td></tr>";
	   			html_content += "<tr><td>What is the amount you would need to consider yourself wealthy at today's cost (Rs)</td><td>Rs. "+wel_amount+"</td></tr>";
	   			html_content += "<tr><td>What is the amount you would need to spend on buying an item you dream - a big car or a foreign holiday or a house (Rs)</td><td>Rs. "+expense_amount+"</td></tr>";
	   			html_content += "<tr><td>What is your current age? (in years)</td><td>"+current_age+" Years</td></tr>";
	   			html_content += "<tr><td>What age you plan to acquiring wealth? (in years)</td><td>"+wealth_age+" Years</td></tr>";
	   			html_content += "<tr><td>What is your child current age? (in years)</td><td>"+child_age+" Years</td></tr>";
	   			html_content += "<tr><td>What age your child would be ready for professional education? (in years)</td><td>"+child_edu_age+" Years</td></tr>";
	   			html_content += "<tr><td>Afer how many years away would you need the amount to spend on buying an item you dream (Rs)</td><td>"+expense_year+" Years</td></tr>";
	   			html_content += "<tr><td>The expected rate of inflation over the years (% per annum)</td><td>"+inc_rate+"%</td></tr>";
	   			html_content += "<tr><td>What rate of return would you expect your investment? (% per annum)</td><td>"+interest+"%</td></tr>";
	   			html_content += "<tr><td>How much savings you have now? (Rs)</td><td>Rs. "+savings_amount+"</td></tr>";
	   			html_content += "</table><br/><br/>";
	   			
	   			html_content += "</a><br/><br/><h4><b>Result</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Composite Planner</b></th><th><b>Education</b></th><th><b>Wealth</b></th><th><b>Expense</b></th><th><b>Total</b></th></tr>";
	   			html_content += "<tr><td>Amount at today's prices</td><td>Rs. "+txtResEduAmt+"</td><td>Rs. "+txtResWelAmt+"</td><td>Rs. "+txtResDreAmt+"</td><td>Rs. "+txtResTotalAmt+"</td></tr>";
	   			html_content += "<tr><td>Number of years to achieve your goals</td><td>"+txtResEduYear+" year(s)</td><td>"+txtResWelYear+" year(s)</td><td>"+txtResDreYear+" year(s)</td><td>-</td></tr>";
	   			html_content += "<tr><td>Expected rate of return from investments (% per annum)</td><td>"+interest+" %</td><td>"+interest+" %</td><td>"+interest+" %</td><td>-</td></tr>";
	   			html_content += "<tr><td>Personal goal target (Inflation adjusted)</td><td>Rs. "+txtResIncEduAmt+"</td><td>Rs. "+txtResIncWelAmt+"</td><td>Rs. "+txtResIncDreAmt+"</td><td>Rs. "+txtResIncTotalAmt+"</td></tr>";
	   			html_content += "<tr><td>Your current savings amount</td><td>Rs. "+txtResInvestEduAmt+"</td><td>Rs. "+txtResInvestWelAmt+"</td><td>Rs. "+txtResInvestDreAmt+"</td><td>Rs. "+txtResInvestTotalAmt+"</td></tr>";
	   			html_content += "<tr><td>Monthly Savings required</td><td>Rs. "+txtResMonEduAmt+"</td><td>Rs. "+txtResMonWelAmt+"</td><td>Rs. "+txtResMonDreAmt+"</td><td>Rs. "+txtResMonTotalAmt+"</td></tr>";
	   			html_content += "</table></body></html>";
	   			
	   			
	   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "Composite-Goal-Planner-Calculator.pdf";
	   			
	   			   OutputStream file = new FileOutputStream(FILE);
	               Document document = new Document(PageSize.A4);
	               PdfWriter.getInstance(document, file);
	               document.open();
	                
	               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
		            //System.out.println("logo---->"+logo);
					
					Image img = Image.getInstance(logo);
					
					Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
					Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
					Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
					Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
					SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
					Calendar cal = Calendar.getInstance();
					Date today_date = cal.getTime(); 
					
					
					PdfPTable insideTable = new PdfPTable(3);
					insideTable.setWidthPercentage(100);
					
					PdfPTable tablezz = new PdfPTable(1);
					tablezz.setWidthPercentage(100);
					PdfPCell cell1 = new PdfPCell(img, true);
					cell1.setBorder(0);
					tablezz.addCell(cell1);
			        tablezz.completeRow();
					
					cell1 = new PdfPCell(tablezz);
					cell1.setBorder(0);
					insideTable.addCell(cell1);
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					Paragraph paragraph =  new Paragraph("", fontNormal);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
					paragraph.setAlignment(Element.ALIGN_RIGHT);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					insideTable.completeRow();
					document.add(insideTable);
					
			        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
			        //paragraph.setSpacingBefore(10);
		            paragraph.setSpacingAfter(5);
		            document.add(paragraph);
		            
		            paragraph = new Paragraph("Composite Goal Planner Calculator",headerBold);
		            paragraph.setAlignment(Element.ALIGN_CENTER);
		            paragraph.setSpacingAfter(20);
					document.add(paragraph);
	               
	               
	            
	                
	               //BaseColor myColor = WebColors.getRGBColor("#A00000");
	               BaseColor base = new BaseColor(255,255,255);
	               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
	               font.setColor(base.BLUE);
	               
	           	paragraph = new Paragraph("URL",headerBold1);
	            paragraph.setAlignment(Element.ALIGN_LEFT);
	            paragraph.setSpacingAfter(5);
				document.add(paragraph);
				
				   Anchor anchor = new Anchor(url,font);
		           anchor.setReference(url);
		           paragraph = new Paragraph();
		           paragraph.add(anchor);
		           document.add(paragraph);
	               
	               HTMLWorker hw = new HTMLWorker(document);
	   			   hw.parse(new StringReader(html_content));
	               
	               document.close();
	               file.close();
	   			
	                File f = new File(FILE);
	    			FileInputStream fin = new FileInputStream(f);
	    			ServletOutputStream outStream = response.getOutputStream();
	    			response.setContentType("application/pdf");
	    			response.setHeader("Content-Disposition", "attachment;filename=Composite-Goal-Planner-Calculator.pdf");
	        		byte[] buffer = new byte[1024];
	        		int n = 0;
	        		while ((n = fin.read(buffer)) != -1) 
	        		{
	        			outStream.write(buffer, 0, n);
	        		}
	        		outStream.flush();
	        		fin.close();
	        		outStream.close();
	   		}
	   		catch (Exception ex) 
	   		{
	   			ex.printStackTrace();
	   		}
	   	}
	 
	 @RequestMapping(value="/downloadEducationPlannerCalcResult")
	   	public void downloadEducationPlannerCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
	   	{		
	   		try 
	   		{
	   			String requestUrl = request.getRequestURL().toString();
	   	 		if(!Utils.isValidUrl(requestUrl, "downloadEducationPlannerCalcResult"))
	   	 		{
	   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
	       			return;
	   	 		}
	   		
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
		   		
		   		String child_total_amount = request.getParameter("child_total_amount");
		   		String child_1_year = request.getParameter("child_1_year");
		   		String child_1_increase_amount = request.getParameter("child_1_increase_amount");
		   		String child_total_increase_amount = request.getParameter("child_total_increase_amount");
		   		String child_1_invest_amount = request.getParameter("child_1_invest_amount");
		   		String child_total_invest_amount = request.getParameter("child_total_invest_amount");
		   		String child_1_monthly_amount = request.getParameter("child_1_monthly_amount");
		   		String child_total_monthly_amount = request.getParameter("child_total_monthly_amount");
		   		
		   		String child_2_year = request.getParameter("child_2_year");
		   		String child_2_increase_amount = request.getParameter("child_2_increase_amount");
		   		String child_2_invest_amount = request.getParameter("child_2_invest_amount");
		   		String child_2_monthly_amount = request.getParameter("child_2_monthly_amount");
		   		
		   		if(childName1 == null){childName1 = "";}
	   			if(childName2 == null){childName2 = "";}
	   			if(childAge1 == null){childAge1 = "";}
	   			if(childAge2 == null){childAge2 = "";}
	   			if(profEduAge1 == null){profEduAge1 = "";}
	   			if(profEduAge2 == null){profEduAge2 = "";}
	   			if(eduAmount1 == null){eduAmount1 = "";}
	   			if(eduAmount2 == null){eduAmount2 = "";}
	   			if(priceIncRate == null){priceIncRate = "";}
	   			if(rateOfReturn == null){rateOfReturn = "";}
	   			if(investAmount == null){investAmount = "";}
	   			
	   			if(child_total_amount == null){child_total_amount = "";}
	   			if(child_1_year == null){child_1_year = "";}
	   			if(child_1_increase_amount == null){child_1_increase_amount = "";}
	   			if(child_total_increase_amount == null){child_total_increase_amount = "";}
	   			if(child_1_invest_amount == null){child_1_invest_amount = "";}
	   			if(child_total_invest_amount == null){child_total_invest_amount = "";}
	   			if(child_1_monthly_amount == null){child_1_monthly_amount = "";}
	   			if(child_total_monthly_amount == null){child_total_monthly_amount = "";}
	   			
	   			if(child_2_year == null){child_2_year = "";}
	   			if(child_2_increase_amount == null){child_2_increase_amount = "";}
	   			if(child_2_invest_amount == null){child_2_invest_amount = "";}
	   			if(child_2_monthly_amount == null){child_2_monthly_amount = "";}
	   			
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
	   			
	   			child_total_amount = child_total_amount.trim();
	   			child_1_year = child_1_year.trim();
	   			child_1_increase_amount = child_1_increase_amount.trim();
	   			child_total_increase_amount = child_total_increase_amount.trim();
	   			child_1_invest_amount = child_1_invest_amount.trim();
	   			child_total_invest_amount = child_total_invest_amount.trim();
	   			child_1_monthly_amount = child_1_monthly_amount.trim();
	   			child_total_monthly_amount = child_total_monthly_amount.trim();
	   			
	   			child_2_year = child_2_year.trim();
	   			child_2_increase_amount = child_2_increase_amount.trim();
	   			child_2_invest_amount = child_2_invest_amount.trim();
	   			child_2_monthly_amount = child_2_monthly_amount.trim();
	   			
	   			String html_content = "";
	   			html_content += "<html><body>";
	   			html_content += "<br/><br/><h4><b>Your Input Values</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value1</b></th><th><b>Value2</b></th></tr>";
	   			html_content += "<tr><td>Enter your children's names</td><td>"+childName1+"</td><td>"+childName2+"</td></tr>";
	   			html_content += "<tr><td>Enter your children's current ages (in years)</td><td>"+childAge1+" Years</td><td>"+childAge2+" Years</td></tr>";
	   			html_content += "<tr><td>Enter the age at which your children's would be ready for professional education (in years)</td><td>"+profEduAge1+" Years</td><td>"+profEduAge2+" Years</td></tr>";
	   			html_content += "<tr><td>Enter the amount you would need at today's cost to fulfil your children's educational needs (Rs)</td><td>Rs. "+eduAmount1+"</td><td>Rs. "+eduAmount2+"</td></tr>";
	   			html_content += "<tr><td>The expected rate of inflation over the years (% per annum)</td><td colspan='2'>"+priceIncRate+" %</td></tr>";
	   			html_content += "<tr><td>What rate of return would you expect your investment? (% per annum)</td><td colspan='2'>"+rateOfReturn+" %</td></tr>";
	   			html_content += "<tr><td>How much savings you have now? (Rs)</td><td colspan='2'>Rs. "+investAmount+"</td></tr>";
	   			
	   			html_content += "</table><br/><br/>";
	   			html_content += "<h4><b>Result</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Education Planner</b></th><th><b>Cost of "+childName1+"'s education</b></th><th><b>Cost of "+childName2+"'s education</b></th><th><b>Total cost for both</b></th></tr>";
	   			html_content += "<tr><td>Amount at today's prices</td><td>Rs. "+eduAmount1+"</td><td>Rs. "+eduAmount2+"</td><td>Rs. "+child_total_amount+"</td></tr>";
	   			html_content += "<tr><td>Your child will take up professional education in</td><td>"+child_1_year+" Years</td><td>"+child_2_year+" Years</td><td>-</td></tr>";
	   			html_content += "<tr><td>Expected rate of return from investments (% per annum)</td><td>"+rateOfReturn+" %</td><td>"+rateOfReturn+" %</td><td>-</td></tr>";
	   			html_content += "<tr><td>Future cost of education (Inflation adjusted)</td><td>Rs. "+child_1_increase_amount+"</td><td>Rs. "+child_2_increase_amount+"</td><td>Rs. "+child_total_increase_amount+"</td></tr>";
	   			html_content += "<tr><td>Your current savings amount</td><td>Rs. "+child_1_invest_amount+"</td><td>Rs. "+child_2_invest_amount+"</td><td>Rs. "+child_total_invest_amount+"</td></tr>";
	   			html_content += "<tr><td>Monthly Savings required</td><td>Rs. "+child_1_monthly_amount+"</td><td>Rs. "+child_2_monthly_amount+"</td><td>Rs. "+child_total_monthly_amount+"</td></tr>";
	   			html_content += "</table></body></html>";
	   			
	   			String url = hostDomainUrl+"tools-and-calculators/education-planner";
	   			
	   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "Education-Planner.pdf";
	   			
	   			   OutputStream file = new FileOutputStream(FILE);
	               Document document = new Document(PageSize.A4);
	               PdfWriter.getInstance(document, file);
	               document.open();
	                
	               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
		            //System.out.println("logo---->"+logo);
					
					Image img = Image.getInstance(logo);
					
					Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
					Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
					Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
					Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
					SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
					Calendar cal = Calendar.getInstance();
					Date today_date = cal.getTime(); 
					
					PdfPTable insideTable = new PdfPTable(3);
					insideTable.setWidthPercentage(100);
					
					PdfPTable tablezz = new PdfPTable(1);
					tablezz.setWidthPercentage(100);
					PdfPCell cell1 = new PdfPCell(img, true);
					cell1.setBorder(0);
					tablezz.addCell(cell1);
			        tablezz.completeRow();
					
					cell1 = new PdfPCell(tablezz);
					cell1.setBorder(0);
					insideTable.addCell(cell1);
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					Paragraph paragraph =  new Paragraph("", fontNormal);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
					paragraph.setAlignment(Element.ALIGN_RIGHT);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					insideTable.completeRow();
					document.add(insideTable);
					
			        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
			        //paragraph.setSpacingBefore(10);
		            paragraph.setSpacingAfter(5);
		            document.add(paragraph);
		            
		            paragraph = new Paragraph("Education Planner",headerBold);
		            paragraph.setAlignment(Element.ALIGN_CENTER);
		            paragraph.setSpacingAfter(20);
					document.add(paragraph);
	               
	             
	                
	               //BaseColor myColor = WebColors.getRGBColor("#A00000");
	               BaseColor base = new BaseColor(255,255,255);
	               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
	               font.setColor(base.BLUE);
	               
	              	paragraph = new Paragraph("URL",headerBold1);
		            paragraph.setAlignment(Element.ALIGN_LEFT);
		            paragraph.setSpacingAfter(5);
					document.add(paragraph);
					
	               Anchor anchor = new Anchor(url,font);
	               anchor.setReference(url);
	               paragraph = new Paragraph();
	               paragraph.add(anchor);
	               document.add(paragraph);
	               
	               HTMLWorker hw = new HTMLWorker(document);
	   			   hw.parse(new StringReader(html_content));
	               
	               document.close();
	               file.close();
	   			
	                File f = new File(FILE);
	    			FileInputStream fin = new FileInputStream(f);
	    			ServletOutputStream outStream = response.getOutputStream();
	    			response.setContentType("application/pdf");
	    			response.setHeader("Content-Disposition", "attachment;filename=Education-Planner.pdf");
	        		byte[] buffer = new byte[1024];
	        		int n = 0;
	        		while ((n = fin.read(buffer)) != -1) 
	        		{
	        			outStream.write(buffer, 0, n);
	        		}
	        		outStream.flush();
	        		fin.close();
	        		outStream.close();
	   		}
	   		catch (Exception ex) 
	   		{
	   			ex.printStackTrace();
	   		}
	   	}
	 
	 @RequestMapping(value="/downloadCompoundingCalcResult")
	   	public void downloadCompoundingCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
	   	{		
	   		try 
	   		{
	   			String requestUrl = request.getRequestURL().toString();
	   	 		if(!Utils.isValidUrl(requestUrl, "downloadCompoundingCalcResult"))
	   	 		{
	   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
	       			return;
	   	 		}
	      	   	String principal = request.getParameter("principal");
	   	   		String rate = request.getParameter("rate");
	   	   		String period = request.getParameter("period");
	      	   	String interval = request.getParameter("interval");
	      	   	
	      	   	String res_principal = request.getParameter("res_principal");
	   	   		String res_interest_rate = request.getParameter("res_interest_rate");
	   	   		String res_term = request.getParameter("res_term");
	   	   		String res_total_amount = request.getParameter("res_total_amount");
	   	   		String url = request.getParameter("url");
	   	   		
	   			if(principal == null){principal = "";}
	   			if(rate == null){rate = "";}
	   			if(period == null){period = "";}
	   			if(interval == null){interval = "";}
	   			
	   			if(res_principal == null){res_principal = "";}
	   			if(res_interest_rate == null){res_interest_rate = "";}
	   			if(res_term == null){res_term = "";}
	   			if(res_total_amount == null){res_total_amount = "";}
	   			
	   			principal = principal.trim();
	   			rate = rate.trim();
	   			period = period.trim();
	   			interval = interval.trim();
	   			
	   			res_principal = res_principal.trim();
	   			res_interest_rate = res_interest_rate.trim();
	   			res_term = res_term.trim();
	   			res_total_amount = res_total_amount.trim();

	   			String html_content = "";
	   			html_content += "<html><body>";
	   			html_content += "<br/><br/><h4><b>Your Input Values</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>Principal Amount</td><td>Rs. "+res_principal+"</td></tr>";
	   			html_content += "<tr><td>Interest Rate (% per annum)</td><td>"+rate+" %</td></tr>";
	   			html_content += "<tr><td>Period (in years)</td><td>"+period+" Years</td></tr>";
	   			html_content += "<tr><td>Compound interval</td><td>"+interval+"</td></tr>";
	   			html_content += "</table><br/><br/>";
	   			html_content += "<h4><b>Result</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>Principal Amount</td><td>Rs. "+res_principal+"</td></tr>";
	   			html_content += "<tr><td>Interest Rate (% per annum)</td><td>"+res_interest_rate+" %</td></tr>";
	   			html_content += "<tr><td>Period</td><td>"+res_term+" Years</td></tr>";
	   			html_content += "<tr><td>Total Maturity Amount</td><td>Rs. "+res_total_amount+"</td></tr>";
	   			html_content += "</table></body></html>";
	   			
	   			
	   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "Compounding-Calculator.pdf";
	   			
	   			   OutputStream file = new FileOutputStream(FILE);
	               Document document = new Document(PageSize.A4);
	               PdfWriter.getInstance(document, file);
	               document.open();
	                
	               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
		            //System.out.println("logo---->"+logo);
					
					Image img = Image.getInstance(logo);
					
					Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
					Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
					Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
					Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
					SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
					Calendar cal = Calendar.getInstance();
					Date today_date = cal.getTime(); 
					
					
					PdfPTable insideTable = new PdfPTable(3);
					insideTable.setWidthPercentage(100);
					
					PdfPTable tablezz = new PdfPTable(1);
					tablezz.setWidthPercentage(100);
					PdfPCell cell1 = new PdfPCell(img, true);
					cell1.setBorder(0);
					tablezz.addCell(cell1);
			        tablezz.completeRow();
					
					cell1 = new PdfPCell(tablezz);
					cell1.setBorder(0);
					insideTable.addCell(cell1);
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					Paragraph paragraph =  new Paragraph("", fontNormal);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
					paragraph.setAlignment(Element.ALIGN_RIGHT);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					insideTable.completeRow();
					document.add(insideTable);
					
			        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
			        //paragraph.setSpacingBefore(10);
		            paragraph.setSpacingAfter(5);
		            document.add(paragraph);
		            
		            paragraph = new Paragraph("Compounding Calculator",headerBold);
		            paragraph.setAlignment(Element.ALIGN_CENTER);
		            paragraph.setSpacingAfter(20);
					document.add(paragraph);
	               
	               
	            
	                
	               //BaseColor myColor = WebColors.getRGBColor("#A00000");
	               BaseColor base = new BaseColor(255,255,255);
	               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
	               font.setColor(base.BLUE);
	               
	           	paragraph = new Paragraph("URL",headerBold1);
	            paragraph.setAlignment(Element.ALIGN_LEFT);
	            paragraph.setSpacingAfter(5);
				document.add(paragraph);
				
	           Anchor anchor = new Anchor(url,font);
	           anchor.setReference(url);
	           paragraph = new Paragraph();
	           paragraph.add(anchor);
	           document.add(paragraph);
	               
	               HTMLWorker hw = new HTMLWorker(document);
	   			   hw.parse(new StringReader(html_content));
	               
	               document.close();
	               file.close();
	   			
	                File f = new File(FILE);
	    			FileInputStream fin = new FileInputStream(f);
	    			ServletOutputStream outStream = response.getOutputStream();
	    			response.setContentType("application/pdf");
	    			response.setHeader("Content-Disposition", "attachment;filename=Compounding-Calculator.pdf");
	        		byte[] buffer = new byte[1024];
	        		int n = 0;
	        		while ((n = fin.read(buffer)) != -1) 
	        		{
	        			outStream.write(buffer, 0, n);
	        		}
	        		outStream.flush();
	        		fin.close();
	        		outStream.close();
	   		}
	   		catch (Exception ex) 
	   		{
	   			ex.printStackTrace();
	   		}
	   	}
	 
	 @RequestMapping(value="/downloadHumanValueCalcResult")
	   	public void downloadHumanValueCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
	   	{		
	   		try 
	   		{
	   			String requestUrl = request.getRequestURL().toString();
	   	 		if(!Utils.isValidUrl(requestUrl, "/downloadHumanValueCalcResult"))
	   	 		{
	   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
	       			return;
	   	 		}
	      	   	String amount = request.getParameter("amount");
	   	   		String rate = request.getParameter("rate");
	   	   		String loan_amount = request.getParameter("loan_amount");
	   	   		String year = request.getParameter("year");
	      	   	String res_amount = request.getParameter("res_amount");
	   	   		String res_rate = request.getParameter("res_rate");
	   	   		String res_loan_amount = request.getParameter("res_loan_amount");
	   	   		String res_future_amount = request.getParameter("res_future_amount");
	   	   		String res_insurance_cover = request.getParameter("res_insurance_cover");
	   	   		String url = request.getParameter("url");
	   	   		
	   			if(amount == null){amount = "";}
	   			if(rate == null){rate = "";}
	   			if(loan_amount == null){loan_amount = "";}
	   			if(year == null){year = "";}
	   			if(res_amount == null){res_amount = "";}
	   			if(res_rate == null){res_rate = "";}
	   			if(res_loan_amount == null){res_loan_amount = "";}
	   			if(res_future_amount == null){res_future_amount = "";}
	   			if(res_insurance_cover == null){res_insurance_cover = "";}
	   			
	   			amount = amount.trim();
	   			rate = rate.trim();
	   			loan_amount = loan_amount.trim();
	   			year = year.trim();
	   			res_amount = res_amount.trim();
	   			res_rate = res_rate.trim();
	   			res_loan_amount = res_loan_amount.trim();
	   			res_future_amount = res_future_amount.trim();
	   			res_insurance_cover = res_insurance_cover.trim();

	   			String html_content = "";
	   			html_content += "<html><body>";
	   			html_content += "<br/><br/><h4><b>Your Input Values</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>Your Current Annual Income (Rs) </td><td>Rs. "+amount+"</td></tr>";
	   			html_content += "<tr><td>Expected increase in income (% per annum)</td><td>"+rate+" %</td></tr>";
	   			html_content += "<tr><td>Outstanding loan amount (Rs)</td><td>Rs. "+loan_amount+" </td></tr>";
	   			html_content += "<tr><td>Number of Years</td><td>"+year+" </td></tr>";
	   			
	   			html_content += "</table><br/><br/>";
	   			html_content += "<h4><b>Result</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>Your Current Annual Income</td><td>Rs. "+res_amount+"</td></tr>";
	   			html_content += "<tr><td>Expected increase in income (% per annum)</td><td>"+res_rate+"</td></tr>";
	   			html_content += "<tr><td>Outstanding loan amount</td><td>Rs. "+res_loan_amount+"</td></tr>";
	   			html_content += "<tr><td>cumulative income that you will have to take care in next "+year+" years</td><td>Rs. "+res_future_amount+"</td></tr>";
	   			html_content += "<tr><td>Your ideal life cover</td><td>Rs. "+res_insurance_cover+"</td></tr>";
	   			html_content += "</table></body></html>";
	   			
	   			
	   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "Human-Life-Value-Calculator.pdf";
	   			
	   			   OutputStream file = new FileOutputStream(FILE);
	               Document document = new Document(PageSize.A4);
	               PdfWriter.getInstance(document, file);
	               document.open();
	                
	               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
		            //System.out.println("logo---->"+logo);
					
					Image img = Image.getInstance(logo);
					
					Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
					Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
					Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
					Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
					SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
					Calendar cal = Calendar.getInstance();
					Date today_date = cal.getTime(); 
					
					
					PdfPTable insideTable = new PdfPTable(3);
					insideTable.setWidthPercentage(100);
					
					PdfPTable tablezz = new PdfPTable(1);
					tablezz.setWidthPercentage(100);
					PdfPCell cell1 = new PdfPCell(img, true);
					cell1.setBorder(0);
					tablezz.addCell(cell1);
			        tablezz.completeRow();
					
					cell1 = new PdfPCell(tablezz);
					cell1.setBorder(0);
					insideTable.addCell(cell1);
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					Paragraph paragraph =  new Paragraph("", fontNormal);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
					paragraph.setAlignment(Element.ALIGN_RIGHT);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					insideTable.completeRow();
					document.add(insideTable);
					
			        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
			        //paragraph.setSpacingBefore(10);
		            paragraph.setSpacingAfter(5);
		            document.add(paragraph);
		            
		            paragraph = new Paragraph("Human Life Value Calculator",headerBold);
		            paragraph.setAlignment(Element.ALIGN_CENTER);
		            paragraph.setSpacingAfter(20);
					document.add(paragraph);
	               
	               
	            
	                
	               //BaseColor myColor = WebColors.getRGBColor("#A00000");
	               BaseColor base = new BaseColor(255,255,255);
	               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
	               font.setColor(base.BLUE);
	               
	           	paragraph = new Paragraph("URL",headerBold1);
	            paragraph.setAlignment(Element.ALIGN_LEFT);
	            paragraph.setSpacingAfter(5);
				document.add(paragraph);
				
	           Anchor anchor = new Anchor(url,font);
	           anchor.setReference(url);
	           paragraph = new Paragraph();
	           paragraph.add(anchor);
	           document.add(paragraph);
	               
	               HTMLWorker hw = new HTMLWorker(document);
	   			   hw.parse(new StringReader(html_content));
	               
	               document.close();
	               file.close();
	   			
	                File f = new File(FILE);
	    			FileInputStream fin = new FileInputStream(f);
	    			ServletOutputStream outStream = response.getOutputStream();
	    			response.setContentType("application/pdf");
	    			response.setHeader("Content-Disposition", "attachment;filename=Human-Life-Value-Calculator.pdf");
	        		byte[] buffer = new byte[1024];
	        		int n = 0;
	        		while ((n = fin.read(buffer)) != -1) 
	        		{
	        			outStream.write(buffer, 0, n);
	        		}
	        		outStream.flush();
	        		fin.close();
	        		outStream.close();
	   		}
	   		catch (Exception ex) 
	   		{
	   			ex.printStackTrace();
	   		}
	   	}
	 
	 @RequestMapping(value="/downloadSIPStepUpCalcResult")
	   	public void downloadSIPStepUpCalcResult(HttpServletRequest request, HttpServletResponse response) throws IOException 
	   	{		
	   		try 
	   		{
	   			String requestUrl = request.getRequestURL().toString();
	   	 		if(!Utils.isValidUrl(requestUrl, "downloadSIPStepUpCalcResult"))
	   	 		{
	   	 			response.sendRedirect(request.getContextPath() + "/page-not-found?invalidUrl=" + requestUrl);
	       			return;
	   	 		}
	      	   	String sipamount = request.getParameter("sipamount");
	   	   		String sipinterest = request.getParameter("sipinterest");
	   	   		String sipmonth = request.getParameter("sipmonth");
	   	   		
	   	   		String invest_amount = request.getParameter("invest_amount");
	   	   		String interest_total = request.getParameter("interest_total");
	   	   		String final_amount = request.getParameter("final_amount");
	   	   		String url = request.getParameter("url");
	   	   		
	   	   		String sipamount_str = request.getParameter("sipamount");
	   	   		sipamount = sipamount.replaceAll(",", "");
	   	    	String invest_amount_str = request.getParameter("invest_amount");
	   	    	invest_amount = invest_amount.replaceAll(",", "");
	   	    	String interest_total_str = request.getParameter("interest_total");
	   		    interest_total = interest_total.replaceAll(",", "");
	   		    String final_amount_str = request.getParameter("final_amount");
	   	    	final_amount = final_amount.replaceAll(",", "");
	   	   	 	   		
	   			if(sipamount == null){sipamount = "";}
	   			if(sipinterest == null){sipinterest = "";}
	   			if(sipmonth == null){sipmonth = "";}
	   			
	   			if(invest_amount == null){invest_amount = "";}
	   			if(interest_total == null){interest_total = "";}
	   			if(final_amount == null){final_amount = "";}
	   			
	   			sipamount = sipamount.trim();
	   			sipinterest = sipinterest.trim();
	   			sipmonth = sipmonth.trim();
	   			
	   			invest_amount = invest_amount.trim();
	   			interest_total = interest_total.trim();
	   			final_amount = final_amount.trim();
	   			
	   			String html_content = "";
	   			html_content += "<html><body>";
	   			html_content += "<br></br><h4><b>Your Input Values</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>How much you can invest through monthly SIP? (Rs)</td><td>Rs. "+sipamount_str+"</td></tr>";
	   			html_content += "<tr><td>How many months will you continue the SIP?</td><td>"+sipmonth+" Months</td></tr>";
	   			html_content += "<tr><td>What rate of return do you expect? (% per annum)</td><td>"+sipinterest+"%</td></tr>";
	   			html_content += "</table><br/><br/>";
	   			html_content += "<h4><b>Result</b></h4><br/>";
	   			html_content += "<table width='100%' border='1'><tr><th><b>Particulars</b></th><th><b>Value</b></th></tr>";
	   			html_content += "<tr><td>Total SIP Amount Invested</td><td>Rs. "+invest_amount_str+"</td></tr>";
	   			html_content += "<tr><td>Total Growth</td><td>Rs. "+interest_total_str+"</td></tr>";
	   			html_content += "<tr><td>Total Future Value (Your SIP Investment Amount + Growth)</td><td>Rs. "+final_amount_str+"</td></tr>";
	   			html_content += "</table></body></html>";
	   			
	   			String FILE = request.getRealPath("") + File.separator + "download" + File.separator + "SIP-Step-Up-Calculator.pdf";
	   			
	   			   OutputStream file = new FileOutputStream(FILE);
	               Document document = new Document(PageSize.A4);
	               PdfWriter.getInstance(document, file);
	               document.open();
	                
	               String logo = "http://demoproject1.advisorkhoj.org/images/logo/logo.png";
		            //System.out.println("logo---->"+logo);
					
					Image img = Image.getInstance(logo);
					
					Font headerBold1 = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
					Font headerBold = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
					Font fontNormal = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
					Font smallFontNormal = new Font(Font.FontFamily.HELVETICA, 7, Font.NORMAL);
					SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, YYYY");
					Calendar cal = Calendar.getInstance();
					Date today_date = cal.getTime(); 
					
					PdfPTable insideTable = new PdfPTable(3);
					insideTable.setWidthPercentage(100);
					
					PdfPTable tablezz = new PdfPTable(1);
					tablezz.setWidthPercentage(100);
					PdfPCell cell1 = new PdfPCell(img, true);
					cell1.setBorder(0);
					tablezz.addCell(cell1);
			        tablezz.completeRow();
					
					cell1 = new PdfPCell(tablezz);
					cell1.setBorder(0);
					insideTable.addCell(cell1);
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					Paragraph paragraph =  new Paragraph("", fontNormal);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					cell1 = new PdfPCell();
					cell1.setBorder(0);
					paragraph =  new Paragraph("Corporate Office : MC FINANCIAL SERVICES,\n EMAMI CITY TOWER UNIT NO 04-7, \n4TH FLOOR, 2 JESSORE ROAD,\n DUM DUM, KOLKATA 700028.\nTelephone: +91 8017486618\nEmail: care@mcfinserve.com", smallFontNormal);
					paragraph.setAlignment(Element.ALIGN_RIGHT);
					cell1.addElement(paragraph);
					insideTable.addCell(cell1);
					
					insideTable.completeRow();
					document.add(insideTable);
					
			        paragraph = new Paragraph("Date: "+sdf.format(today_date), fontNormal); 
			        //paragraph.setSpacingBefore(10);
		            paragraph.setSpacingAfter(5);
		            document.add(paragraph);
		            
		            paragraph = new Paragraph("SIP Calculator",headerBold);
		            paragraph.setAlignment(Element.ALIGN_CENTER);
		            paragraph.setSpacingAfter(20);
					document.add(paragraph);
	               
	              
	                
	               //BaseColor myColor = WebColors.getRGBColor("#A00000");
	               BaseColor base = new BaseColor(255,255,255);
	               Font font = new Font(Font.FontFamily.TIMES_ROMAN, 12,Font.NORMAL);
	               font.setColor(base.BLUE);
	               
	              	paragraph = new Paragraph("URL",headerBold1);
		            paragraph.setAlignment(Element.ALIGN_LEFT);
		            paragraph.setSpacingAfter(5);
					document.add(paragraph);
					
	               Anchor anchor = new Anchor(url,font);
	               anchor.setReference(url);
	               paragraph = new Paragraph();
	               paragraph.add(anchor);
	               document.add(paragraph);

	            
	               
	               HTMLWorker hw = new HTMLWorker(document);
	   			   hw.parse(new StringReader(html_content));
	               
	               document.close();
	               file.close();
	   			
	               File f = new File(FILE);
	    			FileInputStream fin = new FileInputStream(f);
	    			ServletOutputStream outStream = response.getOutputStream();
	    			response.setContentType("application/pdf");
	    			response.setHeader("Content-Disposition", "attachment;filename=SIP-Calculator.pdf");
	        		byte[] buffer = new byte[1024];
	        		int n = 0;
	        		while ((n = fin.read(buffer)) != -1) 
	        		{
	        			outStream.write(buffer, 0, n);
	        		}
	        		outStream.flush();
	        		fin.close();
	        		outStream.close();
	   		}
	   		catch (Exception ex) 
	   		{
	   			ex.printStackTrace();
	   		}
	   	}
}

