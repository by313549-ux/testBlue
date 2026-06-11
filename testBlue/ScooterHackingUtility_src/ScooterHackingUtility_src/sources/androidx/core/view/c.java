package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import e0.h;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final f f2007a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final AbstractC0029c f2008a;

        public a(ClipData clipData, int i8) {
            this.f2008a = Build.VERSION.SDK_INT >= 31 ? new b(clipData, i8) : new d(clipData, i8);
        }

        public c a() {
            return this.f2008a.a();
        }

        public a b(Bundle bundle) {
            this.f2008a.b(bundle);
            return this;
        }

        public a c(int i8) {
            this.f2008a.d(i8);
            return this;
        }

        public a d(Uri uri) {
            this.f2008a.c(uri);
            return this;
        }
    }

    /* loaded from: classes.dex */
    private static final class b implements AbstractC0029c {

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo.Builder f2009a;

        b(ClipData clipData, int i8) {
            this.f2009a = new ContentInfo.Builder(clipData, i8);
        }

        @Override // androidx.core.view.c.AbstractC0029c
        public c a() {
            return new c(new e(this.f2009a.build()));
        }

        @Override // androidx.core.view.c.AbstractC0029c
        public void b(Bundle bundle) {
            this.f2009a.setExtras(bundle);
        }

        @Override // androidx.core.view.c.AbstractC0029c
        public void c(Uri uri) {
            this.f2009a.setLinkUri(uri);
        }

        @Override // androidx.core.view.c.AbstractC0029c
        public void d(int i8) {
            this.f2009a.setFlags(i8);
        }
    }

    /* renamed from: androidx.core.view.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private interface AbstractC0029c {
        c a();

        void b(Bundle bundle);

        void c(Uri uri);

        void d(int i8);
    }

    /* loaded from: classes.dex */
    private static final class d implements AbstractC0029c {

        /* renamed from: a  reason: collision with root package name */
        ClipData f2010a;

        /* renamed from: b  reason: collision with root package name */
        int f2011b;

        /* renamed from: c  reason: collision with root package name */
        int f2012c;

        /* renamed from: d  reason: collision with root package name */
        Uri f2013d;

        /* renamed from: e  reason: collision with root package name */
        Bundle f2014e;

        d(ClipData clipData, int i8) {
            this.f2010a = clipData;
            this.f2011b = i8;
        }

        @Override // androidx.core.view.c.AbstractC0029c
        public c a() {
            return new c(new g(this));
        }

        @Override // androidx.core.view.c.AbstractC0029c
        public void b(Bundle bundle) {
            this.f2014e = bundle;
        }

        @Override // androidx.core.view.c.AbstractC0029c
        public void c(Uri uri) {
            this.f2013d = uri;
        }

        @Override // androidx.core.view.c.AbstractC0029c
        public void d(int i8) {
            this.f2012c = i8;
        }
    }

    /* loaded from: classes.dex */
    private static final class e implements f {

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo f2015a;

        e(ContentInfo contentInfo) {
            this.f2015a = (ContentInfo) h.g(contentInfo);
        }

        @Override // androidx.core.view.c.f
        public ClipData a() {
            return this.f2015a.getClip();
        }

        @Override // androidx.core.view.c.f
        public int b() {
            return this.f2015a.getFlags();
        }

        @Override // androidx.core.view.c.f
        public ContentInfo c() {
            return this.f2015a;
        }

        @Override // androidx.core.view.c.f
        public int d() {
            return this.f2015a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f2015a + "}";
        }
    }

    /* loaded from: classes.dex */
    private interface f {
        ClipData a();

        int b();

        ContentInfo c();

        int d();
    }

    /* loaded from: classes.dex */
    private static final class g implements f {

        /* renamed from: a  reason: collision with root package name */
        private final ClipData f2016a;

        /* renamed from: b  reason: collision with root package name */
        private final int f2017b;

        /* renamed from: c  reason: collision with root package name */
        private final int f2018c;

        /* renamed from: d  reason: collision with root package name */
        private final Uri f2019d;

        /* renamed from: e  reason: collision with root package name */
        private final Bundle f2020e;

        g(d dVar) {
            this.f2016a = (ClipData) h.g(dVar.f2010a);
            this.f2017b = h.c(dVar.f2011b, 0, 5, "source");
            this.f2018c = h.f(dVar.f2012c, 1);
            this.f2019d = dVar.f2013d;
            this.f2020e = dVar.f2014e;
        }

        @Override // androidx.core.view.c.f
        public ClipData a() {
            return this.f2016a;
        }

        @Override // androidx.core.view.c.f
        public int b() {
            return this.f2018c;
        }

        @Override // androidx.core.view.c.f
        public ContentInfo c() {
            return null;
        }

        @Override // androidx.core.view.c.f
        public int d() {
            return this.f2017b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f2016a.getDescription());
            sb.append(", source=");
            sb.append(c.e(this.f2017b));
            sb.append(", flags=");
            sb.append(c.a(this.f2018c));
            String str2 = "";
            if (this.f2019d == null) {
                str = str2;
            } else {
                str = ", hasLinkUri(" + this.f2019d.toString().length() + ")";
            }
            sb.append(str);
            if (this.f2020e != null) {
                str2 = ", hasExtras";
            }
            sb.append(str2);
            sb.append("}");
            return sb.toString();
        }
    }

    c(f fVar) {
        this.f2007a = fVar;
    }

    static String a(int i8) {
        return (i8 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i8);
    }

    static String e(int i8) {
        return i8 != 0 ? i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? i8 != 5 ? String.valueOf(i8) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static c g(ContentInfo contentInfo) {
        return new c(new e(contentInfo));
    }

    public ClipData b() {
        return this.f2007a.a();
    }

    public int c() {
        return this.f2007a.b();
    }

    public int d() {
        return this.f2007a.d();
    }

    public ContentInfo f() {
        return this.f2007a.c();
    }

    public String toString() {
        return this.f2007a.toString();
    }
}
