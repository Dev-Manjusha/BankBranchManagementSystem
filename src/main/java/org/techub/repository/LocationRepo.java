package org.techub.repository;
import java.util.List;
import org.techub.Model.LocationModel;

public interface LocationRepo {
	boolean isSaveAddLocation(LocationModel model);
	public List<LocationModel> viewLocationsBranchWise();
    public LocationModel showAllLocation(LocationModel model);
    boolean isDeleteLoacation(int lid);
    public LocationModel updateLocation(LocationModel model);

}
