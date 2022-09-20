package com.movinggoods.app.ui.activity.forgot_password;

import android.content.Intent;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.data.SharedHelper;
import com.movinggoods.app.ui.activity.login.EmailActivity;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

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
    String phoneAuthverificationId="";
    public static PhoneAuthProvider.ForceResendingToken mResendToken;
    private FirebaseAuth mAuth;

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

        if(!SharedHelper.getKey(this,"requestMode").isEmpty() && SharedHelper.getKey(this,"requestMode").equalsIgnoreCase("phone")){
            String phoneNo =SharedHelper.getKey(this,"phoneNo");
            mAuth = FirebaseAuth.getInstance();
            showLoading();
            if(EmailActivity.mResendToken!=null)
                resendVerificationCode("+91" + phoneNo,EmailActivity.mResendToken);
            else
                sendVerificationCode("+91" + phoneNo);
        }else {
            OTP = SharedHelper.getKey(this, "otp");
           // Toast.makeText(this, OTP + "otp here", Toast.LENGTH_SHORT).show();
        }

//        Bundle extras = getIntent().getExtras();
//        if (extras != null) {
//        	//Commented by ashish
//        	// Id = extras.getInt("id");
//            // OTP = extras.getString("otp");
//        	//code change by Ashish
//            Id = extras.getInt("id");
//            Integer i=extras.getInt("otp");
//            OTP = i.toString();
//        }

