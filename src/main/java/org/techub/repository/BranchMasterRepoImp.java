package org.techub.repository;

import java.util.List;
import org.techub.dbconfig.*;
import org.techub.Model.BranchModel;
import java.util.*;
public class BranchMasterRepoImp extends Dbinitialize implements BranchMasterRepo {

	@Override
	public boolean isSaveAddBranch(BranchModel model) {
		try
		{
		  stmt=conn.prepareStatement("insert into BankBranch(bid,bname,city,contact) values(0,?,?,?)");
		  stmt.setString(1,model.getName());
		  stmt.setString(2,model.getCity());
		  stmt.setString(3,model.getContact());
		   int  value=stmt.executeUpdate();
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
			System.out.println("Error ex:"+ex);
		}
		return false;
	}

	@Override
	public List<BranchModel> getAllBranch() {
		List<BranchModel>list=new ArrayList<BranchModel>();
		try {
			  stmt=conn.prepareStatement("select *from BankBranch");
			  rs=stmt.executeQuery();
			  while(rs.next())
			  {
				  BranchModel m=new BranchModel();
				  m.setId(rs.getInt(1));
				  m.setName(rs.getString(2));
				  m.setCity(rs.getString(3));
				  m.setContact(rs.getString(4));
				  list.add(m);
			  }
		}
		catch(Exception ex)
		{
			System.out.println("Error is:"+ex);
		}
		return list;
	}

	@Override
	public boolean isDeleteBranch(int brId) {
		try {
			stmt=conn.prepareStatement("delete from BankBranch  where Bid=?");
			stmt.setInt(1, brId);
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
			System.out.println("Error is:"+ex);
		}
		return false;
	}

	@Override
	public BranchModel updateBranch(BranchModel model) {
		try
		{
			stmt=conn.prepareStatement("update BankBranch set bname=?,city=?,contact=? where Bid=?");
			
			stmt.setString(1,model. getName());
			stmt.setString(2,model. getCity());
			stmt.setString(3, model.getContact());
			stmt.setInt(4,model. getId());
			int value=stmt.executeUpdate();
			return value>0 ? model:null;
			
		}
		
		catch(Exception ex)
		{
			System.out.println("Error is:"+ex);
		}
		return null;
	}

}
