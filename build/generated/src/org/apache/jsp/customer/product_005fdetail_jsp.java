package org.apache.jsp.customer;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import controller.MaintainProductControl;
import controller.MaintainDiscountControl;
import controller.MaintainCartControl;
import domain.Category;
import domain.Product;
import domain.Pic;
import domain.Discount;
import domain.PicRating;
import domain.Rating;
import domain.UserStaff;
import java.util.*;
import javax.servlet.RequestDispatcher;

public final class product_005fdetail_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.apache.jasper.runtime.TagHandlerPool _jspx_tagPool_c_forEach_var_items;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspInit() {
    _jspx_tagPool_c_forEach_var_items = org.apache.jasper.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
  }

  public void _jspDestroy() {
    _jspx_tagPool_c_forEach_var_items.release();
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
      response.setContentType("text/html; charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			"product_detail_error.jsp", true, 8192, true);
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
      controller.MaintainProductControl categoryList = null;
      synchronized (_jspx_page_context) {
        categoryList = (controller.MaintainProductControl) _jspx_page_context.getAttribute("categoryList", PageContext.PAGE_SCOPE);
        if (categoryList == null){
          categoryList = new controller.MaintainProductControl();
          _jspx_page_context.setAttribute("categoryList", categoryList, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      domain.Product prodRecord = null;
      synchronized (_jspx_page_context) {
        prodRecord = (domain.Product) _jspx_page_context.getAttribute("prodRecord", PageContext.PAGE_SCOPE);
        if (prodRecord == null){
          prodRecord = new domain.Product();
          _jspx_page_context.setAttribute("prodRecord", prodRecord, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      domain.Category ctgRecord = null;
      synchronized (_jspx_page_context) {
        ctgRecord = (domain.Category) _jspx_page_context.getAttribute("ctgRecord", PageContext.PAGE_SCOPE);
        if (ctgRecord == null){
          ctgRecord = new domain.Category();
          _jspx_page_context.setAttribute("ctgRecord", ctgRecord, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      controller.MaintainDiscountControl discRecord = null;
      synchronized (_jspx_page_context) {
        discRecord = (controller.MaintainDiscountControl) _jspx_page_context.getAttribute("discRecord", PageContext.PAGE_SCOPE);
        if (discRecord == null){
          discRecord = new controller.MaintainDiscountControl();
          _jspx_page_context.setAttribute("discRecord", discRecord, PageContext.PAGE_SCOPE);
        }
      }
      out.write('\n');
      controller.MaintainRatingControl ratingRecord = null;
      synchronized (_jspx_page_context) {
        ratingRecord = (controller.MaintainRatingControl) _jspx_page_context.getAttribute("ratingRecord", PageContext.PAGE_SCOPE);
        if (ratingRecord == null){
          ratingRecord = new controller.MaintainRatingControl();
          _jspx_page_context.setAttribute("ratingRecord", ratingRecord, PageContext.PAGE_SCOPE);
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
      out.write("\n");
      out.write("    <!DOCTYPE html>\n");
      out.write("    <html>\n");
      out.write("        <head>\n");
      out.write("            <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("            <title>Product Detail</title>\n");
      out.write("            <link href=\"../css/product_detail.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("            <link rel=\"stylesheet\" href=\"https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css\">\n");
      out.write("            <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css\" />\n");
      out.write("            <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js\"></script>\n");
      out.write("            <script src=\"../js/product_detail.js\" type=\"text/javascript\"></script>\n");
      out.write("        </head>\n");
      out.write("        <body>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "customer_header.jsp", out, false);
      out.write(" \n");
      out.write("\n");
      out.write("        ");

            String prodID = request.getParameter("id");
            prodRecord = categoryList.getProductRecord(prodID);
            ctgRecord = categoryList.getCategoryRecordFromProduct(prodID);
            Rating[] all = ratingRecord.getRatingBasedOnProductID(prodID);
            if (prodRecord == null) {
                RequestDispatcher dispatcher = request.getRequestDispatcher("product_edit_error.jsp");
                dispatcher.forward(request, response);
            } else {
        
      out.write("\n");
      out.write("        <script>setTitle('");
      out.print( prodRecord.getProductName());
      out.write("');</script>\n");
      out.write("\n");
      out.write("        <section class=\"main-content\">\n");
      out.write("            <div class=\"directory-bar\">\n");
      out.write("                <a href=\"homepage.jsp\"><i class=\"fa-solid fa-house\" aria-hidden=\"true\"></i></a> \n");
      out.write("                <i class=\"fa-solid fa-chevron-right\"></i>\n");
      out.write("                <a href=\"customer_product.jsp\">Product</a>\n");
      out.write("                <i class=\"fa-solid fa-chevron-right\"></i>\n");
      out.write("                <a href=\"customer_product.jsp?category=");
      out.print( ctgRecord.getCategoryID());
      out.write('"');
      out.write('>');
      out.print( ctgRecord.getCategoryName());
      out.write("</a>\n");
      out.write("                <i class=\"fa-solid fa-chevron-right\"></i>\n");
      out.write("                <a href=\"product_detail.jsp?id=");
      out.print( prodRecord.getProductID());
      out.write('"');
      out.write('>');
      out.print( prodRecord.getProductName());
      out.write("</a>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"display-img\">\n");
      out.write("                <span id=\"main-img\">\n");
      out.write("                    ");

                        if (prodRecord.getStock() == 0) {
                    
      out.write("\n");
      out.write("                    <span class=\"outOfStock\">\n");
      out.write("                        <h2>OUT OF STOCK</h2>\n");
      out.write("                    </span>\n");
      out.write("                    ");
  }
                        for (Pic pic : prodRecord.getPicList()) {
                            if (pic.getMainImg()) {

                    
      out.write("\n");
      out.write("                    <img src=\"../image/");
      out.print( pic.getPicName());
      out.write("\" alt=\"\"/>\n");
      out.write("                    ");

                                String mainPicName = pic.getPicName();
                                request.setAttribute("mainPicName", mainPicName);
                            }
                        }
                    
      out.write("\n");
      out.write("                </span>\n");
      out.write("                <aside class=\"img-bar\">\n");
      out.write("                    ");
      //  c:forEach
      org.apache.taglibs.standard.tag.rt.core.ForEachTag _jspx_th_c_forEach_0 = (org.apache.taglibs.standard.tag.rt.core.ForEachTag) _jspx_tagPool_c_forEach_var_items.get(org.apache.taglibs.standard.tag.rt.core.ForEachTag.class);
      _jspx_th_c_forEach_0.setPageContext(_jspx_page_context);
      _jspx_th_c_forEach_0.setParent(null);
      _jspx_th_c_forEach_0.setItems( prodRecord.getPicList());
      _jspx_th_c_forEach_0.setVar("pic");
      int[] _jspx_push_body_count_c_forEach_0 = new int[] { 0 };
      try {
        int _jspx_eval_c_forEach_0 = _jspx_th_c_forEach_0.doStartTag();
        if (_jspx_eval_c_forEach_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
          do {
            out.write("\n");
            out.write("                        <img src=\"../image/");
            out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${pic.picName}", java.lang.String.class, (PageContext)_jspx_page_context, null));
            out.write("\" alt=\"\"/>\n");
            out.write("                    ");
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
      out.write("                    <i id=\"leftArrow\" class=\"arrow fas fa-chevron-left\"></i> \n");
      out.write("                    <i id=\"rightArrow\" class=\"arrow fas fa-chevron-right\"></i>                     \n");
      out.write("                </aside>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            ");

                double discPrice = 0;
                int discPercetage = 0;
                ArrayList<Discount> discList = discRecord.getNowDiscount();
                if (!discList.isEmpty()) {
                    for (Discount disc : discList) {
                        for (Product discProd : disc.getDiscProdList()) {
                            if (discProd.getProductID().equals(prodRecord.getProductID())) {
                                discPercetage = disc.getDiscPercentage();
                                discPrice = prodRecord.getPrice() * (double) disc.getDiscPercentage() / 100.0;
                            }
                        }
                    }
                }
            
      out.write("\n");
      out.write("\n");
      out.write("            <article class=\"desc\">\n");
      out.write("                <h2>");
      out.print( prodRecord.getProductName());
      out.write("</h2>\n");
      out.write("                <p id=\"prodID\">\n");
      out.write("                    Product ID: ");
      out.print( prodRecord.getProductID());
      out.write(" - \n");
      out.write("                    <a href=\"#detail\">See Details</a>\n");
      out.write("                </p> <br/>\n");
      out.write("                <div class=\"rating\">\n");
      out.write("                    <p id=\"starRate\" class=\"rateDetail\">\n");
      out.write("                        ");

                            String starRate = String.format("%.2f", ratingRecord.getAverageRating(prodID));
                            int star = (int) ratingRecord.getAverageRating(prodID);
                            double halfStar = ratingRecord.getAverageRating(prodID) - (double) star;
                            int emptyStar = 5 - star;
                            for (int j = 0; j < star; j++) { 
      out.write("\n");
      out.write("                        <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"30\" height=\"30\" fill=\"currentColor\" class=\"star\" viewBox=\"0 0 16 16\">\n");
      out.write("                        <path d=\"M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z\"/>\n");
      out.write("                        </svg>\n");
      out.write("                        ");
}
                            if (halfStar != 0) {
      out.write("\n");
      out.write("                        <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"30\" height=\"30\" fill=\"currentColor\" class=\"star\" viewBox=\"0 0 16 16\">\n");
      out.write("                        <path d=\"M5.354 5.119 7.538.792A.52.52 0 0 1 8 .5c.183 0 .366.097.465.292l2.184 4.327 4.898.696A.54.54 0 0 1 16 6.32a.55.55 0 0 1-.17.445l-3.523 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256a.5.5 0 0 1-.146.05c-.342.06-.668-.254-.6-.642l.83-4.73L.173 6.765a.55.55 0 0 1-.172-.403.6.6 0 0 1 .085-.302.51.51 0 0 1 .37-.245zM8 12.027a.5.5 0 0 1 .232.056l3.686 1.894-.694-3.957a.56.56 0 0 1 .162-.505l2.907-2.77-4.052-.576a.53.53 0 0 1-.393-.288L8.001 2.223 8 2.226z\"/>\n");
      out.write("                        </svg>\n");
      out.write("                        ");
  emptyStar--;
                            }
                            if (emptyStar != 0) {
                                for (int j = 0; j < emptyStar; j++) { 
      out.write("\n");
      out.write("                        <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"30\" height=\"30\" fill=\"currentColor\" class=\"star\" viewBox=\"0 0 16 16\">\n");
      out.write("                        <path d=\"M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z\"/>\n");
      out.write("                        </svg>\n");
      out.write("                            ");
}
                            }
      out.write("<span class=\"avg\">");
      out.print(starRate);
      out.write(" / 5.00 - \n");
      out.write("                            <a href=\"#review\">See Details</a></span></p>\n");
      out.write("                </div> \n");
      out.write("                <br/>\n");
      out.write("                <hr style=\"margin-top: 30px;\"/>\n");
      out.write("\n");
      out.write("                ");
  if (discPrice != 0) {
      out.write("\n");
      out.write("                <span class=\"orgPrice\">RM ");
      out.print( String.format("%.2f", prodRecord.getPrice()));
      out.write("</span>\n");
      out.write("                <h2 class=\"price\" id=\"discount\">RM ");
      out.print( String.format("%.2f", prodRecord.getPrice() - discPrice));
      out.write("</h2>\n");
      out.write("                <span class=\"percentage\">(");
      out.print( discPercetage);
      out.write(" % OFF)</span>\n");
      out.write("                ");
  } else {
      out.write("\n");
      out.write("                <h2 class=\"price\">RM ");
      out.print( String.format("%.2f", prodRecord.getPrice()));
      out.write("</h2>\n");
      out.write("                ");
  } 
      out.write("    \n");
      out.write("\n");
      out.write("\n");
      out.write("                <div class=\"qty-addCart\">\n");
      out.write("                    <span class=\"qty\">\n");
      out.write("                        Qty\n");
      out.write("                        <button class=\"qtyBtn add\" onclick=\"add();\"><i class=\"fa fa-plus\" aria-hidden=\"true\"></i></button>\n");
      out.write("                        <input type=\"text\" name=\"quantity\" id='quantity' value=\"1\" disabled=\"disabled\"/>\n");
      out.write("                        <button class=\"qtyBtn minus\" onclick=\"minus();\"><i class=\"fa fa-minus\" aria-hidden=\"true\"></i></button>\n");
      out.write("                    </span>\n");
      out.write("                    ");

                        if (prodRecord.getStock() == 0) {
                    
      out.write("\n");
      out.write("                    <p id=\"notStock\">Sorry, the product now is out of stock</p>\n");
      out.write("                    ");

                    } else {
                    
      out.write("\n");
      out.write("                    <form name=\"add-Cart\" id=\"add-Cart\" enctype=\"multipart/form-data\" method=\"POST\"> \n");
      out.write("                        <button type=\"submit\" class=\"addCartBtn\">Add to Cart</button>\n");
      out.write("                        <input type=\"hidden\" id=\"action\" name=\"action\" value=\"addCart\">\n");
      out.write("                        <input type=\"hidden\" name=\"productID\" id= \"productID\" value=\"");
      out.print( prodRecord.getProductID());
      out.write("\"/>\n");
      out.write("                        <input type=\"hidden\" name=\"productPrice\" id=\"productPrice\" value=\"");
      out.print( prodRecord.getPrice());
      out.write("\"/>\n");
      out.write("                        <input type=\"hidden\" name=\"picName\" id=\"picName\" value=\"");
      out.print( request.getAttribute("mainPicName"));
      out.write("\" />\n");
      out.write("                        <input type=\"hidden\" name=\"productQuantity\" id=\"productQuantity\" value=\"1\"/>\n");
      out.write("                    </form>\n");
      out.write("                    ");

                        }
                    
      out.write("\n");
      out.write("                </div>\n");
      out.write("                <div id=\"detail\">\n");
      out.write("                    <p>");
      out.print( prodRecord.getDescribe());
      out.write("</p>\n");
      out.write("                </div>\n");
      out.write("            </article>\n");
      out.write("            <hr/>\n");
      out.write("            <section class=\"review\" id=\"review\">\n");
      out.write("                <h2 class=\"title\">Review<span style=\"font-size:18px;color:grey;margin-left:10px;vertical-align: 2px;\">(");
      out.print(all.length);
      out.write(" Review)</span></h2>\n");
      out.write("                ");
if (all.length > 0) {
                    for (int i = 0; i < all.length; i++) {
                        UserStaff users = user.selectRecord(all[i].getUserID().getUserID());
                        PicRating[] pic = null;
                        pic = ratingRecord.getPicRating(all[i].getRatingID());
                
      out.write("\n");
      out.write("                <div class=\"eachOfReview\">\n");
      out.write("                    <div class=\"userImg\">\n");
      out.write("                        <img class=\"imgUser\" src=\"../image/");
      out.print( (users.getPictureName() != null) ? users.getPictureName() : "defaultProfile.png");
      out.write("\" alt=\"User Image\" width=\"100px\" height=\"100px\" />\n");
      out.write("                    </div>\n");
      out.write("                    <div class=\"ratingDetail\">\n");
      out.write("                        <div class=\"name\">\n");
      out.write("                            <b>");
      out.print(users.getUsername());
      out.write("</b>\n");
      out.write("                        </div>\n");
      out.write("                        <div class=\"starUser\">\n");
      out.write("                            ");

                                int empty = 5 - all[i].getRate();
                                for (int j = 0; j < all[i].getRate(); j++) { 
      out.write("\n");
      out.write("                            <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"18\" height=\"18\" fill=\"currentColor\" class=\"star\" viewBox=\"0 0 16 16\">\n");
      out.write("                            <path d=\"M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z\"/>\n");
      out.write("                            </svg>\n");
      out.write("                            ");
}
                                for (int j = 0; j < empty; j++) { 
      out.write("\n");
      out.write("                            <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"18\" height=\"18\" fill=\"currentColor\" class=\"star\" viewBox=\"0 0 16 16\">\n");
      out.write("                            <path d=\"M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z\"/>\n");
      out.write("                            </svg>\n");
      out.write("                            ");
}
      out.write("\n");
      out.write("                        </div>\n");
      out.write("                        ");
 if (!all[i].getContent().isEmpty()) {
      out.write("\n");
      out.write("                        <div class=\"content\">\n");
      out.write("                            ");
      out.print( all[i].getContent());
      out.write("\n");
      out.write("                        </div>\n");
      out.write("                        ");
 } 
      out.write("\n");
      out.write("                        ");
if (pic.length > 0) { 
      out.write("\n");
      out.write("                        <span class=\"img\">Images:</span>\n");
      out.write("                        ");

                            for (int j = 0; j < pic.length; j++) {
      out.write("\n");
      out.write("                        <div class=\"ratingImg\">\n");
      out.write("                            <img src=\"../image/");
      out.print(pic[j].getPicName());
      out.write("\" width=\"10%\">\n");
      out.write("                        </div>\n");
      out.write("                        ");
}
                            }
      out.write("\n");
      out.write("                        <div class=\"dateTime\">\n");
      out.write("                            ");
      out.print(all[i].getDateTimeformat());
      out.write("\n");
      out.write("                        </div>\n");
      out.write("                        ");
if (all[i].getReply() != null) {
      out.write("\n");
      out.write("                        <div>\n");
      out.write("                            ");
      out.print(all[i].getReply());
      out.write("\n");
      out.write("                        </div>\n");
      out.write("                        ");
}
      out.write("\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("                ");
} } else {
      out.write("\n");
      out.write("                <div style='margin-left:60px;'>\n");
      out.write("                    <p style='font-size: 20px;color:grey;'>\n");
      out.write("                        No rating yet. Let's start ordering products and leave your review to share the ordering experience with other customers.\n");
      out.write("                    </p>\n");
      out.write("                </div>\n");
      out.write("                ");
}
      out.write("\n");
      out.write("            </section>\n");
      out.write("        </section>\n");
      out.write("        ");
 }
      out.write("\n");
      out.write("        <script>\n");
      out.write("            $('#add-Cart').submit(function (event) {\n");
      out.write("                event.preventDefault();\n");
      out.write("                console.log(\"Add to cart is called\");\n");
      out.write("\n");
      out.write("                var formData = new FormData();\n");
      out.write("                $(this).serializeArray().forEach(function (item) {\n");
      out.write("                    formData.append(item.name, item.value);\n");
      out.write("                    console.log(item.value);\n");
      out.write("                });\n");
      out.write("                console.log(formData);\n");
      out.write("\n");
      out.write("                $.ajax({\n");
      out.write("                    url: 'maintainCartControl',\n");
      out.write("                    type: 'POST',\n");
      out.write("                    data: formData,\n");
      out.write("                    processData: false,\n");
      out.write("                    contentType: false,\n");
      out.write("                    success: function (response) {\n");
      out.write("                        if (response.error) {\n");
      out.write("                            alert('Error add to cart');\n");
      out.write("                        } else {\n");
      out.write("                            alert(\"Added to cart successfully!\");\n");
      out.write("                            updateCartCount();\n");
      out.write("                        }\n");
      out.write("                        console.log(response);\n");
      out.write("                    },\n");
      out.write("                    error: function (xhr, status, error) {\n");
      out.write("                        alert('There is an error in add to cart');\n");
      out.write("                        console.error('Error', error);\n");
      out.write("                    }\n");
      out.write("                });\n");
      out.write("            });\n");
      out.write("\n");
      out.write("            function updateCartCount() {\n");
      out.write("                fetch(\"maintainCartControl\")\n");
      out.write("                        .then(response => {\n");
      out.write("                            if (!response.ok) {\n");
      out.write("                                throw new Error(\"Network response was not ok\");\n");
      out.write("                            }\n");
      out.write("                            return response.text();\n");
      out.write("                        })\n");
      out.write("                        .then(cartCount => {\n");
      out.write("                            var cartCountElement = document.getElementById(\"cartCount\");\n");
      out.write("                            if (cartCountElement) {\n");
      out.write("                                cartCountElement.textContent = cartCount.trim(); // Update cart count\n");
      out.write("                            }\n");
      out.write("                        })\n");
      out.write("                        .catch(error => {\n");
      out.write("                            console.error(\"Fetch error:\", error);\n");
      out.write("                        });\n");
      out.write("            }\n");
      out.write("        </script>\n");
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
}
