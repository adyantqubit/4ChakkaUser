package com.movinggoods.app.ui.fragment.service;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Service;

import java.util.List;

public interface ServiceTypesIView extends MvpView {

    void onSuccess(List<Service> serviceList);

    void onError(Throwable e);

    void onSuccess(Object object);
}
