<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script src="https://code.highcharts.com/highcharts.js"></script>
<style>
	.page-heading {
	    padding-top: 8rem;
	    padding-bottom: 2rem;
	}
</style>
<style>
.member {
    box-shadow: 0px 5px 83px 0px rgb(9 29 62 / 15%);
}
/******************* Tools and calc **********************/

.tick {
    color: #000000;
    font-size: 9px;
    height: 11px;
    left: 0;
    line-height: 11px;
    margin-left: -24px;
    position: absolute;
    text-align: center;
  	letter-spacing: 0px;
  	width: 50px;
}
.row-eq-height {
	  display: -webkit-box;
	  display: -webkit-flex;
	  display: -ms-flexbox;
	  display: flex;
	}
.hide {
    display: none !important;
}
.slider {
    width: 100% !important;
    box-shadow: none !important;
    margin-top: 10px;
}
.slider-track {
    background-color: #eee !important;
    background-image: none !important;
}
.slider-selection {
    background: #fbce00 !important;
}
.slider-handle {
    opacity: 1 !important;
}

#emi input[type="text"] {
   margin-top: 0px;
	color: #172460;
	font-weight: bold;
	text-align: center;
	float: right;
	width: 100%;
	height: 40px;
	padding: 0px 10px !important;
	letter-spacing: 2px;
	border-radius: 0;
    border: 1px solid #d8d8d8;
    font-size: 14px;
}
.calc_div {
	margin: 0px auto;    
	background-color:#fff;
	margin-bottom: 5%;
	margin-top: 2%;
	box-shadow: 0px 0px 10px 5px #ccc;
	border-radius: 10px;
	padding-top: 3%;
}
#emi {
    float: left;
    width: 100%;
    border-right: 1px dotted #aaa;
    background: #fff;
    padding-right:30px;
}
.inside_emi {
    padding: 20px 30px;
}
.small_line {
    border-bottom: 1px dotted #aaa;
} 
#emipaymentsummary h4 {
    color: #333;
    font-size: 14px;
    margin: 0px;
    line-height: 25px;
    font-weight: normal;    
}
.emitotalinterest {
    border-bottom: 1px dotted #aaa;
    padding: 10px;
    text-align: center;
}
#emipaymentsummary {
    float: left;
    width: 100%;
    background: #fff;
}
#emipiechart {
    height: 300px;
    overflow: hidden;
    width: 100%;
    margin-bottom: 10px;
    text-align: center;
}
#emipaymentsummary p {
    font-size: 18px;
    font-weight: bold;
    color: #000;        
}

.steps {
	border-color: rgba(0, 0, 0, 0);
	border-style: none solid;
	border-width: 0 1px;
	margin: 0px 0px 35px !important;
	position: relative;
	width: 100%;
}

.highcharts-title tspan {
	letter-spacing: 0px;
}

.slider-handle{
	background-color: #fff;
    border: 2px solid #fbce00;
}

.inside_emi .ques{
	font-family: "Poppins", sans-serif;
    float: left;
    font-weight: 500 !important;
    color: #999;
    font-size: 0.84rem;
    padding-bottom: 5px;
}

.ques{
	font-family: "Poppins", sans-serif;
    font-weight: 500 !important;
    color: #999;
    padding-bottom: 5px;
}

.envision_action{
	font-family: "Poppins", sans-serif;
    font-size: 16px;
    text-decoration: underline;
    color: #ffffff;
    text-decoration-color: #f14141;
}

#tenurechoice {
    float: left;
    margin-left: 20px;
}

.toggle {
    background: url(../img/toggle-closed.png) no-repeat scroll 50% 50% rgba(0,0,0,0);
    cursor: pointer;
}
.toggle-open {
    background: url(../img/toggle-open.png) no-repeat scroll 50% 50% rgba(0,0,0,0);
    cursor: pointer;
}
.member .member__info .member__job {
	font-size: 1.3rem;
}

.member_detail {
    font-size: 0.99rem !important;
    line-height: 25px;
}

.member__info_detail {
	padding: 25px 30px !important;
}


.list-group-item .row > * {
    flex-shrink: 0;
    width: 100%;
    max-width: 100%;
    padding-right: calc(var(--bs-gutter-x) * .5);
    padding-left: calc(var(--bs-gutter-x) * .5);
    margin-top: var(--bs-gutter-y);
    font-weight: 700;
}
/********************* Tools and calc end ******************/
</style>

