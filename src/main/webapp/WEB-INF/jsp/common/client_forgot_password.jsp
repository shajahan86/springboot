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
<div id="login_div">
	<div class="row pt-4">
	<div class="col-lg-12 pt-1">
	<h3 class="textColor text-center txt-color">Forgot Password</h3>
	</div>
	</div>
	<hr/>
	
	<div class="row">
	 <div class="col-lg-11">
	 
	 <div class="form-group form-group lineinput p-2">
    <label class="ml-2">User ID</label>
    <input type="text" id="txt_pan" name="txt_pan" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1" placeholder="Enter your User ID"  maxlength="10" required autofocus>
    </div>

  <div class="form-group form-group lineinput p-2">
    <label class="ml-2">New PASSWORD:</label>
    <input type="password" id="txt_pass" name="txt_pass" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1" placeholder="Enter your New Password" maxlength="16" required>
  </div>
   <div class="form-group form-group lineinput p-2">
    <label class="ml-2">Confirm PASSWORD:</label>
    <input type="password" id="txt_confirm_pass" name="txt_confirm_pass" class="form-control form-control-sm body-color rounded-0 border-left-0 border-right-0 border-top-0 border-bottom mt--1" placeholder="Confirm your New Password" maxlength="16" required>
  </div>

  <button id="btn-submit" class="btn btn-primary btn-md btnCol rounded-0 px-4 ml-2" type="submit" onclick="validateLogin()" data-style="expand-right" data-size="l">Change Password</button>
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
		<h6 class="modal-title">Forgot Password Verification</h6>
      </div>
	<div class="modal-body">
		<div class="form-group">
              <label>Enter the verification code</label>
              <input class="form-control" id="txt_verify_code">
              <p>We have sent you a verification code on your email id.</p>
              </div>
              <div>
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

<style type="text/css">
#login_modal_alert{
	display:none;
}
.body-color {
    background-color: #f4f5f8 !important;
    font-family: "Poppins", sans-serif;
}
</style>

<script type="text/javascript">
var pan = "";
var pass = "";

function validateLogin()
{
	pan = $("#txt_pan").val();
	pass = $("#txt_pass").val();
	var confirm_pass = $("#txt_confirm_pass").val();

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
    if(confirm_pass == "")
    {
   		swal({title:"",text:"Enter valid confirm password"});
   	    return false;
    }
    if(pass != confirm_pass)
    {
   	 	swal({title:"",text:"Enter valid new password and confirm password"});
   	    return false;
    }
    
    $.LoadingOverlay("show");
    
    $.ajaxSetup({async:true});
	$.post("/clientValidateForgotPassword", {txt_pan : pan, txt_pass : pass}, function(data)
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
			$("#login_modal_alert").show().fadeOut(5000);
			$("#login_modal_msg").html(obj.msg);
		}
		
    }, "text");
}

function validateCode()
{
	var verify_code = $("#txt_verify_code").val();
	verify_code = $.trim(verify_code);
	
	if(verify_code == "")
    {
    	$("#login_modal_alert").show().fadeOut(5000);
		$("#login_modal_msg").html("Enter valid code");
    	return;
    }
    
	$.ajaxSetup({async:true});
	$.post("/clientValidateVerificationCode", {txt_pan : pan, txt_pass : pass, code : verify_code}, function(data)
    {
		var result = $.trim(data);
		var obj = jQuery.parseJSON(result);

		if(obj.status == 200)
		{
			$("#txt_pan").val("");
			$("#txt_pass").val("");
			$("#txt_verify_code").val("");
			$("#login_modal_alert").removeClass("alert-danger").addClass("alert-success");
			$("#login_modal_alert").show();
			$("#login_modal_alert").html("Your password is changed successfully. <a href='/client-login' class='alert-link'>Click here to login.</a>");
		}
		else
		{
			$("#login_modal_alert").show().fadeOut(5000);
			$("#login_modal_msg").html(obj.msg);
		}		
    }, "text");
}

</script>