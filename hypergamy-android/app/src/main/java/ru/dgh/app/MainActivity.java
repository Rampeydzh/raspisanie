package ru.dgh.app;
import android.app.Activity;import android.os.Bundle;import android.webkit.WebView;import android.webkit.WebViewClient;import android.webkit.WebChromeClient;import android.webkit.WebSettings;import android.graphics.Color;
public class MainActivity extends Activity {
 WebView w;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(Color.rgb(11,11,20));getWindow().setNavigationBarColor(Color.rgb(11,11,20));w=new WebView(this);w.setBackgroundColor(Color.rgb(11,11,20));WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);s.setAllowFileAccess(true);s.setLoadWithOverviewMode(true);s.setUseWideViewPort(true);w.setWebViewClient(new WebViewClient());w.setWebChromeClient(new WebChromeClient());setContentView(w);w.loadUrl("file:///android_asset/www/index.html");}
 public void onBackPressed(){if(w!=null)w.evaluateJavascript("if(document.querySelector('#chat').classList.contains('show'))closeChat();else if(document.querySelector('#modal').classList.contains('show'))closeModal();else go('feed')",null);else super.onBackPressed();}
}