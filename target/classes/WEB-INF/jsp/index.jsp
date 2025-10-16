<!DOCTYPE html>
<!--[if IE 8]> <html lang="en" class="ie8"> <![endif]-->  
<!--[if IE 9]> <html lang="en" class="ie9"> <![endif]-->  
<!--[if !IE]><!--> <html lang="en"> <!--<![endif]-->
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>   
<head>
    <title>ideaGen 2.0</title>
    <!-- Meta -->
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="">
    <meta name="author" content="">    
    <link rel="shortcut icon" href="favicon.ico">  
    <link href='http://fonts.googleapis.com/css?family=Lato:300,400,300italic,400italic' rel='stylesheet' type='text/css'>
    <link href='http://fonts.googleapis.com/css?family=Montserrat:400,700' rel='stylesheet' type='text/css'>
    <link rel="stylesheet" type="text/css" href="webjars/bootstrap/3.3.7/css/bootstrap.min.css" /> 
    <!-- Global CSS -->
    <link rel="stylesheet" href="assets/plugins/bootstrap/css/bootstrap.min.css">
    <!-- Plugins CSS -->    
    <link rel="stylesheet" href="assets/plugins/font-awesome/css/font-awesome.css">
    <link rel="stylesheet" href="assets/plugins/prism/prism.css">
    <!-- Theme CSS -->  
    <link id="theme-style" rel="stylesheet" href="assets/css/styles.css">
    <!-- HTML5 shim and Respond.js IE8 support of HTML5 elements and media queries -->
    <!--[if lt IE 9]>
      <script src="https://oss.maxcdn.com/libs/html5shiv/3.7.0/html5shiv.js"></script>
      <script src="https://oss.maxcdn.com/libs/respond.js/1.4.2/respond.min.js"></script>
    <![endif]-->
</head> 

