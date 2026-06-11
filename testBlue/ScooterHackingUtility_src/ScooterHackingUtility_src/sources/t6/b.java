package t6;

import java.security.spec.KeySpec;

/* loaded from: classes.dex */
public class b implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private short[][] f10425a;

    /* renamed from: c  reason: collision with root package name */
    private short[][] f10426c;

    /* renamed from: d  reason: collision with root package name */
    private short[] f10427d;

    /* renamed from: e  reason: collision with root package name */
    private int f10428e;

    public b(int i8, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f10428e = i8;
        this.f10425a = sArr;
        this.f10426c = sArr2;
        this.f10427d = sArr3;
    }

    public short[][] a() {
        return this.f10425a;
    }

    public short[] b() {
        return this.f10427d;
    }

    public short[][] c() {
        return this.f10426c;
    }

    public int d() {
        return this.f10428e;
    }
}
