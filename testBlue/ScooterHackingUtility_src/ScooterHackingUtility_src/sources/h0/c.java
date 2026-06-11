package h0;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final AbstractC0103c f6848a;

    /* loaded from: classes.dex */
    private static final class a implements AbstractC0103c {

        /* renamed from: a  reason: collision with root package name */
        final InputContentInfo f6849a;

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f6849a = new InputContentInfo(uri, clipDescription, uri2);
        }

        a(Object obj) {
            this.f6849a = (InputContentInfo) obj;
        }

        @Override // h0.c.AbstractC0103c
        public void a() {
            this.f6849a.requestPermission();
        }

        @Override // h0.c.AbstractC0103c
        public Uri b() {
            return this.f6849a.getLinkUri();
        }

        @Override // h0.c.AbstractC0103c
        public ClipDescription c() {
            return this.f6849a.getDescription();
        }

        @Override // h0.c.AbstractC0103c
        public Object d() {
            return this.f6849a;
        }

        @Override // h0.c.AbstractC0103c
        public Uri e() {
            return this.f6849a.getContentUri();
        }
    }

    /* loaded from: classes.dex */
    private static final class b implements AbstractC0103c {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f6850a;

        /* renamed from: b  reason: collision with root package name */
        private final ClipDescription f6851b;

        /* renamed from: c  reason: collision with root package name */
        private final Uri f6852c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f6850a = uri;
            this.f6851b = clipDescription;
            this.f6852c = uri2;
        }

        @Override // h0.c.AbstractC0103c
        public void a() {
        }

        @Override // h0.c.AbstractC0103c
        public Uri b() {
            return this.f6852c;
        }

        @Override // h0.c.AbstractC0103c
        public ClipDescription c() {
            return this.f6851b;
        }

        @Override // h0.c.AbstractC0103c
        public Object d() {
            return null;
        }

        @Override // h0.c.AbstractC0103c
        public Uri e() {
            return this.f6850a;
        }
    }

    /* renamed from: h0.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private interface AbstractC0103c {
        void a();

        Uri b();

        ClipDescription c();

        Object d();

        Uri e();
    }

    public c(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f6848a = Build.VERSION.SDK_INT >= 25 ? new a(uri, clipDescription, uri2) : new b(uri, clipDescription, uri2);
    }

    private c(AbstractC0103c cVar) {
        this.f6848a = cVar;
    }

    public static c f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new c(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f6848a.e();
    }

    public ClipDescription b() {
        return this.f6848a.c();
    }

    public Uri c() {
        return this.f6848a.b();
    }

    public void d() {
        this.f6848a.a();
    }

    public Object e() {
        return this.f6848a.d();
    }
}
