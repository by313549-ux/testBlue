package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class e {

    /* renamed from: e  reason: collision with root package name */
    private static e f4962e;

    /* renamed from: a  reason: collision with root package name */
    private final Object f4963a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Handler f4964b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: c  reason: collision with root package name */
    private c f4965c;

    /* renamed from: d  reason: collision with root package name */
    private c f4966d;

    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            e.this.c((c) message.obj);
            return true;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a(int i8);
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<b> f4968a;

        /* renamed from: b  reason: collision with root package name */
        int f4969b;

        /* renamed from: c  reason: collision with root package name */
        boolean f4970c;

        boolean a(b bVar) {
            return bVar != null && this.f4968a.get() == bVar;
        }
    }

    private e() {
    }

    private boolean a(c cVar, int i8) {
        b bVar = cVar.f4968a.get();
        if (bVar == null) {
            return false;
        }
        this.f4964b.removeCallbacksAndMessages(cVar);
        bVar.a(i8);
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static e b() {
        if (f4962e == null) {
            f4962e = new e();
        }
        return f4962e;
    }

    private boolean d(b bVar) {
        c cVar = this.f4965c;
        return cVar != null && cVar.a(bVar);
    }

    private void g(c cVar) {
        int i8 = cVar.f4969b;
        if (i8 != -2) {
            if (i8 <= 0) {
                i8 = i8 == -1 ? 1500 : 2750;
            }
            this.f4964b.removeCallbacksAndMessages(cVar);
            Handler handler = this.f4964b;
            handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i8);
        }
    }

    void c(c cVar) {
        synchronized (this.f4963a) {
            if (this.f4965c == cVar || this.f4966d == cVar) {
                a(cVar, 2);
            }
        }
    }

    public void e(b bVar) {
        synchronized (this.f4963a) {
            if (d(bVar)) {
                c cVar = this.f4965c;
                if (!cVar.f4970c) {
                    cVar.f4970c = true;
                    this.f4964b.removeCallbacksAndMessages(cVar);
                }
            }
        }
    }

    public void f(b bVar) {
        synchronized (this.f4963a) {
            if (d(bVar)) {
                c cVar = this.f4965c;
                if (cVar.f4970c) {
                    cVar.f4970c = false;
                    g(cVar);
                }
            }
        }
    }
}
