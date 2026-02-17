<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
  <!-- Start main-content -->
  <div class="main-content">

    <!-- Section: inner-header -->
    <section class="inner-header divider parallax layer-overlay overlay-dark-5" data-bg-img="images/bg/slide1.jpg">
      <div class="container pt-70 pb-20">
        <!-- Section Content -->
        <div class="section-content">
          <div class="row">
            <div class="col-md-12">
              <h2 class="title text-white">Blog</h2>
              <ol class="breadcrumb text-left text-black mt-10">
                <li><a href="#">Home</a></li>
                <li><a href="#">Pages</a></li>
                <li class="active text-gray-silver">Page Title</li>
              </ol>
            </div>
          </div>
        </div>
      </div>
    </section>

    <section>
      <div class="container mt-30 mb-30 pt-30 pb-30">
        <div class="row">
          <div class="col-md-9">
            <div class="blog-posts">
              <div class="col-md-12">
                <div class="row list-dashed">
                  <c:forEach var="news" items="${newslist}" varStatus="theCount">
                  <article class="post clearfix mb-30 pb-30">
                    <div class="entry-content border-1px p-20 pr-10">
                      <div class="entry-meta media mt-0 no-bg no-border">
                        <div class="entry-date media-left text-center flip bg-theme-colored pt-5 pr-15 pb-5 pl-15">
                          <ul>
                        <li class="font-16 text-white font-weight-600 border-bottom">
                        	<fmt:parseDate value="${news.create_date}" var="parsedCurrentDate" pattern="dd-MMM-yyyy" />
                        	<fmt:formatDate value="${parsedCurrentDate}" var="startFormat" pattern="dd"/>
                        	<c:out value="${startFormat}" />
                        </li>
                        <li class="font-12 text-white text-uppercase">
                        	<fmt:parseDate value="${news.create_date}" var="parsedCurrentDate" pattern="dd-MMM-yyyy" />
                        	<fmt:formatDate value="${parsedCurrentDate}" var="startFormat" pattern="MMM"/>
                        	<c:out value="${startFormat}" />
                        </li>
                      </ul>
                        </div>
                        <div class="media-body pl-15">
                          <div class="event-content pull-left flip">
                            <h4 class="entry-title text-white text-uppercase m-0 mt-5"><a href="/news/<c:out value="${fn:replace(fn:trim(news.category),' ','-')}"/>/<c:out value="${fn:replace(fn:trim(news.url),' ','-')}"/>"><c:out value="${news.title}" /></a></h4>
                            
                          </div>
                        </div>
                      </div>
                      <p class="mt-10"><c:out value="${news.small_content}" /></p>
                      <a href="/news/<c:out value="${fn:replace(fn:trim(news.category),' ','-')}"/>/<c:out value="${fn:replace(fn:trim(news.url),' ','-')}"/>" class="btn-read-more">Read more</a>
                      <div class="clearfix"></div>
                    </div>
                  </article>
                  </c:forEach>
                </div>
              </div>
                               <div class="col-12 pt-3">
                            <c:if test="${newsPageCount > 1}">

				            <ul class="pagination justify-content-center">
							<c:choose>
								<c:when test="${pageid eq 1}">
									<li class="page-item"><a href="#"  aria-label="Previous" class="page-link"><i class="fa fa-angle-left" aria-hidden="true"></i></a></li>
								</c:when>
								<c:otherwise>
									<li class="page-item"><a class="page-link" href="<c:url value="?pageid=${pageid - 1}"/>"  aria-label="Previous"><i class="fa fa-angle-left" aria-hidden="true"></i></a></li>
								</c:otherwise>
							</c:choose>
							                               
				                      <c:forEach begin="${beginPaginatorId}" end="${endPaginatorId}" step="1" varStatus="loop">
				                       <c:choose>
										<c:when test="${loop.index == pageid}">
											<li class="page-item active"><a class="page-link" href="<c:url value="?pageid=${loop.index}"/>" class="current"><c:out value="${loop.index}"/> <span class="sr-only">(current)</span></a></li>
										</c:when>
									 	<c:otherwise>
											<li class="page-item"><a class="page-link" href="<c:url value="?pageid=${loop.index}"/>"><c:out value="${loop.index}"/> <span class="sr-only">(current)</span></a></li>
				     			</c:otherwise>
				  				  </c:choose>
				                      </c:forEach>
					                         
					         <c:choose>
							     <c:when test="${pageid eq blogsPageCount}">
							      	<li class="page-item" class="disabled"><a class="page-link" href="#"  aria-label="Next"><i class="fa fa-angle-right" aria-hidden="true"></i></a></li>
							     </c:when>
							     <c:otherwise>
							      	<li class="page-item"><a class="page-link" href="<c:url value="?pageid=${pageid + 1}"/>"  aria-label="Next"><i class="fa fa-angle-right" aria-hidden="true"></i></a></li>
							     </c:otherwise>
						    </c:choose>
				          </ul>

				
							</c:if>
                            </div>
            </div>
          </div>
          <div class="col-md-3">
            <div class="sidebar sidebar-right mt-sm-30">
              <div class="widget">
                <h5 class="widget-title line-bottom">Archives</h5>
                <ul class="list-divider list-border list check">
                  <li><a href="#">Vehicle Accidents</a></li>
                  <li><a href="#">Family Law</a></li>
                  <li><a href="#">Personal Injury</a></li>
                  <li><a href="#">Personal Injury</a></li>
                  <li><a href="#">Case Investigation</a></li>
                  <li><a href="#">Business Taxation</a></li>
                </ul>
              </div>
              <div class="widget">
                <h5 class="widget-title line-bottom">Latest News</h5>
                <div class="latest-posts">
                  <article class="post media-post clearfix pb-0 mb-10">
                    <a class="post-thumb" href="#"><img src="https://placehold.it/75x75" alt=""></a>
                    <div class="post-right">
                      <h5 class="post-title mt-0"><a href="#">Sustainable Construction</a></h5>
                      <p>Lorem ipsum dolor sit amet adipisicing elit...</p>
                    </div>
                  </article>
                  <article class="post media-post clearfix pb-0 mb-10">
                    <a class="post-thumb" href="#"><img src="https://placehold.it/75x75" alt=""></a>
                    <div class="post-right">
                      <h5 class="post-title mt-0"><a href="#">Industrial Coatings</a></h5>
                      <p>Lorem ipsum dolor sit amet adipisicing elit...</p>
                    </div>
                  </article>
                  <article class="post media-post clearfix pb-0 mb-10">
                    <a class="post-thumb" href="#"><img src="https://placehold.it/75x75" alt=""></a>
                    <div class="post-right">
                      <h5 class="post-title mt-0"><a href="#">Storefront Installations</a></h5>
                      <p>Lorem ipsum dolor sit amet adipisicing elit...</p>
                    </div>
                  </article>
                </div>
              </div>
              <div class="widget">
                <h5 class="widget-title line-bottom">Image gallery with text</h5>
                <div class="widget-image-carousel">
                  <div class="item">
                    <img src="https://placehold.it/365x230" alt="">
                    <h4 class="title">This is a Demo Title</h4>
                    <p>Lorem ipsum dolor sit amet, consectetur adipisicing elit. Molestiae illum amet illo.</p>
                  </div>
                  <div class="item">
                    <img src="https://placehold.it/365x230" alt="">
                    <h4 class="title">This is a Demo Title</h4>
                    <p>Lorem ipsum dolor sit amet, consectetur adipisicing elit. Molestiae illum amet illo.</p>
                  </div>
                  <div class="item">
                    <img src="https://placehold.it/365x230" alt="">
                    <h4 class="title">This is a Demo Title</h4>
                    <p>Lorem ipsum dolor sit amet, consectetur adipisicing elit. Molestiae illum amet illo.</p>
                  </div>
                </div>
              </div>
              <div class="widget">
                <h5 class="widget-title line-bottom">Tags</h5>
                <div class="tags">
                  <a href="#">travel</a>
                  <a href="#">blog</a>
                  <a href="#">lifestyle</a>
                  <a href="#">feature</a>
                  <a href="#">mountain</a>
                  <a href="#">design</a>
                  <a href="#">restaurant</a>
                  <a href="#">journey</a>
                  <a href="#">classic</a>
                  <a href="#">sunset</a>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section> 
  </div>  
  <!-- end main-content -->
