package org.techub.Service;

import java.util.List;
import org.techub.repository.*;
import org.techub.Model.EmpCategoryModel;

public class EmpCategoryServiceImp implements EmpCategoryService {
	 EmpCategoryRepo ERepo=new EmpCategoryRepoImp();
	@Override
	public boolean isSaveAddCategory(EmpCategoryModel model) {
		boolean b=ERepo.isSaveAddCategory(model);
		return b;
	}

	@Override
	public List<EmpCategoryModel> getAllCategory() {
		// TODO Auto-generated method stub
		return ERepo.getAllCategory();
	}

	@Override
	public boolean isDeleteCategory(int cid) {
		
		return ERepo.isDeleteCategory(cid);
	}

	@Override
	public EmpCategoryModel updateCategory(EmpCategoryModel model) {
		
		return ERepo.updateCategory(model);
	}

}
