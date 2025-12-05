package org.techub.Service;

import java.util.List;
import org.techub.repository.*;
import org.techub.Model.BranchModel;

public class BranchMasterServiceImp implements BranchMasterService {
	BranchMasterRepo Brepo=new BranchMasterRepoImp();
	@Override
	public boolean isSaveAddBranch(BranchModel model) {
		boolean  b=Brepo.isSaveAddBranch(model);
		return b;
	}

	@Override
	public List<BranchModel> getAllBranch() {
		
		return Brepo.getAllBranch();
	}

	@Override
	public boolean isDeleteBranch(int brId) {
		
		return Brepo.isDeleteBranch(brId) ;
	}

	@Override
	public BranchModel updateBranch(BranchModel model) {
		
		return Brepo.updateBranch(model);
	}

}
