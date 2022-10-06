package com.movinggoods.app.ui.activity.wallet;

import com.movinggoods.app.base.BasePresenter;
import com.movinggoods.app.data.network.APIClient;

import java.util.HashMap;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class WalletPresenter<V extends WalletIView> extends BasePresenter<V> implements WalletIPresenter<V> {

    @Override
    public void addMoney(HashMap<String, Object> obj) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .addMoney(obj)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(getMvpView()::onSuccess, getMvpView()::onError));
    }

    public void addMoneyRaz(String amount) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .addRazMoney(amount)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(getMvpView()::successs, getMvpView()::onError));
    }

    @Override
    public void wallet() {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .wallet()
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(getMvpView()::onSuccess, getMvpView()::onError));
    }

    /**
     * Added by Ashish on 25-09-2022
     * Issue No - Chakka-92
     * Reason - Payment gateway integration
     */
    public void createCashfreeOrder(String amount) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .createCashfreeOrder(amount)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(getMvpView()::onCreateCashfreeOrderSuccess, getMvpView()::onError));
    }

    public void addMoneyCashfree(String amount) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .addMoneyCashfree(amount)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(getMvpView()::successs, getMvpView()::onError));
    }
    /**
     * End of code addition
     */

}
