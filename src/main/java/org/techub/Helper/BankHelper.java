package org.techub.Helper;
import java.util.*;

import org.techub.Service.*;
import org.techub.Model.*;
public class BankHelper {
     public static void startWorking()
     { 
    	Scanner sc=new Scanner(System.in) ;
     
    	 while(true) {
             // ===== Main Menu =====
             System.out.println("===== Main Menu =====");
             System.out.println("1. Branch Master");
             System.out.println("2. Location Master");
             System.out.println("3. Employee Category Master");
             System.out.println("4. Employee Master");
             System.out.println("5. Exit");
             System.out.print("Enter your choice: ");

             int choice = sc.nextInt();
             sc.nextLine(); 
             switch(choice) {
             case 1: branchMenu(sc); break;
             case 2: locationMenu(sc); break;
             case 3: employeeCategoryMenu(sc); break;
             case 4: employeeMenu(sc); break;
             case 5: System.exit(0);
             default: System.out.println("Invalid choice");

    	 }

      }
  }
//------------------------ branch menue---------//
  private static void branchMenu(Scanner sc) {
         while(true) {
             System.out.println("===== Branch Master =====");
             System.out.println("1. Add Branch");
             System.out.println("2. View Branch");
             System.out.println("3. delete Branch by ID");
             System.out.println("4. update Branch by ID");
             System.out.println("5. Back to Main Menu");
             System.out.print("Enter your choice: ");

             int ch = sc.nextInt();
             sc.nextLine();

             switch(ch) {
             case 1: 
	    	        sc.nextLine();
	    	         System.out.println("enter name city contact");
	    	         String name=sc.nextLine();
	    	         String city=sc.nextLine();
	    	         String contact=sc.nextLine();
	    	        
	    	         BranchModel bm=new BranchModel();
	    	         bm.setName(name);
	    	         bm.setCity(city);
	    	         bm.setContact(contact);
	    	         boolean b= ServiceHepler.Bservice.isSaveAddBranch(bm);
	    	         if(b)
	    	         {
	    	        	 System.out.println("branch added sucessfully");
	    	        	 
	    	         }
	    	         else
	    	         {
	    	        	 System.out.println("branch  not added sucessfully"); 
	    	         }
	    	   break;
	       case 2:
	    	         List<BranchModel> li=ServiceHepler.Bservice.getAllBranch();
	    	         li.forEach(m->System.out.println(m.getId()+"\t"+m.getName()+"\t"+m.getCity()+"\t"+m.getContact()));
	    	   break;
	       case 3:
	       		      System.out.println("enter id");
	       		      int brid=sc.nextInt();
	       		      boolean T=ServiceHepler.Bservice.isDeleteBranch(brid);
	       		      if(T)
	       		      {
	       		    	  System.out.println("Delete sucessfully");
	       		      }
	       		      else
	       		      {
	       		    	  System.out.println(" branch not Delete Sucessfully ");
	       		      }
	    	   break;
	       case 4:
	    	      sc.nextLine();
 	         System.out.println("enter name city contact and Bid");
 	         
 	         String bname=sc.nextLine();
 	         city=sc.nextLine();
 	         contact=sc.nextLine();
 	         int Bid=sc.nextInt();
 	        BranchModel Bm=new  BranchModel();
 	        
 	        Bm.setName(bname);
 	        Bm.setCity(city);
 	        Bm.setContact(contact);
 	        Bm.setId(Bid);
 	        BranchModel B =ServiceHepler.Bservice.updateBranch(Bm);
 	        if(B!=null)
 	        {
 	        	System.out.println("branch  update Sucessfully" );
 	        }
 	        else
 	        {
 	        	System.out.println("branch not  update Sucessfully" );
 	        }
	    	   break;
                 case 5: return; // Back to main menu
                 default: System.out.println("Wrong choice");
             }
         }
 }
  //----------location Master-------------------//
  private static void locationMenu(Scanner sc) {
      while(true) {
          System.out.println("===== Location Master =====");
          System.out.println("1. Add Location");
          System.out.println("2. View Locations by Branch");
          System.out.println("3.View Locations by Branch name and city");
          System.out.println("4.delete Location by ID");
          System.out.println("5. update Location by ID");
          System.out.println("6. Back to Main Menu");
          System.out.print("Enter your choice: ");

          int ch = sc.nextInt();
          sc.nextLine();

          String bname;
		  String city;
		  switch(ch) {
          
	         case 1:
	        	     sc.nextLine();
 	           System.out.println("enter lname , pincode,City,bname");
 	           
 	           String lname=sc.nextLine();
 	           String pincode=sc.nextLine();
 	           String City=sc.nextLine();
 	           String Bname=sc.nextLine();
 	           LocationModel lmodel=new LocationModel();
 	           lmodel.setLname(lname);
 	           lmodel.setPincode(pincode);
 	           lmodel.setCity(City);
 	           lmodel.setBname(Bname);
 	           boolean rt=ServiceHepler.Lservice.isSaveAddLocation(lmodel);
 	           if(rt)
 	           {
 	        	   System.out.println("location added suceesfully");
 	           }
 	           else
 	           {
 	        	   System.out.println("location  not added suceesfully");
 	           }
 	       break;
	       
	         case 2:  
	    	  
	    	      
	    	      
	    	        List<LocationModel> list=ServiceHepler.Lservice.viewLocationsBranchWise();
	    	        list.forEach(m->System.out.println(m.getBname()+"\t"+m.getLid()+"\t"+m.getLname()+"\t"+m.getPincode()));
	    	       
	    	    break;
	         case 3:
	        	 sc.nextLine();
	        	 System.out.println("Enter branch name ,city");
	        	 bname=sc.nextLine();
	        	 city=sc.nextLine();
	        	 LocationModel Lmodel=new LocationModel();
	        	 Lmodel.setBname(bname);
	        	 Lmodel.setCity(city);
	        	 ServiceHepler.Lservice.showAllLocation(Lmodel);
	        	 break;
	         case 4:
	        	 sc.nextLine();
	        	 System.out.println("Enter location id");
	        	 int Lid=sc.nextInt();;
	        	 boolean L=ServiceHepler.Lservice.isDeleteLoacation(Lid);
	        	 if(L)
	        	 {
	        		 System.out.println("location delete suceesfully"); 
	        	 }
	        	 else
	        	 {
	        		 System.out.println("location not delete suceesfully");
	        	 }
	        	 break;
	         case 5: 
	        	   sc.nextLine();
	        	   System.out.println("lname,pincode,lid");
	        	   lname=sc.nextLine();
	        	   pincode=sc.nextLine();
	        	   int lid=sc.nextInt();
	        	   LocationModel Lm=new LocationModel();
	        	   Lm.setLname(lname);
	        	   Lm.setPincode(pincode);
	        	   Lm.setLid(lid);
	        	   LocationModel Lmo=ServiceHepler.Lservice.updateLocation(Lm);
	        	   if(Lmo!=null)
	        	   {
	        		   System.out.println("location update suceesfully"); 
	        	   }
	        	   else
	        	   {
	        		   System.out.println("location not update suceesfully"); 
	        	   }
	        	    
    	       break;
	       
	         
              case 6: return;
              default: System.out.println("Wrong choice");
          }
      }
  }

