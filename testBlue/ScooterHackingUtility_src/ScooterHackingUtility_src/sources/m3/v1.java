package m3;

/* loaded from: classes.dex */
public abstract class v1 extends b0 {
    public abstract v1 R();

    /* INFO: Access modifiers changed from: protected */
    public final String S() {
        v1 v1Var;
        v1 c8 = u0.c();
        if (this == c8) {
            return "Dispatchers.Main";
        }
        try {
            v1Var = c8.R();
        } catch (UnsupportedOperationException unused) {
            v1Var = null;
        }
        if (this == v1Var) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // m3.b0
    public String toString() {
        String S = S();
        if (S != null) {
            return S;
        }
        return m0.a(this) + '@' + m0.b(this);
    }
}
