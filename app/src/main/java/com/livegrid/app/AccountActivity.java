package com.livegrid.ngapp;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;

public abstract class AccountActivity extends Activity {
    abstract String suffix();
    WebView web;
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        WebView.setDataDirectorySuffix(suffix());
        web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.getSettings().setUserAgentString("Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0 Mobile Safari/537.36");
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(web, true);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        setContentView(web);
        String url = getIntent().getStringExtra("url");
        web.loadUrl(url != null ? url : "https://www.tiktok.com/");
    }
    public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
