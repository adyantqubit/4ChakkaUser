package com.movinggoods.app.ui.activity.profile;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.http.Part;


public interface ProfileIPresenter<V extends ProfileIView> extends MvpPresenter<V> {
    void update(HashMap<String, RequestBody> obj, @Part MultipartBody.Part filename);

    void profile();

    void logout(String id);

    void Editprofile();

    void verifyCredentials(String number, String phoneNumber);
}
