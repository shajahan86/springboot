<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

 <!--================Breadcrumb Area =================-->
        <section class="breadcrumb_area">
        	<div class="breadcrumb_top">
        		<div class="container">
					<h2>Meet Plutus</h2>
				</div>
        	</div>
        	<div class="breadcrumb_bottom">
        		<div class="container">
					<ul class="nav">
						<li><a href="/">Home</a></li>
						<li><a href="/">About Us</a></li>
						<li class="active"><a href="/meet-plutus">Meet Plutus</a></li>
					</ul>
				</div>
        	</div>
        </section>
        <!--================End Breadcrumb Area =================-->
        
        <!--================About Us Story Area =================-->
        <section class="about_story_area">
        	<div class="container">
        		<h4 class="txt-color">PLUTUS' ROAD TO WEALTH & EASE</h4>
        		<div class="row flex-row-reverse">
        			<div class="col-lg-12">
						<div class="main-timeline">
                        <a href="#" class="timeline tl-first d-none d-lg-inline-block d-sm-inline-block d-md-inline-block">
                            <div class="timeline-icon timeline-first"></div>
                            <div class="timeline-content">
                                <h3 class="title text-left">YOUR PLAN. PLUTUS' PROWESS</h3>
                                <p class="description">
                                    Plutus never dictates what you do with your money. You decide - Plutus provides.&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;                                   
                                </p>
                            </div>
                        </a>
                        <a href="#" class="timeline tl-second">
                            <div class="timeline-icon timeline-second"></div>
                            <div class="timeline-content">
                                <h3 class="title text-left">A PLAN MADE FOR YOU</h3>
                                <p class="description">
                                    Every one has different visions of how they want to acquire wealth. Plutus is intuitive enough to craft personalized investment solutions for you.
                                </p>
                            </div>
                        </a>
                        <a href="#" class="timeline tl-third">
                            <div class="timeline-icon timeline-third"></div>
                            <div class="timeline-content tm">
                                <h3 class="title text-left">CONSTANT MONITORING BY SHEER RELENTLESSNESS</h3>
                                <p class="description">
                                    Plutus isn't like mere humans. He's constantly on the lookout for your investments and how they're performing. If something looks like it's about to go south, Plutus will let you know immediately.
                                </p>
                            </div>
                        </a>
                        <a href="#" class="timeline tl-four">
                            <div class="timeline-icon timeline-four"></div>
                            <div class="timeline-content last tmb">
                                <h3 class="title text-left">INSTANT GRATIFICATION</h3>
                                <p class="description">
                                    Plutus isn't cold like corporate banks. Anytime you want to pull out and redeem your investments, he completely understands and does it immediately. Transparency has to cut both ways.
                                </p>
                            </div>
                        </a>
                    </div>
        			</div>
        			<%-- <div class="col-lg-3">
						<jsp:include page="../sidebar/common-sidebar.jsp"></jsp:include>
        			</div> --%>
        		</div>
        	</div>
        </section>
<!--================End About Us Story Area =================-->

