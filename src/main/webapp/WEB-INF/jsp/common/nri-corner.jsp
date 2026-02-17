<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<script>
var arr  = [];
var arr1 = [];
var arr2 = [];
$(document).ready(function(){
	arr.push({question:'Who is a NRI?', answer:'<p class="text-justify">According to the Foreign Exchange Management Act (FEMA), 1999, "an NRI is a person resident outside India who is either a citizen of India or a person of Indian origin (PIO)."</p><p class="text-justify">A person who has been in India for 182 days or more during a financial year and 265 days or more during the preceding four financial years qualifies as a NRI. NRIs can continue to enjoy non - resident status in India if their presence in India is more than 60 days but less than 182 days in a financial year, even if their stay in India during the past four financial year is 365 days or more.</p><p class="text-justify">Also, a person who has been deputed in a job overseas for more than 6 months, also qualifies for non-resident status. However, those who stay abroad on business visits or medical treatment, study or such other purposes which do not indicate or mean an intention to stay there for an indefinite period are not considered NRI.</p>'});
	arr.push({question:'Who is a person of Indian origin (PIO)?', answer:'<p class="text-justify">A Person of Indian Origin (PIO) means a citizen of any country (other than Bangladesh or Pakistan), if he or she at any time has held an Indian passport or He or she or either of his/her parents or grandparents was a citizen of India by virtue of the constitution of India He or she is a spouse of an Indian citizen.</p>'});
	arr.push({question:'What are the different types of rupee accounts that are permitted and can be maintained by NRIs?', answer:'<p class="text-justify">A NRI can maintain three types of rupee accounts in India as mentioned below -</p><ol class="text-justify">	<li>NRE: Non-Resident (External) Rupee Account</li>	<li>NRO: Non-Resident (Ordinary) Rupee Account</li>	<li>FCNR- B: Foreign Currency (Non -Resident)</li></ol>'});
	arr.push({question:'What are NRE and NRO accounts?', answer:'<p class="text-justify">Non-Resident (External) Rupee (NRE) Account - NRE is a rupee bank account from which funds are freely repatriable. It can be opened with either fund remitted from abroad or local funds maintained in NRE/ FCNR accounts, which can be remitted abroad. The deposits can be used for all legitimate purposes. The balance in the account is freely repatriable.</p><p class="text-justify">Interest credited to the NRE accounts is exempt from tax in the hands of the NRI</p><p class="text-justify">Non-Resident Ordinary Rupee (NRO) Account - NRO is a rupee bank account and can be opened with funds either remitted from abroad or generated in India. The amounts in such an account generally cannot be repatriable. However, funds in NRO accounts can be remitted abroad subject to/as per various directives in force at the time of repatriation.</p>'});
	arr.push({question:'What is the distinction between NRE and NRO accounts?', answer:'<p class="text-justify">Balances held in NRE accounts can be repatriated abroad freely, while funds in NRO accounts cannot be remitted abroad but have to be used only for local payments in rupees. Funds due to the non-resident accountholder which do not qualify, under the Exchange Control regulations, for remittance outside India are required to be credited to NRO accounts.</p>'});
	arr.push({question:'Which Mutual Fund houses (AMCs) accept deposit from NRIs or PIOs?', answer:'<p class="text-justify">All the Asset Management Companies (AMCs) in India don\'t allow NRIs especially from US and Canada because of the cumbersome compliance requirements under Foreign Account Tax Compliance Act (FATCA) in these countries. However following fund houses do accept investments from NRIs from US and Canada -</p><ol>	<li>Birla Sun Life Mutual Fund</li>	<li>ICICI Prudential Mutual Fund</li>	<li>UTI Mutual Fund</li>	<li>SBI Mutual Fund</li>	<li>IDFC Mutual Fund</li>	<li>Reliance Mutual Fund</li>	<li>Sundaram Mutual Fund</li>	<li>L&amp;T Mutual Fund</li>	<li>DHFL Pramerica</li>	<li>PPFAS mutual fund</li>	<li>ICICI Prudential Mutual Fund</li></ol>'});
	arr.push({question:'What about NRIs from the rest of the world (excepting US and Canada)?', answer:'<p class="text-justify">NRIs from other countries can invest in almost any scheme of any mutual fund in India. They are allowed to invest in mutual funds in India on a repatriable or non-repatriable basis subject to regulations prescribed under the Foreign Exchange Management Act (FEMA). For general NRIs (not from USA and Canada) the process of investing in Indian mutual funds is as</p>'});
	arr.push({question:'How the dividends and redemption proceeds are paid to NRIs?', answer:'<p class="text-justify">Normally, dividends and redemptions are paid through direct credit to the designated bank account provided by the NRI in the scheme.</p>'});
	arr.push({question:'Is the indexation benefit allowed to NRIs?', answer:'<p class="text-justify">Yes, the indexation benefit is allowed to NRIs. Generally indexation benefit is required to be taken into account, in context to mutual fund, while calculating long term capital gains taxes for debt mutual funds.</p>'});
	arr.push({question:'What is the taxation of mutual funds for NRIs?', answer:'<p class="text-justify"><b>Equity or Equity oriented Mutual Funds:</b> Short term capital gains (holding period &lt; 1 year) are taxed at 15%. Apart from tax @ 15%, 15% surcharge + 3% Cess is also payable. Thus, making it a total of 17.7675%. Long term capital gains (investments held for more than 1 year) are however completely exempt from capital gains taxes. Tax is deducted at source (TDS) @17.7675% in case of short term capital gains.</p><p class="text-justify"><b>Debt Funds:</b> Short term capital gains (holding period &lt; 3 years) are taxed as per income tax slab of the NRI investor. A 15% surcharge + 3% Cess is also payable. For example - If a NRI is in 30% tax bracket, he or she will have to pay 35.535% of taxes.</p><p class="text-justify">Tax is deducted at source (TDS) @35.535% in case of short term capital gains (in case of 30% tax bracket).</p><p class="text-justify">Long term capital gains (holding period &gt; 3 years) are taxed (provided the funds are listed) at 20% after indexation. Surcharge and cess are also payable @15% + 3% respectively. Thus, the total tax is 23.69%.</p><p class="text-justify">Tax is deducted at source (TDS) @23.69% in case of long term capital gains in case of debt funds.</p>'});
	arr.push({question:'What are Growth and Dividend Options in a Mutual Fund Scheme?', answer:'   <p class="text-justify"></p><p class="text-justify">Growth and Dividend are essentially options of how investors want cash-flows. During the course of a year, a mutual fund scheme may make profits through dividends from shares ownership or interests from bonds owned by the scheme and also through portfolio churn (profit booking by buying and selling shares and bonds). In a growth option the profit is re-invested to generate more returns whereas in dividend option the profits are distributed to the investors on a regular basis (annual, semi-annual, quarterly, monthly etc). Dividends are declared on a per unit basis. Capital appreciation is much higher in growth option because investors benefit from compounding over a long investment horizon; NAV in growth options grows much more than dividend options where the NAVs get re-adjusted whenever the scheme declares dividends. However, some investors may need income during the tenure of the investment and dividend option is suitable for such investors.</p><p class="text-justify">Dividend re-investment is another option available to investors. In this option the dividends instead of being distributed to investors, get re-invested to buy units of the scheme. A dividend re-investment option works very much like growth option. The major difference between growth and dividend re-investment option is that, in growth option investor gets capital appreciation through growth in NAV, whereas in dividend re-investment the investor gets capital appreciation through incremental units (the NAVs of dividend and dividend re-investment options are the same). Tax consequences of growth and dividend re-investment option are different (we will discuss in more details in a separate post).</p>'});
	arr.push({question:'Is mutual fund dividends tax free for NRIs?', answer:'<p class="text-justify">Dividends are tax-free in the hands of the NRI investors.Â However in case of dividends received from debt or hybrid debt oriented mutual funds (MIPs), the mutual fund houses pay dividend distribution tax (DDT) @ rate of 28.84% before distributing dividends.</p>'});
	arr.push({question:'How and when Tax is deducted (TDS) at source in case of NRIs?', answer:'<p class="text-justify">Dividends are tax-free in the hands of the NRI investors.Â However in case of dividends received from debt or hybrid debt oriented mutual funds (MIPs), the mutual fund houses pay dividend distribution tax (DDT) @ rate of 28.84% before distributing dividends.</p>'});
	arr.push({question:'How and when Tax is deducted (TDS) at source in case of NRIs?', answer:'      		<p class="text-justify">Tax is deducted at source (TDS) @17.7675% in case of short term capital gains arising out of equity or equity oriented mutual funds.</p><p class="text-justify">Tax is deducted at source (TDS) @35.535% in case of short term capital gains (Example - If the NRI is in 30% tax bracket).</p><p class="text-justify">Tax is deducted at source (TDS) @23.69% in case of long term capital gains in case of debt funds. No TDS is done in case of long term capital gains arising out of equity mutual fund investments.</p>'});
	arr.push({question:'When certificate of TDS is issued to NRIs?', answer:'<p class="text-justify">Like resident individuals, TDS certificates (Form 16A) are issued on a quarterly basis to NRIs and emailed to their registered email ID with the AMC or sent through post. The same can also be viewed online after registering with TRACES (TDS reconciliation Analysis and Correction Enabling System) <a href="https://nriservices.tdscpc.gov.in/nriapp/login.xhtml">https://nriservices.tdscpc.gov.in/nriapp/login.xhtml</a></p>'});
	arr.push({question:'What are the KYC and FATCA requirements in case of NRIs?', answer:'<p class="text-justify">NRIs will need to submit following documents to the AMC (mutual fund house) or the R&amp;T agent for fulfilling the mutual funds KYC requirements -</p><ol>	<li>Self attested copy of PAN</li>	<li>Self attested copy of Passport/ PIO Card</li>	<li>Address proof (both Indian and overseas)</li>	<li>Passport size photograph</li>	<li>Duly filled in KYC Form along with colour passport size photograph</li>	<li>Additional information required for FATCA (Foreign Account Tax Compliance Act) -</li></ol><p class="text-justify">Tax number of country of residency (Other than India)</p><ol>	<li>Income Slab</li>	<li>Occupation</li>	<li>Total net worth</li>	<li>Passport size photograph</li>	<li>Declaration, if you are politically exposed or not</li></ol>'});
	arr.push({question:'How to get KYC and FATCA requirements fulfilled in India?', answer:'<p class="text-justify">NRIs on a visit to India can simply contact a mutual fund distributor or visit any mutual fund registrar officer with the aforesaid documents and complete the KYC and FATCA process.</p><p class="text-justify">Documents verification and IPV will be done at the same time and you are good to start investing in mutual funds. IPV or In-person verification is a process wherein an authorized official confirms your presence and verifies the copies of aforesaid documents with the originals in your presence.</p>'});
	arr.push({question:'How to get In-person verification (IPV) done if the NRI is not in India?', answer:'<p class="text-justify">NRIs on a visit to India can simply contact a mutual fund distributor or visit any mutual fund registrar officer with the aforesaid documents and complete the KYC and FATCA process.</p><p class="text-justify">Once IPV and mandatory document verification is completed, you can send the KYC form along with the aforementioned documents to their mutual fund distributor or the fund house (AMC) or the mutual fund R&amp;T agents (CAMS or Karvy). On submission, the KYC information will be updated in the system in a few weeks.</p><p class="text-justify">The KYC details can be viewed by entering the PAN number here - <a href="https://www.cvlkra.com/kycpaninquiry.aspx">https://www.cvlkra.com/kycpaninquiry.aspx</a></p>'});
	arr.push({question:'Can NRIs invest through Power of Attorney?', answer:'<p class="text-justify">After the NRI has made the initial investments, it may not be possible for him to keep track of his money and take investment decisions based on market movements that at times may call for additional purchases, switches or redemptions etc. even when he is away.</p><p class="text-justify">Mutual funds allow a power of attorney (POA) holder to take these decisions on the behalf of the NRI investor. All that the POA holder needs to do is to submit the original POA or an attested copy of it to the fund house (AMC). The POA should have signatures of both the NRI and the POA holder. The POA holdersâ€™ signature will be verified for processing any such transaction.</p>'});
	arr.push({question:'Can a NRI make a nomination in his investments?', answer:'<p class="text-justify">An NRI can make a resident Indian or NRI/PIO his nominee in the mutual fund schemes in which he has invested. An NRI can also be the nominee for investments made by a local resident Indian individual. Fund houses also allow an NRI to have a joint holding with a resident Indian or another NRI / PIO in a scheme.</p>'});
	arr.push({question:'Can a NRI invest in Mutual Fund Tax Savings Schemes?', answer:'<p class="text-justify">Yes, a NRI/PIO can invest in ELSS (Equity Linked Savings Schemes) of Mutual Funds if he or she is willing to avail tax rebate under Section 80C of The Income Tax Act 1961. Currently the limit is Rs. 150,000 (Rupees One Lac Fifty Thousand only) per annum.</p>'});

	var query = '';
	
	for(var i=1; i<=arr.length; i++)
	{
		k = i + 10;
		if(i == 1) {
			query += '<div class="panel">';
			query += '<div class="panel-title"> <a class="collapsed" data-parent="#accordion1" data-toggle="collapse" href="#accordion'+k+'" class="active" aria-expanded="true"> <span class="open-sub"></span> <strong>Q. '+arr[i-1].question+'</strong></a> </div>';	
			query += '<div id="accordion'+k+'" class="panel-collapse collapse in" role="tablist" aria-expanded="true">';
			query += '<div class="panel-content">';
			query += arr[i-1].answer;
			query += '</div>';
			query += '</div>';
			query += '</div>';
			query += '</div>';
		}
		else {
			query += '<div class="panel">';
			query += '<div class="panel-title"> <a class="collapsed" data-parent="#accordion1" data-toggle="collapse" href="#accordion'+k+'" class="active" aria-expanded="false"> <span class="open-sub"></span> <strong>Q. '+arr[i-1].question+'</strong></a> </div>';	
			query += '<div id="accordion'+k+'" class="panel-collapse collapse" role="tablist" aria-expanded="false">';
			query += '<div class="panel-content">';
			query += arr[i-1].answer;
			query += '</div>';
			query += '</div>';
			query += '</div>';
			query += '</div>';
		}
								
	}
	
	$("#accordion1").html(query);


	
	
	
});


</script>

  <!-- Start main-content -->
  <div class="main-content">
    <!-- Section: inner-header -->
        <!-- Section: inner-header -->
    <section class="inner-header divider parallax layer-overlay overlay-dark-5" data-bg-img="/images/bg/slide1.jpg">
      <div class="container pt-120 pb-20">
        <!-- Section Content -->
        <div class="section-content">
          <div class="row">
            <div class="col-md-12">
              <h2 class="title text-white">NRI Corner FAQ's</h2>
              <ol class="breadcrumb text-left text-black mt-10">
                <li><a href="#">Home</a></li>
                <li><a href="#">FAQ</a></li>
                <li class="active text-gray-silver">NRI Corner FAQ's</li>
              </ol>
            </div>
          </div>
        </div>
      </div>
    </section>

    <section>
      <div class="container">
        <div class="row">
          <div class="col-md-8 col-md-offset-2">
            <div id="accordion1" class="panel-group accordion">
            


            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
  <!-- end main-content -->