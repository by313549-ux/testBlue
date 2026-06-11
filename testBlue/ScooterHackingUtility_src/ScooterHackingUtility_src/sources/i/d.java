package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import d.i;

/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    private int f6904a;

    /* renamed from: b  reason: collision with root package name */
    private Resources.Theme f6905b;

    /* renamed from: c  reason: collision with root package name */
    private LayoutInflater f6906c;

    /* renamed from: d  reason: collision with root package name */
    private Configuration f6907d;

    /* renamed from: e  reason: collision with root package name */
    private Resources f6908e;

    public d() {
        super(null);
    }

    public d(Context context, int i8) {
        super(context);
        this.f6904a = i8;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f6905b = theme;
    }

    private Resources b() {
        Resources resources;
        if (this.f6908e == null) {
            Configuration configuration = this.f6907d;
            if (configuration == null) {
                resources = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                resources = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources2 = super.getResources();
                Configuration configuration2 = new Configuration(resources2.getConfiguration());
                configuration2.updateFrom(this.f6907d);
                this.f6908e = new Resources(resources2.getAssets(), resources2.getDisplayMetrics(), configuration2);
            }
            this.f6908e = resources;
        }
        return this.f6908e;
    }

    private void d() {
        boolean z7 = this.f6905b == null;
        if (z7) {
            this.f6905b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f6905b.setTo(theme);
            }
        }
        e(this.f6905b, this.f6904a, z7);
    }

    public void a(Configuration configuration) {
        if (this.f6908e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f6907d == null) {
            this.f6907d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f6904a;
    }

    protected void e(Resources.Theme theme, int i8, boolean z7) {
        theme.applyStyle(i8, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f6906c == null) {
            this.f6906c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f6906c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f6905b;
        if (theme != null) {
            return theme;
        }
        if (this.f6904a == 0) {
            this.f6904a = i.d_res_0x7f13021f;
        }
        d();
        return this.f6905b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i8) {
        if (this.f6904a != i8) {
            this.f6904a = i8;
            d();
        }
    }
}
