/**
 * Created by Ashish Dewangan on 31-08-2022
 * Reason: to implement the logic for listing ongoing rides
 */
package com.movinggoods.app.ui.activity.ongoing_rides;

import com.movinggoods.app.base.BasePresenter;
import com.movinggoods.app.data.network.APIClient;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class OngoingRideDetailsPresenter<V extends OngoingRideDetailsIView> extends BasePresenter<V>
        implements OngoingRideDetailsIPresenter<V> {

    @Override
    public void getOngoingRideDetails() {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .ongoingRides()
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(getMvpView()::onSuccess, getMvpView()::onError));
    }
}
