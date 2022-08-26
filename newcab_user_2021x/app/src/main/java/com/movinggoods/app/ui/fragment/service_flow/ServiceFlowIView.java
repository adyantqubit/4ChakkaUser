package com.movinggoods.app.ui.fragment.service_flow;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.DataResponse;

public interface ServiceFlowIView extends MvpView {
    void onSuccess(DataResponse dataResponse);
}
