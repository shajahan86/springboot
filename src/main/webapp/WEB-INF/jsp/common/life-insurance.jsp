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
	            <h1 class="pagetitle__heading">Life Insurance</h1>
	            <nav>
	              <ol class="breadcrumb mb-0">
	                <li class="breadcrumb-item"><a href="/">Home</a></li>
	                <li class="breadcrumb-item active" aria-current="page"> Services</li>
	                <li class="breadcrumb-item active" aria-current="page"> Life Insurance</li>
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
                                    <li class="mb-3"><a class="serv-menu" href="/services/fixed-deposit"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Fixed Deposits</a></li>
                                    <li class="mb-3"><a class="serv-menu" href="/services/rbi-bonds"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>RBI Bonds</a></li>
                                    <li class="mb-3"><a class="serv-menu-act" href="/services/life-insurance"><iconify-icon icon="uil:angle-double-right" class="mb-0" style="padding-right: 0.3rem; font-size: 20px; vertical-align: middle;"></iconify-icon>Life Insurance</a></li>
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
                                <p class="just-content">Life insurance is financial product that provides the policyholder financial protection in the event of an unfortunate death. Anyone who is working and has dependents like children, spouse, retired parents etc needs life insurance because an untimely death will deprive the family of income and cause financial distress. If you have debt e.g. home loan, car loan etc, then life insurance becomes an even more critical financial need.</p>
                                <h4 class="pt-3">How does life insurance plan work?</h4>
                                <p class="just-content">A life insurance policy will provide your dependents financial protection over a certain period of time (the policy term) in the event of an unfortunate death. The amount of financial protection is known as sum assured or cover; sum assured is the amount your dependents will get in the event of an unfortunate death during the policy term.</p>
                                <h4 class="pt-3">How much cover should you buy?</h4>
                                <p class="just-content">It depends on your income and the needs of your family. The income from your life insurance cover should be able to meet the needs of your dependents for a long period of time or at least till the time, when your dependents themselves become financially independent e.g. your children start working. Additionally, if you have debt e.g. personal loan, home loan etc your cover should be large enough to repay those loans in the event of an unfortunate death. A common rule of thumb is that your life insurance sum assured (cover) should be at least 10 to 12 times of your annual income.</p>
                                <h4 class="pt-3">What is the cost of a life insurance policy?</h4>
                                <p class="just-content">The cost of an insurance policy is known as premium. The insurance premium is payable annual (or other intervals like monthly, quarterly etc) throughout the policy term or a shorter period, as specified in the policy document. There are also single premium policies, where the entire premium is paid up front. Since the entire premium is up front (lump sum), the insurer will provide you a discount on the premium. The insurance premium will depend on a number of factors, the most important of which are the sum assured, your age, pre-existing medical conditions (e.g. diabetes, hypertension etc), lifestyle habits (e.g. smoking), additional riders e.g. accident, critical illness etc.</p>
                                <h4 class="pt-3">Different types of life insurance plans</h4>
                                <p class="just-content">There are broadly three types of life insurance plans:-</p>                                
                                <h6 class="pt-3">Term life insurance:</h6>
                                <p class="just-content">Term life insurance provides life cover to the policy holder over the policy term. Term plans are pure protection plans; there are no survival benefits in term plans. For example, if you bought an Rs 1 crore term plan for a policy term of 20 years, your dependents will get the sum assured i.e. Rs 1 crore in the event of an unfortunate death. However, you will not get any maturity benefits, if you survive the policy term. The premiums of term plans are much lower than premiums of other types of life insurance plans.</p>
                                <h6 class="pt-3">Traditional life insurance plans:</h6>
                                <p class="just-content">The main difference between traditional life insurance plan and term plan is survival benefits. In a traditional life insurance plan, you will get the sum assured if you survive the policy term. In addition to the sum assured purchased by you, you will also get guaranteed additions to the sum assured every year, after the completion of a specified number of policy years. You will also get reversionary bonuses at the discretion of the insurer. Traditional life insurance plans are insurance cum investment plans, where you get the life insurance cover in the event of an unfortunate death and also returns on your investment (premiums) at the end of the policy term, if you survive the policy term.</p>
                                <h6 class="pt-3">Unit Linked Insurance Plans:</h6>
                                <p class="just-content">Unit linked insurance plans (ULIPs) are insurance cum investment plans. The main difference between ULIPs and traditional life insurance plans is that ULIPs are market linked investments. In ULIPs a portion of your premium is used to provide you life insurance cover, while a portion of your premium is invested in market securities like stocks, bonds etc. You can think of ULIP as a combined Term Life Insurance Plan and Mutual Fund. Since ULIPs are subject to market risks, you can even make a loss in ULIP. However, ULIPs also have the potential of giving much higher returns than traditional life insurance plans. There are different types of ULIPs with different risk profiles. Your insurance advisors can help you select a plan according to your risk appetite.</p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        <!-- End section -->
    </main>
    <!-- End Main -->