<body data-spy="scroll">
    <!---//Facebook button code-->
    <div id="fb-root"></div>
    <script>(function(d, s, id) {
      var js, fjs = d.getElementsByTagName(s)[0];
      if (d.getElementById(id)) return;
      js = d.createElement(s); js.id = id;
      js.src = "//connect.facebook.net/en_US/sdk.js#xfbml=1&version=v2.0";
      fjs.parentNode.insertBefore(js, fjs);
    }(document, 'script', 'facebook-jssdk'));</script>
    
    <!-- ******HEADER****** --> 
    <header id="header" class="header">  
        <div class="container">            
            <h1 class="logo pull-left">
                <a class="scrollto" href="#promo">
                    <span class="logo-title">ideaGen 2.0</span>
                </a>
            </h1><!--//logo-->              
            <nav id="main-nav" class="main-nav navbar-right" role="navigation">
                <div class="navbar-header">
                    <button class="navbar-toggle" type="button" data-toggle="collapse" data-target="#navbar-collapse">
                        <span class="sr-only">Toggle navigation</span>
                        <span class="icon-bar"></span>
                        <span class="icon-bar"></span>
                        <span class="icon-bar"></span>
                    </button><!--//nav-toggle-->
                </div><!--//navbar-header-->            
                <div class="navbar-collapse collapse" id="navbar-collapse">
					<form id="addPageForm" action="/addBasicIdeaElementPage"  method="post"></form>
					<form id="viewIdeasForm" action="/viewSavedIdeas"  method="post"></form>
					<form id="addIdeaCategoryForm" action="/addIdeaCategoryPage"  method="post"></form>
					<form id="selectIdeaCategoryForm" action="/selectCategory" method="post"></form>
                    <ul class="nav navbar-nav">
                        <li class="nav-item"><a class="scrollto" href="#" onClick="document.getElementById('selectIdeaCategoryForm').submit()">Config</a></li>
                        <li class="nav-item"><a class="scrollto" href="#" onClick="document.getElementById('addPageForm').submit()">Add Idea Element</a></li>
                        <li class="nav-item"><a class="scrollto" href="#" onClick="document.getElementById('viewIdeasForm').submit()">View Saved Ideas</a></li>
                        <li class="nav-item last"><a class="scrollto" href="#" onClick="document.getElementById('addIdeaCategoryForm').submit()">Add Category</a></li>
						
                    </ul><!--//nav-->
                </div><!--//navabr-collapse-->
            </nav><!--//main-nav-->
        </div>
    </header><!--//header-->
    
    <!-- ******PROMO****** -->
    <section id="promo" class="promo section offset-header">
        <div class="container text-center">

			
        <form id="generateIdeaAction" action="/generateIdea" method="post"></form>
		
		
		
            <h2 class="title">idea<span class="highlight">Gen</span> 2.0</h2>
            <!-- <p class="intro">an Idea Generation application</p> -->

            <!-- CLOSING NOTES:
            the below form:input is not working anyway, the latest error being
            "Invalid property 'ideaElement' of bean class [java.util.ArrayList]"
            perhaps coz m using some reference to arraylist on the page or elsewhere,
            need to dig this deep. the present approarch is to send the same arraylist to another
            requestmapping then shuffle the elemenst as send those back to jsp,saving is the next step
              -->

        <h5 class="title" style="font-weight:bold; font-size:30px; color: #000000">
        <form:form modelAttribute ="idea" id="saveIdeaAction" action="/saveIdea" method="post">
        
        <c:forEach items="${ideaElementsList}" var="bie">
        	 <c:out value="- ${bie.ideaElement} - "/>
        	 <form:hidden
            path="idea" value="${bie.ideaElement}"/>
	  	</c:forEach>
	  	
	  	</form:form>
		</h5>
		
	<form:form modelAttribute ="idea" id="shuffleIdeaElementsAction" action="/shuffleIdeaElements" method="post">
        
        <c:forEach items="${ideaElementsList}" var="bie">
        	 <form:hidden
            path="idea" value="${bie.ideaElement}"/>
	  	</c:forEach>
	  	
	</form:form>
		
            <div class="btns">
                <a class="btn btn-cta-secondary" href="#" onClick="document.getElementById('generateIdeaAction').submit()">generate</a>
                <a class="btn btn-cta-primary" href="#" onClick="document.getElementById('shuffleIdeaElementsAction').submit()">shuffle</a>
                <a class="btn btn-cta-secondary" href="#" onClick="document.getElementById('saveIdeaAction').submit()">save</a>
                
            </div>
	<br>	
	Idea Category : ${selectedIdeaCategory}
	<br>
	${errorMessage}
        </div><!--//container-->

    </section><!--//promo-->
    


    

    
    <!-- ******CONTACT****** --> 
    <section id="contact" class="contact section has-pattern">
        <div class="container">
            <div class="contact-inner">

                <div class="clearfix"></div>
                <div class="info text-center">
                    <h4 class="sub-title">Get Connected</h4>
                    <ul class="social-icons list-inline">
                        <li><a href="https://twitter.com/sadique_khan" target="_blank"><i class="fa fa-twitter"></i></a></li>
                        <li><a href="https://www.facebook.com/sadique.khan" target="_blank"><i class="fa fa-facebook"></i></a></li>
                        <li><a href="https://www.linkedin.com/in/sadique-khan-6182b352"><i class="fa fa-linkedin"></i></a></li>  
                        <li class="last"><a href="mailto: sadiquekhan84@gmail.com"><i class="fa fa-envelope"></i></a></li>              
                    </ul>
                </div><!--//info-->
            </div><!--//contact-inner-->
        </div><!--//container-->
    </section><!--//contact-->  
      
    <!-- ******FOOTER****** --> 
    <footer class="footer">
        <div class="container text-center">
            <small class="copyright">Developed by Sadique Khan</small>
        </div><!--//container-->
    </footer><!--//footer-->
     
    <!-- Javascript -->          
    <script type="text/javascript" src="assets/plugins/jquery-1.11.1.min.js"></script>
    <script type="text/javascript" src="assets/plugins/jquery-migrate-1.2.1.min.js"></script>    
    <script type="text/javascript" src="assets/plugins/jquery.easing.1.3.js"></script>   
    <script type="text/javascript" src="assets/plugins/bootstrap/js/bootstrap.min.js"></script>     
    <script type="text/javascript" src="assets/plugins/jquery-scrollTo/jquery.scrollTo.min.js"></script> 
    <script type="text/javascript" src="assets/plugins/prism/prism.js"></script>    
    <script type="text/javascript" src="assets/js/main.js"></script>
    <script type="text/javascript" src="webjars/bootstrap/3.3.7/js/bootstrap.min.js"></script>
      
</body>
</html> 

