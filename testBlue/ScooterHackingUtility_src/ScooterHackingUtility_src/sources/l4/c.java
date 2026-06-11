package l4;

import v6.a;

/* loaded from: classes.dex */
public class c extends s {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f7595c = {-1};

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f7596d = {0};

    /* renamed from: e  reason: collision with root package name */
    public static final c f7597e = new c(false);

    /* renamed from: g  reason: collision with root package name */
    public static final c f7598g = new c(true);

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7599a;

    public c(boolean z7) {
        this.f7599a = z7 ? f7595c : f7596d;
    }

    c(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("byte value should have 1 byte in it");
        } else if (bArr[0] == 0) {
            this.f7599a = f7596d;
        } else if ((bArr[0] & 255) == 255) {
            this.f7599a = f7595c;
        } else {
            this.f7599a = a.e(bArr);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static c m(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] == 0 ? f7597e : (bArr[0] & 255) == 255 ? f7598g : new c(bArr);
        }
        throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
    }

    @Override // l4.s
    protected boolean f(s sVar) {
        return (sVar instanceof c) && this.f7599a[0] == ((c) sVar).f7599a[0];
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(1, this.f7599a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return 3;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return this.f7599a[0];
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public String toString() {
        return this.f7599a[0] != 0 ? "TRUE" : "FALSE";
    }
}
