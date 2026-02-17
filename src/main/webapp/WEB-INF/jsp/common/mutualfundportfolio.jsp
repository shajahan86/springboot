<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<style>

.form-control {
    font-size: 14px;
    height: 45px;
    padding: 0 20px;
    border-radius: 15px;
    background-color: #ffffff;
    border: 2px solid #e6e8eb;
}
.btn {
	height: 50px;
}
</style>

<script>
function getDownload() {
	var amc = $("#sel_amc").val();
	var year = $("#sel_year").val();
	if(amc == ""){
		alert("Select the amc");
		return false;
	}
	if(year == ""){
		alert("Select the year");
		return false;
	}
	
	amc = amc.replace(/\s+/g, '-');
	
	top.location.href = '/mutual-fund-portfolio/'+amc+'/'+year;
}
</script>

    <!-- ========================
       page title 
    =========================== -->
    <section class="page-title page-title-layout5">
      <div class="bg-img"><img src="/images/backgrounds/6.jpg" alt="background"></div>
      <div class="container">
        <div class="row">
          <div class="col-12">
            <h1 class="pagetitle__heading">Mutual Fund Portfolio</h1>
            <nav>
              <ol class="breadcrumb mb-0">
                <li class="breadcrumb-item"><a href="/">Home</a></li>
                <li class="breadcrumb-item active" aria-current="page">Mutual Fund Portfolio</li>
              </ol>
            </nav>
          </div><!-- /.col-12 -->
        </div><!-- /.row -->
      </div><!-- /.container -->
    </section><!-- /.page-title -->
    
    <!-- ========================
        Services Layout 1
    =========================== -->
    <section class="services-layout1 pb-2">
      <div class="bg-img"><img src="assets/images/backgrounds/2.jpg" alt="background"></div>
      <div class="container">
      
	      <div class="row justify-content-center align-self-center mb-20">
	      	<div class="col-md-3 col-sm-2">
		      <div class="form-group">
		         <a href="/factsheet/Axis-Mutual-Fund/2021" class="btn btn__secondary btn__rounded btn__block btn__xhight mt-10">Factsheet</a>
		      </div>
			</div>
			<div class="col-md-3 col-sm-2">
		      <div class="form-group">
		         <a href="/mutual-fund-portfolio/Axis-Mutual-Fund/2021" class="btn btn__secondary btn__rounded btn__block btn__xhight mt-10">Mutual Fund Portfolio</a>
		      </div>
			</div>
			<div class="col-md-3 col-sm-2">
		      <div class="form-group">
		         <a href="javascript:void(0)" class="btn btn__secondary btn__rounded btn__block btn__xhight mt-10" onclick="getDownload()">Form Download</a>
		      </div>
			</div>
	     </div>
      		<div class="row">
      		<div class="col-md-12">
      	   <h6>Mutual Fund Portfolio  - ${amcname}</h6>
      	   </div>
      	   </div>
		   <div class="row">
		   <div class="col-md-5 col-sm-3">
		      <div class="form-group">
		         <label class="no-bold">Select AMC</label>
		         <select id="sel_amc" class="form-control selectpicker" onchange="amcChanged()" data-width="100%">
		            <option value="">Select Amc</option>
		             <c:forEach items="${amcList}" var="list">
		            	<c:choose>
                           <c:when test="${list == camc}">
                               <option selected="selected" value="${list}"><c:out value="${list}"/></option>       
                           </c:when> <c:otherwise>                         
                               <option value="${list}"><c:out value="${list}"/></option>
                           </c:otherwise>
                      	</c:choose>
		            	
		           	 </c:forEach>
		         </select>
		      </div>
		   </div>
		   <div class="col-md-5 col-sm-3">
		      <div class="form-group">
		         <label class="no-bold">Select Year</label>
		         <select id="sel_year" class="form-control selectpicker" data-width="100%">
		           <c:forEach items="${yearList}" var="list">
		            	<c:choose>
                           <c:when test="${list == cyear}">
                               <option selected="selected" value="${list}"><c:out value="${list}"/></option>       
                           </c:when> <c:otherwise>                         
                               <option value="${list}"><c:out value="${list}"/></option>
                           </c:otherwise>
                      	</c:choose>
		           </c:forEach>
		         </select>
		      </div>
		   </div>
		   <div class="col-md-2 col-sm-2">
		      <div class="form-group">
		         <br>
		         <a href="javascript:void(0)" class="btn btn__secondary btn__rounded" onclick="getDownload()">Download</a>
		      </div>
		   </div>
		</div>
      </div><!-- /.container -->
    </section><!-- /.Services Layout 1 -->

    <!-- ======================
    Features Layout 2
    ========================= -->
    <section class="features-layout2 bg-overlay bg-overlay-primary pb-5">
      <div class="bg-img"><img src="assets/images/backgrounds/2.jpg" alt="background"></div>
      <div class="container">
      
        <div class="row">
          <!-- Feature item #1 -->
          <c:forEach items="${factsheetList}" var="flist">
          <div class="col-sm-6 col-md-6 col-lg-3">
            <div class="feature-item">
              <div class="feature__content">
                <div class="feature__icon">
                  <img src="/images/about/file.png" width="64" height="64">
                </div>
                <h4 class="feature__title">${flist.name}</h4>
              </div><!-- /.feature__content -->
              <a href="${flist.link}" class="btn__link" target="_blank">
                <i class="icon-arrow-right icon-outlined"></i>
              </a>
            </div><!-- /.feature-item -->
          </div><!-- /.col-lg-3 -->
   		</c:forEach>
        </div><!-- /.row -->
      </div><!-- /.container -->
    </section><!-- /.Features Layout 2 -->

   