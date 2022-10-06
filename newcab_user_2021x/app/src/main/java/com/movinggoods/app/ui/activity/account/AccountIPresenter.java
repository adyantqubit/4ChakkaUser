package com.movinggoods.app.ui.activity.account;
/**
 * Created by Ashish on 02-10-2022
 * Issue No - Chakka-129
 * Reason - Payment gateway integration
 */
import com.movinggoods.app.base.MvpPresenter;

import java.util.Map;

import retrofit2.http.PartMap;

public interface AccountIPresenter<V extends AccountIView> extends MvpPresenter<V> {


    void addAccount(@PartMap Map<String, String> params);
    void getAccount();
    void withdrawAmount(@PartMap Map<String, String> params);

}
