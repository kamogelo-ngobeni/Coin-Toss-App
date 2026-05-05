/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.util.Random;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author kamog
 */
public class CoinTossSevlet extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
            String computerName = getServletContext().getInitParameter("comp_name");
            String compToss = "";
            Random rn = new Random();
            
            Integer randNum = (2-1)+1*rn.nextInt();
            
            if (randNum==1) {
                
                compToss = "heads";
            
            }else{
                compToss = "tails";
            
            }

                
            
            
            String username = request.getParameter("name");
            String userToss = request.getParameter("toss");
            
            String outcome = "";
            if (userToss.equalsIgnoreCase(compToss)) {
                
                outcome = computerName + " has won";
            
        }else{
                outcome = username + " has won";
            }
            
            request.setAttribute("name", username);
            request.setAttribute("toss", userToss);
            request.setAttribute("computerName", computerName);
            request.setAttribute("compToss", compToss);
            request.setAttribute("outcome", outcome);
            
            RequestDispatcher disp = request.getRequestDispatcher("toss_outcome.jsp");
            disp.forward(request, response);
            
            
    }

  

}
