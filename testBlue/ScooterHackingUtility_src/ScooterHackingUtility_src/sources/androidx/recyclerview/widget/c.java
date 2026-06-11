package androidx.recyclerview.widget;

import androidx.recyclerview.widget.h;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f3031a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f3032b;

    /* renamed from: c  reason: collision with root package name */
    private final h.f<T> f3033c;

    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: d  reason: collision with root package name */
        private static final Object f3034d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private static Executor f3035e;

        /* renamed from: a  reason: collision with root package name */
        private Executor f3036a;

        /* renamed from: b  reason: collision with root package name */
        private Executor f3037b;

        /* renamed from: c  reason: collision with root package name */
        private final h.f<T> f3038c;

        public a(h.f<T> fVar) {
            this.f3038c = fVar;
        }

        public c<T> a() {
            if (this.f3037b == null) {
                synchronized (f3034d) {
                    if (f3035e == null) {
                        f3035e = Executors.newFixedThreadPool(2);
                    }
                }
                this.f3037b = f3035e;
            }
            return new c<>(this.f3036a, this.f3037b, this.f3038c);
        }
    }

    c(Executor executor, Executor executor2, h.f<T> fVar) {
        this.f3031a = executor;
        this.f3032b = executor2;
        this.f3033c = fVar;
    }

    public Executor a() {
        return this.f3032b;
    }

    public h.f<T> b() {
        return this.f3033c;
    }

    public Executor c() {
        return this.f3031a;
    }
}
