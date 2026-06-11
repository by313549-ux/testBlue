package sh.cfw.utility.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.appcompat.app.c;
import androidx.appcompat.widget.Toolbar;
import java.net.URL;
import java.util.List;
import java.util.Map;
import m7.m;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.BuilderActivity;

/* loaded from: classes.dex */
public class BuilderActivity extends c {
    String L0;
    boolean M0 = false;

    /* loaded from: classes.dex */
    class a extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9973a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WebView f9974b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f9975c;

        a(String str, WebView webView, String str2) {
            this.f9973a = str;
            this.f9974b = webView;
            this.f9975c = str2;
        }

        /* INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str) {
            try {
                URL url = new URL(str);
                Map<String, List<String>> headerFields = url.openConnection().getHeaderFields();
                for (String str2 : headerFields.keySet()) {
                    StringBuilder sb = new StringBuilder();
                    for (String str3 : headerFields.get(str2)) {
                        sb.append(str3);
                        sb.append("");
                    }
                    if (str2 != null && str2.equals("Content-Type") && sb.toString().equals("application/zip")) {
                        m.b().c(url.openStream());
                        Intent intent = new Intent();
                        intent.putExtra("result", str);
                        intent.putExtra("requestCode", 64175);
                        BuilderActivity.this.setResult(-1, intent);
                        BuilderActivity builderActivity = BuilderActivity.this;
                        builderActivity.M0 = true;
                        builderActivity.finish();
                        return;
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, final String str) {
            if (str.equals(this.f9973a)) {
                this.f9974b.loadUrl(this.f9975c);
            }
            if (str.length() > 19 && str.startsWith("https://api.cfw.sh/") && str.contains("version")) {
                new Thread(new Runnable() { // from class: sh.cfw.utility.activities.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        BuilderActivity.a.this.b(str);
                    }
                }).start();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            BuilderActivity builderActivity = BuilderActivity.this;
            if (!builderActivity.M0) {
                builderActivity.M0 = true;
                builderActivity.Z();
                BuilderActivity.this.onBackPressed();
            }
        }
    }

    void Z() {
        Toast.makeText(this, "The toolkit is not available right now. Please try again later or check your internet connection.", 1).show();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTheme(R.style.AppTheme);
        String str = getString(R.string.app_theme_mode).equals("Day") ? "?light_mode=on" : "";
        setContentView(R.layout.activity_builder);
        W((Toolbar) findViewById(R.id.toolbar_builder));
        if (O() != null) {
            O().v("CFW Builder");
            O().s(true);
            O().t(true);
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.L0 = extras.getString("model");
        }
        String str2 = "https://apps-content.cfw.sh/embedded/" + this.L0 + "/" + str;
        WebView webView = (WebView) findViewById(R.id.builder);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.setWebViewClient(new a("https://apps-content.cfw.sh/embedded/reset", webView, str2));
        webView.loadUrl(str2);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
