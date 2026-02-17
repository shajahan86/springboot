<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!--================Breadcrumb Area =================-->
        <section class="breadcrumb_area">
        	<div class="breadcrumb_top">
        		<div class="container">
					<h2>Queries & Answers</h2>
				</div>
        	</div>
        	<div class="breadcrumb_bottom">
        		<div class="container">
					<ul class="nav">
						<li><a href="/">Home</a></li>
						<li class="active"><a href="faq.html">Queries & Answers</a></li>
					</ul>
				</div>
        	</div>
        </section>
        <!--================End Breadcrumb Area =================-->
        
        <!--================Faq Area =================-->
        <section class="faq_area p_100">
        	<div class="container">
        		<div class="main_title">
        			<h2>Frequently Asked Questions</h2>
        			<p>Discover you question from underneath or present your inquiry fromt tahe submit box.</p>
        		</div>
				<div class="input-group">
					<input type="text" class="form-control" placeholder="Search Your Answer" aria-label="Recipient's username" aria-describedby="button-addon2">
					<div class="input-group-append">
						<button class="btn btn-outline-secondary" type="button" id="button-addon2"><i class="lnr lnr-magnifier"></i></button>
					</div>
				</div>
       			<div class="row question_inner">
       				<c:choose>
       				<c:when test="${fn:length(answeredPostQueries) gt 0}">
       				<div class="col-lg-6">
       					<div class="accordion left_side" id="accordionExample">
       						<c:forEach var="query" items="${answeredPostQueries}" varStatus="theCount">
       						<c:if test="${theCount.count % 2 != 0}">
       						<div class="card">
       							<div class="card-header" id="heading-${theCount.index}">
									<button class="btn btn-link collapsed" type="button" data-toggle="collapse" data-target="#collapse-${theCount.index}" aria-expanded="false" aria-controls="collapse-${theCount.index}">
										<i>+</i>
										<i>-</i>
										<c:out value="${fn:trim(query.postQueriesAssign.title)}"/>
									</button>
       							</div>
       							<div id="collapse-${theCount.index}" class="collapse" aria-labelledby="heading-${theCount.index}" data-parent="#accordionExample">
       								<div class="card-body">
       									<p>${query.postQueries.description}</p>
       											  <p><fmt:formatDate type="date" value="${query.postQueriesAssign.reply_date}" /> by 
													<span>${query.postQueries.name}, ${query.postQueries.city}</span><span>&nbsp;</span> | <span>&nbsp;</span> 
													<%-- <a class="color-khojbrand" href="<c:url value="/post-your-queries"/>">${query.postQueriesAssign.service_name}</a></p> --%>
       									<h6>Plutus Answers:</h6>
       									<c:out value="${query.postQueriesAssign.reply}" escapeXml="false"></c:out>
       								</div>
       							</div>
       						</div>
       						</c:if>
       						</c:forEach>
       					</div>
       				</div>
       				
       				<div class="col-lg-6">
       					<div class="accordion left_side" id="accordionExample">
       						<c:forEach var="query" items="${answeredPostQueries}" varStatus="theCount">
       						<c:if test="${theCount.count % 2 == 0}">
       						<div class="card">
       							<div class="card-header" id="heading-${theCount.index}">
									<button class="btn btn-link collapsed" type="button" data-toggle="collapse" data-target="#collapse-${theCount.index}" aria-expanded="false" aria-controls="collapse-${theCount.index}">
										<i>+</i>
										<i>-</i>
										<c:out value="${fn:trim(query.postQueriesAssign.title)}"/>
									</button>
       							</div>
       							<div id="collapse-${theCount.index}" class="collapse" aria-labelledby="heading-${theCount.index}" data-parent="#accordionExample">
       								<div class="card-body">
       									<p>${query.postQueries.description}</p>
       											  <p><fmt:formatDate type="date" value="${query.postQueriesAssign.reply_date}" /> by 
													<span>${query.postQueries.name}, ${query.postQueries.city}</span><span>&nbsp;</span> | <span>&nbsp;</span> 
													<a class="color-khojbrand" href="<c:url value="/post-your-queries"/>">${query.postQueriesAssign.service_name}</a></p>
       									<h6>Plutus Answers:</h6>
       									<c:out value="${query.postQueriesAssign.reply}" escapeXml="false"></c:out>
       								</div>
       							</div>
       						</div>
       						</c:if>
       						</c:forEach>
       					</div>
       				</div>
       				</c:when>
       				<c:otherwise>
						<div class="col-lg-12">
							We do not have any Query in <strong><c:out value="${category_name}"></c:out></strong> category</h6>
						</div>
					</c:otherwise>
					</c:choose>
       			</div>
        	</div>
        </section>
        <!--================End Faq Area =================-->
        
        <!--================Answer Question Area =================-->
        <section class="answer_question_area p_100">
        	<div class="container">
        		<div class="row">
        			<div class="col-lg-9">
        				<div class="answer_form">
        					<div class="single_title white">
        						<h2>Didn’t find your answer? Submit your question</h2>
        					</div>
        					<form class="row call_back_form" action="#" method="post" id="contactForm" novalidate="novalidate">
								<div class="form-group col-lg-12">
									<input type="email" class="form-control" id="email" name="email" placeholder="Email Address*">
								</div>
								<div class="form-group col-md-12">
									<input type="text" class="form-control" id="subject" name="subject" placeholder="Subject*">
								</div>
								<div class="form-group col-md-12">
									<textarea class="form-control" name="message" id="message" rows="1" placeholder="Your Question*"></textarea>
								</div>
								<div class="form-group col-md-4">
									<button type="submit" value="submit" class="btn submit_btn form-control">Submit Now</button>
								</div>
							</form>
        				</div>
        			</div>
        		</div>
        	</div>
        </section>
        <!--================End Answer Question Area =================-->