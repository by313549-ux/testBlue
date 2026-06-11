package androidx.lifecycle;

import androidx.lifecycle.i;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements k {

    /* renamed from: a  reason: collision with root package name */
    private final f f2654a;

    /* renamed from: b  reason: collision with root package name */
    private final k f2655b;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2656a;

        static {
            int[] iArr = new int[i.b.values().length];
            f2656a = iArr;
            try {
                iArr[i.b.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2656a[i.b.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2656a[i.b.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2656a[i.b.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2656a[i.b.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2656a[i.b.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2656a[i.b.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public FullLifecycleObserverAdapter(f fVar, k kVar) {
        this.f2654a = fVar;
        this.f2655b = kVar;
    }

    @Override // androidx.lifecycle.k
    public void d(m mVar, i.b bVar) {
        switch (a.f2656a[bVar.ordinal()]) {
            case 1:
                this.f2654a.c(mVar);
                break;
            case 2:
                this.f2654a.g(mVar);
                break;
            case 3:
                this.f2654a.a(mVar);
                break;
            case 4:
                this.f2654a.e(mVar);
                break;
            case 5:
                this.f2654a.f(mVar);
                break;
            case 6:
                this.f2654a.b(mVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        k kVar = this.f2655b;
        if (kVar != null) {
            kVar.d(mVar, bVar);
        }
    }
}
