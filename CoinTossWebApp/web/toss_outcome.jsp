<%-- 
    Document   : toss_outcome
    Created on : Feb 18, 2026, 5:38:02 PM
    Author     : kamog
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Toss Outcome</title>
    </head>
    <body>
       <% 
           
            String compName = pageContext.getServletContext().getInitParameter("comp_name");
            String compToss = (String)request.getAttribute("compToss");
            String username = (String)request.getAttribute("name");
            String userToss = (String)request.getAttribute("toss");
            String outcome = (String)request.getAttribute("outcome");
       
       %>
       
       <%=username%>: <%=userToss%>
       <br>
       <%=compName%>: <%=compToss%>
       <br>
       outcome: <%=outcome%>
       
       <p>
           Click here <a href="user_details.html"> here</a> to play again
       </p>
    </body>
</html>
