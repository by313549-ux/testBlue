package c0;

import android.graphics.Typeface;
import android.os.Handler;
import c0.e;
import c0.f;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final f.c f3973a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f3974b;

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: c0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0058a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f.c f3975a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Typeface f3976c;

        RunnableC0058a(f.c cVar, Typeface typeface) {
            this.f3975a = cVar;
            this.f3976c = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3975a.b(this.f3976c);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f.c f3978a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f3979c;

        b(f.c cVar, int i8) {
            this.f3978a = cVar;
            this.f3979c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3978a.a(this.f3979c);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(f.c cVar, Handler handler) {
        this.f3973a = cVar;
        this.f3974b = handler;
    }

    private void a(int i8) {
        this.f3974b.post(new b(this.f3973a, i8));
    }

    private void c(Typeface typeface) {
        this.f3974b.post(new RunnableC0058a(this.f3973a, typeface));
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b(e.C0059e eVar) {
        if (eVar.a()) {
            c(eVar.f4002a);
        } else {
            a(eVar.f4003b);
        }
    }
}
