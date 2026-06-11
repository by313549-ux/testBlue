package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public class d1 implements e, q1 {

    /* renamed from: a  reason: collision with root package name */
    private w f7605a;

    /* INFO: Access modifiers changed from: package-private */
    public d1(w wVar) {
        this.f7605a = wVar;
    }

    @Override // l4.q1
    public s a() {
        return new c1(this.f7605a.d(), false);
    }

    @Override // l4.e
    public s c() {
        try {
            return a();
        } catch (IOException e8) {
            throw new r(e8.getMessage(), e8);
        }
    }
}
