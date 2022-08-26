package com.movinggoods.app.ui.activity.location_pick;

import com.movinggoods.app.base.MvpPresenter;

public interface LocationPickIPresenter<V extends LocationPickIView> extends MvpPresenter<V> {
    void address();
}
