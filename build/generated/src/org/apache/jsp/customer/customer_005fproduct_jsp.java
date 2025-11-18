package org.apache.jsp.customer;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import controller.MaintainProductControl;
import domain.Category;
import domain.Product;
import domain.Pic;
import java.util.*;

public final class customer_005fproduct_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      controller.MaintainProductControl categoryRecord = null;
      synchronized (_jspx_page_context) {
        categoryRecord = (controller.MaintainProductControl) _jspx_page_context.getAttribute("categoryRecord", PageContext.PAGE_SCOPE);
        if (categoryRecord == null){
          categoryRecord = new controller.MaintainProductControl();
          _jspx_page_context.setAttribute("categoryRecord", categoryRecord, PageContext.PAGE_SCOPE);
        }
      }
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Product</title>\n");
      out.write("        <link href=\"../css/customer_product.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js\"></script>\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css\">\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css\" />\n");
      out.write("        <script src=\"../js/customer_product.js\" type=\"text/javascript\"></script>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "customer_header.jsp", out, false);
      out.write(" \n");
      out.write("\n");
      out.write("        <section class=\"main-content\">\n");
      out.write("            <div class=\"heading\">\n");
      out.write("                <a href=\"customer_product.jsp\">\n");
      out.write("                    <img src=\"../image/product_heading.png\" alt=\"product\"/>\n");
      out.write("                </a>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            ");

                ArrayList<Category> categoryList = categoryRecord.getAllRecord();
                if (categoryList.isEmpty()) {
            
      out.write("\n");
      out.write("            <div id=\"empty-list\">\n");
      out.write("                <b >Sorry, Not Product Found </b> <br/>\n");
      out.write("                <span id=\"linkHome\"><a href=\"homepage.jsp\">Back To Home?</a></span>\n");
      out.write("            </div>\n");
      out.write("            \n");
      out.write("            ");
  } else { 
      out.write("\n");
      out.write("            <section class=\"search\">\n");
      out.write("                <input type=\"text\" id=\"search\" name=\"search\" placeholder=\"🔍 Enter Product ID or Product Name want to search\" />\n");
      out.write("            </section>\n");
      out.write("\n");
      out.write("            <aside class=\"search-bar\">\n");
      out.write("                <div class=\"main-bar\">\n");
      out.write("                    <button class=\"main-list\" onclick=\"showList('ctg');\">\n");
      out.write("                        Category <span class=\"drop-bar\" id=\"ctgList-bar\"><i class=\"fa-solid fa-angle-down\"></i></span>\n");
      out.write("                    </button>\n");
      out.write("                    <div id=\"category-bar\" class=\"drop-down-list\">\n");
      out.write("                        <p>\n");
      out.write("                            <input type=\"checkbox\" class=\"chkBox\" name=\"ctgType\" id=\"allCtg\" value=\"*\" checked/>\n");
      out.write("                            <label for=\"allCtg\">All</label>\n");
      out.write("                        </p>\n");
      out.write("                        ");
      //  c:forEach
      org.apache.taglibs.standard.tag.rt.core.ForEachTag _jspx_th_c_forEach_0 = (org.apache.taglibs.standard.tag.rt.core.ForEachTag) _jspx_tagPool_c_forEach_var_items.get(org.apache.taglibs.standard.tag.rt.core.ForEachTag.class);
      _jspx_th_c_forEach_0.setPageContext(_jspx_page_context);
      _jspx_th_c_forEach_0.setParent(null);
      _jspx_th_c_forEach_0.setItems( categoryList );
      _jspx_th_c_forEach_0.setVar("list");
      int[] _jspx_push_body_count_c_forEach_0 = new int[] { 0 };
      try {
        int _jspx_eval_c_forEach_0 = _jspx_th_c_forEach_0.doStartTag();
        if (_jspx_eval_c_forEach_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
          do {
            out.write("\n");
            out.write("                            <p>                                    \n");
            out.write("                                <input type=\"checkbox\" class=\"chkBox\" name=\"ctgType\" id=\"");
            out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${list.categoryID}", java.lang.String.class, (PageContext)_jspx_page_context, null));
            out.write("\" value=\"");
            out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${list.categoryID}", java.lang.String.class, (PageContext)_jspx_page_context, null));
            out.write("\" />                                    \n");
            out.write("                                <label for=\"");
            out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${list.categoryID}", java.lang.String.class, (PageContext)_jspx_page_context, null));
            out.write('"');
            out.write('>');
            out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${list.categoryName}", java.lang.String.class, (PageContext)_jspx_page_context, null));
            out.write("</label>\n");
            out.write("                            </p>\n");
            out.write("                        ");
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
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                    <button class=\"main-list\" onclick=\"showList('age');\">\n");
      out.write("                        Age Group <span class=\"drop-bar\" id=\"ctgList-bar\"><i class=\"fa-solid fa-angle-down\"></i></span>\n");
      out.write("                    </button>\n");
      out.write("                    <div id=\"age-bar\" class=\"drop-down-list\">\n");
      out.write("                        <p>\n");
      out.write("                            <input type=\"checkbox\" class=\"chkBox\" name=\"ageGroup\" id=\"allAge\" value=\"*\" checked/>\n");
      out.write("                            <label for=\"allAge\">All</label>\n");
      out.write("                        </p>\n");
      out.write("                        ");
  String[] ageGroup = {"0-2 Years", "3-4 Years", "5-7 Years", "8+ Years"};
                                for(int i = 0; i < ageGroup.length; i++){ 
      out.write("\n");
      out.write("                        <p>\n");
      out.write("                            <input type=\"checkbox\" class=\"chkBox\" name=\"ageGroup\" id=\"");
      out.print( ageGroup[i] );
      out.write("\" value=\"");
      out.print( i + 1 );
      out.write("\" />\n");
      out.write("                            <label for=\"");
      out.print( ageGroup[i] );
      out.write('"');
      out.write('>');
      out.print( ageGroup[i] );
      out.write("</label>\n");
      out.write("                        </p>\n");
      out.write("                        ");
  } 
      out.write("\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                    <button class=\"main-list\" onclick=\"showList('price');\">\n");
      out.write("                        Price <span class=\"drop-bar\" id=\"ctgList-bar\"><i class=\"fa-solid fa-angle-down\"></i></span>\n");
      out.write("                    </button>\n");
      out.write("                    <div id=\"price-bar\" class=\"drop-down-list\">\n");
      out.write("                        <p>\n");
      out.write("                            <input type=\"checkbox\" class=\"chkBox\" name=\"priceGroup\" id=\"allPrice\" value=\"*\" checked/>\n");
      out.write("                            <label for=\"allPrice\">All</label>\n");
      out.write("                        </p>\n");
      out.write("                        ");
  double[] priceGroup = {49.99, 99.99, 149.99, 199.99};
                            for(int i = 0; i <= priceGroup.length; i++){       
                                String price;
                                if(i != priceGroup.length){
                                    price = String.format("%.2f", priceGroup[i]);
                                } else {
                                    price = "";
                                }
                                if(i == 0){
                        
      out.write("\n");
      out.write("                        <p>\n");
      out.write("                            <input type=\"checkbox\" class=\"chkBox\" name=\"priceGroup\" id=\"");
      out.print( price );
      out.write("\" value=\"");
      out.print( price );
      out.write("\" />\n");
      out.write("                            <label for=\"");
      out.print( price );
      out.write("\">RM 0 to ");
      out.print( price );
      out.write("</label>\n");
      out.write("                        </p>  \n");
      out.write("                        ");
  } else if (i == priceGroup.length) { 
      out.write("\n");
      out.write("                        <p>\n");
      out.write("                            <input type=\"checkbox\" class=\"chkBox\" name=\"priceGroup\" id=\"200.00\" value=\"200.00\" />\n");
      out.write("                            <label for=\"200.00\">RM 200+</label>\n");
      out.write("                        </p>\n");
      out.write("                        ");
  } else {
                                double previousVal = priceGroup[i - 1] + 0.01;
                                String previourStr = String.format("%.0f", previousVal);
                        
      out.write("\n");
      out.write("                        <p>\n");
      out.write("                            <input type=\"checkbox\" class=\"chkBox\" name=\"priceGroup\" id=\"");
      out.print( price );
      out.write("\" value=\"");
      out.print( price );
      out.write("\" />\n");
      out.write("                            <label for=\"");
      out.print( price );
      out.write("\">RM ");
      out.print( previourStr + " to " + price );
      out.write("</label>\n");
      out.write("                        </p>\n");
      out.write("                        ");
  } }
      out.write("\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </aside>\n");
      out.write("\n");
      out.write("            <section class=\"product-display\"></section>\n");
      out.write("            ");
 } 
      out.write("\n");
      out.write("        </section>\n");
      out.write("\n");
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
