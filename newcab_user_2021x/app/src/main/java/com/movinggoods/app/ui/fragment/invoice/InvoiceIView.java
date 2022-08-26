package com.movinggoods.app.ui.fragment.invoice;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Message;

public interface InvoiceIView extends MvpView {
    void onSuccess(Message message);

    void onSuccess(Object o);

    void onSuccessPayment(Object o);

    void onError(Throwable e);

}
