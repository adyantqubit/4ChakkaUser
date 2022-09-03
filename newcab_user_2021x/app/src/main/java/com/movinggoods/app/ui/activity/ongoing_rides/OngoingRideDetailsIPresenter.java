/**
 * Created by Ashish Dewangan on 31-08-2022
 * Reason: to implement the logic for listing ongoing rides
 */
package com.movinggoods.app.ui.activity.ongoing_rides;

import com.movinggoods.app.base.MvpPresenter;

public interface OngoingRideDetailsIPresenter<V extends OngoingRideDetailsIView> extends MvpPresenter<V> {

    void getOngoingRideDetails();
}
