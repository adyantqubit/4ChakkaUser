package com.movinggoods.app.ui.activity.login;

import static com.movinggoods.app.MvpApplication.RIDE_REQUEST;

import android.app.AlertDialog;
import android.content.Intent;

import androidx.annotation.NonNull;
//Added by Ashish
import androidx.constraintlayout.widget.ConstraintLayout;
//End of code addition
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Bundle;
import android.provider.Settings;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
//Added by Ashish
import android.widget.LinearLayout;
import android.widget.ProgressBar;
//End of code addition
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.facebook.AccessToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.facebook.login.widget.LoginButton;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.movinggoods.app.BuildConfig;
import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.data.SharedHelper;
import com.movinggoods.app.data.network.model.ForgotResponse;
import com.movinggoods.app.data.network.model.ForgotResponse1;
import com.movinggoods.app.data.network.model.Token;
import com.movinggoods.app.ui.activity.social.GoogleActivity;
import com.movinggoods.app.ui.activity.forgot_password.ForgotPasswordActivity;
import com.movinggoods.app.ui.activity.main.MainActivity;
import com.movinggoods.app.ui.activity.register.RegisterActivity;
//added by ashish
import com.movinggoods.app.ui.activity.social.SocialLoginActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsLogger;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import es.dmoral.toasty.Toasty;

public class EmailActivity extends BaseActivity implements LoginIView, GoogleApiClient.OnConnectionFailedListener {

    @BindView(R.id.email)
    EditText email;
    @BindView(R.id.pass)
    EditText pass;
    @BindView(R.id.toolbar)
    ImageView mToolbar;
    @BindView(R.id.facebook_Login)
    Button facebook_Login;
    @BindView(R.id.google_Login)
    ImageView google_Login;
    @BindView(R.id.login_button)
    LoginButton login_button;

    @BindView(R.id.resend_otp)
    TextView resendOtp;
    @BindView(R.id.login_options)
    RadioGroup loginOptions;



    String OTP="";
    private FirebaseAuth mAuth;
    private String verificationId;
    String monile0 ,Email0 ;
    String num="";

    public static boolean isResendActive=false;
    public static String phoneAuthverificationId;
    public static PhoneAuthProvider.ForceResendingToken mResendToken=null;

    public static String TAG = "";
    private loginPresenter<EmailActivity> presenter = new loginPresenter();

    @Override
    public int getLayoutId() {
        return R.layout.activity_email;
    }

    private CallbackManager callbackManager;
    private HashMap<String, Object> map = new HashMap<>();
    private GoogleSignInClient mGoogleSignInClient;
    private GoogleApiClient googleApiClient;
    SignInButton signInButton;
    TextView textView;
    private static final int RC_SIGN_IN = 1;
    private LoginManager loginManager;

