package com.movinggoods.app.ui.activity.login;

import android.content.Intent;

import androidx.annotation.NonNull;
//Added by Ashish
import androidx.constraintlayout.widget.ConstraintLayout;
//End of code addition
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Bundle;
import android.text.InputType;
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
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.iid.FirebaseInstanceId;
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
    public static String TAG = "";
    private loginPresenter<EmailActivity> presenter = new loginPresenter();




    @Override
    public int getLayoutId() {
        return R.layout.activity_email;
    }

    private CallbackManager callbackManager;
    private HashMap<String, Object> map = new HashMap<>();

    private GoogleSignInClient mGoogleSignInClient;
    SignInButton signInButton;
    private GoogleApiClient googleApiClient;
    TextView textView;
    String monile0 ,Email0 ;
    String num="";
    private static final int RC_SIGN_IN = 1;


    private LoginManager loginManager;
    @Override
    public void initView() {
        ButterKnife.bind(this);

        map.put("device_token", SharedHelper.getKey(this, "device_token"));
        map.put("device_id", SharedHelper.getKey(this, "device_id"));
        map.put("device_type", BuildConfig.DEVICE_TYPE);


        Log.d("Device_ID","::::::::"+SharedHelper.getKey(this, "device_id"));
        Log.d("device_token","::::::::"+SharedHelper.getKey(this, "device_token"));
        Log.d("DEVICE_TYPE","::::::::"+ BuildConfig.DEVICE_TYPE);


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
              * Added by Manisha Date-12/09/2022
              * Reason - To show proper error message on phone icon or email icon selected and text field is empty
              */
             if(email.getError()!=null && !email.getError().toString().isEmpty()){
                 email.setError(null);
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
              * Added by Manisha Date-12/09/2022
              * Reason - To show proper error message on phone icon or email icon selected and text field is empty
              */
             if(email.getError()!=null && !email.getError().toString().isEmpty()){
                 email.setError(null);
             }
             /**
              * End of added code
              */
             ((TextInputLayout)findViewById(R.id.textInputLayout)).setHint("Phone number");
             ((EditText)findViewById(R.id.email)).setText("");
             ((ImageView)findViewById(R.id.imageView)).setBackgroundResource(R.drawable.button_round_accent);
             ((ImageView)findViewById(R.id.imageView2)).setBackgroundResource(R.drawable.button_round_white);
             ((EditText)findViewById(R.id.email)).setInputType(InputType.TYPE_CLASS_PHONE); ;

             String pk="kumar";
             num=pk;



         });

        //if (BuildConfig.DEBUG) email.setText("User@demo.com");
    }


    @OnClick({R.id.sign_up, R.id.next,R.id.forgot_password,R.id.google_Login,R.id.facebook_Login,R.id.login_button})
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

                    if (email.getText().toString().isEmpty()) {
                        email.setError("Please enter valid email");
                        email.requestFocus();
                        return;
                    }
                    showLoading();
                    Email0 = email.getText().toString();
                    presenter.forgotPassword(Email0);

                break;
            case R.id.sign_up:
                startActivity(new Intent(this, RegisterActivity.class));
                break;
            case R.id.next:
                /**
                 * Commented by Manisha Date-11/09/2022
                 * Reason - Because we are already performing this action inside login()
                 */
//                if (email.getText().toString().isEmpty()) {
//                    email.setError(getString(R.string.invalid_email));
//                    email.requestFocus();
//                    return;
//                }
                /**
                 * End of comment
                 */
                login();
                break;
        }
    }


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
            Toast.makeText(getApplicationContext(),"Sign in cancel",Toast.LENGTH_LONG).show();
        }
    }
    private void gotoProfile(){
        Intent intent=new Intent(EmailActivity.this, GoogleActivity.class);
        startActivity(intent);
    }
    private void login() {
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
                // Toasty.error(this, getString(R.string.invalid_email), Toast.LENGTH_SHORT, true).show();
                return;
            }
            if (((TextInputLayout)findViewById(R.id.textInputLayout)).getHint().toString().equalsIgnoreCase("email")&& email.getText().toString().isEmpty()) {
                email.setError(getString(R.string.invalid_email));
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
                    if (task.isSuccessful()) {
                        SharedHelper.putKey(this, "device_token", task.getResult().getToken());
                        Log.d("FCM_TOKEN", task.getResult().getToken());
                    } else Log.w("PasswordActivity", "getInstanceId failed", task.getException());
                });
                return;
            }
            HashMap<String, Object> map = new HashMap<>();
            map.put("username", email.getText().toString());
            map.put("password", pass.getText().toString());
            map.put("device_token", SharedHelper.getKey(this, "device_token", "No device"));
            map.put("device_id", SharedHelper.getKey(this, "device_id", "123"));
            map.put("device_type", BuildConfig.DEVICE_TYPE);


            Log.d("EmAIL",":::"+email);
            Log.d("PAss",":::"+pass);

            showLoading();
            presenter.login(map);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }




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

    }

    @Override
    public void onSuccess(ForgotResponse forgotResponse) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        Toasty.success(this, forgotResponse.getMessage(), Toast.LENGTH_SHORT, true).show();

        Intent intent = new Intent(this, ForgotPasswordActivity.class);
        intent.putExtra("email", forgotResponse.getEmail());
        intent.putExtra("otp", forgotResponse.getUser().getOtp());
        intent.putExtra("id", forgotResponse.getUser().getId());
        SharedHelper.putKey(this, "otp", String.valueOf(forgotResponse.getUser().getOtp()));
        SharedHelper.putKey(this, "id", String.valueOf(forgotResponse.getUser().getId()));
        startActivity(intent);
    }

    @Override
    public void onSuccess(ForgotResponse1 response1) {

        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        Toasty.success(this, response1.getMessage(), Toast.LENGTH_SHORT, true).show();



        Intent intent = new Intent(this, ForgotPasswordActivity.class);
        intent.putExtra("mobile", response1.getMobile());
        intent.putExtra("otp", response1.getUser().getOtp());
        intent.putExtra("id", response1.getUser().getId());
        SharedHelper.putKey(this, "otp", String.valueOf(response1.getUser().getOtp()));
        SharedHelper.putKey(this, "id", String.valueOf(response1.getUser().getId()));
        startActivity(intent);


    }

    @Override
    public void onError(Throwable e,String a) {
        TAG = "PasswordActivity";
        handleError(e);
        Log.e("dkfhdkj",e.toString());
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



}
