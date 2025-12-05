package org.techub.repository;

import java.util.List;

import org.techub.Model.EmpCategoryModel;

public interface EmpCategoryRepo {
	boolean isSaveAddCategory(EmpCategoryModel model);
    public List<EmpCategoryModel> getAllCategory();
    public boolean isDeleteCategory(int cid);
    public EmpCategoryModel updateCategory(EmpCategoryModel model);
}
