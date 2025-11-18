package org.apache.jsp.staff;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import domain.Product;
import domain.Rating;
import domain.UserStaff;
import domain.PicRating;
import domain.Pic;
import controller.MaintainRatingControl;

public final class staff_005frating_005freply_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      			"reply_error.jsp", true, 8192, true);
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
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Rating</title>\n");
      out.write("        <link href=\"../css/staff_rating_reply.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <link href=\"../css/staff_form.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <link href=\"../css/error_page.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <link rel=\"stylesheet\" href=\"//cdnjs.cloudflare.com/ajax/libs/font-awesome/5.13.0/css/all.min.css\">\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css\" />\n");
      out.write("        <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js\"></script>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "staff_header.jsp", out, false);
      out.write("\n");
      out.write("        <section class=\"main-content\">\n");
      out.write("            ");

                if (request.getParameter("id") != null) {
                    String id = request.getParameter("id");
                    Rating record = rating.getRecordBasedRatingID(id);
                    UserStaff mem = user.selectRecord(record.getUserID().getUserID());
                    Product prod = categoryList.getProductRecord(record.getProductID().getProductID());
                    PicRating[] picRating = rating.getPicRating(id);
                    String picName = "";
                    for (Pic pic : prod.getPicList()) {
                        if (pic.getMainImg()) {
                            picName = pic.getPicName();
                        }
                    }
            
      out.write("\n");
      out.write("            <h1>Rating</h1>\n");
      out.write("            <table class=\"reply\">\n");
      out.write("                <tr>\n");
      out.write("                    <td class=\"firstRow\">Rating ID</td>\n");
      out.write("                    <td class=\"secondRow\">:</td>\n");
      out.write("                    <td style=\"width:300px;\">");
      out.print(id);
      out.write("</td>\n");
      out.write("                    <td>Date and Time</td>\n");
      out.write("                    <td class=\"secondRow\">:</td>\n");
      out.write("                    <td>");
      out.print(record.getDateTimeformat());
      out.write("</td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td>Username</td>\n");
      out.write("                    <td class=\"secondRow\">:</td>\n");
      out.write("                    <td>\n");
      out.write("                        <img src=\"../image/");
      out.print( mem.getPictureName() != null ? mem.getPictureName() : "defaultProfile.png" );
      out.write("\" class=\"userImg\" alt=\"user\" width=\"50px\" height=\"50px\"/>\n");
      out.write("                    </td>\n");
      out.write("                    <td>Order ID</td>\n");
      out.write("                    <td class=\"secondRow\">:</td>\n");
      out.write("                    <td  colspan=\"4\">");
      out.print(record.getOrder().getOrderID());
      out.write("</td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td colspan=\"2\"></td>\n");
      out.write("                    <td  colspan=\"4\">\n");
      out.write("                        ");
      out.print(mem.getUserID());
      out.write(" - ");
      out.print(mem.getUsername());
      out.write("\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td>Star Rate</td>\n");
      out.write("                    <td class=\"secondRow\">:</td>\n");
      out.write("                    <td colspan=\"4\">\n");
      out.write("                        ");

                            int emptyStar = 5 - record.getRate();
                            for (int i = 0; i < record.getRate(); i++) {
                        
      out.write("\n");
      out.write("                        <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"20\" height=\"20\" fill=\"currentColor\" class=\"bi bi-star-fill\" viewBox=\"0 0 16 16\" style=\"color:yellow;\">\n");
      out.write("                        <path d=\"M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z\"/>\n");
      out.write("                        </svg>\n");
      out.write("                        ");
}
                            for (int j = 0; j < emptyStar; j++) { 
      out.write("\n");
      out.write("                        <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"20\" height=\"20\" fill=\"currentColor\" class=\"star\" viewBox=\"0 0 16 16\" style=\"color:yellow;\">\n");
      out.write("                        <path d=\"M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z\"/>\n");
      out.write("                        </svg>\n");
      out.write("                        ");
}
      out.write("\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td>Product Detail</td>\n");
      out.write("                    <td class=\"secondRow\">:</td>\n");
      out.write("                    <td  colspan=\"4\">\n");
      out.write("                        <img src=\"../image/");
      out.print( picName);
      out.write("\" class=\"prodImg\" alt=\"\" width=\"20%\">\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td colspan=\"2\"></td>\n");
      out.write("                    <td  colspan=\"4\">\n");
      out.write("                        ");
      out.print(prod.getProductID());
      out.write(" - ");
      out.print(prod.getProductName());
      out.write("\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td>Comment</td>\n");
      out.write("                    <td class=\"secondRow\">:</td>\n");
      out.write("                    <td colspan=\"4\">");
      out.print(record.getContent());
      out.write("</td>\n");
      out.write("                </tr>\n");
      out.write("                ");
if (record.getReply() != null && !record.getReply().equals("")) {
      out.write("\n");
      out.write("                <tr>\n");
      out.write("                    <td>Reply</td>\n");
      out.write("                    <td class=\"secondRow\">:</td>\n");
      out.write("                    <td>");
      out.print(record.getReply());
      out.write("</td>\n");
      out.write("                </tr>\n");
      out.write("                ");
}
      out.write("\n");
      out.write("                ");
if (picRating.length > 0) {
      out.write("\n");
      out.write("                <tr>\n");
      out.write("                    <td>Rating Image(s)</td>\n");
      out.write("                    <td class=\"secondRow\">:</td>\n");
      out.write("                    <td colspan=\"4\">\n");
      out.write("                        ");
 // Assuming picRating is an array of integers representing image IDs or URLs
                            for (int i = 0; i < picRating.length; i++) {
                        
      out.write("\n");
      out.write("                        <img src=\"../image/");
      out.print( picRating[i].getPicName());
      out.write("\" alt=\"Rating Image ");
      out.print( i + 1);
      out.write("\" width=\"20%\">\n");
      out.write("                        ");
 }
      out.write("\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("                ");
}
      out.write("\n");
      out.write("                <tr>\n");
      out.write("                    <td colspan=\"6\">\n");
      out.write("                        <div style=\"float:right;\" class=\"btns\">\n");
      out.write("                            <input type=\"hidden\" name=\"reply\" value=\"\"/>\n");
      out.write("                            <button type=\"button\" id=\"replyBtn\" class=\"addNew\">\n");
      out.write("                                <i class=\"fa-solid fa-pen-to-square\"></i>\n");
      out.write("                                Reply\n");
      out.write("                            </button>\n");
      out.write("                            ");
if (record.getReply() != null && !record.getReply().equals("")) {
      out.write("\n");
      out.write("                            <button type=\"button\" id=\"del\" class=\"cancelAdd\">\n");
      out.write("                                <i class=\"fa-solid fa-trash-can\"></i>\n");
      out.write("                                Delete\n");
      out.write("                            </button>\n");
      out.write("                            ");
}
      out.write("\n");
      out.write("                            <button type=\"button\" id=\"exit\" class=\"addNew\">\n");
      out.write("                                <i class=\"fa-solid fa-right-from-bracket\"></i>\n");
      out.write("                                Exit\n");
      out.write("                            </button>\n");
      out.write("                        </div>\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("            </table>\n");
      out.write("            <section class=\"modalreply\" id=\"modalReply\">\n");
      out.write("                <form id=\"replyForm\" method=\"post\" action=\"MaintainRatingControl\" class=\"replyForm\">\n");
      out.write("                    <h1>Reply</h1>\n");
      out.write("                    <input type=\"button\" value=\"&times;\" name=\"closebtn\" id=\"closebtn\"/>\n");
      out.write("                    <table>\n");
      out.write("                        <tr>\n");
      out.write("                            <td>Comment</td>\n");
      out.write("                            <td>:</td>\n");
      out.write("                            <td>");
      out.print(record.getContent());
      out.write("</td>\n");
      out.write("                        </tr>\n");
      out.write("                        <tr>\n");
      out.write("                            <td>Reply</td>\n");
      out.write("                            <td>:</td>\n");
      out.write("                            <td><textarea name=\"reply\" id=\"reply\" rows=\"4\" cols=\"50\">");
      out.print( record.getReply() != null ? record.getReply() : "");
      out.write("</textarea></td>\n");
      out.write("                        </tr>\n");
      out.write("                        <tr>\n");
      out.write("                            <td colspan=\"3\">\n");
      out.write("                                <input type=\"hidden\" name=\"ratingid\" value=\"");
      out.print(id);
      out.write("\" id=\"id\"/>\n");
      out.write("                                <input type=\"hidden\" name=\"actions\" value=\"updateReply\" />\n");
      out.write("                                <input type=\"button\" value=\"Cancel\" class=\"cancelAdd\" id=\"reset\" style=\"float:right;\">\n");
      out.write("                                <input type=\"submit\" value=\"Confirm\" class=\"addNew\"style=\"float:right;\"/>\n");
      out.write("                            </td>\n");
      out.write("                        </tr>\n");
      out.write("                    </table>\n");
      out.write("                </form>\n");
      out.write("            </section>\n");
      out.write("            ");
} else {
      out.write("\n");
      out.write("            <h1>Rating</h1>\n");
      out.write("            <section class=\"modal\">\n");
      out.write("                <div class=\"modal-content\">\n");
      out.write("                    <h1>Error</h1>\n");
      out.write("                    <p>No record for this record</p>\n");
      out.write("                    <button type=\"button\" name=\"close\" class=\"close-btn\" onclick=\"window.location.href = 'staff_rating.jsp'\">\n");
      out.write("                        Close\n");
      out.write("                    </button>\n");
      out.write("                </div>\n");
      out.write("            </section>\n");
      out.write("            ");
}
      out.write("\n");
      out.write("        </section>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "staff_footer.jsp", out, false);
      out.write("\n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("\n");
      out.write("<script>\n");
      out.write("    $(document).ready(function () {\n");
      out.write("\n");
      out.write("        // Click event for opening reply modal\n");
      out.write("        $(\"#replyBtn\").click(function (event) {\n");
      out.write("            event.preventDefault();\n");
      out.write("            $('#modalReply').css(\"display\", \"block\");\n");
      out.write("            $('body').css(\"background-color\", \"#999999\");\n");
      out.write("            $('#modalReply').css(\"background-color\", \"white\");\n");
      out.write("        });\n");
      out.write("\n");
      out.write("        // Click event for deleting reply\n");
      out.write("        $(\"#del\").click(function (event) {\n");
      out.write("            event.preventDefault();\n");
      out.write("            console.log(\"Delete is called\");\n");
      out.write("            var id = $(\"#id\").val();\n");
      out.write("            if (confirm('Are you sure to delete reply?')) {\n");
      out.write("                $.ajax({\n");
      out.write("                    url: '../customer/MaintainRatingControl',\n");
      out.write("                    type: 'POST',\n");
      out.write("                    data: {actions: \"del\", ratingid: id},\n");
      out.write("                    success: function (data) {\n");
      out.write("                        if (data.trim() === \"success\") {\n");
      out.write("                            alert(\"Reply deleted successfully!\");\n");
      out.write("                            // Redirect to staff_rating_reply.jsp with the same parameter 'id'\n");
      out.write("                            window.location = 'staff_rating_reply.jsp?id=' + encodeURIComponent(id);\n");
      out.write("                        } else {\n");
      out.write("                            alert(\"Unable to delete rating: \" + data);\n");
      out.write("                        }\n");
      out.write("                    },\n");
      out.write("                    error: function (xhr, status, error) {\n");
      out.write("                        console.error('Error:', error);\n");
      out.write("                        alert(\"Unable to delete rating: \" + error);\n");
      out.write("                    }\n");
      out.write("                });\n");
      out.write("            } else {\n");
      out.write("                return false;\n");
      out.write("            }\n");
      out.write("        });\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("        // Submit event for replying\n");
      out.write("        $('.replyForm').submit(function (event) {\n");
      out.write("            event.preventDefault();\n");
      out.write("            console.log(\"Submit is called\");\n");
      out.write("            var formData = $(this).serialize(); // Serialize the form data\n");
      out.write("\n");
      out.write("            $.ajax({\n");
      out.write("                url: '../customer/MaintainRatingControl',\n");
      out.write("                type: 'POST',\n");
      out.write("                data: formData,\n");
      out.write("                success: function (data) {\n");
      out.write("                    if (data.trim() === \"success\") {\n");
      out.write("                        alert(\"Reply updated successfully!\");\n");
      out.write("                        window.location = 'staff_rating_reply.jsp?id=");
      out.print(request.getParameter("id"));
      out.write("';\n");
      out.write("                    } else {\n");
      out.write("                        alert(\"Unable to update rating: \" + data);\n");
      out.write("                    }\n");
      out.write("                },\n");
      out.write("                error: function (xhr, status, error) {\n");
      out.write("                    console.error('Error:', error);\n");
      out.write("                    alert(\"Unable to update rating: \" + error);\n");
      out.write("                }\n");
      out.write("            });\n");
      out.write("        });\n");
      out.write("\n");
      out.write("        // Click event for cancelling reply\n");
      out.write("        $('#reset').click(function (event) {\n");
      out.write("            event.preventDefault();\n");
      out.write("            if (confirm('Are you sure to cancel reply?\\nIf yes, the information filled in will not be stored.')) {\n");
      out.write("                window.location = 'staff_rating_reply.jsp?id=");
      out.print(request.getParameter("id"));
      out.write("';\n");
      out.write("            }\n");
      out.write("        });\n");
      out.write("\n");
      out.write("        // Click event for closing modal\n");
      out.write("        $('#closebtn').click(function (event) {\n");
      out.write("            event.preventDefault();\n");
      out.write("            window.location = 'staff_rating_reply.jsp?id=");
      out.print(request.getParameter("id"));
      out.write("';\n");
      out.write("        });\n");
      out.write("\n");
      out.write("        // Click event for exiting rating page\n");
      out.write("        $('#exit').click(function (event) {\n");
      out.write("            event.preventDefault();\n");
      out.write("            window.location = 'staff_rating.jsp';\n");
      out.write("        });\n");
      out.write("    });\n");
      out.write("\n");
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
