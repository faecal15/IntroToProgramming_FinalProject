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

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode;
        } else {}
    }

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
