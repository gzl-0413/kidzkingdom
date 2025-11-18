Account use to login:

Customer site:
1. 
Username: Ddd Ee Ffffdasd
Password: Abcd1234!

Admin site:
1. (Manager)
Username: ManagerAccount789
Password: Abcd1234!
2. (Staff)
Username: Aaa Bbbbb Cccc
Password: Abcd1234!

jar file (lib):
1. gson-2.8.5.jar
2. commons-io-2.11.0.jar
3. commons-lang3-3.14.0.jar
4. commons-fileupload-1.5.jar
5. activation.jar
6. ativation-jaf1.1.1.jar
7. javax.mail.jar
8. derbyclient.jar

JDK:
Use Oracle OpenJDK 21.0.2+13
Download this though Apache Netbean

change need to make for send email purpose:
open your glassfish server file in file explorer
GlassFish_Server > glassfish > modules > endorsed 
then replace the file with the file name below which provide in kidzKingdom_lib folder:
grizzly-npn-bootstrap.jar

databse insert sequence:
1. custStaff
2. category
3. product
4. pic
5. discount
6. discountPorductList
7. orderTable
8. payment
9. orderList
10. rating
11. picRating
12. faq
