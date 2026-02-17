<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
     
   
<section style="margin-top:135px;">
<div class="container-fluid body-color">	
<div class="row">
	  
<div class="col-lg-6 pl-lg-0 pl-0 pr-0">
<img src="/img/login.jpg" class="img-fluid"  alt="" style="height: auto; width:100%">
</div>

<div class="col-lg-6">

	<div class="row pt-4 loginDiv">
	<div class="col-lg-12 pt-1">
	<a class="loginlink activeLink" onclick="showLoginPage()">Login</a> &nbsp;&nbsp;or&nbsp;&nbsp; <a class="registerlink" onclick="showSignupPage()">Register</a>
	</div>
	</div>

<div id="login_div">
	<div class="row pt-4">
	<div class="col-lg-12 pt-1">
	<h3 class="textColor text-center txt-color">PLUTUS' INNER MIND</h3>
	</div>
	</div>
	<hr/>
	
	<div class="row">
	 <div class="col-lg-11">
	 <%-- <form id="form-login" role="form" action="<c:url value="/clientValidateLogin"/>" onsubmit="return validateLogin()" method="post"> --%>
	 <div class="form-group lineinput p-2">
    <label class="ml-2">LOGIN</label>
    <input type="text" id="txt_pan" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1" placeholder="(Enter your PAN number)" id="email">
  </div>
  <div class="form-group lineinput p-2">
    <label class="ml-2" for="pwd">PASSWORD:</label>
    <input type="password" id="txt_pass" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1" placeholder="(Enter your Password)" id="pwd">
  </div>
  <div class="form-group form-check pb-3 pt-2 ml-2">
   
      <input class="form-check-input" id="checkbox1" type="checkbox"> Keep me Signed in  
  
	<a href="/client-forgot-password" class="textColor ml-5"> Forgot Your password</a>
  </div>
  <button type="submit" id="btn-submit" class="btn btn-primary btn-md btnCol rounded-0 px-4 ml-2" onclick="validateLoginMethod()">Sign In</button>
  <input type="hidden" id="authcode" class="form-control" name="authcode" value="${authcode}" />
	 <!-- </form> -->
		 </div>
	   </div>
	   
	 <div class="row pt-5 pl-2">
	 <div class="col-lg-12">
			<c:choose>
            <c:when test="${authcode != ''}">
            <p>Don't have an account ? <a href="/signup?authcode=${authcode}" class="textColor ml-1"> Create One!</a></p>
            </c:when>
            <c:otherwise>
            <p>Don't have an account ? <a href="/signup" class="textColor ml-1"> Create One!</a></p>
            </c:otherwise>
            </c:choose>
            <input type="hidden" id="authcode" class="form-control" name="authcode" value="${authcode}" />
	   </div>
	   </div>
</div>

<div id="signup_div">
	    <div class="row pt-4">
	  
	 <div class="col-lg-12">
	   <h3 class="textColor text-center txt-color">CREATE A NEW ACCOUNT</h3>
	   
	   </div>
	   </div>
	   <hr class="mt-0"/>
	    <div class="row">
	  
	 <div class="col-lg-12">
	 <div class="form-group lineinput">
    <label class="my-0"><i class="fa fa-user-o" aria-hidden="true"></i> Your Name (As on PAN Card)</label>
    <input type="text" id="txt_sign_name" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1">
  </div>
  <div class="form-group lineinput">
    <label class="my-0"><i class="fa fa-envelope-o" aria-hidden="true"></i> Email</label>
    <input type="email" id="txt_sign_email" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1">
  </div>
   <div class="form-group lineinput">
    <label class="my-0"><i class="fa fa-phone" aria-hidden="true"></i> Mobile</label>
    <input type="tel" id="txt_sign_mobile" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1">
  </div>
  <div class="form-group lineinput">
    <label class="my-0"> <i class="fa fa-credit-card" aria-hidden="true"></i> Your PAN</label>
    <input type="text" id="txt_sign_pan" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1">
  </div>
  <div class="form-group lineinput">
    <label class="my-0"><i class="fa fa-lock" aria-hidden="true"></i> Password</label>
    <input type="password" id="txt_sign_password" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1">
  </div>
  <div class="form-group lineinput">
    <label class="my-0"><i class="fa fa-key" aria-hidden="true"></i> Confirm Password</label>
    <input type="password" id="txt_sign_confirm_password"  class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1">
  </div>
  <div class="form-group lineinput">
      <input id="chk_agree" style="margin-right:10px;" type="checkbox" checked="checked"> <span>Agree <a target="_blank" href="/terms-and-conditions">Terms & Conditions?</a></span>  
  </div>
  <button type="submit" id="btn_reg_meet" class="btn btn-primary btn-md btnCol btn-block rounded-0 px-5" onclick="validateSignUp()">Create</button>
	 
		 </div>
	   </div>
