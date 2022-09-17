package com.movinggoods.app.ui.activity.login;

import com.movinggoods.app.base.BasePresenter;
import com.movinggoods.app.data.network.APIClient;

import java.util.HashMap;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class loginPresenter<V extends LoginIView> extends BasePresenter<V>
        implements LoginIPresenter<V> {
    @Override
    public void login(HashMap<String, Object> obj) {

        getCompositeDisposable().add(APIClient.getAPIClient().login(obj)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(token -> getMvpView().onSuccess(token),
                        throwable -> getMvpView().onError(throwable,"login")
                ));
    }

    @Override
    public void forgotPassword(String email) {

        getCompositeDisposable().add(APIClient.getAPIClient().forgotPassword(email)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(object -> getMvpView().onSuccess(object),
                        throwable -> getMvpView().onError(throwable,"abc")));
    }


    @Override
    public void forgotPassword1(String mobile) {

        getCompositeDisposable().add(APIClient.getAPIClient().forgotPassword1(mobile)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(object1 -> getMvpView().onSuccess(object1),
                        throwable -> getMvpView().onError(throwable)));
    }

    /**
     * Added by- Ashish on 16-09-2022
     * Issue No- 4CH-E03
     * Reason- user should get OTP on mobile number
     */
    @Override
    public void checkPhoneExists(String email) {
        getCompositeDisposable().add(APIClient.getAPIClient().checkPhoneExists(email)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(JsonObject-> getMvpView().onPhoneSuccess(JsonObject),
                        throwable -> getMvpView().onError(throwable)));
    }

    @Override
    public void loginUsingOTPOnPhone(HashMap<String, Object> obj) {

        getCompositeDisposable().add(APIClient.getAPIClient()
                .loginUsingOTPOnPhone(obj)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(token -> getMvpView().onSuccess(token),
                        throwable -> getMvpView().onError(throwable,"login")
                ));
    }
    /**
     * End of code addition
     */
}
