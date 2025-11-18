package org.apache.jsp.customer;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import domain.Order;
import domain.Product;
import domain.UserStaff;
import da.ProductDA;
import da.UserStaffDA;
import da.OrderDA;
import controller.MaintainOrderControl;
import java.util.*;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.time.*;

public final class purchase_005fhistory_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.apache.jasper.runtime.TagHandlerPool _jspx_tagPool_c_forEach_var_items;
  private org.apache.jasper.runtime.TagHandlerPool _jspx_tagPool_c_set_var_value_nobody;
  private org.apache.jasper.runtime.TagHandlerPool _jspx_tagPool_c_choose;
  private org.apache.jasper.runtime.TagHandlerPool _jspx_tagPool_c_if_test;
  private org.apache.jasper.runtime.TagHandlerPool _jspx_tagPool_c_otherwise;
  private org.apache.jasper.runtime.TagHandlerPool _jspx_tagPool_c_when_test;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspInit() {
    _jspx_tagPool_c_forEach_var_items = org.apache.jasper.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
    _jspx_tagPool_c_set_var_value_nobody = org.apache.jasper.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
    _jspx_tagPool_c_choose = org.apache.jasper.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
    _jspx_tagPool_c_if_test = org.apache.jasper.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
    _jspx_tagPool_c_otherwise = org.apache.jasper.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
    _jspx_tagPool_c_when_test = org.apache.jasper.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
  }

  public void _jspDestroy() {
    _jspx_tagPool_c_forEach_var_items.release();
    _jspx_tagPool_c_set_var_value_nobody.release();
    _jspx_tagPool_c_choose.release();
    _jspx_tagPool_c_if_test.release();
    _jspx_tagPool_c_otherwise.release();
    _jspx_tagPool_c_when_test.release();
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
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      controller.MaintainOrderControl orderControl = null;
      synchronized (_jspx_page_context) {
        orderControl = (controller.MaintainOrderControl) _jspx_page_context.getAttribute("orderControl", PageContext.PAGE_SCOPE);
        if (orderControl == null){
          orderControl = new controller.MaintainOrderControl();
          _jspx_page_context.setAttribute("orderControl", orderControl, PageContext.PAGE_SCOPE);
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
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>My Purchase</title>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css\"\">\n");
      out.write("        <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.6.0/jquery.min.js\"></script>\n");
      out.write("        <script src=\"https://code.jquery.com/jquery-3.6.0.min.js\"></script>\n");
      out.write("        <script src=\"https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/js/bootstrap.min.js\"></script>\n");
      out.write("        <link href=\"../css/purchase_history.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "customer_header.jsp", out, false);
      out.write("\n");
      out.write("        <style>\n");
      out.write("            .cust_header{\n");
      out.write("                height: 95px !important;\n");
      out.write("                width: 1455px !important;\n");
      out.write("                margin: 0px !important;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .navMenu{\n");
      out.write("                position: relative;\n");
      out.write("                bottom: 2px;\n");
      out.write("                right: 1.5px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .btn{\n");
      out.write("                position: relative;\n");
      out.write("                bottom: 7px;\n");
      out.write("                right: -3.5px !important;\n");
      out.write("                padding-right: 1px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            #userPic{\n");
      out.write("                width: 69.5px !important;\n");
      out.write("                height: 69.5px !important;\n");
      out.write("                position: relative;\n");
      out.write("                top: -21.5px !important;\n");
      out.write("                right: 0.5px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            #cartCount{\n");
      out.write("                position: relative;\n");
      out.write("                top: -7.5px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .dropdown-content{\n");
      out.write("                margin-top: -14px !important;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .logo img {\n");
      out.write("                vertical-align: unset;\n");
      out.write("            }\n");
      out.write("        </style>\n");
      out.write("        <section class=\"main-content\">\n");
      out.write("            ");

                Cookie[] cookieUser = request.getCookies();
                String userID = null;

                if (cookieUser != null) {
                    for (Cookie cookie : cookieUser) {
                        if ("UserID".equals(cookie.getName())) {
                            userID = cookie.getValue();
                            break;
                        }
                    }
                }

                if (userID != null) {
                    try {
                        // Call the getAllStatusOrder method from MaintainOrderControl
                        orderControl.getAllStatusOrder(request, response, userID);
                    } catch (ServletException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            
      out.write(" \n");
      out.write("            <input type=\"hidden\" name=\"userCookie\" id=\"userCookie\" value=\"");
      out.print( userID);
      out.write("\" />\n");
      out.write("            <section class=\"shopping-history dark\">\n");
      out.write("                <h1>Purchase History</h1>\n");
      out.write("                <div class=\"container-fluid\">      \n");
      out.write("                    <div class=\"col-md-12\">\n");
      out.write("                        <label id=\"startLabel\" for=\"startDate\">Start Date:</label>\n");
      out.write("                        <input type=\"date\" id=\"startDate\" name=\"startDate\">\n");
      out.write("                        <label id=\"startLabel\" for=\"endDate\">End Date:</label>\n");
      out.write("                        <input type=\"date\" id=\"endDate\" name=\"endDate\">\n");
      out.write("                        <button type=\"button\" id=\"searchByDate\" style=\"z-index: 0\">Search</button>\n");
      out.write("                    </div>\n");
      out.write("                    <div class=\"row\">\n");
      out.write("                        <div class=\"history\" id=\"history-modal\">\n");
      out.write("                            <table class=\"table table-shopping-history table-header\" style=\"margin-bottom: 0; table-layout: fixed;\">\n");
      out.write("                                <tr class=\"text-uppercase\">\n");
      out.write("                                    <th scope=\"col\" id=\"allOrder\">All</th>\n");
      out.write("                                    <th scope=\"col\" id=\"Shipping\">To Ship</th>\n");
      out.write("                                    <th scope=\"col\" id=\"Delivery\">To Receive</th>\n");
      out.write("                                    <th scope=\"col\" id=\"Completed\">Completed</th> \n");
      out.write("                                </tr>\n");
      out.write("                            </table>\n");
      out.write("                        </div>\n");
      out.write("                    </div>\n");
      out.write("                    <div class=\"product-row\">\n");
      out.write("                        <div class=\"product\" id=\"product-modal\">\n");
      out.write("                            <table class=\"table table-shopping-history table-product\">   \n");
      out.write("                                <tbody>\n");
      out.write("                                    ");
      //  c:choose
      org.apache.taglibs.standard.tag.common.core.ChooseTag _jspx_th_c_choose_0 = (org.apache.taglibs.standard.tag.common.core.ChooseTag) _jspx_tagPool_c_choose.get(org.apache.taglibs.standard.tag.common.core.ChooseTag.class);
      _jspx_th_c_choose_0.setPageContext(_jspx_page_context);
      _jspx_th_c_choose_0.setParent(null);
      int _jspx_eval_c_choose_0 = _jspx_th_c_choose_0.doStartTag();
      if (_jspx_eval_c_choose_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
        do {
          out.write("\n");
          out.write("                                        ");
          if (_jspx_meth_c_when_0((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_choose_0, _jspx_page_context))
            return;
          out.write("\n");
          out.write("                                        ");
          //  c:otherwise
          org.apache.taglibs.standard.tag.common.core.OtherwiseTag _jspx_th_c_otherwise_0 = (org.apache.taglibs.standard.tag.common.core.OtherwiseTag) _jspx_tagPool_c_otherwise.get(org.apache.taglibs.standard.tag.common.core.OtherwiseTag.class);
          _jspx_th_c_otherwise_0.setPageContext(_jspx_page_context);
          _jspx_th_c_otherwise_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_choose_0);
          int _jspx_eval_c_otherwise_0 = _jspx_th_c_otherwise_0.doStartTag();
          if (_jspx_eval_c_otherwise_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
            do {
              out.write(" \n");
              out.write("                                            ");
              //  c:forEach
              org.apache.taglibs.standard.tag.rt.core.ForEachTag _jspx_th_c_forEach_0 = (org.apache.taglibs.standard.tag.rt.core.ForEachTag) _jspx_tagPool_c_forEach_var_items.get(org.apache.taglibs.standard.tag.rt.core.ForEachTag.class);
              _jspx_th_c_forEach_0.setPageContext(_jspx_page_context);
              _jspx_th_c_forEach_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_otherwise_0);
              _jspx_th_c_forEach_0.setVar("orderDetail");
              _jspx_th_c_forEach_0.setItems((java.lang.Object) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${sessionScope.orderProductSession}", java.lang.Object.class, (PageContext)_jspx_page_context, null));
              int[] _jspx_push_body_count_c_forEach_0 = new int[] { 0 };
              try {
                int _jspx_eval_c_forEach_0 = _jspx_th_c_forEach_0.doStartTag();
                if (_jspx_eval_c_forEach_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
                  do {
                    out.write("\n");
                    out.write("                                                <tr style=\"border-top: 4px solid rgba(0,0,0,.125); border-bottom: 4px solid rgba(0,0,0,.125)\">\n");
                    out.write("                                                    <th scope=\"col\" colspan=\"2\" style=\"text-align: left;\">Payment ID : ");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${orderDetail[1].paymentID}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("</th>\n");
                    out.write("                                                        ");
                    if (_jspx_meth_c_set_0((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_forEach_0, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
                      return;
                    out.write(" \n");
                    out.write("                                                        ");

                                                            LocalDateTime orderDateTime = (LocalDateTime) pageContext.getAttribute("orderDate");
                                                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
                                                            String formattedDate = formatter.format(orderDateTime);
                                                        
                    out.write("\n");
                    out.write("                                                    <th scope=\"col\" colspan=\"2\" style=\"width: 250px;\">Date: ");
                    out.print( formattedDate);
                    out.write("</th>\n");
                    out.write("                                                    <th scope=\"col\" style=\"width: 200px;\">Status : ");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${orderDetail[0].orderStatus}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("</th>\n");
                    out.write("                                                </tr>\n");
                    out.write("                                                <tr style=\"border-top: 4px solid rgba(0,0,0,.125)\">\n");
                    out.write("                                                    <th colspan=\"2\">Product Info</th>\n");
                    out.write("                                                    <th>Price</th>\n");
                    out.write("                                                    <th>Quantity</th>\n");
                    out.write("                                                </tr>\n");
                    out.write("                                                ");
                    if (_jspx_meth_c_forEach_1((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_forEach_0, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
                      return;
                    out.write("\n");
                    out.write("                                                <tr style=\"border-bottom: 3px solid rgba(0,0,0,.125); border-top: 3px solid rgba(0,0,0,.125);\">\n");
                    out.write("                                                    <td>\n");
                    out.write("                                                        <div style=\"margin: 5px 25px 0 0; display: flex; justify-content: right; align-items: center;\">   \n");
                    out.write("                                                            <button data-pay-date=\"");
                    out.print(formattedDate);
                    out.write("\" type=\"button\" name=\"cancelBtn\" id=\"cancelBtn\" class=\"btn-outline-dark-2 btn-block mb-3\" style=\"width: 130px; height: 30px; border-radius: 10px; border: #c96 1px solid; background-color: transparent; color: #c96; cursor: pointer;\" onmouseover=\"this.style.backgroundColor = '#c96'; this.style.color = 'white';\" onmouseout=\"this.style.backgroundColor = 'transparent'; this.style.color = '#c96';\">\n");
                    out.write("                                                                Cancel Order\n");
                    out.write("                                                            </button>\n");
                    out.write("                                                        </div>\n");
                    out.write("                                                    </td>\n");
                    out.write("                                                    <th style=\"text-align: right;\">Total Price</th>\n");
                    out.write("                                                    <td>RM ");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", orderDetail[1].payTotal)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("</td>\n");
                    out.write("                                                    <td colspan=\"2\">\n");
                    out.write("                                                        <div style=\"margin: 5px 25px 0 0; display: flex; justify-content: right; align-items: center;\">   \n");
                    out.write("                                                            <button data-order-id=\"");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${orderDetail[0].orderID}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("\" type=\"button\" name=\"receiptBtn\" id=\"receiptBtn\" class=\"btn-outline-dark-2 btn-block mb-3\" style=\"width: 130px; height: 30px; border-radius: 10px; border: #c96 1px solid; background-color: transparent; color: #c96; cursor: pointer;\" onmouseover=\"this.style.backgroundColor = '#c96'; this.style.color = 'white';\" onmouseout=\"this.style.backgroundColor = 'transparent'; this.style.color = '#c96';\">\n");
                    out.write("                                                                View Receipt\n");
                    out.write("                                                            </button>\n");
                    out.write("                                                        </div>\n");
                    out.write("                                                    </td>\n");
                    out.write("                                                </tr>\n");
                    out.write("                                                <tr style=\"height: 20px; border: white solid 3px;\"></tr>\n");
                    out.write("                                            ");
                    int evalDoAfterBody = _jspx_th_c_forEach_0.doAfterBody();
                    if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
                      break;
                  } while (true);
                }
                if (_jspx_th_c_forEach_0.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
                  return;
                }
              } catch (Throwable _jspx_exception) {
                while (_jspx_push_body_count_c_forEach_0[0]-- > 0)
                  out = _jspx_page_context.popBody();
                _jspx_th_c_forEach_0.doCatch(_jspx_exception);
              } finally {
                _jspx_th_c_forEach_0.doFinally();
                _jspx_tagPool_c_forEach_var_items.reuse(_jspx_th_c_forEach_0);
              }
              out.write("\n");
              out.write("                                        ");
              int evalDoAfterBody = _jspx_th_c_otherwise_0.doAfterBody();
              if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
                break;
            } while (true);
          }
          if (_jspx_th_c_otherwise_0.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
            _jspx_tagPool_c_otherwise.reuse(_jspx_th_c_otherwise_0);
            return;
          }
          _jspx_tagPool_c_otherwise.reuse(_jspx_th_c_otherwise_0);
          out.write("\n");
          out.write("                                    ");
          int evalDoAfterBody = _jspx_th_c_choose_0.doAfterBody();
          if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
            break;
        } while (true);
      }
      if (_jspx_th_c_choose_0.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
        _jspx_tagPool_c_choose.reuse(_jspx_th_c_choose_0);
        return;
      }
      _jspx_tagPool_c_choose.reuse(_jspx_th_c_choose_0);
      out.write("\n");
      out.write("                                </tbody>\n");
      out.write("                            </table>\n");
      out.write("                        </div>\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </section>\n");
      out.write("            <section class=\"modal\" id=\"checkout-modal\" style=\"display: none;\">\n");
      out.write("                <form name=\"submit-user\" id=\"submit-user\" enctype=\"multipart/form-data\">\n");
      out.write("                    <div>                               \n");
      out.write("                        <h3 style=\"text-align: center; margin: 25px 30px 30px auto;\">Cancellation Form <input style=\"float: right;\" type=\"button\" value=\"&times;\" name=\"closebtn\" id=\"closebtn\"/></h3>            \n");
      out.write("                    </div>\n");
      out.write("                    <table>\n");
      out.write("                        <tr style=\"vertical-align: top;\">\n");
      out.write("                            <td>Reason: <span class=\"important\" style=\"color: red;\">*</span></td>\n");
      out.write("                            <td>\n");
      out.write("                                <textarea name=\"reason\" id=\"reason\" required autofocus></textarea>\n");
      out.write("                            </td>\n");
      out.write("                        </tr>\n");
      out.write("                        <tr>\n");
      out.write("                            <td>Account Number for Refund: <span class=\"important\" style=\"color: red;\">*</span></td>\n");
      out.write("                            <td>\n");
      out.write("                                <input style=\"width: 245px;\" type=\"text\" name=\"accNum\" value=\"\" id=\"accNum\" required/>\n");
      out.write("                            </td>\n");
      out.write("                        </tr>\n");
      out.write("                        <tr>\n");
      out.write("                            <td colspan=\"2\" class=\"errMsg\" id=\"categoryErrMsg\"></td>\n");
      out.write("                        </tr>\n");
      out.write("                    </table>\n");
      out.write("                    <div class=\"confirmOutBtn\">\n");
      out.write("                        <input type=\"submit\" value=\"Submit\" name=\"submitUser\" value=\"verifyUser\" id=\"submitUser\" class=\"addNew\" />\n");
      out.write("                    </div>\n");
      out.write("                </form>\n");
      out.write("            </section> \n");
      out.write("        </section>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "customer_footer.jsp", out, false);
      out.write("\n");
      out.write("        <script>\n");
      out.write("            $('#allOrder').addClass('active-tab');\n");
      out.write("\n");
      out.write("            $(document).on('click', '#ratingBtn', function () {\n");
      out.write("                var productID = $(this).data('product-id');\n");
      out.write("                var orderID = $(this).data('order-id');\n");
      out.write("                redirectToRating(productID, orderID);\n");
      out.write("            });\n");
      out.write("\n");
      out.write("            $(document).on('click', '#receiptBtn', function () {\n");
      out.write("                var orderID = $(this).data('order-id');\n");
      out.write("                redirectToReceipt(orderID);\n");
      out.write("            });\n");
      out.write("\n");
      out.write("            function redirectToRating(productID, orderID) {\n");
      out.write("                // Redirect to rating.jsp with orderID and productID as URL parameters\n");
      out.write("                window.location.href = 'customer_rating_add.jsp?pid=' + productID + '&oid=' + orderID;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            function redirectToReceipt(orderID) {\n");
      out.write("                // Redirect to rating.jsp with orderID and paymentID as URL parameters\n");
      out.write("                window.location.href = 'receipt_history.jsp?oid=' + orderID;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            function extractDateComponents(dateString) {\n");
      out.write("                var dateParts = dateString.split(' ')[0].split('-');\n");
      out.write("                console.log(\"date part \" + dateParts);\n");
      out.write("                var day = parseInt(dateParts[0]);\n");
      out.write("                console.log(\"day \" + day);\n");
      out.write("                var month = parseInt(dateParts[1]) - 1; // Month in JavaScript Date object is 0-based\n");
      out.write("                console.log(\"month \" + month);\n");
      out.write("                var year = parseInt(dateParts[2]);\n");
      out.write("                console.log(\"year \" + year);\n");
      out.write("                return new Date(year, month, day); // Create a new Date object with extracted components\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            //check if more than 2 days from the current date\n");
      out.write("            function checkCancellationDate(payDateStr) {\n");
      out.write("                var payDate = extractDateComponents(payDateStr);\n");
      out.write("                console.log(\"PAY DATE \" + payDate);\n");
      out.write("                var currentDate = new Date();\n");
      out.write("                console.log(\"CURRENT \" + currentDate);\n");
      out.write("                var twoDaysLater = new Date(payDate.getFullYear(), payDate.getMonth(), payDate.getDate() + 2);\n");
      out.write("\n");
      out.write("                payDate.setHours(0, 0, 0, 0);\n");
      out.write("                currentDate.setHours(0, 0, 0, 0);\n");
      out.write("                twoDaysLater.setHours(0, 0, 0, 0);\n");
      out.write("\n");
      out.write("                console.log(\"2 days \" + twoDaysLater);\n");
      out.write("                if (currentDate.getTime() === payDate.getTime() || currentDate.getTime() === twoDaysLater.getTime() || currentDate.getTime() < twoDaysLater.getTime()) {\n");
      out.write("                    return true; // Within 2 days\n");
      out.write("                } else {\n");
      out.write("                    return false; // More than 2 days\n");
      out.write("                }\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            $(document).ready(function () {\n");
      out.write("                $('#checkout-modal').hide();\n");
      out.write("\n");
      out.write("                $(document).on('click', '#cancelBtn', function () {\n");
      out.write("                    var payDateStr = $(this).data('pay-date');\n");
      out.write("                    console.log(\"pay date str \" + payDateStr);\n");
      out.write("                    var result = checkCancellationDate(payDateStr);\n");
      out.write("                    console.log(\"check result \" + result);\n");
      out.write("\n");
      out.write("                    if (!checkCancellationDate(payDateStr)) {\n");
      out.write("                        alert('You cannot cancel the order as the cancellation period has expired.');\n");
      out.write("                    } else {\n");
      out.write("                        // Proceed with cancellation logic for the specific product\n");
      out.write("                        $('#checkout-modal').css(\"display\", \"block\");\n");
      out.write("                        $(\"#reason\").text(\"\");\n");
      out.write("                        $(\"#accNum\").val(\"\");\n");
      out.write("                        $('#accErr').text('');\n");
      out.write("                        document.getElementById(\"reason\").focus();\n");
      out.write("                    }\n");
      out.write("                });\n");
      out.write("\n");
      out.write("                $('#closebtn').click(function () {\n");
      out.write("                    $('.modal').css(\"display\", \"none\");\n");
      out.write("                    $(\"#reason\").val(\"\");\n");
      out.write("                    $('#categoryErrMsg').text(\"\");\n");
      out.write("                });\n");
      out.write("\n");
      out.write("                $('#submitUser').click(function (e) {\n");
      out.write("                    e.preventDefault();\n");
      out.write("                    var accNumValue = $('#accNum').val();\n");
      out.write("\n");
      out.write("                    if ($.isNumeric(accNumValue) && accNumValue.length === 10) {\n");
      out.write("                        $('#accErr').text('');\n");
      out.write("                        if (confirm('Are you sure to cancel the order?\\n')) {\n");
      out.write("                            $('#checkout-modal').css(\"display\", \"none\");\n");
      out.write("                            $(\"#reason\").val(\"\");\n");
      out.write("                            $(\"#accNum\").val(\"\");\n");
      out.write("                            $('#categoryErrMsg').text(\"\");\n");
      out.write("                            alert('Your cancellation request will be processed soon.');\n");
      out.write("                        }\n");
      out.write("                    } else {\n");
      out.write("                        alert('Account Number must be numeric and have exactly 10 digits.');\n");
      out.write("                    }\n");
      out.write("                });\n");
      out.write("\n");
      out.write("                var userCookieValue = $('#userCookie').val();\n");
      out.write("                console.log(\"USER COOKIE VALUE \" + userCookieValue);\n");
      out.write("                if (userCookieValue === \"null\") {\n");
      out.write("                    alert('Please login first to view purchase history.');\n");
      out.write("                    window.location.href = 'customer_login.jsp';\n");
      out.write("                } else {\n");
      out.write("                    var formData = {\n");
      out.write("                        userCookie: userCookieValue,\n");
      out.write("                        action: 'getAllOrder'\n");
      out.write("                    };\n");
      out.write("                    $.ajax({\n");
      out.write("                        url: 'maintainOrderControl',\n");
      out.write("                        type: 'POST',\n");
      out.write("                        data: formData,\n");
      out.write("                        success: function (response) {\n");
      out.write("                            if (response.error) {\n");
      out.write("                                alert('Error displaying item');\n");
      out.write("                            } else {\n");
      out.write("                                console.log(response);\n");
      out.write("                            }\n");
      out.write("                        },\n");
      out.write("                        error: function (xhr, status, error) {\n");
      out.write("                            alert('Error retrieving order data');\n");
      out.write("                        }\n");
      out.write("                    });\n");
      out.write("                }\n");
      out.write("\n");
      out.write("                //Click to trigger function to handle headers\n");
      out.write("                $('#allOrder').click(function () {\n");
      out.write("                    handleAllClick();\n");
      out.write("                    $(this).addClass('active-tab');\n");
      out.write("                    $('#Shipping, #Delivery, #Completed').removeClass('active-tab');\n");
      out.write("                    $('#startDate').val(\"\");\n");
      out.write("                    $('#endDate').val(\"\");\n");
      out.write("                });\n");
      out.write("                $('#Shipping').click(function () {\n");
      out.write("                    handleHeaderClick('Shipping');\n");
      out.write("                    $(this).addClass('active-tab');\n");
      out.write("                    $('#allOrder, #Delivery, #Completed').removeClass('active-tab');\n");
      out.write("                    $('#startDate').val(\"\");\n");
      out.write("                    $('#endDate').val(\"\");\n");
      out.write("                });\n");
      out.write("                $('#Delivery').click(function () {\n");
      out.write("                    handleHeaderClick('Delivery');\n");
      out.write("                    $(this).addClass('active-tab');\n");
      out.write("                    $('#allOrder, #Shipping, #Completed').removeClass('active-tab');\n");
      out.write("                    $('#startDate').val(\"\");\n");
      out.write("                    $('#endDate').val(\"\");\n");
      out.write("                });\n");
      out.write("                $('#Completed').click(function () {\n");
      out.write("                    handleHeaderClick('Completed');\n");
      out.write("                    $(this).addClass('active-tab');\n");
      out.write("                    $('#allOrder, #Shipping, #Delivery').removeClass('active-tab');\n");
      out.write("                    $('#startDate').val(\"\");\n");
      out.write("                    $('#endDate').val(\"\");\n");
      out.write("                });\n");
      out.write("\n");
      out.write("                function handleAllClick() {\n");
      out.write("                    var userID = $('#userCookie').val();\n");
      out.write("                    var formData = {\n");
      out.write("                        userCookie: userID,\n");
      out.write("                        action: 'getAll'\n");
      out.write("                    };\n");
      out.write("                    $.ajax({\n");
      out.write("                        url: 'maintainOrderControl',\n");
      out.write("                        type: 'POST',\n");
      out.write("                        data: formData,\n");
      out.write("                        success: function (response) {\n");
      out.write("                            if (response.error) {\n");
      out.write("                                alert('Error displaying items');\n");
      out.write("                            } else {\n");
      out.write("                                $('#product-modal table tbody').html(response);\n");
      out.write("                            }\n");
      out.write("                        },\n");
      out.write("                        error: function (xhr, status, error) {\n");
      out.write("                            alert('Error retrieving order data');\n");
      out.write("                        }\n");
      out.write("                    });\n");
      out.write("                }\n");
      out.write("\n");
      out.write("                function handleHeaderClick(status) {\n");
      out.write("                    var userID = $('#userCookie').val();\n");
      out.write("                    var formData = {\n");
      out.write("                        userCookie: userID,\n");
      out.write("                        status: status,\n");
      out.write("                        action: 'getOrderStatus'\n");
      out.write("                    };\n");
      out.write("                    console.log(formData);\n");
      out.write("                    $.ajax({\n");
      out.write("                        url: 'maintainOrderControl',\n");
      out.write("                        type: 'POST',\n");
      out.write("                        data: formData,\n");
      out.write("                        success: function (response) {\n");
      out.write("                            if (response.error) {\n");
      out.write("                                alert('Error displaying items');\n");
      out.write("                            } else {\n");
      out.write("                                $('#product-modal table tbody').html(response);\n");
      out.write("                            }\n");
      out.write("                        },\n");
      out.write("                        error: function (xhr, status, error) {\n");
      out.write("                            alert('Error retrieving order data');\n");
      out.write("                        }\n");
      out.write("                    });\n");
      out.write("                }\n");
      out.write("                $('#searchByDate').click(function () {\n");
      out.write("                    var startDate = $('#startDate').val();\n");
      out.write("                    var endDate = $('#endDate').val();\n");
      out.write("                    var currentTab = $('.active-tab').attr('id');\n");
      out.write("                    var action = 'getAllOrder'; // Default action\n");
      out.write("\n");
      out.write("                    // Check if start date or end date is selected\n");
      out.write("                    if (startDate !== '' && endDate !== '') {\n");
      out.write("                        if (new Date(endDate) > new Date(startDate)) {\n");
      out.write("\n");
      out.write("                            action = 'filterOrdersByDateAndStatus'; // Both dates are selected\n");
      out.write("\n");
      out.write("                            // Create formData object based on action\n");
      out.write("                            var formData = {\n");
      out.write("                                userCookie: $('#userCookie').val(),\n");
      out.write("                                startDate: startDate,\n");
      out.write("                                endDate: endDate,\n");
      out.write("                                status: currentTab,\n");
      out.write("                                action: action\n");
      out.write("                            };\n");
      out.write("\n");
      out.write("                            $.ajax({\n");
      out.write("                                url: 'maintainOrderControl',\n");
      out.write("                                type: 'POST',\n");
      out.write("                                data: formData,\n");
      out.write("                                success: function (response) {\n");
      out.write("                                    if (response.error) {\n");
      out.write("                                        alert('Error filtering orders');\n");
      out.write("                                    } else {\n");
      out.write("                                        $('#product-modal table tbody').html(response);\n");
      out.write("                                    }\n");
      out.write("                                },\n");
      out.write("                                error: function (xhr, status, error) {\n");
      out.write("                                    alert('Error filtering orders');\n");
      out.write("                                }\n");
      out.write("                            });\n");
      out.write("                        } else {\n");
      out.write("                            alert('End date must be greater than start date.');\n");
      out.write("                            $('#startDate').val('');\n");
      out.write("                            $('#endDate').val('');\n");
      out.write("                        }\n");
      out.write("                    } else {\n");
      out.write("                        alert('Please select both start date and end date');\n");
      out.write("                    }\n");
      out.write("                });\n");
      out.write("            });\n");
      out.write("        </script>\n");
      out.write("         </body>\n");
      out.write("</html>");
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

  private boolean _jspx_meth_c_when_0(javax.servlet.jsp.tagext.JspTag _jspx_th_c_choose_0, PageContext _jspx_page_context)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:when
    org.apache.taglibs.standard.tag.rt.core.WhenTag _jspx_th_c_when_0 = (org.apache.taglibs.standard.tag.rt.core.WhenTag) _jspx_tagPool_c_when_test.get(org.apache.taglibs.standard.tag.rt.core.WhenTag.class);
    _jspx_th_c_when_0.setPageContext(_jspx_page_context);
    _jspx_th_c_when_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_choose_0);
    _jspx_th_c_when_0.setTest(((java.lang.Boolean) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${empty sessionScope.orderProductSession}", boolean.class, (PageContext)_jspx_page_context, null)).booleanValue());
    int _jspx_eval_c_when_0 = _jspx_th_c_when_0.doStartTag();
    if (_jspx_eval_c_when_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                            <tr>\n");
        out.write("                                                <td colspan=\"7\" style=\"text-align: center;\">NO ITEMS IN THE PURCHASE HISTORY</td>\n");
        out.write("                                            </tr>\n");
        out.write("                                        ");
        int evalDoAfterBody = _jspx_th_c_when_0.doAfterBody();
        if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_when_0.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_when_test.reuse(_jspx_th_c_when_0);
      return true;
    }
    _jspx_tagPool_c_when_test.reuse(_jspx_th_c_when_0);
    return false;
  }

  private boolean _jspx_meth_c_set_0(javax.servlet.jsp.tagext.JspTag _jspx_th_c_forEach_0, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:set
    org.apache.taglibs.standard.tag.rt.core.SetTag _jspx_th_c_set_0 = (org.apache.taglibs.standard.tag.rt.core.SetTag) _jspx_tagPool_c_set_var_value_nobody.get(org.apache.taglibs.standard.tag.rt.core.SetTag.class);
    _jspx_th_c_set_0.setPageContext(_jspx_page_context);
    _jspx_th_c_set_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_forEach_0);
    _jspx_th_c_set_0.setVar("orderDate");
    _jspx_th_c_set_0.setValue((java.lang.Object) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${orderDetail[1].payDT}", java.lang.Object.class, (PageContext)_jspx_page_context, null));
    int _jspx_eval_c_set_0 = _jspx_th_c_set_0.doStartTag();
    if (_jspx_th_c_set_0.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_set_var_value_nobody.reuse(_jspx_th_c_set_0);
      return true;
    }
    _jspx_tagPool_c_set_var_value_nobody.reuse(_jspx_th_c_set_0);
    return false;
  }

  private boolean _jspx_meth_c_forEach_1(javax.servlet.jsp.tagext.JspTag _jspx_th_c_forEach_0, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:forEach
    org.apache.taglibs.standard.tag.rt.core.ForEachTag _jspx_th_c_forEach_1 = (org.apache.taglibs.standard.tag.rt.core.ForEachTag) _jspx_tagPool_c_forEach_var_items.get(org.apache.taglibs.standard.tag.rt.core.ForEachTag.class);
    _jspx_th_c_forEach_1.setPageContext(_jspx_page_context);
    _jspx_th_c_forEach_1.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_forEach_0);
    _jspx_th_c_forEach_1.setVar("productDetail");
    _jspx_th_c_forEach_1.setItems((java.lang.Object) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${orderDetail[2]}", java.lang.Object.class, (PageContext)_jspx_page_context, null));
    int[] _jspx_push_body_count_c_forEach_1 = new int[] { 0 };
    try {
      int _jspx_eval_c_forEach_1 = _jspx_th_c_forEach_1.doStartTag();
      if (_jspx_eval_c_forEach_1 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
        do {
          out.write("\n");
          out.write("                                                    <tr>\n");
          out.write("                                                        <td><img src=\"../image/");
          out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${productDetail.picName}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("\" alt=\"Image of ");
          out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${productDetail.productName}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("\" class=\"img-sm\" height=\"250\" weight=\"250\"/></td>\n");
          out.write("                                                        <td style=\"text-align:left;\">");
          out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${productDetail.productName}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("</td>\n");
          out.write("                                                        <td>RM ");
          out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", productDetail.price)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("</td>\n");
          out.write("                                                        <td>");
          out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${productDetail.quantity}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("</td>\n");
          out.write("                                                        <td style=\"width: 50px; text-align: center;\">\n");
          out.write("                                                            ");
          if (_jspx_meth_c_if_0((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_forEach_1, _jspx_page_context, _jspx_push_body_count_c_forEach_1))
            return true;
          out.write("\n");
          out.write("                                                        </td>\n");
          out.write("                                                    </tr>\n");
          out.write("                                                ");
          int evalDoAfterBody = _jspx_th_c_forEach_1.doAfterBody();
          if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
            break;
        } while (true);
      }
      if (_jspx_th_c_forEach_1.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
        return true;
      }
    } catch (Throwable _jspx_exception) {
      while (_jspx_push_body_count_c_forEach_1[0]-- > 0)
        out = _jspx_page_context.popBody();
      _jspx_th_c_forEach_1.doCatch(_jspx_exception);
    } finally {
      _jspx_th_c_forEach_1.doFinally();
      _jspx_tagPool_c_forEach_var_items.reuse(_jspx_th_c_forEach_1);
    }
    return false;
  }

  private boolean _jspx_meth_c_if_0(javax.servlet.jsp.tagext.JspTag _jspx_th_c_forEach_1, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_1)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:if
    org.apache.taglibs.standard.tag.rt.core.IfTag _jspx_th_c_if_0 = (org.apache.taglibs.standard.tag.rt.core.IfTag) _jspx_tagPool_c_if_test.get(org.apache.taglibs.standard.tag.rt.core.IfTag.class);
    _jspx_th_c_if_0.setPageContext(_jspx_page_context);
    _jspx_th_c_if_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_forEach_1);
    _jspx_th_c_if_0.setTest(((java.lang.Boolean) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${orderDetail[0].orderStatus eq 'Completed' and not rating.validRating(orderDetail[0].orderID, productDetail.productID)}", boolean.class, (PageContext)_jspx_page_context, null)).booleanValue());
    int _jspx_eval_c_if_0 = _jspx_th_c_if_0.doStartTag();
    if (_jspx_eval_c_if_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                                                <div style=\"margin: auto; display: flex; justify-content: center; align-items: center;\">   \n");
        out.write("                                                                    <button data-product-id=\"");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${productDetail.productID}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("\" data-order-id=\"");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${orderDetail[0].orderID}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("\" \n");
        out.write("                                                                            type=\"button\" name=\"ratingBtn\" id=\"ratingBtn\" \n");
        out.write("                                                                            class=\"btn-outline-dark-2 btn-block mb-3\" \n");
        out.write("                                                                            style=\"width: 130px; height: 30px; border-radius: 10px; border: #c96 1px solid;\n");
        out.write("                                                                            background-color: transparent; color: #c96; cursor: pointer;\" \n");
        out.write("                                                                            onmouseover=\"this.style.backgroundColor = '#c96'; this.style.color = 'white';\" \n");
        out.write("                                                                            onmouseout=\"this.style.backgroundColor = 'transparent'; this.style.color = '#c96';\">\n");
        out.write("                                                                        Rate\n");
        out.write("                                                                    </button>\n");
        out.write("                                                                </div>\n");
        out.write("                                                            ");
        int evalDoAfterBody = _jspx_th_c_if_0.doAfterBody();
        if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_if_0.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_if_test.reuse(_jspx_th_c_if_0);
      return true;
    }
    _jspx_tagPool_c_if_test.reuse(_jspx_th_c_if_0);
    return false;
  }
}
