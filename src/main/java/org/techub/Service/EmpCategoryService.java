package org.techub.Service;
import org.techub.Model.*;
import java.util.List;
public interface EmpCategoryService {
    boolean isSaveAddCategory(EmpCategoryModel model);
    public List<EmpCategoryModel> getAllCategory();
    public boolean isDeleteCategory(int cid);
    public EmpCategoryModel updateCategory(EmpCategoryModel model);
}