</div>
	   
</div>
</div>
</div>
</section>

<!-- Modal -->
<div id="myModal" class="modal fade" tabindex="-1" data-backdrop="static" data-keyboard="false">
<div class="modal-dialog">
<div class="modal-content">
      <div class="modal-header">
      <h6 class="modal-title">Sign Up Verification</h6>
      </div>
	<div class="modal-body">
		<div class="form-group">
		<label>Enter the Mobile verification code</label>
		<input class="form-control" id="txt_mobile_verify_code">
		<p style="font-size:11px;">We have sent you a verification code on your mobile number.</p>
		</div>
		<div class="form-group">
		<label>Enter the Email verification code</label>
		<input class="form-control" id="txt_email_verify_code">
		<p style="font-size:11px;">We have sent you a verification code on your email id.</p>
		</div>
		<div class="form-group">
		<div id="login_modal_alert" class="alert alert-danger marginBottom0" style="display:none;">
		<span id="login_modal_msg"></span>
		</div>
		</div>
	</div>
	<div class="modal-footer">
		<button type="button" class="btn btn-danger" data-dismiss="modal">Close</button>
		<button class="btn btn-primary" type="submit" onclick="validateCode()">Submit</button>
	</div>
</div>
</div>
</div>
<!-- /.modal -->