    @Override
    public void initView() {
        ButterKnife.bind(this);

        map.put("device_token", SharedHelper.getKey(this, "device_token"));
        map.put("device_id", SharedHelper.getKey(this, "device_id"));
        map.put("device_type", BuildConfig.DEVICE_TYPE);

        /**
         * Added by- Ashish on 16-09-2022
         * Issue No- 4CH-E03
         * Reason- user should get OTP on mobile number
         */
        mAuth = FirebaseAuth.getInstance();
        /**
         * End of code addition
         */
        GoogleSignInOptions gso =  new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();
        googleApiClient=new GoogleApiClient.Builder(this)
                .enableAutoManage(this,this)
                .addApi(Auth.GOOGLE_SIGN_IN_API,gso)
                .build();
        presenter.attachView(this);
        mToolbar.setOnClickListener(v -> finish());


         findViewById(R.id.imageView2).setOnClickListener(view -> {
             /**
              * Added by- Ashish on 16-09-2022
              * Issue No- 4CH-E03
              * Reason- user should get OTP on mobile number
              */
             pass.setHint("Enter Password");
             pass.setText("");
             isResendActive=true;
             loginOptions.setVisibility(View.INVISIBLE);
             resendOtp.setVisibility(View.INVISIBLE);
             if(email.getError()!=null && !email.getError().toString().isEmpty()){
                 email.setError(null);
                 loginOptions.check(R.id.login_options_otp);
             }
             /**
              * End of code addition
              */
             /**
              * Added by Manisha date-25/09/2022
              * Issue - CHAKKA-89
              * Remove error message when we click on other options or textfields
              */
             if(pass.getError()!=null && !pass.getError().toString().isEmpty()){
                 pass.setError(null);
             }
             /**
              * End of added code
              */
             ((TextInputLayout)findViewById(R.id.textInputLayout)).setHint("Email");
             ((EditText)findViewById(R.id.email)).setText("");
             ((ImageView)findViewById(R.id.imageView)).setBackgroundResource(R.drawable.button_round_white);
             ((ImageView)findViewById(R.id.imageView2)).setBackgroundResource(R.drawable.button_round_accent);
             ((EditText)findViewById(R.id.email)).setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);

             String pk="Pawan";
                    num=pk;
         });
         findViewById(R.id.imageView).setOnClickListener(view -> {
             /**
              * Added by- Ashish on 16-09-2022
              * Issue No- 4CH-E03
              * Reason- user should get OTP on mobile number
              */
             loginOptions.setVisibility(View.VISIBLE);
             pass.setText("");
             pass.setHint("Enter OTP");
             loginOptions.check(R.id.login_options_otp);
             if(email.getError()!=null && !email.getError().toString().isEmpty()){
                 email.setError(null);
                 loginOptions.check(R.id.login_options_otp);
             }
             /**
              * End of code addition
              */

             /**
              * Added by Manisha date-25/09/2022
              * Issue - CHAKKA-89
              * Remove error message when we click on other options or textfields
              */
             if(pass.getError()!=null && !pass.getError().toString().isEmpty()){
                 pass.setError(null);
                 //loginOptions.check(R.id.login_options_otp);
             }
             /**
              * End of added code
              */

             ((TextInputLayout)findViewById(R.id.textInputLayout)).setHint("Phone number");
             ((EditText)findViewById(R.id.email)).setText("");
             ((ImageView)findViewById(R.id.imageView)).setBackgroundResource(R.drawable.button_round_accent);
             ((ImageView)findViewById(R.id.imageView2)).setBackgroundResource(R.drawable.button_round_white);
             ((EditText)findViewById(R.id.email)).setInputType(InputType.TYPE_CLASS_PHONE);

             String pk="kumar";
             num=pk;

         });

        /**
         * Added by- Ashish on 16-09-2022
         * Issue No- 4CH-E03
         * Reason- user should get OTP on mobile number
         */
        int selectedId = loginOptions.getCheckedRadioButtonId();
        if (selectedId == R.id.login_options_password) {
            pass.setHint("Enter your password");
        }else{
            pass.setHint("Enter OTP");
        }
        /**
         * Added by Manisha date-25/09/2022
         * Issue - CHAKKA-89
         * Remove error message when we click on other options or textfields
         */
//        EditText txtEdit = (EditText) findViewById(R.id.edittxt);

