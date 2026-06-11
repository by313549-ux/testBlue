package b2;

import d2.g;
import java.math.BigDecimal;

/* WARN: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes.dex */
public abstract class t extends Enum<t> implements u {

    /* renamed from: a  reason: collision with root package name */
    public static final t f3635a;

    /* renamed from: c  reason: collision with root package name */
    public static final t f3636c;

    /* renamed from: d  reason: collision with root package name */
    public static final t f3637d;

    /* renamed from: e  reason: collision with root package name */
    public static final t f3638e;

    /* renamed from: g  reason: collision with root package name */
    private static final /* synthetic */ t[] f3639g;

    /* WARN: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes.dex */
    final class a extends t {
        a(String str, int i8) {
            super(str, i8, null);
        }

        /* renamed from: c */
        public Double a(j2.a aVar) {
            return Double.valueOf(aVar.Q());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f3635a = aVar;
        t bVar = new t("LAZILY_PARSED_NUMBER", 1) { // from class: b2.t.b
            @Override // b2.u
            public Number a(j2.a aVar2) {
                return new g(aVar2.X());
            }
        };
        f3636c = bVar;
        t cVar = new t("LONG_OR_DOUBLE", 2) { // from class: b2.t.c
            @Override // b2.u
            public Number a(j2.a aVar2) {
                String X = aVar2.X();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(X));
                    } catch (NumberFormatException e8) {
                        throw new n("Cannot parse " + X + "; at path " + aVar2.F(), e8);
                    }
                } catch (NumberFormatException unused) {
                    Double valueOf = Double.valueOf(X);
                    if ((!valueOf.isInfinite() && !valueOf.isNaN()) || aVar2.J()) {
                        return valueOf;
                    }
                    throw new j2.d("JSON forbids NaN and infinities: " + valueOf + "; at path " + aVar2.F());
                }
            }
        };
        f3637d = cVar;
        t dVar = new t("BIG_DECIMAL", 3) { // from class: b2.t.d
            /* renamed from: c */
            public BigDecimal a(j2.a aVar2) {
                String X = aVar2.X();
                try {
                    return new BigDecimal(X);
                } catch (NumberFormatException e8) {
                    throw new n("Cannot parse " + X + "; at path " + aVar2.F(), e8);
                }
            }
        };
        f3638e = dVar;
        f3639g = new t[]{aVar, bVar, cVar, dVar};
    }

    private t(String str, int i8) {
    }

    /* synthetic */ t(String str, int i8, a aVar) {
        this(str, i8);
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f3639g.clone();
    }
}
