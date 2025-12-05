package org.techub.repository;

import java.util.List;

import org.techub.Model.BranchModel;

public interface BranchMasterRepo {
	   boolean isSaveAddBranch(BranchModel model);
	   public List<BranchModel> getAllBranch();
	   boolean isDeleteBranch(int brId);
	   public BranchModel updateBranch(BranchModel model);
}
