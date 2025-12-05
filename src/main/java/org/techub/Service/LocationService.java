package org.techub.Service;
import java.util.List;
import org.techub.Model.*;
public interface LocationService {
	boolean isSaveAddLocation(LocationModel model);
	public List<LocationModel> viewLocationsBranchWise();
    public LocationModel showAllLocation(LocationModel model);
    boolean isDeleteLoacation(int lid);
    public LocationModel updateLocation(LocationModel model);
	
   
    
}
