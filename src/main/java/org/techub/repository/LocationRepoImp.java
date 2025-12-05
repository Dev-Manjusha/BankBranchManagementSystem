package org.techub.repository;
import org.techub.dbconfig.*;
import java.util.List;
import java.util.*;
import org.techub.Model.LocationModel;

public class LocationRepoImp extends Dbinitialize  implements LocationRepo{

	@Override
	public boolean isSaveAddLocation(LocationModel model) {
		try {
			stmt=conn.prepareStatement("insert into Blocation(lname,pincode,bid) select ?,?,b.bid from BankBranch b  where b.city=? and b.bname=?");
			
			
			stmt.setString(1,model.getLname());
			stmt.setString(2,model.getPincode());
			stmt.setString(3,model.getCity());
			stmt.setString(4,model.getBname());
			int value=stmt.executeUpdate();
			
			if(value>0)
			{
				return true;
			}
			else
			{
				return false;
			}
			
		 }
		   catch(Exception ex)
		  {
			  System.out.println("error is "+ex);
		  }
		  return false;
		
	}

	@Override
	public List<LocationModel> viewLocationsBranchWise() {
		 List<LocationModel> list=new ArrayList<LocationModel>();
		try
		 {
			
			 stmt=conn.prepareStatement("select b.bname as 'bname', l.lid as'lid',l.lname as'lname',l.pincode as 'pincode' from BankBranch b left join Blocation l On b.bid=l.bid order by b.bname");
			 
			 rs=stmt.executeQuery();
			
			
		    while(rs.next())
			{
				LocationModel m=new LocationModel();
				m.setBname(rs.getString("bname"));
				 m.setLid(rs.getInt("lid"));
				 m.setLname(rs.getString("lname"));
				 m.setPincode(rs.getString("pincode"));
				 list.add(m);
			}
		 }
		 catch(Exception ex)
		 {
			 System.out.println("Exception ex:"+ex);
		 }
		return list;
	}

	@Override
	public LocationModel showAllLocation(LocationModel model) {
		try
		{
			stmt=conn.prepareStatement("select  l.lid as'lid',l.lname as'lname',l.pincode as 'pincode' from BankBranch b left join Blocation l On b.bid=l.bid where b.bname=? and b.city=?");
			
			stmt.setString(1,model.getBname());
			stmt.setString(2,model.getCity());
			rs=stmt.executeQuery();
			boolean found=false;
			while(rs.next())
			{
				found=true;
				System.out.println("Location id:"+rs.getInt("lid"));
				System.out.println("Location name:"+rs.getString("lname"));
				System.out.println("Pincode:"+rs.getString("pincode"));
				
			}
			if(!found)
			{
				System.out.println("No location found this branch");
			}
		}
		catch(Exception ex)
		{
			System.out.println("Error is :"+ex);
		}
		
		return null;
	}

	@Override
	public boolean isDeleteLoacation(int lid) {
		try {
		stmt=conn.prepareStatement("delete from Blocation where lid=?" );
		stmt.setInt(1, lid);
		int value=stmt.executeUpdate();
		    if(value>0)
		  {
			   return true;
		   }
		  else
		  {
			 return false;
		  }
		
		}
		catch(Exception ex)
		{
			System.out.println("Error is :"+ex);
		}
		return false;
	}

	@Override
	public LocationModel updateLocation(LocationModel model) {
		try {
			stmt=conn.prepareStatement("update Blocation set lname=?,pincode=?where lid=?");
			stmt.setString(1,model.getLname());
			stmt.setString(2,model.getPincode());
			stmt.setInt(3,model.getLid());
			int value=stmt.executeUpdate();
			return value>0?model:null;
		}
		catch(Exception ex)
		{
			System.out.println("Error is :"+ex);
		}
		return null;
	}

	

	
}	