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
                <li class="active text-gray-silver">Blog</li>
              </ol>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- Section: News & Blog -->
    <section id="news">
      <div class="container">
        <div class="section-content">
          <div class="row">
          <c:forEach items="${blogsList}" var="blogs">
            <div class="col-sm-6 col-md-4">
              <article class="post clearfix mb-30 mb-sm-30">
                <div class="entry-header">
                  <div class="post-thumb thumb"> 
                    <img src="${blogs.image}" alt="" class="img-responsive img-fullwidth"> 
                  </div>
                </div>
                <div class="entry-content p-20 pr-10 bg-lighter">
                  <div class="entry-meta media mt-0 no-bg no-border">
                    <div class="entry-date media-left text-center flip bg-theme-colored pt-5 pr-15 pb-5 pl-15">
                    
                      <ul>
                        <li class="font-16 text-white font-weight-600 border-bottom">
                        	<fmt:parseDate value="${blogs.createDate}" var="parsedCurrentDate" pattern="dd-MMM-yyyy" />
                        	<fmt:formatDate value="${parsedCurrentDate}" var="startFormat" pattern="dd"/>
                        	<c:out value="${startFormat}" />
                        </li>
                        <li class="font-12 text-white text-uppercase">
                        	<fmt:parseDate value="${blogs.createDate}" var="parsedCurrentDate" pattern="dd-MMM-yyyy" />
                        	<fmt:formatDate value="${parsedCurrentDate}" var="startFormat" pattern="MMM"/>
                        	<c:out value="${startFormat}" />
                        </li>
                      </ul>
                    </div>
                    <div class="media-body pl-15">
                      <div class="event-content pull-left flip">
                        <h4 class="entry-title text-white text-uppercase m-0 mt-5"><a href="/blog/${blogs.id}"><c:out value="${fn:substring(blogs.title,0,40)}" /></a></h4>
                                              
                      </div>
                    </div>
                  </div>
                  <p class="mt-10"><c:out value="${fn:substring(blogs.shortContent,0,80)}" />...</p>
                  <a class="btn btn-theme-colored2 btn-sm text-white" href="/blog/${blogs.id}"> View Details</a>
                  <div class="clearfix"></div>
                </div>
              </article>
            </div>
			</c:forEach>
          </div>
        </div>
      </div>
    </section>
  </div>
  <!-- end main-content -->