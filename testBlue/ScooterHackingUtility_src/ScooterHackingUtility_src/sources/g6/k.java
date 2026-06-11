package g6;

import l4.a1;
import l4.f;
import l4.f1;
import l4.m;
import l4.s;
import l4.w0;
import v6.a;

/* loaded from: classes.dex */
public class k extends m {

    /* renamed from: a  reason: collision with root package name */
    private final int f6809a;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f6810c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f6811d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f6812e;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f6813g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f6814h;

    public k(int i8, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f6809a = i8;
        this.f6810c = a.e(bArr);
        this.f6811d = a.e(bArr2);
        this.f6812e = a.e(bArr3);
        this.f6813g = a.e(bArr4);
        this.f6814h = a.e(bArr5);
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(new l4.k(0L));
        f fVar2 = new f();
        fVar2.a(new l4.k(this.f6809a));
        fVar2.a(new w0(this.f6810c));
        fVar2.a(new w0(this.f6811d));
        fVar2.a(new w0(this.f6812e));
        fVar2.a(new w0(this.f6813g));
        fVar.a(new a1(fVar2));
        fVar.a(new f1(true, 0, new w0(this.f6814h)));
        return new a1(fVar);
    }
}
