package org.techub.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmpModel {
   private int eid;
   private int bid;
   private int lid;
   private int cid;
   private String ename;
   private String phone;
   private String bname;
   private String lname;
   private String cname;
}

