package com.wellness360;

import com.wellness360.model.User;

public class UserSession{
    private static User LoggedInUser;

    public static void setUser(User user){
        LoggedInUser = user;
    }
    public static User getUser(){
        return LoggedInUser;
    }
    public static void clear(){
        LoggedInUser = null;
    }
}
