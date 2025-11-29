package testdtdri;

import org.testng.annotations.Test;

import basedtdri.Baseclss;
import pagedtdr.Pageclssdtdr;
import utitlitesdtdr.Utilitydr;

public class TestFBdtdr extends Baseclss {
@Test
public void verifyLoginwithVlidCred()
{
	Pageclssdtdr ob=new Pageclssdtdr(driver);
	// reading data from excel file by specifying path
	String x1="C:\\Users\\nasmi\\Music\\Software Testing\\Works\\datadriven.xlsx";
	String Sheet="Sheet1";
	int rowCount=Utilitydr.getRowCount(x1, Sheet);
	for(int i=1;i<rowCount;i++)
	{
		String UserName=Utilitydr.getCellValue(x1, Sheet, i, 0);
        System.out.println("username---"+UserName);
     String Pwd=Utilitydr.getCellValue(x1, Sheet, i, 1);
      System.out.println("password---"+Pwd);
     //Passing Username and password as parameters
     ob.setValues(UserName, Pwd);
  //Submitting the data by clicking on login button                   
      ob.login();
     
     
     
     String expectedurl="https://www.facebook.com/login/?privacy_mutation_token=eyJ0eXBlIjowLCJjcmVhdGlvbl90aW1lIjoxNjIwMzg4MTQ0LCJjYWxsc2l0ZV9pZCI6MzgxMjI5MDc5NTc1OTQ2fQ%3D%3D";
	  String actualurl= driver.getCurrentUrl();
	  
	     if(actualurl.equals(expectedurl))
	     {
	    	System.out.println("pass");
	     }else
	     {
	    	System.out.println("fail");
	     }
      


	}
}

}
