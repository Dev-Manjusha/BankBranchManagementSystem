package org.techub.Service;

import java.util.List;
import org.techub.repository.*;
import org.techub.Model.EmpModel;

public class EmpServiceImp implements  EmpService {
     EmpRepo ERepo=new EmpRepoImp();
	@Override
	public boolean isAddeEmpunderbranchcategory(EmpModel model) {
		boolean b=ERepo.isAddeEmpunderbranchcategory(model);
		return b;
	}

	@Override
	public List<EmpModel> getAllEmpByBranch() {
	
		return ERepo.getAllEmpByBranch();
	}

	@Override
	public List<EmpModel> getAllEmpByLocation() {
		
		return ERepo.getAllEmpByLocation();
	}

	@Override
	public List<EmpModel> getAllEmpByCategory() {
		
		return ERepo.getAllEmpByCategory();
	}

	@Override
	public boolean isDeleteEmp(int eid) {
		// TODO Auto-generated method stub
		return ERepo.isDeleteEmp(eid);
	}

	@Override
	public EmpModel updateEmp(EmpModel model) {
		return ERepo.updateEmp(model);
		
	}

	
	
}