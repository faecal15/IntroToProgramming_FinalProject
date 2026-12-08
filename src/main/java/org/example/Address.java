package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Address {
    private  int streetNo;
    private  String street;
    private  String city;
    private  Province province;
    private  String postalCode;

    public enum Province {
        ON, QC, NS, NB, MB, BC, PE, SK, NL
    }

    public static boolean isPostalCodeValid(String postalCode) {
        return postalCode.length() == 6;
    }

}
