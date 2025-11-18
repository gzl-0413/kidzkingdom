package org.apache.jsp.staff;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import controller.MaintainProductControl;
import domain.Category;
import domain.Product;
import domain.Pic;
import java.util.*;
import javax.servlet.RequestDispatcher;

public final class product_005fedit_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      			"product_edit_error.jsp", true, 8192, true);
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
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Product</title>\n");
      out.write("        <link href=\"../css/staff_product_nav.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css\">\n");
      out.write("        <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css\" />\n");
      out.write("        <link href=\"../css/product_edit.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js\"></script>\n");
      out.write("        <script src=\"../js/product_edit.js\" type=\"text/javascript\"></script>\n");
      out.write("        <link href=\"../css/staff_form.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "staff_header.jsp", out, false);
      out.write("\n");
      out.write("\n");
      out.write("        ");

            String prodID = request.getParameter("id");
            prodRecord = categoryList.getProductRecord(prodID);
            ctgRecord = categoryList.getCategoryRecordFromProduct(prodID);
            String mainPic = "";
            if(prodRecord == null){
                RequestDispatcher dispatcher = request.getRequestDispatcher("product_edit_error.jsp");
                dispatcher.forward(request, response);
            } else {
                for (Pic pic : prodRecord.getPicList()) {
                    if (pic.getMainImg()) {
                        mainPic = pic.getPicName();
                    }
                }
        
      out.write("\n");
      out.write("        <script>setTitle('");
      out.print( prodRecord.getProductName());
      out.write("');</script>\n");
      out.write("\n");
      out.write("        <section class=\"main-content\">\n");
      out.write("            <div id=\"nav\">\n");
      out.write("                <nav>\n");
      out.write("                    <ul>\n");
      out.write("                        <li><a href=\"staff_product.jsp\">Product</a></li>\n");
      out.write("                        <li><a href=\"staff_category.jsp\">Category</a></li>\n");
      out.write("                    </ul> \n");
      out.write("                </nav>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <h1>Product</h1>\n");
      out.write("\n");
      out.write("            <form class=\"staff-form\" name=\"prod-form\" id=\"prod-form\" method=\"POST\" enctype=\"multipart/form-data\">\n");
      out.write("                <table>\n");
      out.write("                    <tr>\n");
      out.write("                        <td colspan=\"2\">\n");
      out.write("                            <ul class=\"errMsg\" id=\"productErrMsg\"></ul>\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr>\n");
      out.write("                        <td style=\"width: 250px;\">Main Picture: </td>\n");
      out.write("                        <td id=\"mainPic\">\n");
      out.write("                            <img src=\"../image/");
      out.print( mainPic );
      out.write("\" /> \n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr>\n");
      out.write("                        <td>Description Picture(s): </td>\n");
      out.write("                        <td>\n");
      out.write("                            <aside class=\"img-bar\">\n");
      out.write("                                ");

                                    for(Pic pic: prodRecord.getPicList()){
                                        if(!pic.getPicName().equals(mainPic)){ 
                                
      out.write("\n");
      out.write("                                <img src=\"../image/");
      out.print( pic.getPicName() );
      out.write("\" alt=\"\"/>\n");
      out.write("                                ");

                                        }
                                    }
                                
      out.write("                            \n");
      out.write("                                <i id=\"leftArrow\" class=\"arrow fas fa-chevron-left\"></i> \n");
      out.write("                                <i id=\"rightArrow\" class=\"arrow fas fa-chevron-right\"></i>\n");
      out.write("                            </aside>\n");
      out.write("                            <button type=\"button\" name=\"modifyPicBtn\" id='modifyPicBtn' class=\"extraBtn\">\n");
      out.write("                                <i class=\"fa-solid fa-pen-to-square\"></i>\n");
      out.write("                                Modify Picture\n");
      out.write("                            </button>\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr>\n");
      out.write("                        <td>Product ID: </td>\n");
      out.write("                        <td>\n");
      out.write("                            <input type=\"text\" name=\"diplayProdID\" value=\"");
      out.print( prodRecord.getProductID() );
      out.write("\" disabled=\"disabled\" />\n");
      out.write("                            <input type=\"hidden\" name=\"prodID\" value=\"");
      out.print( prodRecord.getProductID() );
      out.write("\" disabled=\"disabled\"/>\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr>\n");
      out.write("                        <td>Product Name: <span class=\"important\">*</span></td>\n");
      out.write("                        <td>\n");
      out.write("                            <input type=\"text\" name=\"productName\" value=\"");
      out.print( prodRecord.getProductName() );
      out.write("\" disabled=\"disabled\" required />\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr>\n");
      out.write("                        <td>Product Description: <span class=\"important\">*</span></td>\n");
      out.write("                        <td>\n");
      out.write("                            <textarea name=\"productDescription\" rows=\"20\" cols=\"80\" disabled=\"disabled\" required>\n");
      out.write("                                ");
      out.print( prodRecord.getDescribe() );
      out.write("\n");
      out.write("                            </textarea>\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr>\n");
      out.write("                        <td>Category: <span class=\"important\">*</span></td>\n");
      out.write("                        <td>\n");
      out.write("                            <div class=\"output\">\n");
      out.write("                                <input type=\"text\" name=\"displayCtg\" value=\"");
      out.print( ctgRecord.getCategoryName() );
      out.write("\" disabled=\"disabled\" />\n");
      out.write("                            </div>\n");
      out.write("                            <div class=\"selection\">\n");
      out.write("                                <select name=\"category\" id=\"category\" disabled>\n");
      out.write("                                    ");
 ArrayList<Category> list = categoryList.getAllRecord();
                                        if (list.isEmpty()) {
                                    
      out.write("\n");
      out.write("                                    <option value=\"\">No Category</option>\n");
      out.write("                                    ");
 } else {
                                        for(Category ctg : list){ 
                                            if(ctg.getCategoryID().equals(ctgRecord.getCategoryID())){
                                    
      out.write("\n");
      out.write("                                    <option value=\"");
      out.print( ctg.getCategoryID() );
      out.write("\" selected>");
      out.print( ctg.getCategoryName() );
      out.write("</option>\n");
      out.write("                                        ");
 } else { 
      out.write("\n");
      out.write("                                    <option value=\"");
      out.print( ctg.getCategoryID() );
      out.write('"');
      out.write('>');
      out.print( ctg.getCategoryName() );
      out.write("</option>\n");
      out.write("                                    ");
  } } } 
      out.write("\n");
      out.write("                                </select>\n");
      out.write("\n");
      out.write("                                <button type=\"button\" name=\"btnAddNew\" id='btnAddNew' class=\"extraBtn\">\n");
      out.write("                                    <i class=\"fa fa-plus\" aria-hidden=\"true\"></i>\n");
      out.write("                                    Add\n");
      out.write("                                </button>\n");
      out.write("                            </div>\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr>\n");
      out.write("                        <td>Price (RM) : <span class=\"important\">*</span></td>\n");
      out.write("                        <td>\n");
      out.write("                            <input type=\"number\" name=\"price\" min=\"0\" step=\"0.10\" value=\"");
      out.print( prodRecord.getPrice() );
      out.write("\" disabled required/>                            \n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr>\n");
      out.write("                        <td>Balance in Stock : <span class=\"important\">*</span></td>\n");
      out.write("                        <td>\n");
      out.write("                            <input type=\"number\" name=\"stock\" min=\"0\" step=\"1\" value=\"");
      out.print( prodRecord.getStock() );
      out.write("\" disabled required/>\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr>\n");
      out.write("                        <td>Age Group: <span class=\"important\">*</span></td>\n");
      out.write("                        <td>\n");
      out.write("                            <div class=\"output\">\n");
      out.write("                                <input type=\"text\" name=\"displayAgeGroup\" value=\"");
      out.print( prodRecord.ageGroupStr(prodRecord.getAgeGroup()) );
      out.write("\" disabled=\"disabled\" />\n");
      out.write("                            </div>\n");
      out.write("                            <div class=\"selection\">\n");
      out.write("                                <select name=\"ageGroup\" disabled>\n");
      out.write("                                    ");
  for(int i = 1; i < 5; i++){ 
                                            if(prodRecord.getAgeGroup() == i){
                                    
      out.write("\n");
      out.write("                                    <option value=\"");
      out.print( i );
      out.write("\" selected>");
      out.print( prodRecord.ageGroupStr(i) );
      out.write("</option>\n");
      out.write("                                    ");
      } else { 
      out.write("\n");
      out.write("                                    <option value=\"");
      out.print( i );
      out.write('"');
      out.write('>');
      out.print( prodRecord.ageGroupStr(i) );
      out.write("</option>\n");
      out.write("                                    ");
 } } 
      out.write("\n");
      out.write("                                </select>\n");
      out.write("                            </div>\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                </table>\n");
      out.write("\n");
      out.write("                ");
      out.write("\n");
      out.write("                <div class=\"btn\" id=\"statusField\">\n");
      out.write("                    <button type=\"button\" name=\"modify\" id=\"modifyBtn\" class=\"addNew\">\n");
      out.write("                        <i class=\"fa-solid fa-pen-to-square\"></i>\n");
      out.write("                        Modify Product\n");
      out.write("                    </button>\n");
      out.write("                    <button type=\"button\" name=\"delete\" id=\"delete\" class=\"cancelAdd\">\n");
      out.write("                        <i class=\"fa-solid fa-trash-can\"></i>\n");
      out.write("                        Delete Product\n");
      out.write("                    </button>\n");
      out.write("                    <button type=\"button\" name=\"exit\" id=\"exit\" class=\"addNew\" onclick=\"window.location.href = 'staff_product.jsp';\">\n");
      out.write("                        <i class=\"fa-solid fa-right-from-bracket\"></i>\n");
      out.write("                        Exit\n");
      out.write("                    </button> \n");
      out.write("                </div>\n");
      out.write("\n");
      out.write("                <div class=\"btn\" id=\"modifyField\">\n");
      out.write("                    <input type=\"hidden\" name=\"action\" value=\"updateProd\" />\n");
      out.write("                    <input type=\"hidden\" name=\"oldCtg\" value=\"");
      out.print( ctgRecord.getCategoryID() );
      out.write("\" />\n");
      out.write("                    <button type=\"submit\" name=\"modifyProd\" id=\"modifyProd\"  class=\"addNew\" >                        \n");
      out.write("                        Confirm\n");
      out.write("                    </button>\n");
      out.write("                    <button type=\"button\" name=\"cancelModifyProd\" id=\"cancelModifyProd\" class=\"cancelAdd\">\n");
      out.write("                        Cancel\n");
      out.write("                    </button>\n");
      out.write("                </div>\n");
      out.write("            </form>\n");
      out.write("\n");
      out.write("            <section class=\"modal\" id=\"category-modal\">\n");
      out.write("                <form name=\"add-category\" id=\"add-category\" enctype=\"multipart/form-data\">\n");
      out.write("                    <h1>Add Category</h1>\n");
      out.write("                    <input type=\"button\" value=\"&times;\" name=\"closeCtg\" id=\"closeCtg\" class=\"closebtn\"/>\n");
      out.write("                    <table>\n");
      out.write("                        <tr>\n");
      out.write("                            <td class=\"errMsg\" id=\"categoryErrMsg\"  colspan=\"2\"></td>\n");
      out.write("                        </tr>\n");
      out.write("                        <tr>\n");
      out.write("                            <td>Category Name: <span class=\"important\">*</span></td>\n");
      out.write("                            <td><input type=\"text\" name=\"newCategory\" value=\"\" id=\"newCategory\" required/></td>\n");
      out.write("                        </tr>\n");
      out.write("                    </table>\n");
      out.write("\n");
      out.write("                    <div class=\"btn\">    \n");
      out.write("                        <input type=\"hidden\" name=\"action\" value=\"addCategory\" />                                        \n");
      out.write("                        <input type=\"submit\" value=\"Add\" name=\"addCategory\" id=\"addCategory\" class=\"addNew\" />\n");
      out.write("                        <input type=\"button\" value=\"Cancel\" name=\"cancelAddCategory\" id=\"cancelAddCategory\" class=\"cancelAdd\"/>\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                </form>\n");
      out.write("            </section>\n");
      out.write("            \n");
      out.write("            <section class=\"modal\" id=\"modifyPic-modal\">\n");
      out.write("                <form name=\"modifyPicForm\" id=\"modifyPicForm\" enctype=\"multipart/form-data\">\n");
      out.write("                    <h1>Product Picture</h1>\n");
      out.write("                    <input type=\"button\" value=\"&times;\" name=\"closePic\" id=\"closePic\" class=\"closebtn\"/>\n");
      out.write("                    <table>\n");
      out.write("                        <tr>\n");
      out.write("                            <td style=\"width: 250px;\">\n");
      out.write("                                Product Main Picture: <span class=\"important\">*</span><br/>                            \n");
      out.write("                            </td>\n");
      out.write("                            <td>\n");
      out.write("                                <input type=\"file\" id=\"mainImg\" name=\"mainImg\" accept=\"image/jpeg, image/png, image/jpg\" required />\n");
      out.write("                                <div class=\"main-image-display\"></div>\n");
      out.write("                            </td>\n");
      out.write("                        </tr>\n");
      out.write("                        <tr>\n");
      out.write("                            <td>\n");
      out.write("                                Product Description Picture(s): <span class=\"important\">*</span><br/>\n");
      out.write("                                <small>**Allow multiple product pictures</small>\n");
      out.write("                            </td>\n");
      out.write("                            <td>\n");
      out.write("                                <input type=\"file\" id=\"images\" name=\"images\" multiple accept=\"image/jpeg, image/png, image/jpg\" />\n");
      out.write("                                <div class=\"image-display\"></div>\n");
      out.write("                            </td>\n");
      out.write("                        </tr>\n");
      out.write("                    </table>\n");
      out.write("\n");
      out.write("                    <div class=\"btn\">\n");
      out.write("                        <input type=\"hidden\" name=\"prodID\" value=\"");
      out.print( prodRecord.getProductID() );
      out.write("\" />\n");
      out.write("                        <input type=\"hidden\" name=\"action\" value=\"modifyPic\" />\n");
      out.write("                        <input type=\"submit\" value=\"Confirm\" name=\"modifyPic\" id=\"modifyPic\" class=\"addNew\" />\n");
      out.write("                        <input type=\"button\" value=\"Cancel\" name=\"cancelModifyPic\" id=\"cancelModifyPic\" class=\"cancelAdd\"/>\n");
      out.write("                    </div>\n");
      out.write("                </form>\n");
      out.write("            </section>\n");
      out.write("        </section>\n");
      out.write("        ");
 } 
      out.write("\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "staff_footer.jsp", out, false);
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
