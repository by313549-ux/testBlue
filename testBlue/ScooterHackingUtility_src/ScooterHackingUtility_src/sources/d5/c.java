package d5;

import l4.a1;
import l4.f;
import l4.m;
import l4.s;
import l4.w0;

/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f5780a;

    /* renamed from: c  reason: collision with root package name */
    private a f5781c;

    public c(a aVar, byte[] bArr) {
        this.f5780a = bArr;
        this.f5781c = aVar;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f5781c);
        fVar.a(new w0(this.f5780a));
        return new a1(fVar);
    }
}
