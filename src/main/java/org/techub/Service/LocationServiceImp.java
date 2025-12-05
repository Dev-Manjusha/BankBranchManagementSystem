package org.techub.Service;
import java.util.List;
import org.techub.Model.LocationModel;
import org.techub.repository.LocationRepo ;
import org.techub.repository.LocationRepoImp ;

public class LocationServiceImp implements LocationService  {
	LocationRepo Lrepo=new LocationRepoImp();
	
	
	@Override
	public boolean isSaveAddLocation(LocationModel model) {
		boolean b=Lrepo.isSaveAddLocation(model);
		return b;
		
	}

	@Override
	public List<LocationModel> viewLocationsBranchWise() {
		// TODO Auto-generated method stub
		return Lrepo.viewLocationsBranchWise();
	}

	@Override
	public LocationModel showAllLocation(LocationModel model) {
		return Lrepo.showAllLocation(model);
		
	}

	@Override
	public boolean isDeleteLoacation(int lid) {
		// TODO Auto-generated method stub
		return Lrepo.isDeleteLoacation(lid);
	}

	@Override
	public LocationModel updateLocation(LocationModel model) {
		// TODO Auto-generated method stub
		return Lrepo.updateLocation(model);
	}
	

	
}		