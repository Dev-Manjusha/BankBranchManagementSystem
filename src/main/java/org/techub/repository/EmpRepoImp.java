package org.techub.repository;

import java.util.List;
import org.techub.dbconfig.*;
import org.techub.Model.EmpModel;
import java.util.*;
public class EmpRepoImp extends Dbinitialize implements EmpRepo{

	@Override
	public boolean isAddeEmpunderbranchcategory(EmpModel model) {
		try {
		stmt=conn.prepareStatement("insert into Emp(bid,lid,cid,ename,phone)values(?,?,?,?,?)");
		stmt.setInt(1,model.getBid());
		stmt.setInt(2,model.getLid());
		stmt.setInt(3, model.getCid());
		stmt.setString(4,model.getEname());
		stmt.setString(5, model.getPhone());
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
	public List<EmpModel> getAllEmpByBranch()
	{
		List<EmpModel> list=new ArrayList<>();
		try {
			stmt=conn.prepareStatement("select b.bname as 'bname',e.eid as 'eid',e.bid as'bid',e.lid as'lid',e.cid as 'cid',e.ename as 'ename',e.phone as'phone' from BankBranch b left join Emp e on b.bid=e.bid order by b.bname");
			rs=stmt.executeQuery();
			while(rs.next())
			{
				EmpModel e=new EmpModel();
				e.setBname(rs.getString(1));
				e.setEid(rs.getInt(2));
				e.setBid(rs.getInt(3));
				e.setLid(rs.getInt(4));
				e.setCid(rs.getInt(5));
				e.setEname(rs.getString(6));
				e.setPhone(rs.getString(7));
				list.add(e);
			}
		}
		catch(Exception ex)
		{
			System.out.println("Exception ex:"+ex);
		}
		return  list;
	}

	@Override
	public List<EmpModel> getAllEmpByLocation() {
		List<EmpModel>list=new ArrayList<>();
		try
		{
			stmt=conn.prepareStatement("select l.lname as 'lname',e.eid as 'eid',e.bid as'bid',e.lid as'lid',e.cid as'cid',e.ename as'ename',e.phone as 'phone' from Blocation l left join Emp e on l.lid=e.lid");
			rs=stmt.executeQuery();
			while(rs.next())
				
			{
				EmpModel EM=new EmpModel();
				EM.setLname(rs.getString(1));
				EM.setEid(rs.getInt(2));
				EM.setBid(rs.getInt(3));
				EM.setLid(rs.getInt(4));
				EM.setCid(rs.getInt(5));
				EM.setEname(rs.getString(6));
				EM.setPhone(rs.getString(7));
				list.add(EM);
				
			}
		
		}
		catch(Exception ex)
		{
			System.out.println("Exception ex:"+ex);
		}
		return list;
	}

	@Override
	public List<EmpModel> getAllEmpByCategory() {
		List<EmpModel>list=new ArrayList<>();
		try
		{
			stmt=conn.prepareStatement("select c.cname as'cname',e.eid as'eid',e.bid as'bid',e.lid as'lid',e.cid as'cid',e.ename as'ename',e.phone as'phone'from empcategory c left join Emp e on c.cid=e.cid");
			rs=stmt.executeQuery();
			while(rs.next())
			{
				EmpModel emodel=new EmpModel();
				emodel.setCname(rs.getString(1));
				emodel.setEid(rs.getInt(2));
				emodel.setBid(rs.getInt(3));
				emodel.setLid(rs.getInt(4));
				emodel.setCid(rs.getInt(5));
				emodel.setEname(rs.getString(6));
				emodel.setPhone(rs.getString(7));
				list.add(emodel);
			}
		}
		catch(Exception ex)
		{
			System.out.println("Exception ex:"+ex);
		}
		return list;
	}

	@Override
	public boolean isDeleteEmp(int eid) {
		try {
			   stmt=conn.prepareStatement("delete from Emp where eid=?");
			   stmt.setInt(1, eid);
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
	public EmpModel updateEmp(EmpModel model) {
		try
		{
			stmt=conn.prepareStatement("update Emp set Bid=?,lid=?,cid=?,ename=?,phone=? where eid=?");
			/*EmpModel emo=new EmpModel();*/
			
			stmt.setInt(1,model.getBid());
			stmt.setInt(2,model.getLid());
			stmt.setInt(3, model.getCid());
			stmt.setString(4, model.getEname());
			stmt.setString(5,model.getPhone());
			stmt.setInt(6,model.getEid());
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