        pass.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus) {
                    pass.setError(null);
                    // code to execute when EditText loses focus
                }
            }
        });
        /**
         * End of added code
         */

        loginOptions.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
             @Override
             public void onCheckedChanged(RadioGroup group, int checkedId) {
                 pass.getText().clear();
                 pass.setHint(" ");
                 if(checkedId==R.id.login_options_password){
                     pass.setHint("Enter your password");
                 }else{
                     pass.setHint("Enter OTP");
                 }

                 /**
                  * Added by Manisha date-25/09/2022
                  * Issue - CHAKKA-89
                  * Remove error message when we click on other options or textfields
                  */
                 if(pass.getError()!=null && !pass.getError().toString().isEmpty()){
                     pass.setError(null);
                 }
                 /**
                  * End of added code
                  */
             }
         });
        /**
         * End of code addition
         */
        //if (BuildConfig.DEBUG) email.setText("User@demo.com");
        findViewById(R.id.toolbar).setOnClickListener(view->{
            //finish();
            onBackPressed();
        });
    }

    /**
     * Commented and modified by- Ashish on 16-09-2022
     * Reason- To add resend OTP functionality
     */
    //@OnClick({R.id.sign_up, R.id.next,R.id.forgot_password,R.id.google_Login,R.id.facebook_Login,R.id.login_button})
    @OnClick({R.id.sign_up, R.id.next,R.id.forgot_password,R.id.google_Login,R.id.facebook_Login,R.id.login_button,R.id.resend_otp})
    public void onViewClicked(View view) {
        switch (view.getId()) {

            case R.id.login_button:
                showLoading();
                callbackManager = CallbackManager.Factory.create();
                login_button = findViewById(R.id.login_button);
                facebookLogin();
                break ;

            case R.id.facebook_Login:
                showLoading();
                break ;

            case R.id.google_Login:
                showLoading();
                Intent intent = Auth.GoogleSignInApi.getSignInIntent(googleApiClient);
                startActivityForResult(intent,RC_SIGN_IN);
                break ;

            case R.id.forgot_password:

//                    if (email.getText().toString().isEmpty()) {
//                        email.setError("Please enter valid email");
//                        email.requestFocus();
//                        return;
//                    }
//                    showLoading();
//                    Email0 = email.getText().toString();
//                    presenter.forgotPassword(Email0);
                if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")&& email.getText().toString().isEmpty()) {
                    email.setError("Please Enter Phone number");
                    email.requestFocus();
                    loginOptions.check(R.id.login_options_otp);
                    return;
                }
                if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")&& email.getText().toString().length()!=10) {
                    email.setError("Phone number must be 10 digit long");
                    email.requestFocus();
                    loginOptions.check(R.id.login_options_otp);
                    return;
                }
                if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("email")&& email.getText().toString().isEmpty()) {
                    email.setError("Please Enter Email");
                    email.requestFocus();
                    return;
                }
                if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")){
                    showLoading();
                    String Email01= email.getText().toString();
                    presenter.forgotPassword(Email01);
                    break;
                }else{
                    showLoading();
                    String Email01= email.getText().toString();
                    presenter.forgotPassword1(Email01);
                    break;
                }
            case R.id.sign_up:
                startActivity(new Intent(this, RegisterActivity.class));
                break;
            /**
             * Added by- Ashish on 16-09-2022
             * Issue No- 4CH-E03
             * Reason- user should get OTP on mobile number
             */
            case R.id.resend_otp:
                if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")&& email.getText().toString().isEmpty()) {
                    email.setError("Please Enter Phone number");
                    email.requestFocus();
                    loginOptions.check(R.id.login_options_otp);
                    // Toasty.error(this, getString(R.string.invalid_email), Toast.LENGTH_SHORT, true).show();
                    return;
                }
                if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")&& email.getText().toString().length()!=10) {
                    email.setError("Phone number must be 10 digit long");
                    email.requestFocus();
                    loginOptions.check(R.id.login_options_otp);
                    // Toasty.error(this, getString(R.string.invalid_email), Toast.LENGTH_SHORT, true).show();
                    return;
                }
                Email0 = email.getText().toString();

                if(((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")){
                    showLoading();
                    isResendActive=true;
                    presenter.checkPhoneExists(Email0);
                }
                break;
            /**
             * End of code addition
             */
            case R.id.next:

                if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number") && email.getText().toString().isEmpty()) {
                    email.setError("Please Enter Phone number");
                    email.requestFocus();
                    loginOptions.check(R.id.login_options_otp);
                    return;
                }
                if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number") && email.getText().toString().length()!=10) {
                    email.setError("Phone number must be 10 digit long");
                    email.requestFocus();
                    loginOptions.check(R.id.login_options_otp);
                    return;
                }
                if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("Email") && email.getText().toString().isEmpty()) {
                    email.setError("Please Enter Email");
                    email.requestFocus();
                    loginOptions.check(R.id.login_options_otp);
                    return;
                }
                Email0 = email.getText().toString();
                showLoading();
                if(((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")){
                    //for phone login
                    int selectedId = loginOptions.getCheckedRadioButtonId();
                    if (selectedId == R.id.login_options_password) {
                        login();
                    }else{
//                            loginUsingOTP();
                        presenter.checkPhoneExists(Email0);
                    }
                }else{
                    //for email login
                    login();
                }


//                if (email.getText().toString().isEmpty()) {
//                    email.setError(getString(R.string.invalid_email));
//                    email.requestFocus();
//                    return;
//                }
//
//                /**
//                 * Modified by- Ashish on 16-09-2022
//                 * Issue No- 4CH-E03
//                 * Reason- user should get OTP on mobile number
//                 */
//                int selectedId = loginOptions.getCheckedRadioButtonId();
//                if (selectedId == R.id.login_options_password) {
//                    login();
//                }else{
//                    loginUsingOTP();
//                }
//                /**
//                 * End of code addition
//                 */
//                break;
        }
    }

    /**
     * Added by- Ashish on 16-09-2022
     * Issue No- 4CH-E03
     * Reason- user should get OTP on mobile number
     */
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
            pass.setText(phoneAuthCredential.getSmsCode());
            signInWithCredential(phoneAuthCredential);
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
            resendOtp.setVisibility(View.VISIBLE);
            pass.requestFocus();
            phoneAuthverificationId = s;
            mResendToken=forceResendingToken;
        }

    };

    private void signInWithCredential(PhoneAuthCredential credential) {
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            hideLoading();
                            otpLoginUsingPhone();
                        } else {
                            hideLoading();
                            Toasty.error(getApplicationContext(), "You entered wrong OTP!", Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    /**
     * End of code addition
     */

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==RC_SIGN_IN){
            GoogleSignInResult result = Auth.GoogleSignInApi.getSignInResultFromIntent(data);
            handleSignInResult(result);
        }
    }
    private void handleSignInResult(GoogleSignInResult result){
        if(result.isSuccess()){
            gotoProfile();
        }else{
            try{
                hideLoading();
            }catch (Exception e){

            }
            Toasty.info(getApplicationContext(),"Login Cancelled",Toast.LENGTH_LONG).show();
        }
    }
    private void gotoProfile(){
        Intent intent=new Intent(EmailActivity.this, GoogleActivity.class);
        if(Email0!=null && !Email0.trim().equalsIgnoreCase(""))
            intent.putExtra("mobile",Email0);
        startActivity(intent);
    }
    private void login() {
        hideLoading();
        try {
            /**
             * Commented by Manisha Date-11/09/2022
             */
//            if (email.getText().toString().isEmpty()) {
//                email.setError(getString(R.string.invalid_email));
//                email.requestFocus();
//                return;
//            }
            /**
             * End of comment
             */

            /**
             * Added by Manisha date-11/09/2022
             * Reason - To show proper error message on phone icon or email icon selected and text field is empty
             */
            if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")&& email.getText().toString().isEmpty()) {
                email.setError("Please Enter Phone number");
                email.requestFocus();
                loginOptions.check(R.id.login_options_password);
                return;
            }
            if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")&& email.getText().toString().length()!=10) {
                email.setError("Phone number must be 10 digit long");
                email.requestFocus();
                loginOptions.check(R.id.login_options_password);
                return;
            }
            if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("email")&& email.getText().toString().isEmpty()) {
                /**
                 * Commented by Manisha Date-15/09/2022
                 */
                //email.setError(getString(R.string.invalid_email));

                /**  Added by Manisha Date-15/09/2022
                 * Issue - 4ch-27
                 * Reason - When email field is empty, proper message should display
                 * * */
                email.setError("Please Enter Email");
                email.requestFocus();
                // Toasty.error(this, getString(R.string.invalid_email), Toast.LENGTH_SHORT, true).show();
                return;
            }
            /**
             * End of added code
             */
            if (pass.getText().toString().isEmpty()) {
                pass.setError(getString(R.string.invalid_password));
                pass.requestFocus();
                return;
            }

            /**
             * Commented by Manisha Date-12/09/2022
             * Reason - To remove validation from password field
             */
