package org.techub.Clientapplication;
import java.util.*;

import org.techub.Helper.BankHelper;
import org.techub.Model.BankModel;
import org.techub.Service.ValidateadminService;
import org.techub.Service.ValidateadminServiceImp;
public class ClientApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		do
		{
			System.out.println("1.admin login");
			System.out.println("Enter choice");
			int ch=sc.nextInt();
			switch(ch)
			{
			case 1:
				      sc.nextLine();
				      System.out.println("enter username and password");
				      String username=sc.nextLine();
				      String password=sc.nextLine();
				       ValidateadminService validservice=new ValidateadminServiceImp();
				       BankModel bmodel=new BankModel();
				      
				       bmodel.setUsername(username);
				       bmodel.setPassword(password);
				       boolean b=validservice.verifyAdminlogin(bmodel);
				       if(b)
				       {
				    	   System.out.println("login succesfully");
				    	   BankHelper.startWorking();
				       }
				       else
				       {
				    	   System.out.println("login not  succesfully");
				       }
				break;
				
				default:
					System.out.println("invalid choice");
			}
			
		}while(true);
		
	}

}
