package com.apple.game.peripherals;

import com.apple.game.utils.UserDatabase;

public class LoginData {
    private UserDatabase userDB = new UserDatabase();

    public boolean checkPassword(String username, String passwd) {
        return userDB.checkPassword(username, passwd);
    }
}