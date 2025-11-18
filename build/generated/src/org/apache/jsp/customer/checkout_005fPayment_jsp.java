package org.apache.jsp.customer;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import domain.Cart;
import domain.Product;
import domain.UserStaff;
import da.ProductDA;
import da.UserStaffDA;
import controller.MaintainCartControl;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.*;

public final class checkout_005fPayment_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      domain.UserStaff userDet = null;
      synchronized (_jspx_page_context) {
        userDet = (domain.UserStaff) _jspx_page_context.getAttribute("userDet", PageContext.PAGE_SCOPE);
        if (userDet == null){
          userDet = new domain.UserStaff();
          _jspx_page_context.setAttribute("userDet", userDet, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      controller.MaintainUserStaffControl userControl = null;
      synchronized (_jspx_page_context) {
        userControl = (controller.MaintainUserStaffControl) _jspx_page_context.getAttribute("userControl", PageContext.PAGE_SCOPE);
        if (userControl == null){
          userControl = new controller.MaintainUserStaffControl();
          _jspx_page_context.setAttribute("userControl", userControl, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      controller.MaintainProductControl prodControl = null;
      synchronized (_jspx_page_context) {
        prodControl = (controller.MaintainProductControl) _jspx_page_context.getAttribute("prodControl", PageContext.PAGE_SCOPE);
        if (prodControl == null){
          prodControl = new controller.MaintainProductControl();
          _jspx_page_context.setAttribute("prodControl", prodControl, PageContext.PAGE_SCOPE);
        }
      }
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>Checkout</title>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n");
      out.write("        <link href=\"../css/checkout_Payment.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/MaterialDesign-Webfont/5.3.45/css/materialdesignicons.css\" integrity=\"sha256-NAxhqDvtY0l4xn+YVa6WjAcmd94NNfttjNsDmNatFVc=\" crossorigin=\"anonymous\" />\n");
      out.write("        <link href=\"https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css\" rel=\"stylesheet\">\n");
      out.write("        <script src=\"https://code.jquery.com/jquery-3.6.0.min.js\"></script>\n");
      out.write("        <script src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.2.0/dist/js/bootstrap.bundle.min.js\"></script>\n");
      out.write("        <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css\" rel=\"stylesheet\" integrity=\"sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65\" crossorigin=\"anonymous\">\n");
      out.write("        <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js\"></script>\n");
      out.write("        <script src=\"https://cdnjs.cloudflare.com/ajax/libs/jquery-validate/1.19.3/jquery.validate.min.js\"></script>\n");
      out.write("        <script src=\"../js/checkout_Payment.js\" type=\"text/javascript\"></script>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "customer_header.jsp", out, false);
      out.write("\n");
      out.write("        <style>\n");
      out.write("            .cust_header{\n");
      out.write("                height: 98px !important;\n");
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
                String username = null;
                String address = null;
                String state = null;
                String city = null;
                String email = null;
                String number = null;

                if (cookieUser != null) {
                    for (Cookie cookie : cookieUser) {
                        if ("UserID".equals(cookie.getName())) {
                            userID = cookie.getValue();
                            break;
                        }
                    }
                }

                if (userID != null) {
                    userDet = userControl.selectRecord(userID);
                    username = userDet.getUsername();
                    address = userDet.getAddress();
                    state = userDet.getState();
                    city = userDet.getCity();
                    email = userDet.getEmail();
                    long phone = userDet.getContactNumber();
                    number = String.valueOf(phone);
                }
            
      out.write("\n");
      out.write("            <h1 style=\"margin-bottom: 30px;\">Payment</h1>\n");
      out.write("            <div class=\"container\" style=\"width: 1250px;\">\n");
      out.write("                <div class=\"row\">\n");
      out.write("                    <div class=\"col-xl-8\">\n");
      out.write("                        <div class=\"card\">\n");
      out.write("                            <div class=\"card-body\">\n");
      out.write("                                <ol class=\"activity-checkout mb-0 px-4 mt-3\">\n");
      out.write("                                    <li class=\"checkout-item\">\n");
      out.write("                                        <div class=\"avatar checkout-icon p-1\">\n");
      out.write("                                            <div class=\"avatar-title rounded-circle bg-primary\">\n");
      out.write("                                                <i class=\"bx bxs-receipt text-white font-size-14\"></i>\n");
      out.write("                                            </div>\n");
      out.write("                                        </div>\n");
      out.write("                                        <div class=\"feed-item-list\">\n");
      out.write("                                            <div>\n");
      out.write("                                                <h5 class=\"font-size-16 mb-1\">Billing Info</h5>\n");
      out.write("                                                <div class=\"mb-3\">\n");
      out.write("                                                    <form id=\"billing-info-form\" onsubmit=\"saveBillingInfo(event)\">\n");
      out.write("                                                        <div>\n");
      out.write("                                                            <div class=\"row\">\n");
      out.write("                                                                <div class=\"col\">\n");
      out.write("                                                                    <div class=\"mb-3\">\n");
      out.write("                                                                        <label class=\"form-label\" for=\"billing-name\">Name<span class=\"required\">*</span></label>\n");
      out.write("                                                                        <input type=\"hidden\" id=\"billing-userID\" value=\"");
      out.print( userID);
      out.write("\" />\n");
      out.write("                                                                        <input type=\"text\" class=\"form-control\" id=\"billing-name\" placeholder=\"Enter Name\" value=\"");
      out.print( username);
      out.write("\" disabled>\n");
      out.write("                                                                    </div>\n");
      out.write("                                                                </div>\n");
      out.write("                                                                <div class=\"col\">\n");
      out.write("                                                                    <div class=\"mb-3\">\n");
      out.write("                                                                        <label class=\"form-label\" for=\"billing-phone\">Phone<span class=\"required\">*</span></label>\n");
      out.write("                                                                        <input type=\"text\" class=\"form-control\" id=\"billing-phone\" placeholder=\"xxx-xxx xxxx\" value=\"");
      out.print( number);
      out.write("\" disabled>\n");
      out.write("                                                                    </div>\n");
      out.write("                                                                </div>\n");
      out.write("                                                            </div>\n");
      out.write("                                                            <div class=\"col-lg-4\" style=\"width: auto;\">\n");
      out.write("                                                                <div class=\"mb-3\">\n");
      out.write("                                                                    <label class=\"form-label\" for=\"billing-email-address\">Email Address</label>\n");
      out.write("                                                                    <input type=\"email\" class=\"form-control\" id=\"billing-email\" placeholder=\"xxxxxx@xxxxx.xxx\" value=\"");
      out.print( email);
      out.write("\" disabled>\n");
      out.write("                                                                </div>\n");
      out.write("                                                            </div>\n");
      out.write("                                                            <div class=\"mb-3\">\n");
      out.write("                                                                <label class=\"form-label\" for=\"billing-address\">Address<span class=\"required\">*</span></label>\n");
      out.write("                                                                <textarea class=\"form-control\" name=\"billing-form\" id=\"billing-address\" rows=\"3\" placeholder=\"Enter Address\" autofocus>");
      out.print( address);
      out.write("</textarea>\n");
      out.write("                                                            </div>\n");
      out.write("                                                            <span id=\"address-error\" style=\"color: red;\"></span>\n");
      out.write("                                                            <div class=\"row\">\n");
      out.write("                                                                <div class=\"col\">\n");
      out.write("                                                                    <div class=\"mb-4 mb-lg-0\">\n");
      out.write("                                                                        <label class=\"form-label\" for=\"billing-city\">City<span class=\"required\">*</span></label>\n");
      out.write("                                                                        <input type=\"text\" class=\"form-control\" name=\"billing-form\" id=\"billing-city\" placeholder=\"Enter City\" value=\"");
      out.print( city);
      out.write("\">\n");
      out.write("                                                                    </div>\n");
      out.write("                                                                    <span id=\"city-error\" style=\"color: red;\"></span>\n");
      out.write("                                                                </div>\n");
      out.write("                                                                <div class=\"col\">\n");
      out.write("                                                                    <div class=\"mb-4 mb-lg-0\">\n");
      out.write("                                                                        <label class=\"form-label\" for=\"billing-state\">State<span class=\"required\">*</span></label>\n");
      out.write("                                                                        <input type=\"text\" class=\"form-control\" name=\"billing-form\" id=\"billing-state\" placeholder=\"Enter State\" value=\"");
      out.print( state);
      out.write("\" >\n");
      out.write("                                                                    </div>\n");
      out.write("                                                                    <span id=\"state-error\" style=\"color: red;\"></span>\n");
      out.write("                                                                </div>\n");
      out.write("                                                            </div>\n");
      out.write("                                                        </div>\n");
      out.write("                                                        <div class=\"btnDiv\">\n");
      out.write("                                                            <input type=\"submit\" class=\"saveBtn\" value=\"Save\"/>\n");
      out.write("                                                        </div>\n");
      out.write("                                                    </form>\n");
      out.write("                                                </div>\n");
      out.write("                                            </div>\n");
      out.write("                                        </div>\n");
      out.write("                                    </li>\n");
      out.write("                                    <li class=\"checkout-item\">\n");
      out.write("                                        <div class=\"avatar checkout-icon p-1\">\n");
      out.write("                                            <div class=\"avatar-title rounded-circle bg-primary\">\n");
      out.write("                                                <i class=\"bx bxs-truck text-white font-size-14\"></i>\n");
      out.write("                                            </div>\n");
      out.write("                                        </div>\n");
      out.write("                                        <div class=\"feed-item-list\">\n");
      out.write("                                            <div>\n");
      out.write("                                                <h5 class=\"font-size-16 mb-1\">Summary of Shipping Info</h5>\n");
      out.write("                                                <div class=\"mb-3\">\n");
      out.write("                                                    <div class=\"row\">\n");
      out.write("                                                        <div class=\"col-sm-12\">\n");
      out.write("                                                            <div data-bs-toggle=\"collapse\">\n");
      out.write("                                                                <label class=\"card-radio-label mb-0\">\n");
      out.write("                                                                    <input type=\"radio\" name=\"address\" id=\"info-address1\" class=\"card-radio-input\" checked>\n");
      out.write("                                                                    <div class=\"card-radio text-truncate p-3\">\n");
      out.write("                                                                        <span class=\"fs-14 mb-4 d-block\">Address 1</span>\n");
      out.write("                                                                        <span class=\"fs-14 mb-2 d-block\" id=\"sum-name\">");
      out.print( username);
      out.write("</span>\n");
      out.write("                                                                        <span class=\"text-muted fw-normal text-wrap mb-1 d-block\" id=\"sum-fullAddress\">Address: ");
      out.print( address);
      out.write(',');
      out.write(' ');
      out.print( city);
      out.write(',');
      out.write(' ');
      out.print( state);
      out.write("</span>\n");
      out.write("                                                                        <span class=\"text-muted fw-normal d-block\" id=\"sum-number\">Phone: ");
      out.print( number);
      out.write("</span>\n");
      out.write("                                                                    </div>\n");
      out.write("                                                                </label>\n");
      out.write("                                                            </div>\n");
      out.write("                                                        </div>\n");
      out.write("                                                    </div>\n");
      out.write("                                                </div>\n");
      out.write("                                                <div class=\"row\">\n");
      out.write("                                                    <div class=\"col-sm-5\">\n");
      out.write("                                                        <select id=\"state\" name=\"state\">\n");
      out.write("                                                            <option selected>Select Shipping Types :</option>\n");
      out.write("                                                            <option value=\"Standard\">Standard Shipping</option>\n");
      out.write("                                                            <option value=\"Express\">Express Shipping</option>\n");
      out.write("                                                        </select>\n");
      out.write("                                                    </div>\n");
      out.write("                                                    <div class=\"col-sm-3\">\n");
      out.write("                                                        <input type=\"text\" class=\"form-control\" id=\"shipFee\" value=\"RM 0.00\" readonly>\n");
      out.write("                                                    </div>\n");
      out.write("                                                </div>\n");
      out.write("                                                <div class=\"row\">\n");
      out.write("                                                    <span id=\"status-error\" class=\"error-message\" style=\"color: red;\"></span>\n");
      out.write("                                                </div>\n");
      out.write("                                            </div>\n");
      out.write("                                        </div>\n");
      out.write("                                    </li>\n");
      out.write("                                    <li class=\"checkout-item\">\n");
      out.write("                                        <div class=\"avatar checkout-icon p-1\">\n");
      out.write("                                            <div class=\"avatar-title rounded-circle bg-primary\">\n");
      out.write("                                                <i class=\"bx bxs-wallet-alt text-white font-size-14\"></i>\n");
      out.write("                                            </div>\n");
      out.write("                                        </div>\n");
      out.write("                                        <div class=\"feed-item-list\">\n");
      out.write("                                            <div>\n");
      out.write("                                                <h5 class=\"font-size-16 mb-1\">Payment Info</h5>\n");
      out.write("                                            </div>\n");
      out.write("                                            <div>\n");
      out.write("                                                <p class=\"font-size-14 mb-3\">Payment method :</p>\n");
      out.write("                                                <div class=\"row\">\n");
      out.write("                                                    <div class=\"col-lg-3 col-sm-6\">\n");
      out.write("                                                        <div name=\"payOption\" id=\"cardOption\" onclick=\"showPaymentInfo('creditCardInfo', this)\">\n");
      out.write("                                                            <label class=\"card-radio-label\">\n");
      out.write("                                                                <input type=\"radio\" name=\"pay-method\" id=\"pay-card\" class=\"card-radio-input\">\n");
      out.write("                                                                <span class=\"card-radio py-3 text-center text-truncate\" id=\"paymentMethod\">\n");
      out.write("                                                                    <i class=\"bx bx-credit-card d-block h2 mb-3\"></i>\n");
      out.write("                                                                    Card\n");
      out.write("                                                                    <input type=\"hidden\" name=\"paymentType\" value=\"Card\"/>\n");
      out.write("                                                                </span>\n");
      out.write("                                                            </label>\n");
      out.write("                                                        </div>\n");
      out.write("                                                    </div>\n");
      out.write("                                                    <div class=\"col-lg-3 col-sm-6\">\n");
      out.write("                                                        <div name=\"payOption\" id=\"walletOption\" onclick=\"showPaymentInfo('ewalletInfo', this)\">\n");
      out.write("                                                            <label class=\"card-radio-label\">\n");
      out.write("                                                                <input type=\"radio\" name=\"pay-method\" id=\"pay-wallet\" class=\"card-radio-input\">\n");
      out.write("                                                                <span class=\"card-radio py-3 text-center text-truncate\" id=\"paymentMethod\">\n");
      out.write("                                                                    <i class=\"bx bxl-paypal d-block h2 mb-3\"></i>\n");
      out.write("                                                                    E-wallet\n");
      out.write("                                                                    <input type=\"hidden\" name=\"paymentType\" value=\"Ewallet\"/>\n");
      out.write("                                                                </span>\n");
      out.write("                                                            </label>\n");
      out.write("                                                        </div>\n");
      out.write("                                                    </div>\n");
      out.write("                                                    <div class=\"col-lg-3 col-sm-6\">\n");
      out.write("                                                        <div name=\"payOption\" id=\"bankOption\" onclick=\"showPaymentInfo('bankInfo', this)\">\n");
      out.write("                                                            <label class=\"card-radio-label\">\n");
      out.write("                                                                <input type=\"radio\" name=\"pay-method\" id=\"pay-bank\" class=\"card-radio-input\">\n");
      out.write("                                                                <span class=\"card-radio py-3 text-center text-truncate\" id=\"paymentMethod\">\n");
      out.write("                                                                    <i class=\"bx bx-money d-block h2 mb-3\"></i>\n");
      out.write("                                                                    <span>Banking</span>\n");
      out.write("                                                                    <input type=\"hidden\" name=\"paymentType\" value=\"Bank\"/>\n");
      out.write("                                                                </span>\n");
      out.write("                                                            </label>\n");
      out.write("                                                        </div>\n");
      out.write("                                                    </div>\n");
      out.write("                                                    <!-- Payment info sections based on selection -->\n");
      out.write("                                                    <div class=\"col-lg-12 mb-3\">\n");
      out.write("                                                        <div class=\"card-radio\" id=\"creditCardInfo\" style=\"margin-top: 20px;\">\n");
      out.write("                                                            <p class=\"font-size-16 mb-1\" style=\"margin-left: 20px; margin-top: 10px;\">Select Types of Card</p>\n");
      out.write("                                                            <!-- Credit Card input fields here -->\n");
      out.write("                                                            <input type=\"radio\" id=\"visa\" style=\"margin-left: 20px;\" onclick=\"showCardInfo('visa-card')\">\n");
      out.write("                                                            <label for=\"visa\" style=\"margin: 0 10px 0 10px;\">Visa</label>\n");
      out.write("                                                            <input type=\"radio\" id=\"master\" onclick=\"showCardInfo('master-card')\">\n");
      out.write("                                                            <label for=\"master\" style=\"margin: 0 10px 0 10px;\">MasterCard</label>\n");
      out.write("\n");
      out.write("                                                            <div class=\"card-radio py-3\" id=\"visa-card\" style=\"margin: 20px 10px 10px 10px;\">\n");
      out.write("                                                                <div class=\"col-lg-12\">\n");
      out.write("                                                                    <h5 class=\"font-size-20\" style=\"margin: 20px 10px 10px 20px;\">Visa Details</h5>\n");
      out.write("                                                                    <form id=\"visa-card-form\">\n");
      out.write("                                                                        <div class=\"row\" style=\"margin: 0 10px 0 10px;\">\n");
      out.write("                                                                            <div class=\"col-sm-6\">\n");
      out.write("                                                                                <label>Card Holder Name<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"card_holder_name\" class=\"form-control\" placeholder=\"e.g. Jane Appleseed\" autofocus>\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                            <div class=\"col-sm-6\">\n");
      out.write("                                                                                <label>Card Number<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"card_number\" class=\"form-control\" placeholder=\"e.g. 1234567891230000\">\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                        </div>\n");
      out.write("                                                                        <div class=\"col-sm-12\" style=\"margin: 10px 10px 0 22px;\">\n");
      out.write("                                                                            <div>Exp. Date (MM / YY)<span class=\"required\">*</span></div>\n");
      out.write("                                                                        </div>\n");
      out.write("                                                                        <div class=\"row\" style=\"margin: 0 10px 0 10px;\">\n");
      out.write("                                                                            <div class=\"col-sm-4\">\n");
      out.write("                                                                                <label>MM<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"mm\" class=\"form-control\" placeholder=\"e.g. 01\">\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                            <div class=\"col-sm-4\">\n");
      out.write("                                                                                <label>YY<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"yy\" class=\"form-control\" placeholder=\"e.g. 24\">\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                            <div class=\"col-sm-4\">\n");
      out.write("                                                                                <label>CVV<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"cvc\" class=\"form-control\" placeholder=\"e.g. 123\">\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                        </div>\n");
      out.write("                                                                        <div class=\"btnDiv\">\n");
      out.write("                                                                            <input type=\"reset\" class=\"resetBtn\" value=\"Clear\"/>\n");
      out.write("                                                                        </div>\n");
      out.write("                                                                    </form>\n");
      out.write("                                                                </div>\n");
      out.write("                                                            </div>\n");
      out.write("\n");
      out.write("                                                            <div class=\"card-radio py-3\" id=\"master-card\" style=\"margin: 20px 10px 10px 10px;\">\n");
      out.write("                                                                <div class=\"col-lg-12\">\n");
      out.write("                                                                    <h5 class=\"font-size-20\" style=\"margin: 20px 10px 10px 20px;\">MasterCard Details</h5>\n");
      out.write("                                                                    <form id=\"master-card-form\">\n");
      out.write("                                                                        <div class=\"row\" style=\"margin: 0 10px 0 10px;\">\n");
      out.write("                                                                            <div class=\"col-sm-6\">\n");
      out.write("                                                                                <label>Card Holder Name<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"card_holder_name\" class=\"form-control\" placeholder=\"e.g. Jane Appleseed\" autofocus>\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                            <div class=\"col-sm-6\">\n");
      out.write("                                                                                <label>Card Number<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"card_number\" class=\"form-control\" placeholder=\"e.g. 1234567891230000\">\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                        </div>\n");
      out.write("                                                                        <div class=\"col-sm-12\" style=\"margin: 10px 10px 0 22px;\">\n");
      out.write("                                                                            <div>Exp. Date (MM / YY)<span class=\"required\">*</span></div>\n");
      out.write("                                                                        </div>\n");
      out.write("                                                                        <div class=\"row\" style=\"margin: 0 10px 0 10px;\">\n");
      out.write("                                                                            <div class=\"col-sm-4\">\n");
      out.write("                                                                                <label>MM<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"mm\" class=\"form-control\" placeholder=\"e.g. 01\">\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                            <div class=\"col-sm-4\">\n");
      out.write("                                                                                <label>YY<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"yy\" class=\"form-control\" placeholder=\"e.g. 24\">\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                            <div class=\"col-sm-4\">\n");
      out.write("                                                                                <label>CVV<span class=\"required\">*</span></label>\n");
      out.write("                                                                                <input type=\"text\" name=\"cvc\" class=\"form-control\" placeholder=\"e.g. 123\">\n");
      out.write("                                                                            </div>\n");
      out.write("                                                                        </div>\n");
      out.write("                                                                        <div class=\"btnDiv\">\n");
      out.write("                                                                            <input type=\"reset\" class=\"resetBtn\" value=\"Clear\"/>\n");
      out.write("                                                                        </div>\n");
      out.write("                                                                    </form>\n");
      out.write("                                                                </div>\n");
      out.write("                                                            </div>\n");
      out.write("                                                        </div>\n");
      out.write("                                                        <div class=\"card-radio\" id=\"ewalletInfo\" style=\"margin-top: 20px;\">\n");
      out.write("                                                            <h5 class=\"font-size-20\" style=\"margin: 20px 10px 10px 20px;\">E-wallet Details</h5>\n");
      out.write("                                                            <form id=\"ewallet-form\">\n");
      out.write("                                                                <div class=\"row\" style=\"margin: 0 10px 0 10px;\">\n");
      out.write("                                                                    <div class=\"col-sm-6\">\n");
      out.write("                                                                        <label>Phone Number<span class=\"required\">*</span></label>\n");
      out.write("                                                                        <input type=\"text\" name=\"ewallet_phone\" class=\"form-control\" placeholder=\"e.g. 0123456789\" autofocus>\n");
      out.write("                                                                    </div>\n");
      out.write("                                                                    <div class=\"col-sm-6\">\n");
      out.write("                                                                        <label>Pin Code<span class=\"required\">*</span></label>\n");
      out.write("                                                                        <input type=\"text\" name=\"ewallet_pin\" class=\"form-control\" placeholder=\"e.g. 123456\">\n");
      out.write("                                                                    </div>\n");
      out.write("                                                                </div>\n");
      out.write("                                                                <div class=\"btnDiv\">\n");
      out.write("                                                                    <input type=\"reset\" class=\"resetBtn\" value=\"Clear\"/>\n");
      out.write("                                                                </div>\n");
      out.write("                                                            </form>\n");
      out.write("                                                        </div>\n");
      out.write("                                                        <div class=\"card-radio\" id=\"bankInfo\" style=\"margin-top: 20px;\">\n");
      out.write("                                                            <h5 class=\"font-size-20\" style=\"margin: 20px 10px 10px 20px;\">Banking Details</h5>\n");
      out.write("                                                            <form id=\"bank-form\">\n");
      out.write("                                                                <div class=\"row\" style=\"margin: 0 10px 0 10px;\">\n");
      out.write("                                                                    <div class=\"col-sm-6\">\n");
      out.write("                                                                        <label>Account Number<span class=\"required\">*</span></label>\n");
      out.write("                                                                        <input type=\"text\" name=\"accNum\" class=\"form-control\" placeholder=\"e.g. 0123456789\" autofocus>\n");
      out.write("                                                                    </div>\n");
      out.write("                                                                    <div class=\"col-sm-6\">\n");
      out.write("                                                                        <label>Password<span class=\"required\">*</span></label>\n");
      out.write("                                                                        <input type=\"password\" id=\"password\" name=\"accPass\" class=\"form-control\" placeholder=\"e.g. Enter password\">\n");
      out.write("                                                                        <br/>\n");
      out.write("                                                                        <label class=\"toggle-checkbox\">\n");
      out.write("                                                                            <input type=\"checkbox\" id=\"showPasswordCheckbox\" onclick=\"togglePasswordVisibility()\">\n");
      out.write("                                                                            <span class=\"custom-checkbox\"></span> Show Password\n");
      out.write("                                                                        </label>\n");
      out.write("                                                                    </div>\n");
      out.write("                                                                </div>\n");
      out.write("                                                                <div class=\"btnDiv\">\n");
      out.write("                                                                    <input type=\"reset\" class=\"resetBtn\" value=\"Clear\"/>\n");
      out.write("                                                                </div>\n");
      out.write("                                                            </form>\n");
      out.write("                                                        </div>\n");
      out.write("                                                    </div>\n");
      out.write("                                                </div>\n");
      out.write("                                                <span id=\"payment-error\" style=\"color: red;\"></span>\n");
      out.write("                                            </div>\n");
      out.write("                                        </div>\n");
      out.write("                                    </li>\n");
      out.write("                                </ol>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("                        <div class=\"row btnDiv\">\n");
      out.write("                            <div class=\"col-auto\">\n");
      out.write("                                <div class=\"row\">\n");
      out.write("                                    <a href=\"customer_product.jsp\">\n");
      out.write("                                        <button type=\"submit\" class=\"submitBtn\" style=\"width: 150px;\"><i class=\"mdi mdi-arrow-left me-1\"></i>Cancel</button>\n");
      out.write("                                    </a>\n");
      out.write("                                </div>\n");
      out.write("                            </div>\n");
      out.write("                            <div class=\"col-auto\">\n");
      out.write("                                <div class=\"row\">\n");
      out.write("                                    <a href=\"#\">\n");
      out.write("                                        <button type=\"submit\" class=\"submitBtn\" style=\"width: 150px;\" onclick=\"submitPayment()\"><i class=\"mdi mdi-cart-outline me-1\"></i>Submit</button>\n");
      out.write("                                    </a>\n");
      out.write("                                </div>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                    <div class=\"col-xl-4\">\n");
      out.write("                        <!-- Order Summary -->\n");
      out.write("                        <div class=\"card checkout-order-summary\" style=\"width: 500px;\">\n");
      out.write("                            <div class=\"card-body\">\n");
      out.write("                                <div class=\"p-3 bg-light mb-3\">\n");
      out.write("                                    <h5 class=\"font-size-16 mb-0\">Order Summary</h5>\n");
      out.write("                                </div>\n");
      out.write("                                <div class=\"table-responsive\">\n");
      out.write("                                    <table class=\"table table-centered mb-0 table-nowrap\" id=\"summary-table\">\n");
      out.write("                                        <thead style=\"text-align: center;\">\n");
      out.write("                                            <tr>\n");
      out.write("                                                <th class=\"border-top-0\" scope=\"col\" style=\"width: 125px;\">Product</th>\n");
      out.write("                                                <th class=\"border-top-0\" scope=\"col\" style=\"width: 150px;\">Product Name</th>\n");
      out.write("                                                <th class=\"border-top-0\" scope=\"col\">Price</th>\n");
      out.write("                                            </tr>\n");
      out.write("                                        </thead>\n");
      out.write("                                        <tbody>\n");
      out.write("                                            ");
      //  c:choose
      org.apache.taglibs.standard.tag.common.core.ChooseTag _jspx_th_c_choose_0 = (org.apache.taglibs.standard.tag.common.core.ChooseTag) _jspx_tagPool_c_choose.get(org.apache.taglibs.standard.tag.common.core.ChooseTag.class);
      _jspx_th_c_choose_0.setPageContext(_jspx_page_context);
      _jspx_th_c_choose_0.setParent(null);
      int _jspx_eval_c_choose_0 = _jspx_th_c_choose_0.doStartTag();
      if (_jspx_eval_c_choose_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
        do {
          out.write("\n");
          out.write("                                                ");
          if (_jspx_meth_c_when_0((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_choose_0, _jspx_page_context))
            return;
          out.write("\n");
          out.write("                                            ");
          //  c:otherwise
          org.apache.taglibs.standard.tag.common.core.OtherwiseTag _jspx_th_c_otherwise_0 = (org.apache.taglibs.standard.tag.common.core.OtherwiseTag) _jspx_tagPool_c_otherwise.get(org.apache.taglibs.standard.tag.common.core.OtherwiseTag.class);
          _jspx_th_c_otherwise_0.setPageContext(_jspx_page_context);
          _jspx_th_c_otherwise_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_choose_0);
          int _jspx_eval_c_otherwise_0 = _jspx_th_c_otherwise_0.doStartTag();
          if (_jspx_eval_c_otherwise_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
            do {
              out.write("\n");
              out.write("                                                ");
              //  c:forEach
              org.apache.taglibs.standard.tag.rt.core.ForEachTag _jspx_th_c_forEach_0 = (org.apache.taglibs.standard.tag.rt.core.ForEachTag) _jspx_tagPool_c_forEach_var_items.get(org.apache.taglibs.standard.tag.rt.core.ForEachTag.class);
              _jspx_th_c_forEach_0.setPageContext(_jspx_page_context);
              _jspx_th_c_forEach_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_otherwise_0);
              _jspx_th_c_forEach_0.setItems((java.lang.Object) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${sessionScope.cartSession}", java.lang.Object.class, (PageContext)_jspx_page_context, null));
              _jspx_th_c_forEach_0.setVar("cartItem");
              int[] _jspx_push_body_count_c_forEach_0 = new int[] { 0 };
              try {
                int _jspx_eval_c_forEach_0 = _jspx_th_c_forEach_0.doStartTag();
                if (_jspx_eval_c_forEach_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
                  do {
                    out.write("\n");
                    out.write("                                                    ");
                    if (_jspx_meth_c_set_0((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_forEach_0, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
                      return;
                    out.write("\n");
                    out.write("                                                    ");
                    if (_jspx_meth_c_set_1((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_forEach_0, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
                      return;
                    out.write("\n");
                    out.write("                                                    ");

                                                        String productId = (String) pageContext.getAttribute("itemID");
                                                        String productName = prodControl.getProductRecord(productId).getProductName();
                                                    
                    out.write("\n");
                    out.write("                                                    ");
                    if (_jspx_meth_c_if_0((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_forEach_0, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
                      return;
                    out.write("\n");
                    out.write("                                                    <tr>\n");
                    out.write("                                                        <td rowspan=\"2\">\n");
                    out.write("                                                            <input type=\"hidden\" name=\"productIds\" value=\"");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${itemID}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("\"/>\n");
                    out.write("                                                            <input type=\"hidden\" name=\"quantityCart\" value=\"");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${cartItem.quantity}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("\"/>\n");
                    out.write("                                                            <input type=\"hidden\" name=\"productPic\" value=\"");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${cartItem.picName}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("\"/>\n");
                    out.write("                                                            <img class=\"img-sm\" src=\"../image/");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${cartItem.picName}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("\" alt=\"ProductImage\" class=\"avatar-lg rounded\" height=\"125\" weight=\"125\"/>\n");
                    out.write("                                                        </td>\n");
                    out.write("                                                        <td class=\"text-truncate\">");
                    out.print( productName);
                    out.write("</td>\n");
                    out.write("                                                        <td style=\"text-align: center;\">\n");
                    out.write("                                                            ");
                    if (_jspx_meth_c_choose_1((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_forEach_0, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
                      return;
                    out.write("\n");
                    out.write("                                                            <input type=\"hidden\" id=\"itemDiscount\" name=\"itemDiscount\" value=\"");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${cartItem.price * discountPercent}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("\">\n");
                    out.write("                                                        </td>\n");
                    out.write("                                                    </tr>\n");
                    out.write("                                                    <tr class=\"row-bottom\">\n");
                    out.write("                                                        <td class=\"text-muted mb-0 mt-1\">\n");
                    out.write("                                                            ");
                    if (_jspx_meth_c_choose_2((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_forEach_0, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
                      return;
                    out.write("\n");
                    out.write("                                                            <span>x ");
                    out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${cartItem.quantity}", java.lang.String.class, (PageContext)_jspx_page_context, null));
                    out.write("</span>\n");
                    out.write("                                                        </td>\n");
                    out.write("                                                    </tr>\n");
                    out.write("                                                ");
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
              out.write("                                            ");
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
          out.write("                                        ");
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
      out.write("                                        </tbody>\n");
      out.write("                                        <tfoot>\n");
      out.write("                                            <tr class=\"row-bottom\">\n");
      out.write("                                                <td colspan=\"2\">\n");
      out.write("                                                    <h5 class=\"font-size-14 m-0\" style=\"font-size: 16px;\">Subtotal :</h5>\n");
      out.write("                                                </td>\n");
      out.write("                                                <td id=\"subTotal\" style=\"text-align: center;\">\n");
      out.write("                                                    RM 0.00\n");
      out.write("                                                </td>\n");
      out.write("                                            </tr>\n");
      out.write("                                            <tr class=\"row-bottom\">\n");
      out.write("                                                <td colspan=\"2\">\n");
      out.write("                                                    <h5 class=\"font-size-14 m-0\" style=\"font-size: 16px;\">Discount :</h5>\n");
      out.write("                                                </td>\n");
      out.write("                                                <td id=\"discountTotal\" style=\"text-align: center;\">\n");
      out.write("                                                    RM 0.00\n");
      out.write("                                                </td>\n");
      out.write("                                            </tr>\n");
      out.write("                                            <tr class=\"row-bottom\">\n");
      out.write("                                                <td colspan=\"2\">\n");
      out.write("                                                    <h5 class=\"font-size-14 m-0\" style=\"font-size: 16px;\">Shipping Charge:</h5>\n");
      out.write("                                                    <span id=\"minSpendText\" style=\"color: #969696;\">No Min. Spend Apply</span>\n");
      out.write("                                                </td>\n");
      out.write("                                                <td id=\"shippingFee\" style=\"text-align: center;\">\n");
      out.write("                                                    RM 0.00\n");
      out.write("                                                </td>\n");
      out.write("                                            </tr>\n");
      out.write("                                            <tr class=\"bg-light\">\n");
      out.write("                                                <td colspan=\"2\">\n");
      out.write("                                                    <h5 class=\"font-size-14 m-0\" style=\"font-size: 16px;\">Grand Total:</h5>\n");
      out.write("                                                </td>\n");
      out.write("                                                <td id=\"grandTotal\" style=\"text-align: center;\">\n");
      out.write("                                                    RM 0.00\n");
      out.write("                                                </td>\n");
      out.write("                                            </tr>\n");
      out.write("                                        </tfoot>\n");
      out.write("                                    </table>\n");
      out.write("                                </div>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("        </section>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "customer_footer.jsp", out, false);
      out.write("\n");
      out.write("    </body>\n");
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

  private boolean _jspx_meth_c_when_0(javax.servlet.jsp.tagext.JspTag _jspx_th_c_choose_0, PageContext _jspx_page_context)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:when
    org.apache.taglibs.standard.tag.rt.core.WhenTag _jspx_th_c_when_0 = (org.apache.taglibs.standard.tag.rt.core.WhenTag) _jspx_tagPool_c_when_test.get(org.apache.taglibs.standard.tag.rt.core.WhenTag.class);
    _jspx_th_c_when_0.setPageContext(_jspx_page_context);
    _jspx_th_c_when_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_choose_0);
    _jspx_th_c_when_0.setTest(((java.lang.Boolean) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${empty sessionScope.cartSession}", boolean.class, (PageContext)_jspx_page_context, null)).booleanValue());
    int _jspx_eval_c_when_0 = _jspx_th_c_when_0.doStartTag();
    if (_jspx_eval_c_when_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                                <td colspan=\"3\" style=\"text-align: center;\">NO ITEMS IN THE ORDER SUMMARY</td>\n");
        out.write("                                                <script>\n");
        out.write("                                                    $(document).ready(function () {\n");
        out.write("                                                        alert('There is no items in the cart. Please shop to add items into the cart and checkout.');\n");
        out.write("                                                        window.location.href = 'customer_product.jsp'; // Redirect to continue shopping page\n");
        out.write("                                                    });\n");
        out.write("                                                </script>\n");
        out.write("                                            ");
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
    _jspx_th_c_set_0.setVar("itemID");
    _jspx_th_c_set_0.setValue((java.lang.Object) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${cartItem.id}", java.lang.Object.class, (PageContext)_jspx_page_context, null));
    int _jspx_eval_c_set_0 = _jspx_th_c_set_0.doStartTag();
    if (_jspx_th_c_set_0.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_set_var_value_nobody.reuse(_jspx_th_c_set_0);
      return true;
    }
    _jspx_tagPool_c_set_var_value_nobody.reuse(_jspx_th_c_set_0);
    return false;
  }

  private boolean _jspx_meth_c_set_1(javax.servlet.jsp.tagext.JspTag _jspx_th_c_forEach_0, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:set
    org.apache.taglibs.standard.tag.rt.core.SetTag _jspx_th_c_set_1 = (org.apache.taglibs.standard.tag.rt.core.SetTag) _jspx_tagPool_c_set_var_value_nobody.get(org.apache.taglibs.standard.tag.rt.core.SetTag.class);
    _jspx_th_c_set_1.setPageContext(_jspx_page_context);
    _jspx_th_c_set_1.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_forEach_0);
    _jspx_th_c_set_1.setVar("discountPercent");
    _jspx_th_c_set_1.setValue((java.lang.Object) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${cartItem.discountPercentage}", java.lang.Object.class, (PageContext)_jspx_page_context, null));
    int _jspx_eval_c_set_1 = _jspx_th_c_set_1.doStartTag();
    if (_jspx_th_c_set_1.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_set_var_value_nobody.reuse(_jspx_th_c_set_1);
      return true;
    }
    _jspx_tagPool_c_set_var_value_nobody.reuse(_jspx_th_c_set_1);
    return false;
  }

  private boolean _jspx_meth_c_if_0(javax.servlet.jsp.tagext.JspTag _jspx_th_c_forEach_0, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:if
    org.apache.taglibs.standard.tag.rt.core.IfTag _jspx_th_c_if_0 = (org.apache.taglibs.standard.tag.rt.core.IfTag) _jspx_tagPool_c_if_test.get(org.apache.taglibs.standard.tag.rt.core.IfTag.class);
    _jspx_th_c_if_0.setPageContext(_jspx_page_context);
    _jspx_th_c_if_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_forEach_0);
    _jspx_th_c_if_0.setTest(((java.lang.Boolean) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${exinstingCustomer != null}", boolean.class, (PageContext)_jspx_page_context, null)).booleanValue());
    int _jspx_eval_c_if_0 = _jspx_th_c_if_0.doStartTag();
    if (_jspx_eval_c_if_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                                        <input type=\"hidde\" name=\"id\" id=\"id\" value=\"");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${existingCustomer.customerId}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("\"/>\n");
        out.write("                                                    ");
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

  private boolean _jspx_meth_c_choose_1(javax.servlet.jsp.tagext.JspTag _jspx_th_c_forEach_0, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:choose
    org.apache.taglibs.standard.tag.common.core.ChooseTag _jspx_th_c_choose_1 = (org.apache.taglibs.standard.tag.common.core.ChooseTag) _jspx_tagPool_c_choose.get(org.apache.taglibs.standard.tag.common.core.ChooseTag.class);
    _jspx_th_c_choose_1.setPageContext(_jspx_page_context);
    _jspx_th_c_choose_1.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_forEach_0);
    int _jspx_eval_c_choose_1 = _jspx_th_c_choose_1.doStartTag();
    if (_jspx_eval_c_choose_1 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                                                ");
        if (_jspx_meth_c_when_1((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_choose_1, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
          return true;
        out.write("\n");
        out.write("                                                                ");
        if (_jspx_meth_c_otherwise_1((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_choose_1, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
          return true;
        out.write("\n");
        out.write("                                                            ");
        int evalDoAfterBody = _jspx_th_c_choose_1.doAfterBody();
        if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_choose_1.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_choose.reuse(_jspx_th_c_choose_1);
      return true;
    }
    _jspx_tagPool_c_choose.reuse(_jspx_th_c_choose_1);
    return false;
  }

  private boolean _jspx_meth_c_when_1(javax.servlet.jsp.tagext.JspTag _jspx_th_c_choose_1, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:when
    org.apache.taglibs.standard.tag.rt.core.WhenTag _jspx_th_c_when_1 = (org.apache.taglibs.standard.tag.rt.core.WhenTag) _jspx_tagPool_c_when_test.get(org.apache.taglibs.standard.tag.rt.core.WhenTag.class);
    _jspx_th_c_when_1.setPageContext(_jspx_page_context);
    _jspx_th_c_when_1.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_choose_1);
    _jspx_th_c_when_1.setTest(((java.lang.Boolean) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${discountPercent == 0}", boolean.class, (PageContext)_jspx_page_context, null)).booleanValue());
    int _jspx_eval_c_when_1 = _jspx_th_c_when_1.doStartTag();
    if (_jspx_eval_c_when_1 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                                                    <span class=\"totalItemPrice\" name=\"totalItemPrice\">RM ");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", cartItem.price * cartItem.quantity)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("</span>\n");
        out.write("                                                                    <span class=\"itemSubTotal\" name=\"itemSubTotal\" style=\"display: none;\">RM ");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", cartItem.price * cartItem.quantity)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("</span>\n");
        out.write("                                                                    <input type=\"hidden\" name=\"discountItemTotal\" value=\"0.00\"/>\n");
        out.write("                                                                ");
        int evalDoAfterBody = _jspx_th_c_when_1.doAfterBody();
        if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_when_1.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_when_test.reuse(_jspx_th_c_when_1);
      return true;
    }
    _jspx_tagPool_c_when_test.reuse(_jspx_th_c_when_1);
    return false;
  }

  private boolean _jspx_meth_c_otherwise_1(javax.servlet.jsp.tagext.JspTag _jspx_th_c_choose_1, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:otherwise
    org.apache.taglibs.standard.tag.common.core.OtherwiseTag _jspx_th_c_otherwise_1 = (org.apache.taglibs.standard.tag.common.core.OtherwiseTag) _jspx_tagPool_c_otherwise.get(org.apache.taglibs.standard.tag.common.core.OtherwiseTag.class);
    _jspx_th_c_otherwise_1.setPageContext(_jspx_page_context);
    _jspx_th_c_otherwise_1.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_choose_1);
    int _jspx_eval_c_otherwise_1 = _jspx_th_c_otherwise_1.doStartTag();
    if (_jspx_eval_c_otherwise_1 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                                                    <span class=\"totalItemPrice\" id=\"totalItemPrice\" style=\"text-decoration: line-through; -webkit-text-decoration-color: red; text-decoration-color: red;\">RM ");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", cartItem.price * cartItem.quantity)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("</span>\n");
        out.write("                                                                    <br/>\n");
        out.write("                                                                    <span class=\"price\" name=\"discount\" id=\"discount\">RM ");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", (cartItem.price * (1 - discountPercent)) * cartItem.quantity)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("</span>\n");
        out.write("                                                                    <span class=\"itemSubTotal\" name=\"itemSubTotal\" style=\"display: none;\">RM ");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", (cartItem.price * (1 - discountPercent)) * cartItem.quantity)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("</span>\n");
        out.write("                                                                    <input type=\"hidden\" name=\"discountItemTotal\" value=\"");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${(cartItem.price * discountPercent) * cartItem.quantity}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("\"/>\n");
        out.write("                                                                ");
        int evalDoAfterBody = _jspx_th_c_otherwise_1.doAfterBody();
        if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_otherwise_1.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_otherwise.reuse(_jspx_th_c_otherwise_1);
      return true;
    }
    _jspx_tagPool_c_otherwise.reuse(_jspx_th_c_otherwise_1);
    return false;
  }

  private boolean _jspx_meth_c_choose_2(javax.servlet.jsp.tagext.JspTag _jspx_th_c_forEach_0, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:choose
    org.apache.taglibs.standard.tag.common.core.ChooseTag _jspx_th_c_choose_2 = (org.apache.taglibs.standard.tag.common.core.ChooseTag) _jspx_tagPool_c_choose.get(org.apache.taglibs.standard.tag.common.core.ChooseTag.class);
    _jspx_th_c_choose_2.setPageContext(_jspx_page_context);
    _jspx_th_c_choose_2.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_forEach_0);
    int _jspx_eval_c_choose_2 = _jspx_th_c_choose_2.doStartTag();
    if (_jspx_eval_c_choose_2 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                                                ");
        if (_jspx_meth_c_when_2((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_choose_2, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
          return true;
        out.write("\n");
        out.write("                                                                ");
        if (_jspx_meth_c_otherwise_2((javax.servlet.jsp.tagext.JspTag) _jspx_th_c_choose_2, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
          return true;
        out.write("\n");
        out.write("                                                            ");
        int evalDoAfterBody = _jspx_th_c_choose_2.doAfterBody();
        if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_choose_2.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_choose.reuse(_jspx_th_c_choose_2);
      return true;
    }
    _jspx_tagPool_c_choose.reuse(_jspx_th_c_choose_2);
    return false;
  }

  private boolean _jspx_meth_c_when_2(javax.servlet.jsp.tagext.JspTag _jspx_th_c_choose_2, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:when
    org.apache.taglibs.standard.tag.rt.core.WhenTag _jspx_th_c_when_2 = (org.apache.taglibs.standard.tag.rt.core.WhenTag) _jspx_tagPool_c_when_test.get(org.apache.taglibs.standard.tag.rt.core.WhenTag.class);
    _jspx_th_c_when_2.setPageContext(_jspx_page_context);
    _jspx_th_c_when_2.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_choose_2);
    _jspx_th_c_when_2.setTest(((java.lang.Boolean) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${discountPercent == 0}", boolean.class, (PageContext)_jspx_page_context, null)).booleanValue());
    int _jspx_eval_c_when_2 = _jspx_th_c_when_2.doStartTag();
    if (_jspx_eval_c_when_2 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                                                    <span class=\"unitPrice\">RM ");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", cartItem.price)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("</span>\n");
        out.write("                                                                ");
        int evalDoAfterBody = _jspx_th_c_when_2.doAfterBody();
        if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_when_2.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_when_test.reuse(_jspx_th_c_when_2);
      return true;
    }
    _jspx_tagPool_c_when_test.reuse(_jspx_th_c_when_2);
    return false;
  }

  private boolean _jspx_meth_c_otherwise_2(javax.servlet.jsp.tagext.JspTag _jspx_th_c_choose_2, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:otherwise
    org.apache.taglibs.standard.tag.common.core.OtherwiseTag _jspx_th_c_otherwise_2 = (org.apache.taglibs.standard.tag.common.core.OtherwiseTag) _jspx_tagPool_c_otherwise.get(org.apache.taglibs.standard.tag.common.core.OtherwiseTag.class);
    _jspx_th_c_otherwise_2.setPageContext(_jspx_page_context);
    _jspx_th_c_otherwise_2.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_c_choose_2);
    int _jspx_eval_c_otherwise_2 = _jspx_th_c_otherwise_2.doStartTag();
    if (_jspx_eval_c_otherwise_2 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n");
        out.write("                                                                    <span class=\"unitPrice\" style=\"text-decoration: line-through; -webkit-text-decoration-color: red; text-decoration-color: red;\">RM ");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", cartItem.price)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("</span>\n");
        out.write("                                                                    <span style=\"color: red;\">RM ");
        out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${String.format(\"%.2f\", cartItem.price * (1 - discountPercent))}", java.lang.String.class, (PageContext)_jspx_page_context, null));
        out.write("</span>\n");
        out.write("                                                                ");
        int evalDoAfterBody = _jspx_th_c_otherwise_2.doAfterBody();
        if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_otherwise_2.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_otherwise.reuse(_jspx_th_c_otherwise_2);
      return true;
    }
    _jspx_tagPool_c_otherwise.reuse(_jspx_th_c_otherwise_2);
    return false;
  }
}
