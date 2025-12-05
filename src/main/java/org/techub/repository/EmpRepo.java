package org.techub.repository;

import java.util.List;

import org.techub.Model.EmpModel;

public interface EmpRepo {
	    boolean isAddeEmpunderbranchcategory(EmpModel model);
	    public List<EmpModel> getAllEmpByBranch();
	    public List<EmpModel> getAllEmpByLocation();
	    public List<EmpModel> getAllEmpByCategory();
	    boolean isDeleteEmp(int eid);
	    public EmpModel updateEmp(EmpModel model); 
}
