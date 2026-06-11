package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public class j0 implements e, q1 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f7622a;

    /* renamed from: c  reason: collision with root package name */
    private int f7623c;

    /* renamed from: d  reason: collision with root package name */
    private w f7624d;

    /* INFO: Access modifiers changed from: package-private */
    public j0(boolean z7, int i8, w wVar) {
        this.f7622a = z7;
        this.f7623c = i8;
        this.f7624d = wVar;
    }

    @Override // l4.q1
    public s a() {
        return this.f7624d.c(this.f7622a, this.f7623c);
    }

    @Override // l4.e
    public s c() {
        try {
            return a();
        } catch (IOException e8) {
            throw new r(e8.getMessage());
        }
    }
}