  // ===== Employee Category Menu ===
  private static void employeeCategoryMenu(Scanner sc) {
      while(true) {
          System.out.println("===== Employee Category Master =====");
          System.out.println("1. Add Category");
          System.out.println("2. View All Categories");
          System.out.println("3. Update Category by ID");
          System.out.println("4. Delete Category by ID");
          System.out.println("5. Back to Main Menu");
          System.out.print("Enter your choice: ");

          int ch = sc.nextInt();
          sc.nextLine();

          switch(ch) {
     	
	         case 1:
	        	      sc.nextLine();
	        	       System.out.println("Enter category name");
	        	       String cname=sc.nextLine();
	        	       EmpCategoryModel Cm=new EmpCategoryModel();
	        	       Cm.setCname(cname);
	        	       boolean C=ServiceHepler.Cservice.isSaveAddCategory(Cm);
	        	       if(C)
	        	       {
	        	    	   System.out.println("category added suceesfully");
	        	       }
	        	       else
	        	       {
	        	    	   System.out.println("category not added suceesfully");
	        	       }
	        	       break;
	         case 2:
	        	      List<EmpCategoryModel> li1=ServiceHepler.Cservice.getAllCategory();
	        	      li1.forEach(m->System.out.println(m.getCid()+"\t"+m.getCname()));
	        	 break;
	         case 3:
	        	      System.out.println("Enter cid");
	        	      int cid=sc.nextInt();
	        	      EmpCategoryModel Cmodel=new EmpCategoryModel();
	        	      Cmodel.setCid(cid);
	        	      boolean re=ServiceHepler.Cservice.isDeleteCategory(cid);
	        	      if(re)
	       		      {
	       		    	  System.out.println("Delete sucessfully");
	       		      }
	       		      else
	       		      {
	       		    	  System.out.println(" category not Delete Sucessfully ");
	       		      }
	        	      
	        	 break;
	         case 4:
	        	    sc.nextLine();
	        	   System.out.println("Enter name ,cid");
	        	   String Cname=sc.nextLine();
	        	   int Cid=sc.nextInt();
	        	   EmpCategoryModel model=new EmpCategoryModel();
	        	   model.setCname(Cname);
	        	   model.setCid(Cid);
	        	   EmpCategoryModel E=ServiceHepler.Cservice.updateCategory(model);
	        	   if(E!=null)
     		      {
     		    	  System.out.println("update sucessfully");
     		      }
     		      else
     		      {
     		    	  System.out.println(" category not update Sucessfully ");
     		      }
	        	 break;
              case 5: return;
              default: System.out.println("Wrong choice");
         }
      }
  }
  private static void employeeMenu(Scanner sc) {
      while(true) {
          System.out.println("===== Employee Master =====");
          System.out.println("1. Add Employee");
          System.out.println("2. View Employees by Branch");
          System.out.println("3. View Employees by Location");
          System.out.println("4. View Employees by Category");
          System.out.println("5. Update Employee by ID");
          System.out.println("6. Delete Employee by ID");
          System.out.println("7. Back to Main Menu");
          System.out.print("Enter your choice: ");

          int ch = sc.nextInt();
          sc.nextLine();

          int Cid;
		  int Lid;
		  switch(ch) {
     	
	         case 1:
	        	  sc.nextLine();
	        	 System.out.println("Enter Bid ,lid, cid ,ename,phone");
	        	 int bid=sc.nextInt();
	        	 Lid=sc.nextInt();
	        	 Cid=sc.nextInt();
	        	 sc.nextLine();
	        	 String ename=sc.nextLine();
	        	 String phone=sc.nextLine();
	        	 EmpModel Em=new EmpModel();
	        	 Em.setBid(bid);
	        	 Em.setLid(Lid);
	        	 Em.setCid(Cid);
	        	 Em.setEname(ename);
	        	
	        	 Em.setPhone(phone);
	        	 boolean V=ServiceHepler.Eservice.isAddeEmpunderbranchcategory(Em);
	        	 if(V)
	        	 {
	        		 System.out.println("emp added sucessfully");
	        	 }
	        	 else
	        	 {
	        		 System.out.println("emp  not added sucessfully");      
	        		  
	        	 }
	        	 break;
	         case 2:
	        	      List<EmpModel> L1=ServiceHepler.Eservice.getAllEmpByBranch();
	        	      L1.forEach(e->System.out.println(e.getBname()+"\t"+e.getEid()+"\t"+e.getBid()+"\t"+e.getLid()+"\t"+e.getCid()+"\t"+e.getEname()+"\t"+e.getPhone()));
	        	 break;
	         case 3: 
	        	      List<EmpModel>L2=ServiceHepler.Eservice.getAllEmpByLocation();
	        	      L2.forEach(em->System.out.println(em.getLname()+"\t"+em.getEid()+"\t"+em.getBid()+"\t"+em.getLid()+"\t"+em.getCid()+"\t"+em.getEname()+"\t"+em.getPhone()));
	        	 break;
	         case 4:
	        	   List<EmpModel>L3=ServiceHepler.Eservice.getAllEmpByCategory();
	        	   L3.forEach(M->System.out.println(M.getCname()+"\t"+M.getEid()+"\t"+M.getBid()+"\t"+M.getLid()+"\t"+M.getCid()+"\t"+M.getEname()+"\t"+M.getPhone()));
	        	 break;
	         case 5:
	        	       System.out.println("Enter id");
	        	       int id=sc.nextInt();
	        	       EmpModel EMP=new EmpModel();
	        	      EMP.setEid(id);
	        	      boolean D=ServiceHepler.Eservice.isDeleteEmp(id);
	        	      if(D)
	    	        	 {
	    	        		 System.out.println("emp delete sucessfully");
	    	        	 }
	    	        	 else
	    	        	 {
	    	        		 System.out.println("emp  not delete sucessfully");      
	    	        		  
	    	        	 }
	        	 break;
	         case 6:
	        	     
	        	      sc.nextLine();
	        	        System.out.println("enter bid lid cid ename phone and eid");
	        	         bid=sc.nextInt();
	    	        	 Lid=sc.nextInt();
	    	        	 Cid=sc.nextInt();
	    	        	 sc.nextLine();
	    	        	 ename=sc.nextLine();
	    	        	 phone=sc.nextLine();
	    	        	 int eid=sc.nextInt();
	    	        	 EmpModel Emp=new EmpModel();
	    	        	 Emp.setBid(bid);
	    	        	 Emp.setLid(Lid);
	    	        	 Emp.setCid(Cid);
	    	        	 Emp.setEname(ename);
	    	        	 Emp.setPhone(phone);
	    	        	 Emp.setEid(eid);
	    	        	 EmpModel emp=ServiceHepler.Eservice.updateEmp(Emp);
	    	        	 if(emp!=null)
	    	        	 {
	    	        		 System.out.println("emp update sucessfully"); 
	    	        	 }
	    	        	 else
	    	        	 {
	    	        		 System.out.println("emp not update sucessfully");
	    	        	 }
	    	        	 
	        	 break;
              case 7: return;
              default: System.out.println("Wrong choice");
          }
      }
  }
}
