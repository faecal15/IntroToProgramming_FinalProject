package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Address {
    @Setter
    private int streetNo;
    @Setter
    private String street;
    @Setter
    private String city;
    @Setter
    private Province province;
    private String postalCode;

    public enum Province {
        ON, QC, NS, NB, MB, AB, BC, PE, SK, NL, NW, NU, YK
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode;
        }
    }

    /**
     * Checks if entered postal code is valid
     * @param postalCode the postal code
     * @return whether it is valid
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode.length() != 6){
            return false;
        }
					
        for (int i = 0; i < 6; i++) {
            char c = postalCode.charAt(i);
            if (i % 2 == 0) {
                if (Character.isDigit(c)) {
                    return false;
                }
            } else {
                if (Character.isLetter(c)) {
                    return false;
                }
            }
        }

        return true;
    }

    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode;
        }
    }
}
