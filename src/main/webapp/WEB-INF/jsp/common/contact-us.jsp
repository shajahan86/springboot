<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<script>
function contactus()
{
	var name = $("#name").val();
	var email = $("#email").val();
	var mobile = $("#mobile").val();
	var message = $("#message").val();
	var subject = $("#subject").val();
	
	if(name == "")
    { 	  
	    swal("OOPS!", "Please enter your name!", "error");
  	    return false;	   
    }	   
    if(email == "")
    {
    	swal("OOPS!", "Please enter your email!", "error");
  	    return false;	   
   }
    if(mobile == "")
    { 	  
	    swal("OOPS!", "Please enter your mobile number!", "error");
  	    return false;	   
    }
    if(!isEmail(email)) {
    	swal("OOPS!", "Please Enter Valid Email", "error");
	 	return false;
    }
    if(subject == "")
    {
    	swal("OOPS!", "Please enter your subject!", "error");
  	    return false;	   
    }
    

    //$.LoadingOverlay("show");
    
    $.ajaxSetup({async:false});
    $.post("/saveContactUs", {name : "" + name + "",
    	email : "" + email + "",
    	mobile : "" + mobile + "",
        subject : "" + subject + "",
    	message : "" + message + "",}, function(data)
    {
    	//$.LoadingOverlay("hide");	
		 var result = $.trim(data);
		 var obj = jQuery.parseJSON(result);	
		 if(obj.status == "200")	   
		 {
				
			swal("Thank you for contacting us", "We have received your enquiry and will respond to you shortly", "success");
		 
		    $("#name").val("");
			$("#email").val("");
			$("#mobile").val("");
			$("#message").val("");
			$("#subject").val("");
			
			return false;
		 }
		 else
		 {
  			swal("OOPS!", "Please Enter Correct Details", "error");
  		 	return false;
	   	}

    }, "text");
}

function isEmail(email) {
	  var regex = /^([a-zA-Z0-9_.+-])+\@(([a-zA-Z0-9-])+\.)+([a-zA-Z0-9]{2,4})+$/;
	  return regex.test(email);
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
    
   
    
    <!-- Divider: Contact -->
    <section class="divider">
      <div class="container">
        <div class="row pt-30">
          <div class="col-md-4">
            <div class="row">
              <div class="col-xs-12 col-sm-12 col-md-12">
                <div class="icon-box left media bg-deep p-30 mb-20"> <a class="media-left pull-left" href="#"> <i class="pe-7s-map-2 text-theme-colored"></i></a>
                  <div class="media-body">
                    <h5 class="mt-0">Our Office Location</h5>
                    <p>Gamechanger Business Services (I) Pvt. Ltd.,
JK Towers, 719/A, 53-2, 3rd Floor,
46th Cross, 8th Block Jayanagar,
Bangalore, Karnataka (India). PIN - 560082</p>
                  </div>
                </div>
              </div>
              <div class="col-xs-12 col-sm-6 col-md-12">
                <div class="icon-box left media bg-deep p-30 mb-20"> <a class="media-left pull-left" href="#"> <i class="pe-7s-call text-theme-colored"></i></a>
                  <div class="media-body">
                    <h5 class="mt-0">Contact Number</h5>
                    <p>+91 80 41706980</p>
                  </div>
                </div>
              </div>
              <div class="col-xs-12 col-sm-6 col-md-12">
                <div class="icon-box left media bg-deep p-30 mb-20"> <a class="media-left pull-left" href="#"> <i class="pe-7s-mail text-theme-colored"></i></a>
                  <div class="media-body">
                    <h5 class="mt-0">Email Address</h5>
                    <p>service@advisorkhoj.com</p>
                  </div>
                </div>
              </div>

            </div>
          </div>
          <div class="col-md-8">
            <h3 class="line-bottom mt-0 mb-30">Interested in discussing?</h3>
            <!-- Contact Form -->


              <div class="row">
                <div class="col-sm-12">
                  <div class="form-group">
                    <label>Name <small>*</small></label>
                    <input name="form_name" id="name" class="form-control" type="text" placeholder="Enter Name" required="">
                  </div>
                </div>
                <div class="col-sm-12">
                  <div class="form-group">
                    <label>Email <small>*</small></label>
                    <input name="form_email" id="email" class="form-control required email" type="email" placeholder="Enter Email">
                  </div>
                </div>
              </div>
                
              <div class="row">
                <div class="col-sm-6">
                  <div class="form-group">
                    <label>Subject <small>*</small></label>
                    <input name="form_subject" id="subject" class="form-control required" type="text" placeholder="Enter Subject">
                  </div>
                </div>
                <div class="col-sm-6">
                  <div class="form-group">
                    <label>Phone</label>
                    <input name="form_phone" id="mobile" class="form-control" type="text" placeholder="Enter Phone">
                  </div>
                </div>
              </div>

              <div class="form-group">
                <label>Message</label>
                <textarea name="form_message" id="message" class="form-control required" rows="5" placeholder="Enter Message"></textarea>
              </div>
              <div class="form-group">
                <input name="form_botcheck" class="form-control" type="hidden" value="" />
                <button type="button" class="btn btn-dark btn-theme-colored btn-flat mr-5" data-loading-text="Please wait..." onclick="contactus()">Send your message</button>
                <button type="reset" class="btn btn-default btn-flat btn-theme-colored">Reset</button>
              </div>


          </div>
        </div>
      </div>
    </section>
    
     <!-- Divider: Google Map -->
    <section>
      <div class="container-fluid pt-0 pb-0">
        <div class="row">

          <iframe src="https://www.google.com/maps/embed?pb=!1m14!1m8!1m3!1d7777.713036120224!2d77.577994!3d12.916942!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x3bae1576bd000c17%3A0xbd0111328cc49f1d!2sJK%20Towers%2C%20Inner%20Ring%20Rd%2C%208th%20Block%2C%201st%20Phase%2C%20J.%20P.%20Nagar%2C%20Bengaluru%2C%20Karnataka%20560078!5e0!3m2!1sen!2sin!4v1681212463267!5m2!1sen!2sin" style="width:100%;" height="450" style="border:0;" allowfullscreen="" loading="lazy" referrerpolicy="no-referrer-when-downgrade"></iframe>

        </div>
      </div>
    </section>
  </div>
  <!-- end main-content -->
