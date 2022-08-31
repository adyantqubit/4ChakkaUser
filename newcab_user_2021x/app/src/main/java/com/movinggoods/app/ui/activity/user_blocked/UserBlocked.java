package com.movinggoods.app.ui.activity.user_blocked;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.data.network.model.User;
import com.movinggoods.app.ui.activity.main.MainActivity;

import butterknife.BindView;
import butterknife.ButterKnife;

public class UserBlocked extends BaseActivity implements UserBlockedView{

    private Runnable r;
    private Handler h;
    private UserBlockedPresenter userPresenter = new UserBlockedPresenter();
    @BindView(R.id.txt_user_msg)
    TextView txt_user_msg;

    @Override
    protected int getLayoutId() {
        return R.layout.activity_user_blocked;
    }

    @Override
    protected void initView() {

        ButterKnife.bind(this);
        userPresenter.attachView(this);

        h = new Handler();
        r = () -> {
            //Toast.makeText(this, "calling", Toast.LENGTH_SHORT).show();
                userPresenter.getDetailedUserInfo();
                h.postDelayed(r, 5000);
        };
        //h.postDelayed(r, 5000);
        h.post(r);
    }

    @Override
    public void onSuccess(User user) {
        if(user != null) {
            String getStatus = user.getBlocked();
            Intent intent;
            if (getStatus.equals("0")) {
//                intent = new Intent(UserBlocked.this, MainActivity.class);
//                startActivity(intent);
                  finish();
            }else{
                if( user.getBlockedTimes() == 0){
                    txt_user_msg.setText("Wait for Approval from Admin side");
                }
                else{
                    txt_user_msg.setText("You are blocked by Admin");
                }
            }
         }


    }

    @Override
    public void onError1(Throwable e) {
        Toast.makeText(this, ""+e.getMessage(), Toast.LENGTH_LONG).show();
    }


//    @Override
//    public void onBackPressed() {
//        super.onBackPressed();
//        onDestroy();
//    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ButterKnife.bind(this);

    }
}