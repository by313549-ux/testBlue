package e2;

import b2.e;
import b2.t;
import b2.u;
import b2.v;
import b2.w;
import d2.h;
import j2.c;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j extends v<Object> {

    /* renamed from: c  reason: collision with root package name */
    private static final w f6318c = f(t.f3635a);

    /* renamed from: a  reason: collision with root package name */
    private final e f6319a;

    /* renamed from: b  reason: collision with root package name */
    private final u f6320b;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements w {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f6321a;

        a(u uVar) {
            this.f6321a = uVar;
        }

        @Override // b2.w
        public <T> v<T> a(e eVar, i2.a<T> aVar) {
            if (aVar.c() == Object.class) {
                return new j(eVar, this.f6321a, null);
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6322a;

        static {
            int[] iArr = new int[j2.b.values().length];
            f6322a = iArr;
            try {
                iArr[j2.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6322a[j2.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6322a[j2.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6322a[j2.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6322a[j2.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6322a[j2.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private j(e eVar, u uVar) {
        this.f6319a = eVar;
        this.f6320b = uVar;
    }

    /* synthetic */ j(e eVar, u uVar, a aVar) {
        this(eVar, uVar);
    }

    public static w e(u uVar) {
        return uVar == t.f3635a ? f6318c : f(uVar);
    }

    private static w f(u uVar) {
        return new a(uVar);
    }

    @Override // b2.v
    public Object b(j2.a aVar) {
        switch (b.f6322a[aVar.Z().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.H()) {
                    arrayList.add(b(aVar));
                }
                aVar.k();
                return arrayList;
            case 2:
                h hVar = new h();
                aVar.e();
                while (aVar.H()) {
                    hVar.put(aVar.T(), b(aVar));
                }
                aVar.m();
                return hVar;
            case 3:
                return aVar.X();
            case 4:
                return this.f6320b.a(aVar);
            case 5:
                return Boolean.valueOf(aVar.P());
            case 6:
                aVar.V();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // b2.v
    public void d(c cVar, Object obj) {
        if (obj == null) {
            cVar.N();
            return;
        }
        v k8 = this.f6319a.k(obj.getClass());
        if (k8 instanceof j) {
            cVar.h();
            cVar.m();
            return;
        }
        k8.d(cVar, obj);
    }
}
