package com.devstack.pos.env;

public class staticResource {
    private static final String VERSION="1.0.0";
    private static final String COMPANYNAME="Developer Stack";
    public static String getVersion(){
        return VERSION;
    }
    public static String getCompanyName(){
        return COMPANYNAME;
    }

}
