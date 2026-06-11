package androidx.loader.app;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.a0;
import androidx.lifecycle.m;
import androidx.lifecycle.r;
import androidx.lifecycle.s;
import androidx.lifecycle.y;
import androidx.lifecycle.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import n.h;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    static boolean f2751c = false;

    /* renamed from: a  reason: collision with root package name */
    private final m f2752a;

    /* renamed from: b  reason: collision with root package name */
    private final C0040b f2753b;

    /* loaded from: classes.dex */
    public static class a<D> extends r<D> {

        /* renamed from: l  reason: collision with root package name */
        private final int f2754l;

        /* renamed from: m  reason: collision with root package name */
        private final Bundle f2755m;

        /* renamed from: n  reason: collision with root package name */
        private final r0.a<D> f2756n;

        /* renamed from: o  reason: collision with root package name */
        private m f2757o;

        @Override // androidx.lifecycle.LiveData
        protected void h() {
            if (b.f2751c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        protected void i() {
            if (b.f2751c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void k(s<? super D> sVar) {
            super.k(sVar);
            this.f2757o = null;
        }

        @Override // androidx.lifecycle.r, androidx.lifecycle.LiveData
        public void m(D d8) {
            super.m(d8);
        }

        r0.a<D> n(boolean z7) {
            if (b.f2751c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        public void o(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f2754l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f2755m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f2756n);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ");
            throw null;
        }

        void p() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f2754l);
            sb.append(" : ");
            e0.b.a(this.f2756n, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: androidx.loader.app.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0040b extends y {

        /* renamed from: e  reason: collision with root package name */
        private static final z.b f2758e = new a();

        /* renamed from: c  reason: collision with root package name */
        private h<a> f2759c = new h<>();

        /* renamed from: d  reason: collision with root package name */
        private boolean f2760d = false;

        /* renamed from: androidx.loader.app.b$b$a */
        /* loaded from: classes.dex */
        static class a implements z.b {
            a() {
            }

            @Override // androidx.lifecycle.z.b
            public <T extends y> T a(Class<T> cls) {
                return new C0040b();
            }
        }

        C0040b() {
        }

        static C0040b g(a0 a0Var) {
            return (C0040b) new z(a0Var, f2758e).a(C0040b.class);
        }

        /* INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.y
        public void d() {
            super.d();
            int k8 = this.f2759c.k();
            for (int i8 = 0; i8 < k8; i8++) {
                this.f2759c.l(i8).n(true);
            }
            this.f2759c.b();
        }

        public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f2759c.k() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i8 = 0; i8 < this.f2759c.k(); i8++) {
                    a l8 = this.f2759c.l(i8);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f2759c.i(i8));
                    printWriter.print(": ");
                    printWriter.println(l8.toString());
                    l8.o(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void h() {
            int k8 = this.f2759c.k();
            for (int i8 = 0; i8 < k8; i8++) {
                this.f2759c.l(i8).p();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(m mVar, a0 a0Var) {
        this.f2752a = mVar;
        this.f2753b = C0040b.g(a0Var);
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f2753b.f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f2753b.h();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        e0.b.a(this.f2752a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
