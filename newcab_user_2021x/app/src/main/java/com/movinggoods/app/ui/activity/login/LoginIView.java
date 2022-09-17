package com.movinggoods.app.ui.activity.login;

import com.google.gson.JsonObject;
import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.ForgotResponse;
import com.movinggoods.app.data.network.model.ForgotResponse1;
import com.movinggoods.app.data.network.model.Token;

public interface LoginIView extends MvpView {
    void onSuccess(Token token);
    void onSuccess(ForgotResponse object);
    void onSuccess(ForgotResponse1 object1);
    void onError(Throwable e,String a);
    /**
     * Added by- Ashish on 16-09-2022
     * Issue No- 4CH-E03
     * Reason- user should get OTP on mobile number
     */
    void onError(Throwable e);
    void onPhoneSuccess(JsonObject msg);
    /**
     * End of code addition
     */
}