<style>
a{text-decoration:none}
h4{text-align:center;margin:30px 0;color:#444}
.main-timeline{position:relative}
.main-timeline:before{content:"";width:5px;height:100%;border-radius:20px;margin:0 auto;background:#242922;position:absolute;top:0;left:0;right:0}
.main-timeline .timeline{display:inline-block;margin-bottom:50px;position:relative}
.main-timeline .timeline:before{content:"";width:20px;height:20px;border-radius:50%;border:4px solid #fff;background:#ec496e;position:absolute;top:50%;left:50%;z-index:1;transform:translate(-50%,-50%)}
.main-timeline .timeline-icon{display:inline-block;width:130px;height:130px;border-radius:50%;border:3px solid #ec496e;padding:13px;text-align:center;position:absolute;top:50%;left:27%;transform:translateY(-50%)}
.main-timeline .timeline-icon i{display:block;border-radius:50%;background:#ec496e;font-size:64px;color:#fff;line-height:100px;z-index:1;position:relative}
.main-timeline .timeline-icon:after,.main-timeline .timeline-icon:before{content:"";width:100px;height:4px;background:#ec496e;position:absolute;top:50%;right:-100px;transform:translateY(-50%)}
/* .main-timeline .timeline-icon:after{width:70px;height:50px;background:#fff;top:89px;right:-30px} */
.main-timeline .timeline-content{width:50%;padding:0 50px;margin:52px 0 0;float:right;position:relative}
.main-timeline .timeline-content:before{content:"";width:70%;height:100%;border:3px solid #ec496e;border-top:none;border-right:none;position:absolute;bottom:-13px;left:35px}
.main-timeline .timeline-content:after{content:"";width:37px;height:3px;background:#ec496e;position:absolute;top:13px;left:0}
.main-timeline .title{font-size:20px;font-weight:600;color:#ec496e;text-transform:uppercase;margin:0 0 5px}
.main-timeline .description{display:inline-block;font-size:16px;color:#404040;line-height:20px;letter-spacing:1px;margin:0}
.main-timeline .timeline:nth-child(even) .timeline-icon{left:auto;right:28%}
.main-timeline .timeline:nth-child(even) .timeline-icon:before{right:auto;left:-100px}
.main-timeline .timeline:nth-child(even) .timeline-icon:after{right:auto;left:-30px}
.main-timeline .timeline:nth-child(even) .timeline-content{float:left}
.main-timeline .timeline:nth-child(even) .timeline-content:before{left:auto;right:35px;transform:rotateY(180deg)}
.main-timeline .timeline:nth-child(even) .timeline-content:after{left:auto;right:0}
.main-timeline .timeline:nth-child(2n) .timeline-content:after,.main-timeline .timeline:nth-child(2n) .timeline-icon i,.main-timeline .timeline:nth-child(2n) .timeline-icon:before,.main-timeline .timeline:nth-child(2n):before{background:#f9850f}
.main-timeline .timeline:nth-child(2n) .timeline-icon{border-color:#f9850f}
.main-timeline .timeline:nth-child(2n) .title{color:#f9850f}
.main-timeline .timeline:nth-child(2n) .timeline-content:before{border-left-color:#f9850f;border-bottom-color:#f9850f}
.main-timeline .timeline:nth-child(3n) .timeline-content:after,.main-timeline .timeline:nth-child(3n) .timeline-icon i,.main-timeline .timeline:nth-child(3n) .timeline-icon:before,.main-timeline .timeline:nth-child(3n):before{background:#8fb800}
.main-timeline .timeline:nth-child(3n) .timeline-icon{border-color:#8fb800}
.main-timeline .timeline:nth-child(3n) .title{color:#8fb800}
.main-timeline .timeline:nth-child(3n) .timeline-content:before{border-left-color:#8fb800;border-bottom-color:#8fb800}
.main-timeline .timeline:nth-child(4n) .timeline-content:after,.main-timeline .timeline:nth-child(4n) .timeline-icon i,.main-timeline .timeline:nth-child(4n) .timeline-icon:before,.main-timeline .timeline:nth-child(4n):before{background:#2fcea5}
.main-timeline .timeline:nth-child(4n) .timeline-icon{border-color:#2fcea5}
.main-timeline .timeline:nth-child(4n) .title{color:#2fcea5}
.main-timeline .timeline:nth-child(4n) .timeline-content:before{border-left-color:#2fcea5;border-bottom-color:#2fcea5}
@media only screen and (max-width:1200px){.main-timeline .timeline-icon:before{width:50px;right:-50px}
.main-timeline .timeline:nth-child(even) .timeline-icon:before{right:auto;left:-50px}
.main-timeline .timeline-content{margin-top:75px}
}
@media only screen and (max-width:990px){.main-timeline .timeline{margin:0 0 10px}
.main-timeline .timeline-icon{left:25%}
.main-timeline .timeline:nth-child(even) .timeline-icon{right:19% !important;}
.main-timeline .timeline-content{margin-top:115px}
.timeline-first {left: 13% !important;}
.timeline-third {left:19% !important;}
.timeline-content.tm {position: relative;top: 43px !important;}
.timeline-content.last {position: relative;top: 19px !important;}
}
@media only screen and (max-width:767px){.main-timeline{padding-top:50px}
.main-timeline:before{left:80px;right:0;margin:0}
.main-timeline .timeline{margin-bottom:140px}
.main-timeline .timeline:before{top:0;left:83px;right:0;margin:0}
.main-timeline .timeline-icon{width:60px;height:60px;line-height:40px;padding:5px;top:0;left:0 !important;}
.main-timeline .timeline:nth-child(even) .timeline-icon{left:0;right:auto}
.main-timeline .timeline-icon:before,.main-timeline .timeline:nth-child(even) .timeline-icon:before{width:25px;left:auto;right:-25px}
.main-timeline .timeline-icon:after,.main-timeline .timeline:nth-child(even) .timeline-icon:after{width:25px;height:30px;top:44px;left:auto;right:-5px}
.main-timeline .timeline-icon i{font-size:30px;line-height:45px}
.main-timeline .timeline-content,.main-timeline .timeline:nth-child(even) .timeline-content{width:100%;margin-top:-15px;padding-left:130px;padding-right:5px}
.main-timeline .timeline:nth-child(even) .timeline-content{float:right}
.main-timeline .timeline-content:before,.main-timeline .timeline:nth-child(even) .timeline-content:before{width:50%;left:120px}
.main-timeline .timeline:nth-child(even) .timeline-content:before{right:auto;transform:rotateY(0)}
.main-timeline .timeline-content:after,.main-timeline .timeline:nth-child(even) .timeline-content:after{left:85px}

.timeline-content.tm {
    position: relative;
    top: 2px !important;
}

.timeline-content.tmb {
    position: relative;
    top: 2px !important;
}

}
@media only screen and (max-width:479px){.main-timeline .timeline-content,.main-timeline .timeline:nth-child(2n) .timeline-content{padding-left:110px;padding-top: 120px;}
.main-timeline .timeline-content:before,.main-timeline .timeline:nth-child(2n) .timeline-content:before{left:99px}
.main-timeline .timeline-content:after,.main-timeline .timeline:nth-child(2n) .timeline-content:after{left:65px}
}

.timeline-content.tm {
    position: relative;
    top: 22px;
}
.timeline-content.last {
    position: relative;
    top: 9px;
}
.timeline-first{
    background: url(../img/meet-plutus/1.jpg);
    width: 160px !important;
    height: 160px !important;
}
.timeline-first img{
	border-radius: 50%;
}

.timeline-second{
    background: url(../img/meet-plutus/3.jpg);
    width: 160px !important;
    height: 160px !important;
    right: 28% !important;
}
.timeline-second img{
	border-radius: 50%;
}

.main-timeline .timeline-second.timeline-icon:after{
	background: none!important;
}

.main-timeline .timeline-third.timeline-icon:after{
	background: none!important;
}

.timeline-third{
    background: url(../img/meet-plutus/2.jpg);
    width: 160px !important;
    height: 160px !important;
}

.timeline-four{
    background: url(../img/meet-plutus/4.jpg);
    width: 160px !important;
    height: 160px !important;
    right: 28% !important;
}
.timeline-four img{
	border-radius: 50%;
}
.main-timeline .timeline-four.timeline-icon:after{
	background: none!important;
}
.tm p{
	text-align: justify;
}
</style>