<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<script>
function fnClick()
{
	$.ajax({
		  url: '/bsestarmfApi',     // URL of the HTML page or resource
		  method: 'POST',
		  dataType: 'html',     // Expecting HTML response
		  success: function(response) {
		    //$('#targetDiv').html(response);  // Insert HTML into a div
		    $("#bsestar").html(response);
		    document.getElementById("bseid").submit();
		
		    console.log(response);
		  },
		  error: function(xhr, status, error) {
		    console.error('Error fetching HTML:', error);
		  }
	});
}
</script>



  <!-- Start main-content -->
  <div class="main-content">

        <!-- Section: inner-header -->
    <section class="inner-header divider parallax layer-overlay overlay-dark-5" data-bg-img="/images/bg/slide1.jpg">
      <div class="container pt-120 pb-20">
        <!-- Section Content -->
        <div class="section-content">
          <div class="row">
            <div class="col-md-12">
              <h2 class="title text-white">Contact Us</h2>
              <ol class="breadcrumb text-left text-black mt-10">
                <li><a href="#">Home</a></li>
                <li class="active text-gray-silver">Contact Us</li>
              </ol>
            </div>
          </div>
        </div>
      </div>
    </section>
    
   <div id="bsestar"></div>
    
    <!-- Divider: Contact -->
    <section class="divider my-5 pt-15 pb-15 text-center">
      <button type="button" class="btn btn-dark btn-theme-colored btn-flat mr-5" data-loading-text="Please wait..." onclick="fnClick()">Click</button>
    </section>
    

  </div>
  <!-- end main-content -->
