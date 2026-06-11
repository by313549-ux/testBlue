package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public class p0 implements e, q1 {

    /* renamed from: a  reason: collision with root package name */
    private w f7645a;

    public p0(w wVar) {
        this.f7645a = wVar;
    }

    @Override // l4.q1
    public s a() {
        try {
            return new o0(this.f7645a.d());
        } catch (IllegalArgumentException e8) {
            throw new h(e8.getMessage(), e8);
        }
    }

    @Override // l4.e
    public s c() {
        try {
            return a();
        } catch (IOException e8) {
            throw new r("unable to get DER object", e8);
        } catch (IllegalArgumentException e9) {
            throw new r("unable to get DER object", e9);
        }
    }
}
