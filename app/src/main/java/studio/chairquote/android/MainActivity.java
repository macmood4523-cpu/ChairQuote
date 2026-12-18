package studio.chairquote.android;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.*;
import android.widget.FrameLayout;
import java.io.*;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        FrameLayout root = new FrameLayout(this);
        WebView view = new WebView(this);
        root.addView(view);
        root.setOnApplyWindowInsetsListener((v,i)->{
            v.setPadding(i.getSystemWindowInsetLeft(),i.getSystemWindowInsetTop(),
                         i.getSystemWindowInsetRight(),i.getSystemWindowInsetBottom());
            return i.consumeSystemWindowInsets();
        });
        setContentView(root);
        WebSettings settings = view.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setBlockNetworkLoads(true);
        view.addJavascriptInterface(new Object() {
            @JavascriptInterface public void share(String text) {
                if (text == null || text.trim().isEmpty() || text.length() > 1600) return;
                runOnUiThread(() -> {
                    Intent send = new Intent(Intent.ACTION_SEND)
                        .setType("text/plain").putExtra(Intent.EXTRA_TEXT, text);
                    startActivity(Intent.createChooser(send, "Share quote"));
                });
            }
        }, "ChairAndroid");
        view.setWebChromeClient(new WebChromeClient());
        view.setWebViewClient(new WebViewClient(){
            @Override public boolean shouldOverrideUrlLoading(WebView w, WebResourceRequest r){ return true; }
        });
        try (InputStream in=getAssets().open("index.html")){
            ByteArrayOutputStream data=new ByteArrayOutputStream();
            byte[] buf=new byte[4096];
            int len;
            while((len=in.read(buf))!=-1) data.write(buf,0,len);
            view.loadDataWithBaseURL("https://chairquote.invalid/",data.toString("UTF-8"),"text/html","UTF-8",null);
        } catch(IOException ex){throw new IllegalStateException(ex);}
    }
}