//        SharedHelper.getKey(this, "email");
      /*  OTP= SharedHelper.getKey(this, "otp");
        Id = Integer.parseInt(SharedHelper.getKey(this, "id"));*/
        //Toast.makeText(this, OTP + " : otp hit here", Toast.LENGTH_SHORT).show();
    }

    private void sendVerificationCode(String number) {
        PhoneAuthOptions options =
                PhoneAuthOptions.newBuilder(mAuth)
                        .setPhoneNumber(number)            // Phone number to verify
                        .setTimeout(120L, TimeUnit.SECONDS) // Timeout and unit
                        .setActivity(this)                 // Activity (for callback binding)
                        .setCallbacks(mCallBack)           // OnVerificationStateChangedCallbacks
                        .build();
        PhoneAuthProvider.verifyPhoneNumber(options);
    }
    private void resendVerificationCode(String number, PhoneAuthProvider.ForceResendingToken token) {
        PhoneAuthOptions options =
                PhoneAuthOptions.newBuilder(mAuth)
                        .setPhoneNumber(number)       // Phone number to verify
                        .setTimeout(120L, TimeUnit.SECONDS) // Timeout and unit
                        .setActivity(this)                 // Activity (for callback binding)
                        .setCallbacks(mCallBack)          // OnVerificationStateChangedCallbacks
                        .setForceResendingToken(token)     // ForceResendingToken from callbacks
                        .build();
        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    private PhoneAuthProvider.OnVerificationStateChangedCallbacks
            mCallBack = new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

        @Override
        public void onVerificationCompleted(@NonNull PhoneAuthCredential phoneAuthCredential) {
            hideLoading();
        }

        @Override
        public void onVerificationFailed(@NonNull FirebaseException e) {
            hideLoading();
            Toasty.error(getApplicationContext(), "Phone number is not valid!", Toast.LENGTH_LONG).show();
        }

        @Override
        public void onCodeSent(String s, PhoneAuthProvider.ForceResendingToken forceResendingToken) {
            hideLoading();
            Toasty.success(getApplicationContext(), "OTP sent to entered number", Toast.LENGTH_LONG).show();
            otp.requestFocus();
            phoneAuthverificationId = s;
            mResendToken=forceResendingToken;
            EmailActivity.phoneAuthverificationId=s;
            EmailActivity.mResendToken=forceResendingToken;
        }

    };


    @OnClick({R.id.submit})
    public void onViewClicked() {

//        if (otp.getText().toString().isEmpty()) {
//            otp.setError(getString(R.string.invalid_otp));
//            otp.requestFocus();
//            return;
//        }
//       /* if (!otp.getText().toString().equals(OTP)) {
//            Toast.makeText(this, getString(R.string.wrong_otp), Toast.LENGTH_SHORT).show();
//            return;
//        }*/
//
//        if (password.getText().toString().isEmpty()) {
//            password.setError(getString(R.string.invalid_password));
//            password.requestFocus();
//            //Toast.makeText(this, getString(R.string.invalid_password), Toast.LENGTH_SHORT).show();
//            return;
//        }
//        if (password.getText().toString().length() < 5) {
//
//            password.setError(getString(R.string.invalid_password_length));
//            password.requestFocus();
//          //  Toast.makeText(this, getString(R.string.invalid_password_length), Toast.LENGTH_SHORT).show();
//            return;
//        }
//        if (!password.getText().toString().equals(passwordConfirmation.getText().toString())) {
//            Toast.makeText(this, getString(R.string.password_should_be_same), Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        HashMap<String, Object> map = new HashMap<>();
//        map.put("password", password.getText().toString());
//        map.put("password_confirmation", passwordConfirmation.getText().toString());
//        map.put("id", Id);
//        map.put("otp", otp.getText().toString());
//
//        Log.d("OTP",":::::;;"+otp.getText().toString());
//        showLoading();
//        presenter.resetPassword(map);

        if(!(SharedHelper.getKey(this,"requestMode").isEmpty()) && SharedHelper.getKey(this,"requestMode").equalsIgnoreCase("phone")){
            if (otp.getText().toString().isEmpty()) {
                otp.setError("Please Enter OTP");
                otp.requestFocus();
                return;
            }else if (otp.getText().toString().length() !=6) {
                otp.setError("OTP must be six digits long");
                otp.requestFocus();
                return ;
            } else if (password.getText().toString().isEmpty()) {
                password.setError("Please enter password");
                password.requestFocus();
                return;
                //  Toasty.error(this, getString(R.string.invalid_old_password), Toast.LENGTH_SHORT, true).show();
            } else if (passwordConfirmation.getText().toString().isEmpty()) {
                passwordConfirmation.setError("Please enter new password");
                passwordConfirmation.requestFocus();
                return;
                // Toasty.error(this, getString(R.string.invalid_new_password), Toast.LENGTH_SHORT, true).show();
            } else if (!password.getText().toString().equals(passwordConfirmation.getText().toString())) {
                Toasty.error(this, getString(R.string.password_should_be_same), Toast.LENGTH_SHORT, true).show();
            } else {
                verifyOTPOnPhone();
            }
        }else {
            if (otp.getText().toString().isEmpty()) {
                otp.setError("Please Enter OTP");
                otp.requestFocus();
                return;
            }else if (otp.getText().toString().length() !=6) {
                otp.setError("OTP must be six digits long");
                otp.requestFocus();
                return ;
            }  else if (password.getText().toString().isEmpty()) {
                password.setError("Please enter password");
                password.requestFocus();
                return;
                //  Toasty.error(this, getString(R.string.invalid_old_password), Toast.LENGTH_SHORT, true).show();
            } else if (passwordConfirmation.getText().toString().isEmpty()) {
                passwordConfirmation.setError("Please enter new password");
                passwordConfirmation.requestFocus();
                return;
                // Toasty.error(this, getString(R.string.invalid_new_password), Toast.LENGTH_SHORT, true).show();
            } else if (!password.getText().toString().equals(passwordConfirmation.getText().toString())) {
                Toasty.error(this, getString(R.string.password_should_be_same), Toast.LENGTH_SHORT, true).show();
            } else {
                showLoading();
                HashMap<String, Object> map = new HashMap<>();
                map.put("id", SharedHelper.getKey(this, "id"));
                map.put("password", password.getText().toString());
                map.put("password_confirmation", passwordConfirmation.getText().toString());
                map.put("otp",otp.getText().toString());
                map.put("request_method","email");
                presenter.resetPassword(map);
            }
        }
    }

    private void verifyOTPOnPhone() {
        verifyCode(phoneAuthverificationId,otp.getText().toString().trim());
    }
    private void verifyCode(String code,String otp) {
        PhoneAuthCredential credential = PhoneAuthProvider.getCredential(code, otp);
        signInWithCredential(credential);
    }

    private void signInWithCredential(PhoneAuthCredential credential) {
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            showLoading();
                            HashMap<String, Object> map = new HashMap<>();
                            map.put("id", SharedHelper.getKey(ForgotPasswordActivity.this, "id"));
                            map.put("password", passwordConfirmation.getText().toString());
                            map.put("password_confirmation", passwordConfirmation.getText().toString());
                            map.put("request_method","phone");
                            presenter.resetPassword(map);
                        } else {
                            hideLoading();
                            Toasty.error(getApplicationContext(), "You entered wrong OTP!", Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    @Override
    public void onSuccess(Object object) {
        hideLoading();
        Toasty.success(this, getText(R.string.password_changed_successfully), Toast.LENGTH_SHORT).show();
        finishAffinity();
//        startActivity(new Intent(this, EmailActivity.class));
        onBackPressed();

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

    @Override
    public void onBackPressed() {
        //super.onBackPressed();
        EmailActivity.isResendActive=true;
        startActivity(new Intent(ForgotPasswordActivity.this,EmailActivity.class));
        super.onBackPressed();
    }
}


