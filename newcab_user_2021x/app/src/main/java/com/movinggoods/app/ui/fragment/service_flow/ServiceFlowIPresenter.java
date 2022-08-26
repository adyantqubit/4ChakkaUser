package com.movinggoods.app.ui.fragment.service_flow;

import com.movinggoods.app.base.MvpPresenter;

public interface ServiceFlowIPresenter<V extends ServiceFlowIView> extends MvpPresenter<V> {
    void checkStatus();
}
