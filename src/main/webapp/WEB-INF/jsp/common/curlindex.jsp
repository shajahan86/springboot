<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<script src="https://fundsnet.camsonline.com/eCRMS/Javascript/aes.js"></script>
<script>
var captcha = "";
var Passphrase = "";
$(document).ready(function(){
	Passphrase = "${salt}";
	$("#btnclk").click(function(){
		captcha = $("#captch").val();
		
		if($("#captch").val() == ""){
			alert("Enter the captcha");
			return false;
		}
		encrypted = CryptoJS.AES.encrypt("Finowise@2025", Passphrase);
		alert(encrypted);
		
		location.href = "/curlform?captcha="+encodeURIComponent(captcha)+"&passphrase="+encodeURIComponent(Passphrase)+"&pwd="+encodeURIComponent(encrypted);
	});
});

</script>

  <!-- Start main-content -->
  <div class="main-content">
    <!-- Section: inner-header -->
    <section class="inner-header divider parallax layer-overlay overlay-dark-5" data-bg-img="images/bg/slide1.jpg">
      <div class="container pt-70 pb-20">
        <!-- Section Content -->
        <div class="section-content">
          <div class="row">
            <div class="col-md-12">
              <h2 class="title text-white">About</h2>
              <ol class="breadcrumb text-left text-black mt-10">
                <li><a href="#">Home</a></li>
                <li><a href="#">Pages</a></li>
                <li class="active text-gray-silver">About</li>
              </ol>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- Section: About -->
    <section class="">
      <div class="container">
        <img src="${path}" />
        <input id="captch" />
        <button type="button" id="btnclk">submit</button>
      </div>
    </section>
 </div>