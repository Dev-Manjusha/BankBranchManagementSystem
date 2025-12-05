package org.techub.Service;
import org.techub.Model.*;
import java.util.*;
public interface BranchMasterService {
   boolean isSaveAddBranch(BranchModel model);
   public List<BranchModel> getAllBranch();
   boolean isDeleteBranch(int brId);
   public BranchModel updateBranch(BranchModel model);
}
