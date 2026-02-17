<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<!-- Header -->
  <header id="header" class="header modern-header modern-header-theme-colored">
    <div class="header-top bg-theme-colored sm-text-center">
      <div class="container">
        <div class="row">
          <div class="col-md-8">
            <div class="widget text-white">
              <i class="fa fa-clock-o text-theme-colored2"></i> Opening Hours:  Mon - Tues : 6.00 am - 10.00 pm, Sunday Closed
            </div>
          </div>
          <div class="col-md-4">
            <div class="widget pull-right flip sm-pull-none">
              <ul class="nav navbar-nav list-bordered language-switcher">
                <li class="dropdown">
                  <a href="#" class="dropdown-toggle" data-toggle="dropdown" role="button" aria-haspopup="true" aria-expanded="false"><img src="/images/flags/en.png" alt="En"> ENG <span class="caret"></span></a>
                  <ul class="dropdown-menu">
                    <li><a href="#"><img src="/images/flags/fr.png" alt="En"> France</a></li>
                    <li><a href="#"><img src="/images/flags/de.png" alt="En"> German</a></li>
                    <li><a href="#"><img src="/images/flags/it.png" alt="En"> Italy</a></li>
                  </ul>
                </li>
              </ul>
            </div>
            <div class="widget">
              <ul class="list-inline  text-right flip sm-text-center">
                <li class="m-0 pl-10"> <a href="ajax-load/login-form.html" class="text-white ajaxload-popup"><i class="fa fa-user-o mr-5 text-theme-colored2"></i> Login /</a> </li>
                <li class="m-0 pl-0 pr-10"> 
                  <a href="ajax-load/register-form.html" class="text-white ajaxload-popup"><i class="fa fa-edit mr-5 text-theme-colored2"></i>Register</a> 
                </li>
              </ul>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="header-middle p-0 bg-light xs-text-center">
      <div class="container pt-30 pb-30">
        <div class="row">
          <div class="col-xs-12 col-sm-4 col-md-3">
            <div class="widget sm-text-center">
              <i class="fa fa-envelope text-theme-colored2 font-32 mt-5 mr-sm-0 sm-display-block pull-left flip sm-pull-none"></i>
              <a href="#" class="font-12 text-gray text-uppercase">Mail Us Today</a>
              <h5 class="font-13 text-black m-0"> info@yourdomain.com</h5>
            </div>
          </div>
          <div class="col-xs-12 col-sm-4 col-md-6">
            <div class="widget text-center">
              <a class="" href="index-mp-layout1.html"><img src="/images/logo-wide.png" alt=""></a>
            </div>
          </div>
          <div class="col-xs-12 col-sm-4 col-md-3">
            <div class="widget sm-text-center">
              <i class="fa fa-building-o text-theme-colored2 font-32 mt-5 mr-sm-0 sm-display-block pull-left flip sm-pull-none"></i>
              <a href="#" class="font-12 text-gray text-uppercase">Company Location</a>
              <h5 class="font-13 text-black m-0"> 121 King Street</h5>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="header-nav">
      <div class="header-nav-wrapper navbar-scrolltofixed">
        <div class="container">
          <nav id="menuzord" class="menuzord blue">
            <ul class="menuzord-menu">
              <li class="home"><a href="#"><i class="fa fa-home font-28"></i></a></li>
			  <li><a href="/aboutus">About Us</a></li>
              <li><a href="#">Services</a>
                <ul class="dropdown">
                  <li><a href="#">Header</a>
                    <ul class="dropdown">
                      <li><a href="features-header-style1.html">Header Style1</a></li>
                      <li><a href="features-header-style2.html">Header Style2</a></li>
                      <li><a href="features-header-style3.html">Header Style3</a></li>
                      <li><a href="features-header-style4.html">Header Style4</a></li>
                      <li><a href="features-header-style5.html">Header Style5</a></li>
                      <li><a href="features-header-style6.html">Header Style6</a></li>
                      <li><a href="features-header-style7.html">Header Style7</a></li>
                      <li><a href="features-header-style8.html">Header Style8</a></li>
                      <li><a href="features-header-style9.html">Header Style9</a></li>
                    </ul>
                  </li>
                </ul>
              </li>
              <li><a href="#">MF Research</a>
                <ul class="dropdown">
                  <li><a href="#">Performance Comparison</a>
                    <ul class="dropdown">
                      <li><a href="/mutual-funds-research/top-performing-mutual-funds">Mutual Fund Trailing Returns</a></li>
                      <li><a href="/mutual-funds-research/mutual-funds-performance-comparison">Fund Comparison</a></li>
                      <li><a href="/mutual-funds-research/quartile-ranking">Mutual Fund Quartile Ranking</a></li>
                      <li><a href="/mutual-funds-research/top-consistent-mutual-fund-performers">Top Consistent Mutual Fund</a></li>
                      <li><a href="/mutual-funds-research/mutual-fund-annual-returns">Mutual Fund Annual Returns</a></li>
                    </ul>
                  </li>
                  
                   <li><a href="#">SIP Returns</a>
                    <ul class="dropdown">
                      <li><a href="/mutual-funds-research/top-performing-systematic-investment-plan">Top Performing SIP Funds</a></li>
                      <li><a href="/mutual-funds-research/sip-with-annual-increase">SIP With Annual Increase</a></li>
                      
                    </ul>
                  </li>
                  
                   <li><a href="#">Lumpsum Return</a>
                    <ul class="dropdown">
                      <li><a href="/mutual-funds-research/top-performing-lumpsum-funds">Mutual Fund Lumpsum Returns</a></li>
                    </ul>
                  </li>
                  
                  <li><a href="#">Rolling Returns</a>
                    <ul class="dropdown">
                      <li><a href="/mutual-funds-research/rolling-returns">Rolling Return Vs Category</a></li>
                      <li><a href="/mutual-funds-research/rolling-return-vs-benchmark">Rolling Return Vs Benchmark</a></li>
                      <li><a href="/mutual-funds-research/mutual-fund-rolling-returns-comparison-with-gold-and-sensex">Rolling Return Vs Sensex & Gold</a></li>
                      
                    </ul>
                  </li>
                  
                   <li><a href="#">Advance Tools</a>
                    <ul class="dropdown">
                      <li><a href="/mutual-funds-research/ppf-vs-elss">PPF Vs ELSS</a></li>
                      <li><a href="/mutual-funds-research/fixed-deposit-vs-debt-funds">Fixed Deposit Vs Debt Funds</a></li>
                      <li><a href="/mutual-funds-research/top-dividend-paying-mutual-funds">Top Dividend Paying Mutual Funds</a></li>
                      <li><a href="/mutual-funds-research/mutual-funds-historical-dividends">Mutual Fund Historical Dividends</a></li>
                    </ul>
                  </li>
                  
                  <li><a href="#">STP & SWP Returns</a>
                    <ul class="dropdown">
                      <li><a href="/mutual-funds-research/mutual-fund-stp-investment-calculator">MF STP Calculator</a></li>
                      <li><a href="/mutual-funds-research/stp-calculator-profit-transfer">STP Calculator Profit Transfer</a></li>
                      <li><a href="/mutual-funds-research/mutual-fund-swp-investment-calculator">Mutual Fund SWP Calculator</a></li>
                      
                      
                    </ul>
                  </li>
                  
                  
                  
                </ul>
              </li>
              <li><a href="javascript:void(0)">Calculators</a>
                <div class="megamenu">
                  <div class="megamenu-row">
                    <div class="col3">
                      <ul class="list-unstyled list-dashed">
                        <li><a href="/tools-and-calculators/become-a-crorepati">Become A Crorepati</a></li>
                        <li><a href="/tools-and-calculators/systematic-investment-plan-calculator">SIP Return Calculator</a></li>
                        <li><a href="/tools-and-calculators/retirement-planning-calculator">Retirement Planning Calculator</a></li>
                        <li><a href="/tools-and-calculators/asset-allocation">Asset Allocation Calculator</a></li>
                      </ul>
                    </div>
                    <div class="col3">
                      <ul class="list-unstyled list-dashed">
                        <li><a href="/tools-and-calculators/home-loan-emi-calculator">EMI Calculator</a></li>
                        <li><a href="/tools-and-calculators/provident-fund-calculator">PPF Calculator</a></li>
                        <li><a href="/tools-and-calculators/employees-provident-fund-calculator">Employees PF Calculator</a></li>
                        <li><a href="/tools-and-calculators/goal-setting-calculator">Goal Setting Calculator</a></li>
                      </ul>
                    </div>
                    <div class="col3">
                      <ul class="list-unstyled list-dashed">
                        <li><a href="/tools-and-calculators/composite-financial-goal-planner-calculator">Composite Financial Goal Calculator</a></li>
                        <li><a href="/tools-and-calculators/children-education-planner">Children Education Planner</a></li>
                        <li><a href="/tools-and-calculators/networth-calculator">Networth Calculator</a></li>
                        <li><a href="/tools-and-calculators/compounding-calculator">Compounding Calculator</a></li>
                      </ul>
                    </div>
                    <div class="col3">
                      <ul class="list-unstyled list-dashed">
                        <li><a href="/tools-and-calculators/save-more-by-spending-less-calculator">Spending Less Calculator</a></li>
                        <li><a href="/tools-and-calculators/future-value-calculator">Future value Calculator</a></li>
                        <li><a href="/tools-and-calculators/human-life-value-calculator">Human Life Value Calculator</a></li>
                        <li><a href="/tools-and-calculators/mutual-fund-sip-calculator-step-up">SIP Step Up Calculator</a></li>
                      </ul>
                    </div>
                  </div>
                </div>
              </li>
			  <li><a href="#">Goal Planners</a>
                <ul class="dropdown">
                   <li><a href="/goal/home">Dream Home</a></li>
                   <li><a href="/goal/grow-money">Wealth Creation</a></li>
                   <li><a href="/goal/retirement">Retirement</a></li>
                </ul>
              </li>
              <li><a href="#">Knowledge</a>
                <ul class="dropdown">
                   <li><a href="/blog">Blog</a></li>
                   <li><a href="/news">News</a></li>
                   <li><a href="#">FAQ's</a>
                    <ul class="dropdown">
                      <li><a href="/faq/mutual-funds">Mutual Funds FAQ</a></li>
                      <li><a href="/faq/nri-corner">NRI Corner FAQ</a></li>
                      <li><a href="/faq/financial-planning">Financial Planning FAQ</a></li>
                      
                      
                    </ul>
                  </li>
                </ul>
              </li>
              
              <li><a href="/contactus">Contact Us</a></li>
               
            </ul>
          </nav>
        </div>
      </div>
    </div>
  </header>