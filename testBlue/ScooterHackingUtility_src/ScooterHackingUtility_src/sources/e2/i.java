package e2;

import b2.e;
import b2.r;
import b2.t;
import b2.u;
import b2.v;
import b2.w;
import j2.c;

/* loaded from: classes.dex */
public final class i extends v<Number> {

    /* renamed from: b  reason: collision with root package name */
    private static final w f6314b = f(t.f3636c);

    /* renamed from: a  reason: collision with root package name */
    private final u f6315a;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements w {
        a() {
        }

        @Override // b2.w
        public <T> v<T> a(e eVar, i2.a<T> aVar) {
            if (aVar.c() == Number.class) {
                return i.this;
            }
            return null;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6317a;

        static {
            int[] iArr = new int[j2.b.values().length];
            f6317a = iArr;
            try {
                iArr[j2.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6317a[j2.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6317a[j2.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private i(u uVar) {
        this.f6315a = uVar;
    }

    public static w e(u uVar) {
        return uVar == t.f3636c ? f6314b : f(uVar);
    }

    private static w f(u uVar) {
        return new a();
    }

    /* renamed from: g */
    public Number b(j2.a aVar) {
        j2.b Z = aVar.Z();
        int i8 = b.f6317a[Z.ordinal()];
        if (i8 == 1) {
            aVar.V();
            return null;
        } else if (i8 == 2 || i8 == 3) {
            return this.f6315a.a(aVar);
        } else {
            throw new r("Expecting number, got: " + Z + "; at path " + aVar.w());
        }
    }

    /* renamed from: h */
    public void d(c cVar, Number number) {
        cVar.Z(number);
    }
}
