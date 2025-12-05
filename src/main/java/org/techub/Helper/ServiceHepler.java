package org.techub.Helper;
import org.techub.Service. EmpCategoryService;
import org.techub.Service.BranchMasterService;
import org.techub.Service.BranchMasterServiceImp;
import org.techub.Service. EmpCategoryServiceImp;
import org.techub.Service.*;
public class ServiceHepler {
   static BranchMasterService Bservice=new BranchMasterServiceImp();
   static LocationService Lservice=new LocationServiceImp();
   static EmpCategoryService Cservice=new EmpCategoryServiceImp();
   static EmpService Eservice=new EmpServiceImp();
}
