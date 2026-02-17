<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!--================Breadcrumb Area =================-->
        <section class="breadcrumb_area">
        	<div class="breadcrumb_top">
        		<div class="container">
					<h2>Plutus' Top 50 Funds</h2>
				</div>
        	</div>
        	<div class="breadcrumb_bottom">
        		<div class="container">
					<ul class="nav">
						<li><a href="/">Home</a></li>
						<li><a href="#">Plutus Recommends</a></li>
						<li class="active"><a href="automobile.html">Plutus' Top 50 Funds</a></li>
					</ul>
				</div>
        	</div>
        </section>
        <!--================End Breadcrumb Area =================-->
        
        <!--================About Us Story Area =================-->
        <section class="about_story_area p_100 top100funds">
        	<div class="container">
        		<div class="row flex-row-reverse">
        			<div class="col-lg-9">
        				<div class="automobiles_inner pad_left_30">
        					<div class="mobile_experience mt-0">
        						<%-- <div class="main_title">
        							<h2>${sidemenu}</h2>
        							<p>Proactively envisioned multimedia based expertise and cross-media growth strategies. Seamlessly visualize quality intellectual capital without superior</p>
        						</div> --%>
        						<div class="row justify-content-center">
        						<c:forEach items="${list}" var="scheme" varStatus="status">
        							<div class="col-lg-4 col-sm-6 mb-4">
        								<div class="ex_item">
        									<h6 class="txt-color minHeight105" style="font-size: 0.9rem;font-weight: 600;"><a class="txt-color" href='/mutual-funds-research/<c:out value="${scheme.scheme_amfi}"></c:out>' class="mutual-funds-anchor"><c:out value="${scheme.scheme_amfi}"></c:out></a></h6>
        									<hr class="mt-3 mb-2"/>
        									<p>Inception Date - <fmt:formatDate pattern="dd-MM-yyyy" value="${scheme.inception_date}" /></p>
        									<hr class="mt-2 mb-2"/>
        									<p>AUM (Crores) - 
        									<span>
	        									<c:choose>
											   	<c:when test="${scheme.scheme_assets eq 0}">
											   		-
											   	</c:when>
											   	<c:otherwise>
											   		<fmt:formatNumber type="number" maxFractionDigits="2" value="${scheme.scheme_assets / 10}"/>
											   	</c:otherwise>
											   	</c:choose>
										   	</span>
        									</p>
        									<hr class="mt-2 mb-2"/>
        									<p>Expense Ratio (%) - 
        										<span>
										    		<c:choose>
												   	<c:when test="${scheme.ter eq 0}">
												   		-
												   	</c:when>
												   	<c:otherwise>
												   		<fmt:formatNumber type="number" maxFractionDigits="2" value="${scheme.ter}"/>
												   	</c:otherwise>
												   	</c:choose>
										    	</span>
        									</p>
        									<hr class="mt-2 mb-2"/>
        									<p class="fontsize15">
        										<small class="txt-color">01 Yr Ret(%) - </small> 
													<span>
														<c:choose>
														<c:when test="${scheme.returns_abs_1year eq 0}">-
														-
														</c:when>
														<c:otherwise>
														<fmt:formatNumber value="${scheme.returns_abs_1year}" type="number" pattern="00.00" />
														</c:otherwise>
														</c:choose>
													</span>
												
												<small class="txt-color">&#124;</small> <small class="txt-color">03 Yr Ret(%) - </small>
												<span>
													<c:choose>
													<c:when test="${scheme.returns_cmp_3year eq 0}">-
													-
													</c:when>
													<c:otherwise>
													<fmt:formatNumber value="${scheme.returns_cmp_3year}" type="number" pattern="00.00" />
													</c:otherwise>
													</c:choose>
												</span>
												<br/>
												<small class="txt-color">05 Yr Ret(%) - </small> 
													<span>
														<c:choose>
														<c:when test="${scheme.returns_cmp_5year eq 0}">-
														-
														</c:when>
														<c:otherwise>
														<fmt:formatNumber value="${scheme.returns_cmp_5year}" type="number" pattern="00.00" />
														</c:otherwise>
														</c:choose>
													</span>
												<small class="txt-color">&#124;</small> <small class="txt-color">10 Yr Ret(%) - </small>
													<span>
														<c:choose>
														<c:when test="${scheme.returns_cmp_10year eq 0}">-
														-
														</c:when>
														<c:otherwise>
														<fmt:formatNumber value="${scheme.returns_cmp_10year}" type="number" pattern="00.00" />
														</c:otherwise>
														</c:choose>
													</span>
        									</p>
        									<hr/>
        									<a style="width: 100%;text-align: center;line-height: 40px; background: #0b9444;" class="main_btn mt-2" href="https://www.meetplutus.com/client-login">Invest Now</a>
        								</div>
        							</div>
        						</c:forEach>
        						</div>
        					</div>
        				</div>
        			</div>
        			<div class="col-lg-3">
        				<aside class="menu_widget">
							<ul class="nav flex-column">
								<li class="<c:if test="${sidemenu eq 'Equity: Large Cap' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: Large Cap">Equity: Large Cap</a></li>
								<li class="<c:if test="${sidemenu eq 'Equity: Large and Mid Cap' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: Large and Mid Cap">Equity: Large and Mid Cap</a></li>
								<li class="<c:if test="${sidemenu eq 'Equity: Mid Cap' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: Mid Cap">Equity: Mid Cap</a></li>
								<li class="<c:if test="${sidemenu eq 'Equity: Multi Cap' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: Multi Cap">Equity: Multi Cap</a></li>
								<li class="<c:if test="${sidemenu eq 'Equity: Small Cap' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: Small Cap">Equity: Small Cap</a></li>
								<li class="<c:if test="${sidemenu eq 'Equity: Thematic-Consumption' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: Thematic-Consumption">Equity: Thematic-Consumption</a></li>
								<li class="<c:if test="${sidemenu eq 'Equity: Thematic-Others' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: Thematic-Others">Equity: Thematic-Others</a></li>
								<li class="<c:if test="${sidemenu eq 'Equity: Sectoral-Pharma and Healthcare' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: Sectoral-Pharma and Healthcare">Equity: Sectoral-Pharma and Healthcare</a></li>
								<%-- <li class="<c:if test="${sidemenu eq 'Equity: Sectoral-Banking and Financial Services' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: Sectoral-Banking and Financial Services">Equity: Sectoral-Banking and Financial Services</a></li> --%>
								<li class="<c:if test="${sidemenu eq 'Hybrid: Aggressive' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Hybrid: Aggressive">Hybrid: Aggressive</a></li>
								<li class="<c:if test="${sidemenu eq 'Equity: ELSS' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Equity: ELSS">Equity: ELSS</a></li>
								<li class="<c:if test="${sidemenu eq 'Debt: Short Duration' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Debt: Short Duration">Debt: Short Duration</a></li>
								<li class="<c:if test="${sidemenu eq 'Debt: Ultra Short Duration' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Debt: Ultra Short Duration">Debt: Ultra Short Duration</a></li>
								<li class="<c:if test="${sidemenu eq 'Debt: Banking and PSU' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Debt: Banking and PSU">Debt: Banking and PSU</a></li>
								<li class="<c:if test="${sidemenu eq 'Debt: Corporate Bond' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Debt: Corporate Bond">Debt: Corporate Bond</a></li>
								<li class="<c:if test="${sidemenu eq 'Hybrid: Arbitrage' }"><c:out value="active" /></c:if>"><a href="/plutus-top50-funds/Hybrid: Arbitrage">Hybrid: Arbitrage</a></li>
							</ul>
						</aside>
        				<div class="story_left_sidebar">
        					<aside class="left_widget insight_widget">
        						<div class="f_title">
									<h3>Insights</h3>
        							<span></span>
        						</div>
        						<div class="insight_inner">
        							<div class="insight_item">
        								<p><a style="font-size:15px;text-transform:none;" href="/blog/How-dynamic-asset-allocation-funds-are-ideal-for-those-who-worry-about-market-volatility">How dynamic asset allocation funds are ideal for those who worry about market volatility</a></p>
        								<a href="/blog/How-dynamic-asset-allocation-funds-are-ideal-for-those-who-worry-about-market-volatility">May 24, 2019</a>
        							</div>
        							<div class="insight_item">
        								<p><a style="font-size:15px;text-transform:none;" href="/blog/Debt-Mutual-Funds-versus-Fixed-Deposits">Debt Mutual Funds versus Fixed Deposits</a></p>
        								<a href="/blog/Debt-Mutual-Funds-versus-Fixed-Deposits">May 16, 2019</a>
        							</div>
        						</div>
        					</aside>
        					<aside class="left_widget says_widget">
        						<div class="f_title">
									<h3>CEO Says</h3>
        							<span></span>
        						</div>
        						<div class="says_inner">
        							<p>A goal without a plan is just a plain simple wish.</p>
        							<div class="media">
        								<div class="d-flex">
        									<img class="rounded-circle" width="74" src="/img/team/anirudh.jpg" alt="">
        								</div>
        								<div class="media-body">
        									<h5>Anirudh Dar</h5>
        									<h6>Founder - Plutus</h6>
        								</div>
        							</div>
        						</div>
        					</aside>
        					<aside class="left_widget button_widget">
        						<a target="_blank" href="/pdf/Plutus_Corporate_Brochure_Final.pdf"><img src="img/icon/doc-1.png" alt="">Our Brochure</a>
        						<a target="_blank" href="/pdf/Plutus-Resurgent_Corporate_Version_Final_Website.pdf"><img src="img/icon/doc-2.png" alt="">Our Profile</a>
        					</aside>
        				</div>
        			</div>
        		</div>
        	</div>
        </section>
        <!--================End About Us Story Area =================-->