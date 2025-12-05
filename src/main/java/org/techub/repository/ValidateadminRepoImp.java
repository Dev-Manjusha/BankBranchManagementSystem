package org.techub.repository;
import org.techub.Model.*;

import org.techub.dbconfig.Dbinitialize;
public class ValidateadminRepoImp extends Dbinitialize implements ValidateadminRepo {

	@Override
	public boolean validateAdminlogin(BankModel model) {
		try {
			   stmt=conn.prepareStatement("select *from adminlogin where username=? and password=?");
			   stmt.setString(1,model.getUsername());
			   stmt.setString(2, model.getPassword());
			   rs=stmt.executeQuery();
			   if(rs.next())
			   {
				   return true;
			   }
			   else
			   {
				   return false;
			   }
			
		}
		catch(Exception ex)
		{
			System.out.println("Error ex:"+ex);
		}
		return false;
	}

	
	

	
}
    

