package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public class a0 implements e, q1 {

    /* renamed from: a  reason: collision with root package name */
    private final int f7586a;

    /* renamed from: c  reason: collision with root package name */
    private final w f7587c;

    /* INFO: Access modifiers changed from: package-private */
    public a0(int i8, w wVar) {
        this.f7586a = i8;
        this.f7587c = wVar;
    }

    @Override // l4.q1
    public s a() {
        return new z(this.f7586a, this.f7587c.d());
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
