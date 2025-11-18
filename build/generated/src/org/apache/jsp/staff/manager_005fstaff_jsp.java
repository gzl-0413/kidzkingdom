package org.apache.jsp.staff;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import da.UserStaffDA;
import controller.MaintainUserStaffControl;
import domain.UserStaff;
import java.util.*;

public final class manager_005fstaff_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      			null, true, 8192, true);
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
      controller.MaintainUserStaffControl userStaffControl = null;
      synchronized (_jspx_page_context) {
        userStaffControl = (controller.MaintainUserStaffControl) _jspx_page_context.getAttribute("userStaffControl", PageContext.PAGE_SCOPE);
        if (userStaffControl == null){
          userStaffControl = new controller.MaintainUserStaffControl();
          _jspx_page_context.setAttribute("userStaffControl", userStaffControl, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      da.UserStaffDA userStaffDA = null;
      synchronized (_jspx_page_context) {
        userStaffDA = (da.UserStaffDA) _jspx_page_context.getAttribute("userStaffDA", PageContext.PAGE_SCOPE);
        if (userStaffDA == null){
          userStaffDA = new da.UserStaffDA();
          _jspx_page_context.setAttribute("userStaffDA", userStaffDA, PageContext.PAGE_SCOPE);
        }
      }
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("    <title>Staff</title>\n");
      out.write("    <link href=\"../css/staff_product.css\" rel=\"stylesheet\" type=\"text/css\" />\n");
      out.write("    <link href=\"../css/staff_customer.css\" rel=\"stylesheet\" type=\"text/css\" />\n");
      out.write("    <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js\"></script>\n");
      out.write("    <script src=\"../js/manager_staff.js\" type=\"text/javascript\"></script>\n");
      out.write("    <link href=\"../css/record_table.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("    \n");
      out.write("    <!-- Include jQuery and DataTables CSS -->\n");
      out.write("    <script src=\"https://code.jquery.com/jquery-3.6.0.min.js\"></script>\n");
      out.write("    <!-- Include DataTables JS -->\n");
      out.write("    <script src=\"https://cdn.datatables.net/2.0.5/js/dataTables.js\"></script>\n");
      out.write("    <script>\n");
      out.write("            $(document).ready(function () {\n");
      out.write("                $('#record-table').DataTable();\n");
      out.write("\n");
      out.write("                $('#record-table tbody').on('click', 'tr', function () {\n");
      out.write("                    var staffID = $(this).find('td:nth-child(2)').text();\n");
      out.write("                    window.location.href = 'staff_edit.jsp?id=' + staffID;\n");
      out.write("                });\n");
      out.write("                let table = new DataTable('#record-table');\n");
      out.write("\n");
      out.write("                // Function to handle date input changes and filtering\n");
      out.write("                function handleDateInput() {\n");
      out.write("                    let minDateInput = document.getElementById('min');\n");
      out.write("                    let maxDateInput = document.getElementById('max');\n");
      out.write("\n");
      out.write("                    if (minDateInput.value && maxDateInput.value) {\n");
      out.write("                        let startDate = new Date(minDateInput.value + 'T00:00:00');\n");
      out.write("                        let endDate = new Date(maxDateInput.value + 'T23:59:59');\n");
      out.write("\n");
      out.write("                        if (endDate < startDate) {\n");
      out.write("                            alert('End date cannot be earlier than start date.');\n");
      out.write("                            minDateInput.value = '';\n");
      out.write("                            maxDateInput.value = '';\n");
      out.write("\n");
      out.write("                            DataTable.ext.search.pop();\n");
      out.write("                            table.draw();\n");
      out.write("                            return;\n");
      out.write("                        }\n");
      out.write("\n");
      out.write("                    }\n");
      out.write("\n");
      out.write("                    // Custom filtering function which will search data in column one between two values\n");
      out.write("                    DataTable.ext.search.push(function (settings, data, dataIndex) {\n");
      out.write("                        let min = minDateInput.value ? new Date(minDateInput.value + 'T00:00:00') : null;\n");
      out.write("                        let max = maxDateInput.value ? new Date(maxDateInput.value + 'T23:59:59') : null;\n");
      out.write("\n");
      out.write("                        let dataDateParts = data[9].split(' ')[0].split('-');\n");
      out.write("                        let dataDate = new Date(dataDateParts[0], dataDateParts[1] - 1, dataDateParts[2]);\n");
      out.write("\n");
      out.write("                        if ((!min && !max) || (min && max && dataDate >= min && dataDate <= max) || (min && !max && dataDate >= min) || (!min && max && dataDate <= max)) {\n");
      out.write("                            console.log(\"true \");\n");
      out.write("                            return true;\n");
      out.write("                        } else {\n");
      out.write("                            console.log(\"false \");\n");
      out.write("                            return false;\n");
      out.write("                        }\n");
      out.write("                    });\n");
      out.write("\n");
      out.write("                    // Refilter the table\n");
      out.write("                    table.draw();\n");
      out.write("                }\n");
      out.write("\n");
      out.write("                // Attach event listeners to date inputs\n");
      out.write("                document.getElementById('min').addEventListener('change', handleDateInput);\n");
      out.write("                document.getElementById('max').addEventListener('change', handleDateInput);\n");
      out.write("                // Check if page is refreshed\n");
      out.write("                let isRefreshed = performance.navigation.type === 1;\n");
      out.write("                if (isRefreshed) {\n");
      out.write("                    document.getElementById('min').value = '';\n");
      out.write("                    document.getElementById('max').value = '';\n");
      out.write("                }\n");
      out.write("            });\n");
      out.write("        </script>\n");
 String alertMessage = (String) request.getAttribute("alertMessage"); 
 if (alertMessage != null && !alertMessage.isEmpty()) { 
      out.write("\n");
      out.write("    <script type=\"text/javascript\">\n");
      out.write("        alert('");
      out.print( alertMessage );
      out.write("');\n");
      out.write("    </script>\n");
 } 
      out.write("\n");
      out.write("</head>\n");
      out.write("<body>\n");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "staff_header.jsp", out, false);
      out.write("\n");
      out.write("\n");
      out.write("<section class=\"main-content\">\n");
      out.write("    <h1>Staff</h1>\n");
      out.write("\n");
      out.write("    <div class=\"search-bar\">\n");
      out.write("        <button type=\"button\" name=\"btnAddNew\" id='btnAddNew'>\n");
      out.write("            <i class=\"fa fa-plus\" aria-hidden=\"true\"></i>\n");
      out.write("            Add\n");
      out.write("        </button> <br/>\n");
      out.write("        <table border=\"0\" cellspacing=\"5\" cellpadding=\"5\" style=\"font-size: 23px;\"> \n");
      out.write("            <tr>\n");
      out.write("                <td>Start date:</td>\n");
      out.write("                <td><input type=\"date\" id=\"min\" name=\"min\" class=\"start-date\" style=\"font-size: 23px;\"></td>\n");
      out.write("                <td>End date:</td>\n");
      out.write("                <td><input type=\"date\" id=\"max\" name=\"max\" class=\"end-date\" style=\"font-size: 23px;\"></td>\n");
      out.write("            </tr>\n");
      out.write("        </table>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    ");
  
        String userId = "";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("UserID")) {
                    userId = cookie.getValue();
                    break;
                }
            }
        }
        UserStaffDA userControl = new UserStaffDA();
        UserStaff userD = userControl.getRecordBasedOnID(userId);
        String position = userD.getPosition();
        if (position.equals("Staff")) {
            response.sendRedirect("customer_edit_error.jsp");
        }
        List<UserStaff> userList = userStaffDA.getUserList();
        if (userList.isEmpty()) {
    
      out.write("\n");
      out.write("    <br/> \n");
      out.write("    <hr style=\"margin-top: 20px\"/> \n");
      out.write("    <b id=\"empty-list\">No users found.</b> \n");
      out.write("    <br/>\n");
      out.write("    ");
 } else {
    
      out.write("\n");
      out.write("    <table class=\"record-table\" id=\"record-table\">\n");
      out.write("        <thead>\n");
      out.write("            <tr>\n");
      out.write("                <th>Profile Picture</th>\n");
      out.write("                <th>User ID</th>\n");
      out.write("                <th>Username</th>\n");
      out.write("                <th>Address</th>\n");
      out.write("                <th>Contact Number</th>\n");
      out.write("                <th>Email</th>\n");
      out.write("                <th>Register Date</th>\n");
      out.write("            </tr>\n");
      out.write("        </thead>\n");
      out.write("        <tbody>\n");
      out.write("    ");
  
        for (UserStaff user : userList) {
            if (user.getPosition().equals("Staff")) {
    
      out.write("\n");
      out.write("            <tr>\n");
      out.write("                <td><img src=\"");
      out.print( user.getPictureName() != null ? "../image/" + user.getPictureName() : "../image/defaultProfile.png" );
      out.write("\" alt=\"User Image\" class=\"custProfileImage\"></td>\n");
      out.write("                <td>");
      out.print( user.getUserID() );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( user.getUsername() );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( user.getAddress() );
      out.write(',');
      out.write(' ');
      out.print( user.getCity() );
      out.write(',');
      out.write(' ');
      out.print( user.getState() );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( user.getContactNumber() );
      out.write("</td>\n");
      out.write("                <td>\n");
      out.write("                    ");
 
                        String email = user.getEmail();
                        String[] emailParts = email.split("@");
                    
      out.write("\n");
      out.write("                    <span id=\"emailBeforeAt\">");
      out.print( emailParts[0] );
      out.write("</span>@<br>\n");
      out.write("                    <span id=\"emailAfterAt\">");
      out.print( emailParts[1] );
      out.write("</span>\n");
      out.write("                </td>\n");
      out.write("                <td>");
      out.print( user.getRDate() );
      out.write("</td>\n");
      out.write("            </tr>\n");
      out.write("    ");
  
        }
    }
    
      out.write("\n");
      out.write("        </tbody>\n");
      out.write("    </table>\n");
      out.write("    ");
 } 
      out.write("\n");
      out.write("</section>\n");
      out.write("\n");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "staff_footer.jsp", out, false);
      out.write("\n");
      out.write("</body>\n");
      out.write("</html>\n");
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
