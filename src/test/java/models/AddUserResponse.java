package models;

import lombok.Data;

@Data
public class AddUserResponse {
        private int id;
        private String userName;
        private String password;

}
