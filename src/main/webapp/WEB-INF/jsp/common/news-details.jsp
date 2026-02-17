<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

    <!-- Main -->
    <main>

    <!-- Section: inner-header -->
    <section class="inner-header divider parallax layer-overlay overlay-dark-5" data-bg-img="/images/bg/slide1.jpg">
      <div class="container pt-70 pb-20">
        <!-- Section Content -->
        <div class="section-content">
          <div class="row">
            <div class="col-md-12">
              <h2 class="title text-white">${news.title}</h2>
              <ol class="breadcrumb text-left text-black mt-10">
                <li><a href="#">Home</a></li>
                <li><a href="#">News</a></li>
                <li class="active text-gray-silver">${news.title}</li>
              </ol>
            </div>
          </div>
        </div>
      </div>
    </section>

        
        <!-- section -->
        <div class="section pt-40 pb-40">
            <div class="container position-relative bg-white z-index-1">
                <div class="row">
                    <div class="col-lg-12 my-3">
                        <article class=" card-body">
  							<c:out value="${fn:replace(news.full_content,'<p>', '<p align=justify>')}" escapeXml="false" />
                        </article>

                    </div>


                </div>
            </div>
        </div>
        <!-- end section -->

    </main>
    <!-- End Main -->
