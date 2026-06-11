package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class h {

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Bundle f1893a;

        /* renamed from: b  reason: collision with root package name */
        private IconCompat f1894b;

        /* renamed from: c  reason: collision with root package name */
        private final l[] f1895c;

        /* renamed from: d  reason: collision with root package name */
        private final l[] f1896d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f1897e;

        /* renamed from: f  reason: collision with root package name */
        boolean f1898f;

        /* renamed from: g  reason: collision with root package name */
        private final int f1899g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f1900h;
        @Deprecated

        /* renamed from: i  reason: collision with root package name */
        public int f1901i;

        /* renamed from: j  reason: collision with root package name */
        public CharSequence f1902j;

        /* renamed from: k  reason: collision with root package name */
        public PendingIntent f1903k;

        public a(int i8, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i8 != 0 ? IconCompat.b(null, "", i8) : null, charSequence, pendingIntent);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, l[] lVarArr, l[] lVarArr2, boolean z7, int i8, boolean z8, boolean z9) {
            this.f1898f = true;
            this.f1894b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f1901i = iconCompat.c();
            }
            this.f1902j = c.d(charSequence);
            this.f1903k = pendingIntent;
            this.f1893a = bundle == null ? new Bundle() : bundle;
            this.f1895c = lVarArr;
            this.f1896d = lVarArr2;
            this.f1897e = z7;
            this.f1899g = i8;
            this.f1898f = z8;
            this.f1900h = z9;
        }

        public PendingIntent a() {
            return this.f1903k;
        }

        public boolean b() {
            return this.f1897e;
        }

        public l[] c() {
            return this.f1896d;
        }

        public Bundle d() {
            return this.f1893a;
        }

        public IconCompat e() {
            int i8;
            if (this.f1894b == null && (i8 = this.f1901i) != 0) {
                this.f1894b = IconCompat.b(null, "", i8);
            }
            return this.f1894b;
        }

        public l[] f() {
            return this.f1895c;
        }

        public int g() {
            return this.f1899g;
        }

        public boolean h() {
            return this.f1898f;
        }

        public CharSequence i() {
            return this.f1902j;
        }

        public boolean j() {
            return this.f1900h;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public static Notification.BubbleMetadata a(b bVar) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        boolean A;
        boolean B;
        String C;
        Bundle D;
        Notification G;
        RemoteViews H;
        RemoteViews I;
        RemoteViews J;
        String K;
        String M;
        long N;
        b R;
        Notification S;
        boolean T;
        Icon U;

        /* renamed from: a  reason: collision with root package name */
        public Context f1904a;

        /* renamed from: e  reason: collision with root package name */
        CharSequence f1908e;

        /* renamed from: f  reason: collision with root package name */
        CharSequence f1909f;

        /* renamed from: g  reason: collision with root package name */
        PendingIntent f1910g;

        /* renamed from: h  reason: collision with root package name */
        PendingIntent f1911h;

        /* renamed from: i  reason: collision with root package name */
        RemoteViews f1912i;

        /* renamed from: j  reason: collision with root package name */
        Bitmap f1913j;

        /* renamed from: k  reason: collision with root package name */
        CharSequence f1914k;

        /* renamed from: l  reason: collision with root package name */
        int f1915l;

        /* renamed from: o  reason: collision with root package name */
        boolean f1918o;

        /* renamed from: p  reason: collision with root package name */
        d f1919p;

        /* renamed from: q  reason: collision with root package name */
        CharSequence f1920q;

        /* renamed from: r  reason: collision with root package name */
        CharSequence f1921r;

        /* renamed from: s  reason: collision with root package name */
        CharSequence[] f1922s;

        /* renamed from: t  reason: collision with root package name */
        int f1923t;

        /* renamed from: u  reason: collision with root package name */
        int f1924u;

        /* renamed from: v  reason: collision with root package name */
        boolean f1925v;

        /* renamed from: w  reason: collision with root package name */
        String f1926w;

        /* renamed from: x  reason: collision with root package name */
        boolean f1927x;

        /* renamed from: y  reason: collision with root package name */
        String f1928y;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<a> f1905b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        public ArrayList<k> f1906c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        ArrayList<a> f1907d = new ArrayList<>();

        /* renamed from: n  reason: collision with root package name */
        boolean f1917n = true;

        /* renamed from: z  reason: collision with root package name */
        boolean f1929z = false;
        int E = 0;
        int F = 0;
        int L = 0;
        int O = 0;
        int P = 0;

        /* renamed from: m  reason: collision with root package name */
        int f1916m = 0;
        @Deprecated
        public ArrayList<String> V = new ArrayList<>();
        boolean Q = true;

        public c(Context context, String str) {
            Notification notification = new Notification();
            this.S = notification;
            this.f1904a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.S.audioStreamType = -1;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void i(int i8, boolean z7) {
            Notification notification;
            int i9;
            if (z7) {
                notification = this.S;
                i9 = i8 | notification.flags;
            } else {
                notification = this.S;
                i9 = (~i8) & notification.flags;
            }
            notification.flags = i9;
        }

        public c a(a aVar) {
            if (aVar != null) {
                this.f1905b.add(aVar);
            }
            return this;
        }

        public Notification b() {
            return new i(this).b();
        }

        public Bundle c() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        public c e(int i8) {
            this.E = i8;
            return this;
        }

        public c f(PendingIntent pendingIntent) {
            this.f1910g = pendingIntent;
            return this;
        }

        public c g(CharSequence charSequence) {
            this.f1909f = d(charSequence);
            return this;
        }

        public c h(CharSequence charSequence) {
            this.f1908e = d(charSequence);
            return this;
        }

        public c j(boolean z7) {
            i(2, z7);
            return this;
        }

        public c k(int i8) {
            this.S.icon = i8;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d {
    }

    public static Bundle a(Notification notification) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 19) {
            return notification.extras;
        }
        if (i8 >= 16) {
            return j.c(notification);
        }
        return null;
    }
}
