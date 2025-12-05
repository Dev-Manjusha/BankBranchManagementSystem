package org.techub.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LocationModel {
    private int lid;
    private int bid;
    private String lname;
    private String pincode;
    private String bname;
    private String city;
}