<script>
var sip_amount = "";
var interest_rate = "";
var period = "";
var accountMap = "";

var invested_amount = 0;
var growth_value = 0;
var maturity_amount = 0;

$(document).ready(function(){

	sip_amount = '${sip_amount}';
	interest_rate = '${interest_rate}';
	period = '${period}';
	
	sipAmount = parseInt(sip_amount);
	rateofReturn = parseFloat(interest_rate);
	sipMonth = parseInt(period);
	
	$('#sipamount').val(numbersWithComma(sipAmount));
	$('#sipinterest').val(rateofReturn);
	$('#sipmonth').val(sipMonth);
	
	accountMap = '${accountMap}';	
	
	$("#amount_slider").slider({
        min: 0,
        max: 100000,
        tooltip: "show",
        step: 1,
        precision: 0,
        value: sipAmount
	}).on("slideStop", function(slideEvt) {
		$("#sipamount").val(numbersWithComma(slideEvt.value));
		calculateSIP();
	});
	
	$("#month_slider").slider({
        min: 0,
        max: 450,
        tooltip: "show",
        step: 1,
        precision: 0,
        value: sipMonth
	}).on("slideStop", function(slideEvt) {
		$("#sipmonth").val(slideEvt.value);
		calculateSIP();
	});
	
	$("#interest_slider").slider({
        min: 5,
        max: 20,
        tooltip: "show",
        step: 0.1,
        precision: 1,
        value: rateofReturn
	}).on("slideStop", function(slideEvt) {
		var term = slideEvt.value;
		var val = $('input:radio[name=term]:checked').val();
		if(val == "month")
		{
			term = term * 12;
		}
		$( "#sipinterest" ).val(term);
		calculateSIP();
	});
	
	$('input.number').change(function() {
		$(this).val(function(index, value) {
			value = value.replace(/,/g,'');
		    return numbersWithComma(value);
		});
	});

	calculateSIP();
	
	$('#datepicker').datepicker({
        changeYear: true,
        showButtonPanel: true,
        disableTouchKeyboard:true,
        dateFormat: 'yy',
        onClose: function(dateText, inst) { 
            var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();
            $(this).datepicker('setDate', new Date(year));
            initiateChart(year, 0);
        }
    });
    
    $("#datepicker").focus(function () {
        $(".ui-datepicker-month").hide();
    });
    
	var currentYear = new Date().getFullYear();
	$( "#datepicker" ).val(currentYear);
});


function amountChange()
{
	var amount = $('#sipamount').val();
	amount = amount.replace(/,/g,'');
	$( "#amount_slider" ).slider("setValue",amount);
	calculateSIP();
}
function interestChange()
{
	var interest = $('#sipinterest').val();
	$( "#interest_slider" ).slider("setValue",interest);
	calculateSIP();
}
function monthChange()
{
	var month = $('#sipmonth').val();
	$( "#month_slider" ).slider("setValue", month);
	calculateSIP();
}
function numbersWithComma(x) 
{
	x = x.toString();
	var afterPoint = '';
	if(x.indexOf('.') > 0)
	   afterPoint = x.substring(x.indexOf('.'),x.length);
	x = Math.floor(x);
	x = x.toString();
	var lastThree = x.substring(x.length-3);
	var otherNumbers = x.substring(0,x.length-3);
	if(otherNumbers != '')
	    lastThree = ',' + lastThree;
	var res = otherNumbers.replace(/\B(?=(\d{2})+(?!\d))/g, ",") + lastThree + afterPoint;
	return res;
}

