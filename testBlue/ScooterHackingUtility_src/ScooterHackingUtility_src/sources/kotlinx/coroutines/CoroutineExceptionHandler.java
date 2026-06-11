package kotlinx.coroutines;

import x2.g;

/* loaded from: classes.dex */
public interface CoroutineExceptionHandler extends g.b {

    /* renamed from: f  reason: collision with root package name */
    public static final a f7389f = a.f7390a;

    /* loaded from: classes.dex */
    public static final class a implements g.c<CoroutineExceptionHandler> {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f7390a = new a();

        private a() {
        }
    }

    void handleException(g gVar, Throwable th);
}
