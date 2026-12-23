package com.example.fmradio;

import android.app.Activity;
import android.net.*;
import android.os.Bundle;
import android.webkit.*;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.setWebViewClient(new WebViewClient());
        setContentView(web);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Use WiFi even though the radio's network has no internet
        ConnectivityManager cm = (ConnectivityManager) getSystemService(CONNECTIVITY_SERVICE);
        for (Network n : cm.getAllNetworks()) {
            NetworkCapabilities c = cm.getNetworkCapabilities(n);
            if (c != null && c.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) cm.bindProcessToNetwork(n);
        }
        web.loadUrl("http://192.168.4.1/");
    }
}
