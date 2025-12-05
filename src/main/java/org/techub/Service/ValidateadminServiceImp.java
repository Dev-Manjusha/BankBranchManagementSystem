package org.techub.Service;

import org.techub.Model.BankModel;
import org.techub.repository.*;
public class ValidateadminServiceImp implements ValidateadminService {
	 ValidateadminRepo validrepo=new  ValidateadminRepoImp();
	@Override
	public boolean verifyAdminlogin(BankModel model) {
		
		boolean b=validrepo.validateAdminlogin(model);
		return b;
	}

	
	

}
