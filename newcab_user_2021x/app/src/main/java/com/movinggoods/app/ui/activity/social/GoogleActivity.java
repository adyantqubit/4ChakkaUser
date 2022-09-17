package com.movinggoods.app.ui.activity.social;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.accounts.Account;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;


import com.facebook.CallbackManager;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.OptionalPendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.movinggoods.app.BuildConfig;
import com.movinggoods.app.R;
import com.movinggoods.app.BuildConfig;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.data.SharedHelper;
import com.movinggoods.app.data.network.model.Token;
import com.movinggoods.app.ui.activity.login.EmailActivity;
import com.movinggoods.app.ui.activity.login.loginPresenter;
import com.movinggoods.app.ui.activity.main.MainActivity;

import java.util.HashMap;
import java.util.Objects;

import butterknife.ButterKnife;
import es.dmoral.toasty.Toasty;

public class GoogleActivity extends BaseActivity implements SocialIView, GoogleApiClient.OnConnectionFailedListener  {

    private GoogleApiClient googleApiClient;
    private GoogleSignInOptions gso;
    private SocialPresenter<GoogleActivity> presenter = new SocialPresenter<>();
    private CallbackManager callbackManager;
    private HashMap<String, Object> map = new HashMap<>();
    private String mobile=null;
    @Override
    protected int getLayoutId() {
        return R.layout.activity_google;
    }

    @Override
    public void onBackPressed() {
        try{
            hideLoading();
        }catch(Exception e){

        }
        super.onBackPressed();
        startActivity(new Intent(GoogleActivity.this,EmailActivity.class));
        finish();
    }

    @Override
    protected void initView() {
        ButterKnife.bind(this);
        presenter.attachView(this);
        callbackManager = CallbackManager.Factory.create();

        mobile=getIntent().getStringExtra("mobile");

        //The key argument here must match that used in the other activity
        map.put("device_token", SharedHelper.getKey(this, "device_token"));
        map.put("device_id", SharedHelper.getKey(this, "device_id"));
        map.put("device_type", BuildConfig.DEVICE_TYPE);

        gso =  new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();

        googleApiClient=new GoogleApiClient.Builder(this)
                .enableAutoManage(this,this)
                .addApi(Auth.GOOGLE_SIGN_IN_API,gso)
                .build();
    }

    @Override
    protected void onStart() {
        super.onStart();
        OptionalPendingResult<GoogleSignInResult> opr= Auth.GoogleSignInApi.silentSignIn(googleApiClient);
        if(opr.isDone()){
            GoogleSignInResult result=opr.get();
            handleSignInResult(result);
        }else{
            opr.setResultCallback(new ResultCallback<GoogleSignInResult>() {
                @Override
                public void onResult(@NonNull GoogleSignInResult googleSignInResult) {
                    handleSignInResult(googleSignInResult);
                }
            });
        }
    }
    private void handleSignInResult(GoogleSignInResult result){
        if(result.isSuccess()){
            GoogleSignInAccount account=result.getSignInAccount();
            String  userName=account.getDisplayName();
            String  userEmail=account.getEmail();
            //added by ashish
            String mobileNo=account.toString();
            String accountDetails=account.getAccount().toString();

            //end of addition
            String  userId=account.getId();
            String  code=account.getServerAuthCode();
            String Account= String.valueOf(account.getAccount());

            String[] arr=userName.split(" ");
            /**
             * modified by ashish on 08-09-2022
             * Reason- to split fullname to first name and half name
             */
            String fname = " ";
            String lname = "_";
            if(arr.length>1) {
                 fname = arr[0];
                 lname = arr[1];
            }
            else if(arr.length==1){
                fname = arr[0];
            }
            /**
             * End of code modification
             */
            Log.d("userName1",":::"+userName);
            Log.d("userEmail1",":::"+userEmail);
            Log.d("userId1",":::"+userId);
            Log.d("Account",":::"+Account);
            Log.d("code",":::"+code);

            Log.d("First name",fname);
            Log.d("last name",lname);

            if(mobile!=null){
                map.put("mobile",mobile);
            }
            map.put("email", userEmail);
            map.put("first_name", fname);
            map.put("last_name", lname);
            map.put("social_unique_id","1234566");
            map.put("gender", "Male");
            map.put("login_by", "google");

            showLoading();
            presenter.socialsignup(map);
        }else{
            Toasty.error(this,"Already register email",Toast.LENGTH_LONG).show();
            gotoMainActivity();
        }
    }
    private void gotoMainActivity(){
        Intent intent=new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

    }

    @Override
    public void onSuccess(Token token) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        String accessToken = "Bearer " +
                token.getAccessToken();
        SharedHelper.putKey(this, "access_token", accessToken);
        //SharedHelper.putKey(this, "refresh_token", token.getRefreshToken());
        SharedHelper.putKey(this, "logged_in", true);
        finishAffinity();

        startActivity(new Intent(this, MainActivity.class));

        Auth.GoogleSignInApi.signOut(googleApiClient).setResultCallback(
                new ResultCallback<Status>() {
                    @Override
                    public void onResult(Status status) {
                        if (status.isSuccess()){
                            gotoMainActivity();
                        }else{
                            Toast.makeText(getApplicationContext(),"Session not close",Toast.LENGTH_LONG).show();
                        }
                    }
                });
        finish();
    }

    @Override
    public void onError(Throwable e) {
        try{
            hideLoading();

        }catch (Exception e1){

        }
        //startActivity(new Intent(GoogleActivity.this,EmailActivity.class));
        finish();
    }

    @Override
    protected void onDestroy() {
        presenter.onDetach();
        super.onDestroy();
        //startActivity(new Intent(GoogleActivity.this,EmailActivity.class));
        finish();

    }

}