function calculateSIP()
{
	var sipAmount = $('#sipamount').val();
	var rateofReturn = $('#sipinterest').val();
	var sipMonth = $('#sipmonth').val();
	
	sipAmount = sipAmount.replace(/,/g, "");
	
	sipAmount = parseInt(sipAmount);
	sipMonth = parseInt(sipMonth);
	rateofReturn = parseFloat(rateofReturn,10);
	
	invested_amount = 0;
	growth_value = 0;
	maturity_amount = 0;
	
	$.ajaxSetup({async:false});
	$.post("/tools-and-calculators/getSIPCalcResult", {sip_amount : "" + sipAmount + "",interest_rate : "" + rateofReturn + "",period : "" + sipMonth + ""}, function(data)
    {
		var result = $.trim(data);
		var obj = jQuery.parseJSON(result);
		
		if(obj.status == 400)
		{
			alert(obj.msg);
			return false;
		}
		
		invested_amount = obj.invested_amount;
		growth_value = obj.growth_value;
		maturity_amount = obj.maturity_amount;
		
    },'text');
	
    $('#res_amount_invest').html(numbersWithComma(invested_amount));
    $('#res_total_interest').html(numbersWithComma(growth_value));
	$('#res_total_amount').html(numbersWithComma(maturity_amount));
	renderChart(invested_amount, growth_value);
	
	var d = new Date();
	var current_year = d.getFullYear(); 
	var current_month = d.getMonth();
	barChartValuesPrepare(current_year,current_month,sipAmount);
}

function downloadResult()
{
	sipAmount = numbersWithComma(sipAmount);
	invested_amount = numbersWithComma(invested_amount);
	growth_value = numbersWithComma(growth_value);
	maturity_amount = numbersWithComma(maturity_amount);

	
	var calc_url = window.location.href;

    var param = "?sipamount="+sipAmount+"&sipinterest="+rateofReturn+"&sipmonth="+sipMonth;
	param += "&invest_amount="+invested_amount+"&interest_total="+growth_value+"&final_amount="+maturity_amount+"&url="+calc_url;
	
	var url = '/tools-and-calculators/downloadSIPCalcResult'+param;
	window.location = url;
	
       setTimeout(function(){
    	   swal({title:"",text:"Thanks for the Download."});
   	},1000);
}

function renderChart(amount,total_interest)
{
	amount = parseFloat(amount);
	total_interest = parseFloat(total_interest);
	
	$('#emipiechart').highcharts({
		 colors: ['#d90d15', '#054F80', '#596157', '#cfd186', '#24CBE5', '#64E572', 
       '#FF9655', '#FFF263', '#6AF9C4'],
      chart: {
          plotBackgroundColor: null,
          plotBorderWidth: null,
          plotShadow: false
      },
      title: {
          text: ''
      },
      tooltip: {
  	    pointFormat: '{point.percentage:.1f}%'
      },
      legend: {
          borderWidth: 1,
          borderRadius: 5,
      },
      credits: {
          enabled: false
      },
      plotOptions: {
          pie: {
              allowPointSelect: true,
              cursor: 'pointer',
              dataLabels: {
                  enabled: false,
                  color: '#000000',
                  connectorColor: '#000000',
                  format: '<b>{point.name}</b>: {point.percentage:.1f} %'
              },
              showInLegend: true
          }
      },
      series: [{
          type: 'pie',
          data: [
              ['Total SIP Amount Invested', amount],
              {
                  name: 'Total Growth',
                  y: total_interest,
                  sliced: true,
                  selected: true
              }
          ]
      }]
  });
}

function renderBarChart(yearArr,principalArr,interestArr,balanceArr)
{
	$('#emibarchart').highcharts({
        chart: {
            zoomType: 'xy',
            spacingTop: 40
        },
        title: {
            text: 'Systematic Investment Plan (SIP) Growth Chart',
            align: 'center',
            y: -30,
            style: {
				fontSize: '13px',
				fontWeight: 600
            }
        },
        legend: {
            borderWidth: 1,
            borderRadius: 5,
        },
        credits: {
            enabled: false
        },
        xAxis: [{
        	 title: {
                 text: 'Year'
             },
            categories: yearArr,
			tickColor: 'black',
	        tickLength: 5,
	        tickWidth: 1,
	        tickPosition: 'outside',
	        lineWidth:1,
	      	lineColor:'black'
        }],
        yAxis: [{ // Primary yAxis
            title: {
                text: 'Total SIP Value'
            },
			 labels: {
                //format: '$ {value}'
            },
			min: 0,
		   	tickColor: 'black',
	        tickLength: 5,
	        tickWidth: 1,
	        tickPosition: 'outside',
	        lineWidth:1,
	      	lineColor:'black'
        }, { // Secondary yAxis
            title: {
                text: 'SIP Investment'
            },
            labels: {
                //format: '$ {value}'
            },
            opposite: true,
			min: 0,
			tickColor: 'black',
	        tickLength: 5,
	        tickWidth: 1,
	        tickPosition: 'outside',
	        lineWidth:1,
	      	lineColor:'black'
        }],
        tooltip: {
            shared: true
        },
        legend: {
            layout: 'horizontal',
            align: 'right',
            verticalAlign: 'top',
            floating: true,
            backgroundColor: '#FFFFFF',
			x:0,
			itemStyle: {
		        color: '#000000',
		        fontWeight: 'bold',
		        fontSize: '12px'
		    }
        },
		plotOptions: {
            column: {
                stacking: 'normal'
            }
        },
        series: [{
            name: 'SIP Investment',
            color: '#d90d15',
            type: 'column',
            yAxis: 1,
            data: principalArr,
            tooltip: {
                valuePrefix: 'Rs. '
            },
			index:1,
        	legendIndex:0

        },
		{
            name: 'Growth',
            color: '#054F80',
            type: 'column',
            yAxis: 1,
            data: interestArr,
            tooltip: {
                valuePrefix: 'Rs. '
            },
			index:0,
        	legendIndex:1

        }, 
		{
            name: 'Total SIP Value',
            color: '#e41d23',
            type: 'spline',
            data: balanceArr,
            tooltip: {
                valuePrefix: 'Rs. '
            },
			index:2,
        	legendIndex:2
        }]
    });
}

