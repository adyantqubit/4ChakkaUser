package com.movinggoods.app.ui.activity.user_blocked;

import com.movinggoods.app.base.BasePresenter;
import com.movinggoods.app.ui.activity.user_blocked.UserBlockedPresenterI;
import com.movinggoods.app.data.network.APIClient;
import com.movinggoods.app.ui.activity.main.MainIPresenter;
import com.movinggoods.app.ui.activity.main.MainIView;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import com.movinggoods.app.base.BasePresenter;
import com.movinggoods.app.data.network.APIClient;

import java.util.HashMap;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class UserBlockedPresenter <V extends UserBlockedView> extends BasePresenter<V> implements UserBlockedPresenterI<V>{
    @Override
    public void getDetailedUserInfo() {

        getCompositeDisposable().add(
                APIClient
                        .getAPIClient()
                        .profile1()
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(getMvpView()::onSuccess, getMvpView()::onError1));
    }
//    @Override
//    public void getDetailedUserInfo() {
//        getCompositeDisposable().add(APIClient
//                .getAPIClient()
//                .profile1()
//                .observeOn(AndroidSchedulers.mainThread())
//                .subscribeOn(Schedulers.io())
//                .subscribe(getMvpView()::onSuccess, getMvpView()::onError));
//    }
}
