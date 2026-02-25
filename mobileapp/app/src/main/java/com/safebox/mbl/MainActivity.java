package com.safebox.mbl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.safebox.mbl.config.AppConfig;
import com.safebox.mbl.progress.ProgressNotify;

import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private WebView webView;

    private String appUrl;

    private ProgressNotify progressNotify;

    private FragmentManager fragmentManager;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        webView = findViewById(R.id.webView1);
        webView.setWebViewClient(new WebViewClient() {

            @Override
            public void onPageFinished(WebView view, String url) {
                hideProgress();
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                final Thread t = new Thread(() -> {
                    final String reloadedUrl = resolveAppUrl();
                    if(reloadedUrl != null && !reloadedUrl.equals(appUrl)) {
                        appUrl = reloadedUrl;
                        saveUrl(appUrl);
                        webView.post(() -> {
                            webView.loadUrl(appUrl);
                        });
                    }
                });
                t.start();
            }
        });
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        webView.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
        showInProgress();
        final Thread t = new Thread(() -> {
            appUrl = loadUrl();
            if(appUrl == null || appUrl.isEmpty()) {
                appUrl = resolveAppUrl();
            }
            webView.post(() -> {
                webView.loadUrl(appUrl);
            });
        });
        t.start();
    }

    private void saveUrl(final String url) {
        final SharedPreferences settings = getSharedPreferences("safebox", Context.MODE_PRIVATE);
        final SharedPreferences.Editor edit = settings.edit();
        edit.putString(AppConfig.APP_URL_PROP, url);
        edit.apply();
    }

    private String loadUrl() {
        final SharedPreferences settings = getSharedPreferences("safebox", Context.MODE_PRIVATE);
        final String url = settings.getString(AppConfig.APP_URL_PROP, "");
        return url;
    }

    private String resolveAppUrl() {
        Map<String, String> props = null;
        try {
            props = AppConfig.getInstance().loadCloudProperties();
            System.out.println(props);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return props != null ? props.get(AppConfig.APP_URL_PROP) : null;
    }

    private void showInProgress() {
        if(fragmentManager == null) {
            fragmentManager = getSupportFragmentManager();
        }
        if(progressNotify == null) {
            progressNotify = ProgressNotify.get();
        }
        progressNotify.show(fragmentManager, "progressNotify");
    }

    private void hideProgress() {
        progressNotify.dismiss();
    }
}