<style>
#signup_div{
	display:none;
}
.loginDiv{
	text-align:center;
}
.loginDiv a{
	border-bottom: 1px dashed;
	cursor: pointer;
}
.loginDiv a.activeLink{
	border-bottom: 2px solid;
}
.body-color {
    background-color: #f4f5f8 !important;
    font-family: "Poppins", sans-serif;
}
@media(max-width: 1199px) { #btn_reg_meet { margin-bottom:150px; } }
</style>

<script type="text/javascript">
var authcode = "";

function showLoginPage()
{
	$(".registerlink").removeClass("activeLink");
	$(".loginlink").addClass("activeLink");
	$("#signup_div").hide();
	$("#login_div").show();
}
function showSignupPage()
{
	$(".loginlink").removeClass("activeLink");
	$(".registerlink").addClass("activeLink");
	$("#login_div").hide();
	$("#signup_div").show();
}

function validateSignUp()
{
	var name = $("#txt_sign_name").val();
	var email = $("#txt_sign_email").val();
	var mobile = $("#txt_sign_mobile").val();
	var pan = $("#txt_sign_pan").val();
	var password = $("#txt_sign_password").val();
	var confirm_password = $("#txt_sign_confirm_password").val();
	var email_flag = false;

	if(name == "")
    {
    	swal({title:"",text:"Please enter your name"});
    	return false;
    }
    if(email == "")
    {
    	swal({title:"",text:"Please enter the email address"});
    	return false;
    }
    if(mobile == "")
    {
    	swal({title:"",text:"Please enter the mobile number"});
    	return false;
    }
    if(mobile.length != 10)
    {
    	swal({title:"",text:"Please enter the valid mobile number"});
    	return false;
    }
    if(pan == "")
    {
    	swal({title:"",text:"Please enter the PAN number"});
    	return false;
    }
    if(pan.length != 10)
    {
    	swal({title:"",text:"Please enter the valid PAN number"});
    	return false;
    }
    var reg = /[A-Za-z]{5}\d{4}[A-Za-z]{1}/;
    if (!reg.test(pan)) 
    {
    	swal({title:"",text:"Please enter the valid PAN number"});
    	return false;
    }
    if(password == "")
    {
    	swal({title:"",text:"Please enter the password"});
    	return false;
    }
    if(confirm_password == "")
    {
    	swal({title:"",text:"Please enter the confirm password"});
    	return false;
    }
    if(password.length < 6 || password.length > 16)
    {
    	swal({title:"",text:"Password must have minimum of 6 characters and maximum 16 characters"});
    	return false;
    }
    if(password != confirm_password)
    {
    	swal({title:"",text:"Password and confirm password not match. Please enter the valid password and confirm password."});
    	return false;
    }
    if (!$("#chk_agree").is(":checked")) 
    {
    	swal({title:"",text:"Please agree our terms and conditions."});
    	return false;
    }
    
    pan = pan.toUpperCase();
    
    $.LoadingOverlay("show");
 	
 	$.ajaxSetup({async:false});
    $.post("/verifyPAN", {pan : "" + pan + ""}, function(data)
    {
    	$.LoadingOverlay("hide");
    	
		var result = $.trim(data);	       
		result = result.replace(/ {1,}/g," ");
		if(result != "")
		{
			if(result == "false" || name.toLowerCase() != result.toLowerCase())
	        {
	        	email_flag = true;
	        	swal({title:"",text:"Please enter the valid PAN number and Name!"});
	       	 	return false;
	        }
		}
        
    }, "text");
    
    if(email_flag)
    {
    	swal({title:"",text:"Please enter the valid PAN number and Name!"});
   	 	return false;    	
    }
    
    $.LoadingOverlay("show");
 	
 	$.ajaxSetup({async:false});
    $.post("/verifyEmail", {email : "" + email + ""}, function(data)
    {
    	$.LoadingOverlay("hide");
    	
		var result = $.trim(data);
        if(result == "false")
        {
        	email_flag = true;
        	swal({title:"",text:"Please enter the valid email address!"});
       	 	return false;
        }
        
    }, "text");
    
    if(email_flag)
    {
    	swal({title:"",text:"Please enter the valid email address!"});
   	 	return false;    	
    }
    
    $.LoadingOverlay("show");
 	
 	$.ajaxSetup({async:true});
	$.post("/signupVerificationCodeSend", {name : name, email : email, mobile : mobile, pan : pan}, function(data)
    {
		$.LoadingOverlay("hide");
		
		var result = $.trim(data);
		var obj = jQuery.parseJSON(result);
		
		if(obj.status == 200)
		{
			$("#myModal").modal('show');
		}
		else
		{
			swal({title:"",text:obj.msg + " Contact us at info@meetplutus.com or call +91-8882441275"});
	   	    return false;
		}
		
    }, "text");
}

function validateCode()
{
	var mobile_code = $("#txt_mobile_verify_code").val();
	var email_code = $("#txt_email_verify_code").val();
	
	mobile_code = $.trim(mobile_code);
	email_code = $.trim(email_code);
	
	if(mobile_code == "" || mobile_code.length != 4)
    {
    	$("#login_modal_alert").show().fadeOut(5000);
		$("#login_modal_msg").html("Enter valid mobile verification code");
    	return;
    }
	if(email_code == "" || email_code.length != 4)
    {
    	$("#login_modal_alert").show().fadeOut(5000);
		$("#login_modal_msg").html("Enter valid email verification code");
    	return;
    }
	
	$.LoadingOverlay("show");
	
    $.ajaxSetup({async:true});
	$.post("/verifyOTP", {mobile_code : ""+mobile_code+"", email_code : ""+email_code+""}, function(data)
    {
		$.LoadingOverlay("hide");
		
		var result = $.trim(data);
  		var obj = jQuery.parseJSON(result);
   		if(obj.status == 400)
   		{
   			$("#login_modal_alert").show().fadeOut(5000);
   			$("#login_modal_msg").html(obj.msg);
   			return false;
   		}else
   	   	{
   			$("#myModal").modal('hide');
   			createNewUser(mobile_code, email_code);
   	   	}
   		
    }, "text");
}
function createNewUser(mobile_code, email_code)
{
	var name = $("#txt_sign_name").val();
	var email = $("#txt_sign_email").val();
	var mobile = $("#txt_sign_mobile").val();
	var pan = $("#txt_sign_pan").val();
	var password = $("#txt_sign_password").val();
	
	$.LoadingOverlay("show");
	
    $.ajaxSetup({async:true});
	$.post("/validateSignUp", {name : ""+name+"", email : ""+email+"", mobile : ""+mobile+"", pan : ""+pan+"", password : ""+password+"", mobile_code : ""+mobile_code+"", email_code : ""+email_code+"", authcode : ""+authcode+""}, function(data)
    {
		$.LoadingOverlay("hide");
		
		var result = $.trim(data);
  		var obj = jQuery.parseJSON(result);
   		if(obj.status == 400)
   		{
   			swal({title:"",text:obj.msg});
   			return false;
   		}
   		
   		if(authcode == "")
		{
   			var encrypted_text = obj.encrypted_text;
   			top.location = "https://mfportfolio.meetplutus.com/investor/portfolio-meet-plutus?id="+encrypted_text;
		}else
		{
			var goal_id = obj.status_msg;
			var goal_type = obj.msg;
			var userid = obj.userid;
			
			if(goal_type == "Goal Based Robo Advisor")
			{
				top.location = "https://mfportfolio.meetplutus.com/bse/bse-goal-based-sip-investment?userid="+userid+"&id="+goal_id;
			}else
			{
				top.location = "https://mfportfolio.meetplutus.com/bse/bse-robo-based-online-investment?userid="+userid+"&id="+goal_id;
			}
		}            
    }, "text");
}
function validateLoginMethod()
{
	var pan = $("#txt_pan").val();
	var pass = $("#txt_pass").val();
	
    if(pan == "" || pan.length != 10)
    {
    	swal({title:"Invalid PAN",text:"Enter your valid PAN number"});
   	    return false;
    }
    if(pass == "")
    {
    	swal({title:"",text:"Enter valid password"});
   	    return false;
    }
    if(pass.length < 6 || pass.length > 16)
    {
    	swal({title:"",text:"Password must have minimum of 6 characters and maximum 16 characters"});
   	    return false;
    }
    
    $.LoadingOverlay("show");
    
    $.ajaxSetup({async:true});
	$.post("/clientValidateLogin", {txt_pan : ""+pan+"", txt_pass : ""+pass+"", authcode : ""+authcode+""}, function(data)
    {
		$.LoadingOverlay("hide");
		
		var result = $.trim(data);
  		var obj = jQuery.parseJSON(result);
  		
   		if(obj.status == 400)
   		{
   			swal({title:"",text:obj.msg});
   			return false;
   		}
   		
   		if(authcode == "")
		{
   			var encrypted_text = obj.encrypted_text;
   			top.location = "https://mfportfolio.meetplutus.com/investor/portfolio-meet-plutus?id="+encrypted_text;
		}else
		{
			var goal_id = obj.status_msg;
			var goal_type = obj.msg;
			var userid = obj.userid;
			
			if(goal_type == "Goal Based Robo Advisor")
			{
				top.location = "https://mfportfolio.meetplutus.com/bse/bse-goal-based-sip-investment?userid="+userid+"&id="+goal_id;
			}else
			{
				top.location = "https://mfportfolio.meetplutus.com/bse/bse-robo-based-online-investment?userid="+userid+"&id="+goal_id;
			}
		}            
    }, "text");
}

$(document).ready(function(){
	
	//$('#proceed').delay(10000).show(0);  
	//$("#myModalNew").modal("show");
	
	var page = '${page}';
	authcode = '${authcode}';
	var login_msg = "${login_msg}";
	
	if(page == "signup")
	{
		showSignupPage();
	}
	
	if(page == "client-login")
	{
		showLoginPage();
	}
	
});

</script>

<!-- Modal -->
<div id="myModalNew" class="modal fade" role="dialog" style="z-index: 9999;">
  <div class="modal-dialog modal-lg">

    <!-- Modal content-->
    <div class="modal-content">
       <div class="modal-header">
        <button type="button" class="close" id="proceed" data-dismiss="modal" style="padding-left:6px; display: none;">&times;</button>
        <h4 class="modal-title"></h4>
      </div> 
      <div class="modal-body">
        <img src="/img/Plutus alert.png" class="img-responsive" style="width:100%;" /> 
      </div>
	  <!-- <div class="modal-footer">
        <button type="button" class="btn btn-default btn-sm" data-dismiss="modal">Close</button>
      </div> -->
    </div>

  </div>
</div>  