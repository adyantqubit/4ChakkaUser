package com.movinggoods.app.ui.activity.setting;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.AddressResponse;

public interface SettingsIView extends MvpView {

    void onSuccessAddress(Object object);

    void onLanguageChanged(Object object);

    void onSuccess(AddressResponse address);

    void onError(Throwable e);
}
