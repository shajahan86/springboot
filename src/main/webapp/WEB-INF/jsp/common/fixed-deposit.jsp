<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>


<script src="https://code.iconify.design/iconify-icon/1.0.2/iconify-icon.min.js"></script>
<script src="https://kit.fontawesome.com/c36903e4bc.js" crossorigin="anonymous"></script>


<style>
.page-heading {
    padding-top: 6rem;
    padding-bottom: 2rem;
}
.service-menu{
	background-color:#edfbfa;
}
.serv-menu{
	color:#000;
}
.serv-menu-act{
	font-weight:600;
	color:#F48716 !important;
}
.just-content{
	text-align:justify;
}
h4.service__title {
    height: 35px;
}
.service-item .service__icon img:nth-of-type(2) {
    position: absolute;
    right: -60px;
    font-size: 140px;
    opacity: 0.1;
    top: 100px;
}
</style>
    <!-- Main -->
    <main>
        <!-- Page Title -->
        <section class="page-title page-title-layout5">
	      <div class="bg-img"><img src="/images/backgrounds/6.jpg" alt="background"></div>
	      <div class="container">
	        <div class="row">
	          <div class="col-12">
	            <h1 class="pagetitle__heading">Fixed Deposits</h1>
	            <nav>
	              <ol class="breadcrumb mb-0">
	                <li class="breadcrumb-item"><a href="/">Home</a></li>
	                <li class="breadcrumb-item active" aria-current="page"> Services</li>
	                <li class="breadcrumb-item active" aria-current="page"> Fixed Deposits</li>
	              </ol>
	            </nav>
	          </div><!-- /.col-12 -->
	        </div><!-- /.row -->
	      </div><!-- /.container -->
	    </section>
        <!-- End Page Title -->
        <!-- Section -->
        <section class="section">
            <div class="container">
                <div class="row justify-content-center">
                	<div class="col-lg-3">
                        <div class="card">
                            <div class="card-body service-menu p-4">
                                <ul class="list-unstyled">
                                    <li class="mb-3"><a class="serv-menu" href="/services/mutual-fund"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Mutual Funds</a></li>
                                    <li class="mb-3"><a class="serv-menu" href="/services/stock"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Stock Broking</a></li>
                                    <li class="mb-3"><a class="serv-menu" href="/services/small-savings"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Small Savings</a></li>
                                    <li class="mb-3"><a class="serv-menu-act" href="/services/fixed-deposit"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Fixed Deposits</a></li>
                                    <li class="mb-3"><a class="serv-menu" href="/services/rbi-bonds"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>RBI Bonds</a></li>
                                    <li class="mb-3"><a class="serv-menu" href="/services/life-insurance"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Life Insurance</a></li>
                                    <li class="mb-3"><a class="serv-menu" href="/services/health-insurance"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Health Insurance</a></li>
                                    <li class="mb-3"><a class="serv-menu" href="/services/national-pension-scheme"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>National Pension Scheme (NPS)</a></li>
                                    <li class="mb-3"><a class="serv-menu" href="/services/home-and-personal-loans"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Home And Personal Loan</a></li>
                                    <li class="mb-3"><a class="serv-menu" href="/services/income-tax-filing"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Income Tax Filing</a></li>
                                </ul>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-9">
                        <div class="card">
                            <div class="card-body p-4 p-lg-5">
                                <p class="just-content">Fixed deposits has traditionally been and still is the most popular investment option in India. As per RBI's report on household savings, 56% of household financial assets are invested in Bank FDs.  Corporate Fixed Deposits are term deposits like bank FDs. They offer fixed rate of interest and principal amount on maturity. However, instead of banks, corporate FDs are offered by non banking financial companies (NBFCs). Corporate FDs are very popular among informed investors since offer higher returns compared to bank FDs.</p>
                                <h4 class="pt-3">Bank FD versus Corporate FD</h4>
                                <h6 class="pt-3">Rate of return:</h6>
                                <p class="just-content">Interest rates of corporate FDs are usually higher than interest rates of banks FDs. For example current 3 - 5 year FD interest in SBI is 6.1%, whereas Bajaj Finance is offering 7% interest rate on 3 - 4 year FD. Interest rates of corporate FDs vary from one company to another depending on the credit rating of the company. We will discuss about credit ratings later.</p>
                                <h6 class="pt-3">Tenure:</h6>
                                <p class="just-content">The tenure for bank FDs range from 7 days to 10 years. The tenure for corporate FDs range from 12 months to maximum 4 - 6 years. If you want to invest for very long tenure e.g. 8 to 10 years, then bank FD will be the only term deposit option for you. However, for shorter tenures you may consider corporate FDs.</p>
                                <h6 class="pt-3">Lock-in period:</h6>
                                <p class="just-content">There is no lock-in period in bank FDs. Corporate FDs may have lock-in period. Usually lock-in period for corporate FDs is 3 months; you cannot make any withdrawal prior to the completion of the lock-in period. However, not all corporate FDs may have lock-in periods.</p>
                                <h6 class="pt-3">Premature withdrawals:</h6>
                                <p class="just-content">Premature withdrawals are allowed in both bank and corporate FDs. However, penalties may apply for premature withdrawals may be applicable for both bank and corporate FDs. If you want the flexibility of making premature withdrawals, then bank FDs will be the more favourable option for two reasons (a) no lock-in period (higher liquidity) and (b) lesser premature withdrawal penalty. While bank FDs may offer more flexibility for premature withdrawals, you should weigh this as a trade-off against higher returns offered by corporate FDs.</p>
                                <h6 class="pt-3">Taxation:</h6>
                                <p class="just-content">Taxation of bank FDs and corporate FDs is the same. The interest paid by the FD is added to your income and taxed as per your income tax slab.</p>                                
                                <h4 class="pt-3">Points to consider for investing in corporate FDs</h4>
                                <h6 class="pt-3">Interest rate:</h6>
                                <p class="just-content">Different NBFCs offer different interest rates on their FDs. You should compare different FDs and make informed investment decisions. However, you should also take credit risk into consideration.</p>
                                <h6 class="pt-3">Credit risk:</h6>
                                <p class="just-content">Credit risk refers to the NBFC's failure of meeting interest and / or principal payment obligations, exposing the investor to potential loss of income and / or capital. You should consider the credit rating of the instrument and make informed investment decisions.</p>
                                <h6 class="pt-3">Tenures:</h6>
                                <p class="just-content">Corporate FDs may offer different interest rates for different tenures; interest rates are usually higher for longer tenures. You should decide as per investment needs.</p>
                                <h6 class="pt-3">Mode of interest pay-out:</h6>
                                <p class="just-content">Corporate FDs offer both periodic (non cumulative) and cumulative interest pay-out. In periodic interest payout, the interest will be paid to monthly, quarterly, half yearly or yearly; the rate of interest will differ for different pay-out intervals. In cumulative interest pay-out the interest is re-invested and you get the benefits of compound interest. You should decide on cumulative or non cumulative interest depending on your investment needs.</p>
                                
                                <h4 class="pt-3">What are bonds?</h4>
                                <p class="just-content">Bonds are fixed income instruments which pay fixed rate of interest at regular intervals and the principal amount on maturity. Bonds as an asset class are very popular in the developed economies. However, the bond market in India has historically been relatively small. In more recent times, with Bank FD interest rates declining, bonds are gaining a lot of popularity among retail and HNI investors.</p>
                                
                                <h4 class="pt-3">How do bonds work?</h4>
                                <p class="just-content">You can buy bonds both from the primary market (at the time when the bond is issued) or from the secondary market (stock exchanges). You need to have Demat accounts to invest in bonds in secondary market.  If you buy in the primary issue, you will get the bond at face value. In the secondary market, the bonds will be priced either at premium or discount to the face value based on prevailing interest rates. The bond will make periodic interest payments to you based on the coupon rate. On maturity you will get the face value of the bond. You can also sell the bond before maturity in the secondary market at prevailing market price.</p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        <!-- End section -->
    </main>
    <!-- End Main -->
