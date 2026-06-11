package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: classes.dex */
class v {

    /* renamed from: a  reason: collision with root package name */
    final b f3225a;

    /* renamed from: b  reason: collision with root package name */
    a f3226b = new a();

    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f3227a = 0;

        /* renamed from: b  reason: collision with root package name */
        int f3228b;

        /* renamed from: c  reason: collision with root package name */
        int f3229c;

        /* renamed from: d  reason: collision with root package name */
        int f3230d;

        /* renamed from: e  reason: collision with root package name */
        int f3231e;

        a() {
        }

        void a(int i8) {
            this.f3227a = i8 | this.f3227a;
        }

        boolean b() {
            int i8 = this.f3227a;
            if ((i8 & 7) != 0 && (i8 & (c(this.f3230d, this.f3228b) << 0)) == 0) {
                return false;
            }
            int i9 = this.f3227a;
            if ((i9 & 112) != 0 && (i9 & (c(this.f3230d, this.f3229c) << 4)) == 0) {
                return false;
            }
            int i10 = this.f3227a;
            if ((i10 & 1792) != 0 && (i10 & (c(this.f3231e, this.f3228b) << 8)) == 0) {
                return false;
            }
            int i11 = this.f3227a;
            return (i11 & 28672) == 0 || (i11 & (c(this.f3231e, this.f3229c) << 12)) != 0;
        }

        int c(int i8, int i9) {
            if (i8 > i9) {
                return 1;
            }
            return i8 == i9 ? 2 : 4;
        }

        void d() {
            this.f3227a = 0;
        }

        void e(int i8, int i9, int i10, int i11) {
            this.f3228b = i8;
            this.f3229c = i9;
            this.f3230d = i10;
            this.f3231e = i11;
        }
    }

    /* loaded from: classes.dex */
    interface b {
        View a(int i8);

        int b();

        int c();

        int d(View view);

        int e(View view);
    }

    /* INFO: Access modifiers changed from: package-private */
    public v(b bVar) {
        this.f3225a = bVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public View a(int i8, int i9, int i10, int i11) {
        int c8 = this.f3225a.c();
        int b8 = this.f3225a.b();
        int i12 = i9 > i8 ? 1 : -1;
        View view = null;
        while (i8 != i9) {
            View a8 = this.f3225a.a(i8);
            this.f3226b.e(c8, b8, this.f3225a.e(a8), this.f3225a.d(a8));
            if (i10 != 0) {
                this.f3226b.d();
                this.f3226b.a(i10);
                if (this.f3226b.b()) {
                    return a8;
                }
            }
            if (i11 != 0) {
                this.f3226b.d();
                this.f3226b.a(i11);
                if (this.f3226b.b()) {
                    view = a8;
                }
            }
            i8 += i12;
        }
        return view;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean b(View view, int i8) {
        this.f3226b.e(this.f3225a.c(), this.f3225a.b(), this.f3225a.e(view), this.f3225a.d(view));
        if (i8 == 0) {
            return false;
        }
        this.f3226b.d();
        this.f3226b.a(i8);
        return this.f3226b.b();
    }
}
