package c0;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import e0.h;
import x.e;

/* loaded from: classes.dex */
public class f {

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f4004a;

        /* renamed from: b  reason: collision with root package name */
        private final b[] f4005b;

        @Deprecated
        public a(int i8, b[] bVarArr) {
            this.f4004a = i8;
            this.f4005b = bVarArr;
        }

        /* INFO: Access modifiers changed from: package-private */
        public static a a(int i8, b[] bVarArr) {
            return new a(i8, bVarArr);
        }

        public b[] b() {
            return this.f4005b;
        }

        public int c() {
            return this.f4004a;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f4006a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4007b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4008c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f4009d;

        /* renamed from: e  reason: collision with root package name */
        private final int f4010e;

        @Deprecated
        public b(Uri uri, int i8, int i9, boolean z7, int i10) {
            this.f4006a = (Uri) h.g(uri);
            this.f4007b = i8;
            this.f4008c = i9;
            this.f4009d = z7;
            this.f4010e = i10;
        }

        /* INFO: Access modifiers changed from: package-private */
        public static b a(Uri uri, int i8, int i9, boolean z7, int i10) {
            return new b(uri, i8, i9, z7, i10);
        }

        public int b() {
            return this.f4010e;
        }

        public int c() {
            return this.f4007b;
        }

        public Uri d() {
            return this.f4006a;
        }

        public int e() {
            return this.f4008c;
        }

        public boolean f() {
            return this.f4009d;
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public void a(int i8) {
            throw null;
        }

        public void b(Typeface typeface) {
            throw null;
        }
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return e.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, d dVar) {
        return c.d(context, dVar, cancellationSignal);
    }

    public static Typeface c(Context context, d dVar, int i8, boolean z7, int i9, Handler handler, c cVar) {
        a aVar = new a(cVar, handler);
        return z7 ? e.e(context, dVar, aVar, i8, i9) : e.d(context, dVar, i8, null, aVar);
    }
}
