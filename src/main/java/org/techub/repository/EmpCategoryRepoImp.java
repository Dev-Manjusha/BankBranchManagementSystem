package org.techub.repository;

import java.util.List;
import org.techub.dbconfig.*;
import org.techub.Model.EmpCategoryModel;
import java.util.*;
public class EmpCategoryRepoImp extends Dbinitialize implements  EmpCategoryRepo{

	@Override
	public boolean isSaveAddCategory(EmpCategoryModel model) {
		try {
			    stmt=conn.prepareStatement("insert into EmpCategory(cid,cname) values(0,?)");
			    stmt.setString(1,model.getCname());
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
			System.out.println("Exception ex:"+ex);
		}
		return false;
	}

	@Override
	public List<EmpCategoryModel> getAllCategory() {
		List<EmpCategoryModel> list=new ArrayList<>();
		try
		{
			stmt=conn.prepareStatement("select *from Empcategory ");
			rs=stmt.executeQuery();
			while(rs.next())
			{
				EmpCategoryModel model=new EmpCategoryModel();
				model.setCid(rs.getInt(1));
				model.setCname(rs.getString(2));
				list.add(model);
			}
		}
		catch(Exception ex)
		{
			System.out.println("Exception ex:"+ex);
		}
		return list;
	}

	@Override
	public boolean isDeleteCategory(int cid) {
		try
		{
			stmt=conn.prepareStatement("Delete from Empcategory where cid=? ");
			stmt.setInt(1, cid);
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
			System.out.println("Exception ex:"+ex);
		}
		return false;
	}

	@Override
	public EmpCategoryModel updateCategory(EmpCategoryModel model) {
		try
		{
			stmt=conn.prepareStatement("update Empcategory set cname=? where cid=?");
			stmt.setString(1, model.getCname());
			stmt.setInt(2,model.getCid());
			int value=stmt.executeUpdate();
			return value>0?model:null;
		}
		catch(Exception ex)
		
		{
			System.out.println("Exception ex:"+ex);
		}
		return null;
	}

}
