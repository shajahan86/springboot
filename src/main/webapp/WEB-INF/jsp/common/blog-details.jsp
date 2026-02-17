<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
    <main>
   
	     <!-- Section: inner-header -->
    <section class="inner-header divider parallax layer-overlay overlay-dark-5" data-bg-img="/images/bg/slide1.jpg">
      <div class="container pt-70 pb-20">
        <!-- Section Content -->
        <div class="section-content">
          <div class="row">
            <div class="col-md-12">
              <h2 class="title text-white">${blogs.title}</h2>
              <ol class="breadcrumb text-left text-black mt-10">
                <li><a href="#">Home</a></li>
                <li><a href="#">blog</a></li>
                <li class="active text-gray-silver">${blogs.title}</li>
              </ol>
            </div>
          </div>
        </div>
      </div>
    </section>
       
        <!-- section -->
        <div class="container position-relative bg-white z-index-1 pt-50 pb-50">
            <div class="row justify-content-center">
                <div class="col-lg-12">
                    <article class=" card-body mt-n10 mb-5">
                    	<a href="#">
                  			<img src="<c:url value="${blogs.image}"/>" alt="post image" loading="lazy" style="width:100%; padding-bottom:20px;">
                		</a>
						<c:out value="${blogs.content}" escapeXml="false"></c:out>
                    </article>

                </div>
            </div>
        </div>
        <!-- end section -->

    </main>