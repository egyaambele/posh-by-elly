package com.poshbyelly.app;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

public final class MainActivity extends Activity {
    private static final String APP_HOST = "egyaambele.github.io";
    private static final String APP_PATH = "/posh-by-elly";
    private static final String START_URL = "https://egyaambele.github.io/posh-by-elly/?source=android-app";

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportMultipleWindows(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return handleUrl(request.getUrl());
            }
        });

        setContentView(webView);
        webView.loadUrl(START_URL);
    }

    private boolean handleUrl(Uri uri) {
        String scheme = uri.getScheme();
        if ("https".equals(scheme)
                && APP_HOST.equals(uri.getHost())
                && (APP_PATH.equals(uri.getPath()) || uri.getPath().startsWith(APP_PATH + "/"))) {
            return false;
        }

        if ("https".equals(scheme) || "tel".equals(scheme)) {
            Intent intent = new Intent(
                    "tel".equals(scheme) ? Intent.ACTION_DIAL : Intent.ACTION_VIEW,
                    uri
            );
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException error) {
                Toast.makeText(this, "No app is available to open this link.", Toast.LENGTH_LONG).show();
            }
        }
        return true;
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
