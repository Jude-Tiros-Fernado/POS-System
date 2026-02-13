package com.devstack.pos.db;

import com.devstack.pos.Util.CurdUtil;
import com.devstack.pos.Util.passwordHash;
import com.devstack.pos.module.User;
import com.devstack.pos.module.loginData;

import java.sql.*;

//registration process
public class DatabaseCode {
public static boolean registerUser (User user) throws ClassNotFoundException, SQLException {
    // load to the driver manger to the ram
    return CurdUtil.execute("INSERT INTO user VALUES (?,?,?,?,?)",
            user.getUserID(),
            user.getEmail(),
            user.getDisplayName(),
            user.getContactNumber(),
            user.getPassword());

}
//registration process

//login process
public static loginData login (String email,String password) throws ClassNotFoundException, SQLException {
    // load to the driver manger to the ram
    ResultSet resultSet = CurdUtil.execute("SELECT * FROM user WHERE email=?",email);
    if(resultSet.next()){
        String userEmail=resultSet.getString("email");
        String hashedPassword=resultSet.getString("password");
        String displayName=resultSet.getString("display_name");

        boolean passwordChekStatus = passwordHash.checkPassword( password, hashedPassword);

        if(passwordChekStatus){
            return new loginData(200,true,"Login Success",userEmail,displayName);
        }else {
            return new loginData(400,false,"Wrong Password",null,null);
        }
    }else {
        return new loginData(401,false,"Can not find the user",null,null);
    }




}
//login




}