function barChartValuesPrepare(current_year, current_month, sipamounts)
{
	var years = sipMonth / 12;
	var mon = 12;
	var yearArr = new Array();
	var principalArr = new Array();
	var interestArr = new Array();
	var balanceArr = new Array();

	for(var k=1;k<=years;k++)
	{
		var value1 = (rateofReturn / 100) / 12;
	    var value3 = 1 + value1;
		var value4 = Math.pow((value3), (mon + 1));
	    var amount1 = (value4 - 1);
	    var amount2 = amount1 / value1;
	    var final_amount = (sipamounts * amount2) - sipamounts;
	    final_amount = Math.round(final_amount);
	    var invest_amount = sipamounts * mon;
	    var interest_total = final_amount - invest_amount;
	    yearArr.push(current_year);
		principalArr.push(invest_amount);
		interestArr.push(interest_total);
		balanceArr.push(final_amount);
		current_year = current_year + 1;
		mon = mon + 12;
	}
	renderBarChart(yearArr,principalArr,interestArr,balanceArr);
}

</script>
  <div class="main-content">

     <!-- Section: inner-header -->
    <section class="inner-header divider parallax layer-overlay overlay-dark-5" data-bg-img="/images/bg/slide1.jpg">
      <div class="container pt-70 pb-20">
        <!-- Section Content -->
        <div class="section-content">
          <div class="row">
            <div class="col-md-12">
              <h2 class="title text-white">SIP Return Calculator</h2>
              <ol class="breadcrumb text-left text-black mt-10">
                <li><a href="#">Home</a></li>
                <li><a href="#">Tools & Calculators</a></li>
                <li class="active text-gray-silver">SIP Return Calculator</li>
              </ol>
            </div>
          </div>
        </div>
      </div>
    </section>


        <!-- Section -->
        <section class="section bg-lighter mb-2">
            <div class="container">
              <div class="row text-right">
				<div class="col-sm-12">
                    <button style="margin-bottom:20px;" type="submit" class="btn text-white btn-lg btn-flat btn-theme-colored2" onclick="downloadResult()" data-loading-text="Please wait...">Download</button>
				</div>
			</div>
                <div class="row justify-content-lg-between">
                <div class="col-lg-7 wow fadeInRight" data-wow-duration="0.5s" data-wow-delay="0.1s">
                        <div class="row calculator">
                            <div class="col-sm-12 my-3">
                                <div class="service-box icon-box iconbox-theme-colored bg-white p-30 mb-10 border-1px">
                                    <p class="m-0 pb-2">
                                    	How much you can invest through monthly SIP? (Rs)
                                    </p>
                                    <p class="m-0">
                                    	<input type="text" class="form-control" value="25,000" id="sipamount" class="number" maxlength="6" onchange="amountChange()" />
                                    </p>
                                    <p class="m-0">
                                    	<div id="amount_slider" style="margin:0px;"></div>
										<div class="steps" id="loanamountsteps">
											<span style="left: 0%;" class="tick">|<br />
											<span class="marker">0</span></span><span style="left: 25%;" class="tick">|<br />
											<span class="marker">25k</span></span><span style="left: 50%;" class="tick">|<br />
											<span class="marker">50k</span></span><span style="left: 75%;" class="tick">|<br />
											<span class="marker">75k</span></span><span style="left: 100%;" class="tick">|<br />
											<span class="marker">1 Lakh</span></span>
										</div>
                                    </p>
                                </div>
                            </div>
                            
                            <div class="col-sm-12 my-3">
                               <div class="service-box icon-box iconbox-theme-colored bg-white p-30 mb-10 border-1px">
                                    <p class="m-0 pb-2">
                                    	How many months will you continue the SIP?
                                    </p>
                                    
                                    <p class="m-0">
                                    	<input type="text" class="form-control" value="120" id="sipmonth" maxlength="3" onchange="monthChange()" />
                                    </p>
                                    
                                    <p class="m-0">
                                    	<div id="month_slider" style="margin:0px;"></div>
										<div class="steps" id="loantermsteps">
											<span style="left: 0%;" class="tick">|<br />
										<span class="marker">0</span></span><span style="left: 16.66%;" class="tick">|<br />
										<span class="marker">75</span></span><span style="left: 33.33%;" class="tick">|<br />
										<span class="marker">150</span></span><span style="left: 50%;" class="tick">|<br />
										<span class="marker">225</span></span><span style="left: 66.66%;" class="tick">|<br />
										<span class="marker">300</span></span><span style="left: 83.33%;" class="tick">|<br />
										<span class="marker">375</span></span><span style="left: 100%;" class="tick">|<br />
											<span class="marker">450</span></span>
										</div>
                                    </p>
                                </div>
                            </div>
                            
                            
                            <div class="col-sm-12 my-3">
                                <div class="service-box icon-box iconbox-theme-colored bg-white p-30 mb-10 border-1px">
                                    <p class="m-0 pb-2">
                                    	What rate of return do you expect? (% per annum)
                                    </p>
                                    
                                    <p class="m-0">
                                    	<input type="text" class="form-control" value="12.5" id="sipinterest" maxlength="4" onchange="interestChange()" />
                                    </p>
                                    
                                    <p class="m-0">
                                    	<div id="interest_slider" style="margin:0px;"></div>
										<div class="steps">
											<span style="left: 0%;" class="tick">|<br />
											<span class="marker">5</span></span><span style="left: 16.66%;" class="tick">|<br />
											<span class="marker">7.5</span></span><span style="left: 33.33%;" class="tick">|<br />
											<span class="marker">10</span></span><span style="left: 50%;" class="tick">|<br />
											<span class="marker">12.5</span></span><span style="left: 66.66%;" class="tick">|<br />
											<span class="marker">15</span></span><span style="left: 83.33%;" class="tick">|<br />
											<span class="marker">17.5</span></span><span style="left: 100%;" class="tick">|<br />
											<span class="marker">20</span></span>
										</div>
                                    </p>
                                </div>
                            </div>
                            
                            
                            
                        </div>
                    </div>
                   <div class="col-lg-5 my-3 wow fadeInRight" data-wow-duration="0.5s" data-wow-delay="0.1s" style="visibility: visible; animation-duration: 0.5s; animation-delay: 0.1s; animation-name: fadeInRight;">

                        <div class="row pb-4">
                        <div class="col-sm-12">
							<div class="service-box icon-box iconbox-theme-colored bg-white p-30 mb-10 border-1px">
                                <div id="emipiechart"></div>
							</div>
							</div>
						</div>
						
						<div class=" mb-5 text-center">
                                <div class="card-body p-0">
                                    <ul class="list-group list-group-flush">
                                        <li class="service-box icon-box iconbox-theme-colored bg-white p-30 mb-10 border-1px">
                                            <div class="row">
                                                <span class="h6">Total SIP Amount Invested</span>
                                            	<p class="text-muted text-sm mt-0 mb-0  d-lg-block">&#8377; <span class="text-theme-primary" id="res_amount_invest"></span></p>
                                            </div>
                                        </li>
                                       <li class="service-box icon-box iconbox-theme-colored bg-white p-30 mb-10 border-1px">
                                            <div class="row">
                                                <span class="h6">Total Growth</span>
                                            	<p class="text-muted text-sm mt-0 mb-0  d-lg-block">&#8377; <span class="text-theme-primary" id="res_total_interest">7,48,99,805<span class="text-theme-primary" id="res_target_wealth"></span></p>
                                            </div>
                                        </li>
                                        <li class="service-box icon-box iconbox-theme-colored bg-white p-30 mb-10 border-1px">
                                            <div class="row">
                                                <span class="h6">Total Future Value</span>
                                            	<p class="text-muted text-sm mt-0 mb-0  d-lg-block">&#8377; <span class="text-theme-primary" id="res_total_amount"></span></p>
                                            </div>
                                        </li>
                                    </ul>
                                </div>
                            </div>


                    </div>
                    
                    <div class="row">
                    	<div class="col-lg-12" style="padding-left:30px; padding-right:30px;">
                    	<div class="service-box icon-box iconbox-theme-colored bg-white p-30 mb-10 border-1px">
                    		<div id="emibarchart"></div>
                    		 <div class="single-privacy text-justify">
						         <p>This is a simple strategy for accumulating wealth over a period of time by investing regularly at a fixed interval of time in mutual fund schemes, this is similar to the concept of recurring deposits scheme, but this being in equity come tagged with relatively a higher risk and higher return than the recurring deposit.</p>
						         <h3 class="mt-0">What is Systematic Investment Plan?</h3>
						         <p>An investor commits to invest a specific amount for a continuous period at regular intervals, this ensures that he gets more units when prices are lower and fewer units when prices are high, this works on the principle of rupee cost averaging when invested at different levels and automatically participate in the swing of the market.</p>
						         <h3 class="mt-0">Advantages of Systematic Investment Plan:</h3>
						         <p>Power of Compounding, To avail the benefit of power of compounding one has to start early and invest regularly, a delayed investment will lead to greater financial burden to meet the required goals, at early stage a less investment needed where as more investment is needed at a later stage to accumulate the same planned corpus.</p>
						         <h3 class="mt-0">Rupee-Cost averaging:</h3>
						         <ol class="font-15">
						            <li>It means averaging the cost price of your investments.</li>
						            <li>SIP helps in averaging the cost as equal amount is invested regularly every month at different NAVs. SIP works well in a volatile market as in the months where markets are down you get more number of units as the NAV is down and when the markets are up you get less number of units. But over all the prices gets averaged out.</li>
						            <li>Let us see how: Say you make your first investment of Rs 1,000 at a NAV of Rs 10. In this case, the units acquired will be 100 (1,000/10). You make the next investment of Rs 1,000 at a NAV of Rs 12. Units acquired now will be 83.33333 (1,000/12). Now also suppose that you make the third investment of Rs 1,000 at a NAV of Rs 9 and the units acquired will be 111.1111 (1,000/9).</li>
						            <li>The average purchase cost works out to Rs 10.19 (3,000/294.4444).</li>
						         </ol>
						         <h3 class="mt-0">Convenience:</h3>
						         <p>It is very easy to start an SIP, you need to plan your saving wisely and keep aside some amount of money every month for investing in funds, investment can be done either by post dated cheques or through ECS instructions in specific fund house scheme, its always better to start at an early age with small amount and increase the same from time to time. If you have not invested yet, start now without any delay, waiting for the right time to invest can lead to missed opportunity, a Systematic Investment Plan (SIP) is a smart way to achieve your various financial goals and ensures you with the required corpus which was initially planned for the specific requirement.</p>
						         <ol class="font-15">
						            <li>One can take the benefit of SIP only, when you choose the right schemes and be faithful and continue to stick to it, without any deviations.</li>
						            <li>SIP investment in well diversified and good performing scheme that can provide financial solutions to your long term goals like child education, marriage and your retirement.</li>
						            <li>An investment of Rs.2000 every month for the next 15 years at 15% return per annum can fetch you Rs.12,32,731 at the end of 15th year (solution for your child education).</li>
						            <li>An investment of Rs.3768 every month in the next 20 years @ 15% return per annum can fetch Rs.50 lakhs at the end of 20th year. This could be the solution for your retirement.</li>
						         </ol>
						      </div>
                    	</div>
                    	</div>
                    </div>
                    
                </div>
            </div>
        </section>
        <!-- End Section -->
  </div>