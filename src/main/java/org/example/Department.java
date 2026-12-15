package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
        private  String departmentId;
        @Setter private  String departmentName;

        private static int nextId = 1;

        public Department(String departmentName) {
                if (isDepartmentNameValid(departmentName)) {
                        this.departmentName = departmentName;
                        this.departmentId = String.format("D%02d", nextId++);
                }
        }

        /**
         * checks if a department name is valid (a department name should only contain letters or space)
         * @param departmentName the name of the department
         * @return whether it is valid
         */
        public static boolean isDepartmentNameValid(String departmentName) {
                for (char c : departmentName.toCharArray()) {
                        if (!(Character.isLetter(c) || c == ' ')) {
                                return false;
                        }
                }

                return true;
        }
}
