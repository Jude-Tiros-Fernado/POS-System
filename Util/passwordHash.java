package com.devstack.pos.Util;

import org.mindrot.jbcrypt.BCrypt;

public class passwordHash {
    public static String hashPassword(String password){
        String hashed= BCrypt.hashpw(password,BCrypt.gensalt());
        return hashed;
    }
    public static boolean checkPassword(String password,String hashedPassword){
        return BCrypt.checkpw(password,hashedPassword);
    }
}