//          if (pass.getText().toString().length() < 8) {
//              pass.setError(getString(R.string.invalid_password_length));
//              pass.requestFocus();
//                return ;
//            }
            /**
             * End of comment
             */

            /**
             * Added by Manisha Date-15/09/2022
             * Reason - To set password validation of min length 5
             */
            if (pass.getText().toString().length() < 5) {
              pass.setError(getString(R.string.invalid_password_length));
              pass.requestFocus();
                return ;
            }
            /**
             * End of added code
             */

            if (SharedHelper.getKey(this, "device_token").isEmpty()) {
                FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(task -> {
                    if (task.isSuccessful())
                        SharedHelper.putKey(this, "device_token", task.getResult().getToken());
                     else
                        Log.w("PasswordActivity", "getInstanceId failed", task.getException());
                });
                return;
            }

            if (SharedHelper.getKey(this, "device_id").isEmpty()) {
                SharedHelper.putKey(this, "device_id", Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID));
            }

            HashMap<String, Object> map = new HashMap<>();
            map.put("username", email.getText().toString());
            map.put("password", pass.getText().toString());
            map.put("device_token", SharedHelper.getKey(this, "device_token", "No device"));
            map.put("device_id", SharedHelper.getKey(this, "device_id", "123"));
            map.put("device_type", BuildConfig.DEVICE_TYPE);
            presenter.login(map);
            showLoading();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Added by- Ashish on 16-09-2022
     * Issue No- 4CH-E03
     * Reason- user should get OTP on mobile number
     */
    private void loginUsingOTP() {
        try {
            if (email.getText().toString().isEmpty()) {
                if(((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")){
                    email.setError(getString(R.string.invalid_phone));
                }else{
                    email.setError(getString(R.string.invalid_email));
                }
                email.requestFocus();
                return;
            }
            if (pass.getText().toString().isEmpty()) {
                pass.setError("Please Enter OTP");
                pass.requestFocus();
                return;
            }
            if (pass.getText().toString().length() !=6) {
                pass.setError("OTP must be six digits long");
                pass.requestFocus();
                return ;
            }
            if(((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("phone number")){
                showLoading();
                verifyOTPOnPhone();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void verifyOTPOnPhone() {
        verifyCode(phoneAuthverificationId,pass.getText().toString().trim());
    }

    private void verifyCode(String code,String otp) {
        PhoneAuthCredential credential = PhoneAuthProvider.getCredential(code, otp);
        signInWithCredential(credential);
    }

    private void otpLoginUsingPhone(){
        if (SharedHelper.getKey(this, "device_token").isEmpty()) {
            FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    SharedHelper.putKey(this, "device_token", task.getResult().getToken());
                    Log.d("FCM_TOKEN", task.getResult().getToken());
                } else Log.w("PasswordActivity", "getInstanceId failed", task.getException());
            });
            return;
        }

        if (SharedHelper.getKey(this, "device_id").isEmpty()) {
            SharedHelper.putKey(this, "device_id", Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID));
        }

        HashMap<String, Object> map = new HashMap<>();
        map.put("username", email.getText().toString());
        map.put("device_token", SharedHelper.getKey(this, "device_token", "No device"));
        map.put("device_id", SharedHelper.getKey(this, "device_id", "123"));
        map.put("device_type", BuildConfig.DEVICE_TYPE);

        showLoading();
        presenter.loginUsingOTPOnPhone(map);
    }

    @Override
    public void onPhoneSuccess(JsonObject msg) {
        hideLoading();
        if(msg.has("exists")){
            JsonElement json = msg.get("exists");
            String exists = json.getAsString();
            if(exists.equalsIgnoreCase("yes")) {

//                if(isResendActive){
//                    if(mResendToken!=null) {
//                        isResendActive=false;
//                        showLoading();
//                        resendVerificationCode("+91" + Email0, mResendToken);
//                    }
//                }else {
//                    if(phoneAuthverificationId==null || phoneAuthverificationId.trim().equalsIgnoreCase("") || phoneAuthverificationId.trim().isEmpty()){
//                        showLoading();
//                        //if verification id is not initialized then use firebase to initialize verification id and generate otp
//                        sendVerificationCode("+91" + Email0);
//                    }else{
//                        loginUsingOTP();
//                    }
//                }

//                if(phoneAuthverificationId==null || phoneAuthverificationId.trim().equalsIgnoreCase("") || phoneAuthverificationId.trim().isEmpty()){
                if(phoneAuthverificationId==null){
                    showLoading();
                    //if verification id is not initialized then use firebase to initialize verification id and generate otp
                    sendVerificationCode("+91" + Email0);

                }else{
                    resendOtp.setVisibility(View.VISIBLE);
                    if(isResendActive){
                        if(mResendToken!=null) {
                            showLoading();
                            isResendActive=false;
                            resendVerificationCode("+91" + Email0, mResendToken);
                        }
                    }else {
                        loginUsingOTP();
                    }
                }
            }
            else {
                loginOptions.check(R.id.login_options_otp);
                final AlertDialog dialog = new AlertDialog.Builder(EmailActivity.this)
                        .setTitle("Register Now?")
                        .setMessage("Your mobile number is not registered. Do you want to register now?")
                        .setPositiveButton("Yes", null)
                        .setNegativeButton("No", null)
                        .setIcon(R.drawable.ic_user)
                        .show();

                Button positiveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
                positiveButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showLoading();
                        Intent intent = Auth.GoogleSignInApi.getSignInIntent(googleApiClient);
                        intent.putExtra("mobile",Email0);
                        startActivityForResult(intent,RC_SIGN_IN);
                    }
                });

                Button negativeButton = dialog.getButton(AlertDialog.BUTTON_NEGATIVE);
                negativeButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.cancel();
                        loginOptions.check(R.id.login_options_password);
                    }
                });
            }
        }
    }

    /**
     * End of code addition
     */

    @Override
    public void onSuccess(Token token) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        Log.d("Token......",":::::"+token);
        String accessToken = "Bearer " + token.getAccessToken();
        SharedHelper.putKey(this, "access_token", accessToken);
        //SharedHelper.putKey(this, "refresh_token", token.getRefreshToken());
        SharedHelper.putKey(this, "logged_in", true);
        finishAffinity();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    @Override
    public void onSuccess(ForgotResponse forgotResponse) {
        hideLoading();
//        intent.putExtra("phone", forgotResponse.getEmail());
//        intent.putExtra("otp", forgotResponse.getUser().getOtp());
        SharedHelper.putKey(this, "id", String.valueOf(forgotResponse.getUser().getId()));
        SharedHelper.putKey(this, "requestMode", "phone");
        SharedHelper.putKey(this, "phoneNo", email.getText().toString());
        startActivity(new Intent(this, ForgotPasswordActivity.class));
        finish();
    }

    @Override
    public void onSuccess(ForgotResponse1 response1) {

        hideLoading();
        Toasty.success(this, response1.getMessage(), Toast.LENGTH_SHORT, true).show();
        SharedHelper.putKey(this, "email", email.getText().toString());
        SharedHelper.putKey(this, "otp", String.valueOf(response1.getUser().getOtp()));
        SharedHelper.putKey(this, "id", String.valueOf(response1.getUser().getId()));
        SharedHelper.putKey(this, "requestMode", "email");
        startActivity(new Intent(this, ForgotPasswordActivity.class));
        finish();

    }

    @Override
    public void onError(Throwable e,String a) {
        TAG = "PasswordActivity";
        handleError(e);
        if(a.equals("login")){
            //Toasty.error(this,"Your account is blocked,please contact to adminstration", Toast.LENGTH_SHORT, true).show();
        }
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

    }

    public void facebookLogin()
    {

        loginManager = LoginManager.getInstance();
        callbackManager = CallbackManager.Factory.create();
        login_button.setReadPermissions("email", "public_profile", "user_friends");
        loginManager.registerCallback(callbackManager, new FacebookCallback<LoginResult>() {

            @Override
            public void onSuccess(LoginResult loginResult)
            {
                GraphRequest request = GraphRequest.newMeRequest(loginResult.getAccessToken(), new GraphRequest.GraphJSONObjectCallback() {

                    @Override
                    public void onCompleted(JSONObject object, GraphResponse response)
                    {

                        if (object != null) {
                            try {
                                String name = object.getString("name");
                                String email = object.getString("email");
                                String fbUserID = object.getString("id");


                                Log.d("Name","::::::::"+name);

                                disconnectFromFacebook();
                                hideLoading();
                                // do action after Facebook login success
                                // or call your API
                            }
                            catch (JSONException | NullPointerException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                });

                Bundle parameters = new Bundle();
                parameters.putString("fields", "id, name, email, gender, birthday");
                request.setParameters(parameters);
                request.executeAsync();
            }

            @Override
            public void onCancel()
            {
                Log.v("LoginScreen", "---onCancel");
            }

            @Override
            public void onError(FacebookException error)
            {
                // here write code when get error
                Log.v("LoginScreen", "----onError: " + error.getMessage());
            }
        });
    }


    public void disconnectFromFacebook()
    {
        if (AccessToken.getCurrentAccessToken() == null) {
            return; // already logged out
        }

        new GraphRequest(
                AccessToken.getCurrentAccessToken(),
                "/me/permissions/",
                null,
                HttpMethod.DELETE,
                new GraphRequest.Callback() {
                    @Override
                    public void onCompleted(GraphResponse graphResponse)
                    {
                        LoginManager.getInstance().logOut();
                    }
                })
                .executeAsync();
    }
    public void printHashKey()
    {

        // Add code to print out the key hash
        try {

            PackageInfo info = getPackageManager().getPackageInfo("com.example.facebook_login", PackageManager.GET_SIGNATURES);

            for (Signature signature : info.signatures) {

                MessageDigest md = MessageDigest.getInstance("SHA");
                md.update(signature.toByteArray());
                Log.d("KeyHash:", Base64.encodeToString(md.digest(), Base64.DEFAULT));
            }
        }

        catch (PackageManager.NameNotFoundException e) {
        }

        catch (NoSuchAlgorithmException e) {
        }
    }

    @Override
    public void onError(Throwable e){
        hideLoading();
        System.out.println("------------------------------------------------");
        System.out.println(e.getMessage());
    }

}
