package y5;

import java.security.spec.AlgorithmParameterSpec;
import v6.a;

/* loaded from: classes.dex */
public class p implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f11392a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f11393b;

    /* renamed from: c  reason: collision with root package name */
    private int f11394c;

    /* renamed from: d  reason: collision with root package name */
    private int f11395d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f11396e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11397f;

    public p(byte[] bArr, byte[] bArr2, int i8) {
        this(bArr, bArr2, i8, -1, null, false);
    }

    public p(byte[] bArr, byte[] bArr2, int i8, int i9, byte[] bArr3) {
        this(bArr, bArr2, i8, i9, bArr3, false);
    }

    public p(byte[] bArr, byte[] bArr2, int i8, int i9, byte[] bArr3, boolean z7) {
        if (bArr != null) {
            byte[] bArr4 = new byte[bArr.length];
            this.f11392a = bArr4;
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        } else {
            this.f11392a = null;
        }
        if (bArr2 != null) {
            byte[] bArr5 = new byte[bArr2.length];
            this.f11393b = bArr5;
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
        } else {
            this.f11393b = null;
        }
        this.f11394c = i8;
        this.f11395d = i9;
        this.f11396e = a.e(bArr3);
        this.f11397f = z7;
    }

    public int a() {
        return this.f11395d;
    }

    public byte[] b() {
        return a.e(this.f11392a);
    }

    public byte[] c() {
        return a.e(this.f11393b);
    }

    public int d() {
        return this.f11394c;
    }

    public byte[] e() {
        return a.e(this.f11396e);
    }

    public boolean f() {
        return this.f11397f;
    }
}
