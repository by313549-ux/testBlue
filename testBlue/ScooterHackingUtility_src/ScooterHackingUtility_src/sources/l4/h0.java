package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public class h0 implements e, q1 {

    /* renamed from: a  reason: collision with root package name */
    private w f7614a;

    /* INFO: Access modifiers changed from: package-private */
    public h0(w wVar) {
        this.f7614a = wVar;
    }

    @Override // l4.q1
    public s a() {
        return new g0(this.f7614a.d());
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
