package com.movinggoods.app.ui.activity.forgot_password;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.data.SharedHelper;
import com.movinggoods.app.ui.activity.login.EmailActivity;

import java.util.HashMap;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import es.dmoral.toasty.Toasty;

public class ForgotPasswordActivity extends BaseActivity implements ForgotPasswordIView {

    @BindView(R.id.otp)
    EditText otp;
    @BindView(R.id.password)
    EditText password;
    @BindView(R.id.password_confirmation)
    EditText passwordConfirmation;
    @BindView(R.id.submit)
    Button submit;
    String OTP;
    int Id;

    private ForgotPasswordPresenter<ForgotPasswordActivity> presenter = new ForgotPasswordPresenter<>();

    @Override
    public int getLayoutId() {
        return R.layout.activity_forgot_password;
    }

    @Override
    public void initView() {
        ButterKnife.bind(this);
        presenter.attachView(this);
        // Activity title will be updated after the locale has changed in Runtime
        setTitle(getString(R.string.reset_password));
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
        	//Commented by ashish
        	// Id = extras.getInt("id");
            // OTP = extras.getString("otp");
        	//code change by Ashish
            Id = extras.getInt("id");
            Integer i=extras.getInt("otp");
            OTP = i.toString();
        }

//        SharedHelper.getKey(this, "email");
      /*  OTP= SharedHelper.getKey(this, "otp");
        Id = Integer.parseInt(SharedHelper.getKey(this, "id"));*/
        //Toast.makeText(this, OTP + " : otp hit here", Toast.LENGTH_SHORT).show();
    }

    @OnClick(R.id.submit)
    public void onViewClicked() {
        Log.d("OTPPPP","::::::"+otp.getText().toString());

        if (otp.getText().toString().isEmpty()) {
            otp.setError(getString(R.string.invalid_otp));
            otp.requestFocus();
            return;
        }
       /* if (!otp.getText().toString().equals(OTP)) {
            Toast.makeText(this, getString(R.string.wrong_otp), Toast.LENGTH_SHORT).show();
            return;
        }*/

        if (password.getText().toString().isEmpty()) {
            password.setError(getString(R.string.invalid_password));
            password.requestFocus();
            //Toast.makeText(this, getString(R.string.invalid_password), Toast.LENGTH_SHORT).show();
            return;
        }
        if (password.getText().toString().length() < 5) {

            password.setError(getString(R.string.invalid_password_length));
            password.requestFocus();
          //  Toast.makeText(this, getString(R.string.invalid_password_length), Toast.LENGTH_SHORT).show();
            return;
        }
        if (!password.getText().toString().equals(passwordConfirmation.getText().toString())) {
            Toast.makeText(this, getString(R.string.password_should_be_same), Toast.LENGTH_SHORT).show();
            return;
        }

        HashMap<String, Object> map = new HashMap<>();
        map.put("password", password.getText().toString());
        map.put("password_confirmation", passwordConfirmation.getText().toString());
        map.put("id", Id);
        map.put("otp", otp.getText().toString());

        Log.d("OTP",":::::;;"+otp.getText().toString());
        showLoading();
        presenter.resetPassword(map);

    }

    @Override
    public void onSuccess(Object object) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        finishAffinity();
        startActivity(new Intent(this, EmailActivity.class));
        Toasty.success(this, getText(R.string.password_changed_successfully), Toast.LENGTH_SHORT).show();

    }

    @Override
    public void onError(Throwable e) {
        handleError(e);
    }

    @Override
    protected void onDestroy() {
        presenter.onDetach();
        super.onDestroy();
    }
}


