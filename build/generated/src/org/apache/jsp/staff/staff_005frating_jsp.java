package org.apache.jsp.staff;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import domain.Product;
import domain.Rating;
import domain.UserStaff;

public final class staff_005frating_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			"rating_error.jsp", true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      controller.MaintainProductControl categoryList = null;
      synchronized (_jspx_page_context) {
        categoryList = (controller.MaintainProductControl) _jspx_page_context.getAttribute("categoryList", PageContext.PAGE_SCOPE);
        if (categoryList == null){
          categoryList = new controller.MaintainProductControl();
          _jspx_page_context.setAttribute("categoryList", categoryList, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      controller.MaintainRatingControl rating = null;
      synchronized (_jspx_page_context) {
        rating = (controller.MaintainRatingControl) _jspx_page_context.getAttribute("rating", PageContext.PAGE_SCOPE);
        if (rating == null){
          rating = new controller.MaintainRatingControl();
          _jspx_page_context.setAttribute("rating", rating, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      controller.MaintainUserStaffControl user = null;
      synchronized (_jspx_page_context) {
        user = (controller.MaintainUserStaffControl) _jspx_page_context.getAttribute("user", PageContext.PAGE_SCOPE);
        if (user == null){
          user = new controller.MaintainUserStaffControl();
          _jspx_page_context.setAttribute("user", user, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      out.write('\n');

    int count = 0;
    boolean empty = false;
    Rating[] search = null;

    // If none of the search parameters are provided, retrieve all records
    if (request.getParameter("startDate") == null
            && request.getParameter("endDate") == null
            && "0".equals(request.getParameter("star"))) {
        search = rating.getAllRecord();
        empty = true;
    }

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Rating</title>\n");
      out.write("        <link href=\"../css/record_table.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <link rel=\"stylesheet\" href=\"../css/staff_faq_rating.css\"/>\n");
      out.write("        <script src=\"https://code.jquery.com/jquery-3.6.0.min.js\"></script>\n");
      out.write("        <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js\"></script>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "staff_header.jsp", out, false);
      out.write("\n");
      out.write("        <section class=\"main-content\">\n");
      out.write("            <h1>Rating</h1>\n");
      out.write("            <form method=\"get\" action=\"\">\n");
      out.write("                <div class=\"buttons\">\n");
      out.write("                    <span class=\"text1\">Star Rate:</span>\n");
      out.write("                    <select class=\"select\" name=\"star\">\n");
      out.write("                        <option value=\"0\" class=\"star\">\n");
      out.write("                        </option>\n");
      out.write("                        ");
 for (int i = 1; i < 6; i++) {
      out.write("\n");
      out.write("                        <option value=\"");
      out.print( i);
      out.write("\" class=\"star\"> \n");
      out.write("                            ");
for (int j = 0; j < i; j++) { 
      out.write(" \n");
      out.write("                            ★ \n");
      out.write("                            ");
 }
      out.write("\n");
      out.write("                        </option>\n");
      out.write("                        ");
 } 
      out.write("\n");
      out.write("                    </select>\n");
      out.write("                    <span style=\"color:grey;margin-left:20px;\">|</span>\n");
      out.write("                    <span class=\"text1\">Date:</span>\n");
      out.write("                    <input type=\"date\" class=\"start-date\" name=\"startDate\">\n");
      out.write("                    <span class=\"text2\">-</span>\n");
      out.write("                    <input type=\"date\" class=\"end-date\" name=\"endDate\">\n");
      out.write("                    <button type=\"submit\" class=\"submit1\">\n");
      out.write("                        <i class=\"fa fa-search\" aria-hidden=\"true\"></i>\n");
      out.write("                    </button>\n");
      out.write("                </div>\n");
      out.write("            </form>\n");
      out.write("\n");
      out.write("            <section class='table' style=\"height: 485px;\">\n");
      out.write("                <table class=\"record-table\">\n");
      out.write("                    <thead>\n");
      out.write("                        <tr>\n");
      out.write("                            <th>Username</th>\n");
      out.write("                            <th style=\"width:450px;\">Product</th>\n");
      out.write("                            <th>Order ID</th>\n");
      out.write("                            <th>Rate</th>\n");
      out.write("                            <th>Date and Time</th>\n");
      out.write("                        </tr>\n");
      out.write("                    </thead>\n");
      out.write("                    <tbody>\n");
      out.write("                        ");
if (empty == true) {
      out.write("\n");
      out.write("                    <script>\n");
      out.write("                        alert(\"Please input data at the search method !\");\n");
      out.write("                        window.location.href = \"staff_rating.jsp\"; // Redirect to staff_rating.jsp\n");
      out.write("                    </script>\n");
      out.write("                    ");
} else if (request.getParameter("star") == null && request.getParameter("startDate") == null && request.getParameter("endDate") == null) {
                        Rating[] allRating = rating.getAllRecord();
                        for (int i = 0; i < allRating.length; i++) {
                            count++;
                            UserStaff mem = user.selectRecord(allRating[i].getUserID().getUserID());
                            Product prod = categoryList.getProductRecord(allRating[i].getProductID().getProductID());
                    
      out.write("\n");
      out.write("                    <a href=\"staff_rating_reply.jsp?id=");
      out.print(allRating[i].getRatingID());
      out.write("\">\n");
      out.write("                        <tr class=\"record\">\n");
      out.write("                            <td>");
      out.print(mem.getUsername());
      out.write("</td>\n");
      out.write("                            <td>");
      out.print(prod.getProductID());
      out.write(" - ");
      out.print(prod.getProductName());
      out.write("</td>\n");
      out.write("                            <td>");
      out.print(allRating[i].getOrder().getOrderID());
      out.write("</td>\n");
      out.write("                            <td>\n");
      out.write("                                ");
 for (int j = 0; j < allRating[i].getRate(); j++) { 
      out.write("\n");
      out.write("                                <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"18\" height=\"18\" fill=\"currentColor\" class=\"starr\" viewBox=\"0 0 16 16\">\n");
      out.write("                                <path d=\"M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z\"/>\n");
      out.write("                                </svg>\n");
      out.write("                                ");
 }
      out.write("\n");
      out.write("                            </td>\n");
      out.write("                            <td>");
      out.print(allRating[i].getDateTimeformat());
      out.write("</td>\n");
      out.write("                            <td class=\"action\"  style=\"display:none;\">");
      out.print(allRating[i].getRatingID());
      out.write("</td>\n");
      out.write("                        </tr>\n");
      out.write("                    </a>\n");
      out.write("                    ");
}
                    } else if (empty == false) {
                        // Search by date range
                        String startDate = request.getParameter("startDate");
                        String endDate = request.getParameter("endDate");
                        String starParam = request.getParameter("star");

                        // Check if startDate, endDate, and starParam are not empty
                        if (!startDate.isEmpty() && !endDate.isEmpty() && !"0".equals(starParam)) {
                            // Search by star rating and date range
                            int star = Integer.parseInt(starParam);
                            search = rating.searchRatingByRange(star, startDate, endDate);
                        } else if (!startDate.isEmpty() && !endDate.isEmpty()) {
                            // Search by date range
                            search = rating.searchDate(startDate, endDate);
                        } else if (!startDate.isEmpty() && !"0".equals(starParam)) {
                            // Search by star rating and start date
                            int star = Integer.parseInt(starParam);
                            search = rating.searchRateStartDate(star, startDate);
                        } else if (!endDate.isEmpty() && !"0".equals(starParam)) {
                            // Search by star rating and end date
                            int star = Integer.parseInt(starParam);
                            search = rating.searchRateEndDate(star, endDate);
                        } else if (!startDate.isEmpty()) {
                            // Search by start date
                            search = rating.searchStartDate(startDate);
                        } else if (!endDate.isEmpty()) {
                            // Search by end date
                            search = rating.searchEndDate(endDate);
                        } else if (!starParam.isEmpty() && !"0".equals(starParam)) {
                            // Search by star rating
                            int star = Integer.parseInt(starParam);
                            search = rating.searchRate(star);
                        }else{
                            search = null;
                        }
                        if(search.length > 0){
                        for (int i = 0; i < search.length; i++) {
                            count++;
                            UserStaff mem = user.selectRecord(search[i].getUserID().getUserID());
                            Product prod = categoryList.getProductRecord(search[i].getProductID().getProductID());
                    
      out.write("\n");
      out.write("                    <tr class=\"record\">\n");
      out.write("                        <td>");
      out.print(mem.getUsername());
      out.write("</td>\n");
      out.write("                        <td>");
      out.print(prod.getProductID());
      out.write(" - ");
      out.print(prod.getProductName());
      out.write("</td>\n");
      out.write("                        <td>");
      out.print(search[i].getOrder().getOrderID());
      out.write("</td>\n");
      out.write("                        <td>\n");
      out.write("                            ");
 for (int j = 0; j < search[i].getRate(); j++) { 
      out.write("\n");
      out.write("                            <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"18\" height=\"18\" fill=\"currentColor\" class=\"starr\" viewBox=\"0 0 16 16\">\n");
      out.write("                            <path d=\"M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z\"/>\n");
      out.write("                            </svg>\n");
      out.write("                            ");
 }
      out.write("\n");
      out.write("                        </td>\n");
      out.write("                        <td>");
      out.print(search[i].getDateTimeformat());
      out.write("</td>\n");
      out.write("                        <td class=\"action\"  style=\"display:none;\">");
      out.print(search[i].getRatingID());
      out.write("</td>\n");
      out.write("                    </tr>\n");
      out.write("                    ");
}}else{
      out.write("\n");
      out.write("                    <script>\n");
      out.write("                        alert(\"The record is not found!\");\n");
      out.write("                        window.location.href = \"staff_rating.jsp\"; // Redirect to staff_rating.jsp\n");
      out.write("                    </script>\n");
      out.write("                    ");
}}
      out.write("\n");
      out.write("                    </tbody>\n");
      out.write("                </table>\n");
      out.write("            </section>\n");
      out.write("        </section>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "staff_footer.jsp", out, false);
      out.write("\n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("\n");
      out.write("<script>\n");
      out.write("    $(document).ready(function () {\n");
      out.write("        $('.record').click(function () {\n");
      out.write("            var id = $(this).find(\".action\").text(); // Retrieve the text content of the hidden <td>\n");
      out.write("            window.location = 'staff_rating_reply.jsp?id=' + id;\n");
      out.write("        });\n");
      out.write("\n");
      out.write("        $('.submit').click(function () {\n");
      out.write("            if ($(\".end-date\").val() !== \"\" && $(\".start-date\").val() !== \"\") {\n");
      out.write("                var endDate = $(\".end-date\").val();\n");
      out.write("                var startDate = $(\".start-date\").val();\n");
      out.write("                console.log(endDate);\n");
      out.write("                console.log(startDate);\n");
      out.write("                if (endDate < startDate) {\n");
      out.write("                    alert(\"The end date cannot be earlier than or equal to the start date\");\n");
      out.write("                    var newUrl = window.location.href.split(\"?\")[0];\n");
      out.write("                    history.replaceState(null, null, newUrl);\n");
      out.write("                    window.location.href = 'staff_rating.jsp';\n");
      out.write("                    return false; // Prevent the default form submission\n");
      out.write("                }\n");
      out.write("            }\n");
      out.write("        });\n");
      out.write("\n");
      out.write("    });\n");
      out.write("</script>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
