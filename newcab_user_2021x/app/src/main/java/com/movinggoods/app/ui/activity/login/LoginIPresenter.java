package com.movinggoods.app.ui.activity.login;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;


public interface LoginIPresenter<V extends LoginIView> extends MvpPresenter<V> {
    void login(HashMap<String, Object> obj);
    void forgotPassword(String email);
    void forgotPassword1(String mobile);
    /**
     * Added by- Ashish on 16-09-2022
     * Issue No- 4CH-E03
     * Reason- user should get OTP on mobile number
     */
    void checkPhoneExists(String email);
    void loginUsingOTPOnPhone(HashMap<String, Object> obj);
    /**
     * End of code addition
     */
}
