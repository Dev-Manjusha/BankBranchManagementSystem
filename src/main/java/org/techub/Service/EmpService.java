package org.techub.Service;
import org.techub.Model.*;
import java.util.List;
public interface EmpService {
    boolean isAddeEmpunderbranchcategory(EmpModel model);
    public List<EmpModel> getAllEmpByBranch();
    public List<EmpModel> getAllEmpByLocation();
    public List<EmpModel> getAllEmpByCategory();
    boolean isDeleteEmp(int eid);
    public EmpModel updateEmp(EmpModel model); 
}
