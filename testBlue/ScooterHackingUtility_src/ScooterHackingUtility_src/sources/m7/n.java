package m7;

import b7.v;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f8503a = new byte[2];

    /* renamed from: b  reason: collision with root package name */
    private int f8504b;

    /* renamed from: c  reason: collision with root package name */
    private int f8505c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f8506d;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8507a;

        static {
            int[] iArr = new int[v.a.values().length];
            f8507a = iArr;
            try {
                iArr[v.a.Ninebot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8507a[v.a.NinebotCrypto.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8507a[v.a.Xiaomi.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8507a[v.a.XiaomiCrypto.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public n(v.a aVar) {
        int i8;
        int i9 = a.f8507a[aVar.ordinal()];
        if (i9 == 1) {
            byte[] bArr = this.f8503a;
            bArr[0] = 90;
            bArr[1] = -91;
            i8 = 9;
        } else if (i9 == 2) {
            byte[] bArr2 = this.f8503a;
            bArr2[0] = 90;
            bArr2[1] = -91;
            i8 = 13;
        } else if (i9 == 3) {
            byte[] bArr3 = this.f8503a;
            bArr3[0] = 85;
            bArr3[1] = -86;
            i8 = 6;
        } else if (i9 == 4) {
            byte[] bArr4 = this.f8503a;
            bArr4[0] = 85;
            bArr4[1] = -85;
            i8 = 16;
        } else {
            return;
        }
        this.f8504b = i8;
    }

    public byte[] a(byte[] bArr) {
        int i8;
        if (bArr.length <= 0) {
            return null;
        }
        byte[] bArr2 = this.f8506d;
        if (bArr2 == null || (i8 = this.f8505c) <= 0) {
            byte b8 = bArr[0];
            byte[] bArr3 = this.f8503a;
            if (b8 == bArr3[0] && bArr[1] == bArr3[1]) {
                this.f8506d = null;
                this.f8505c = 0;
                int i9 = bArr[2] + this.f8504b;
                if (i9 > 20) {
                    this.f8505c = i9 - 20;
                    byte[] bArr4 = new byte[i9];
                    this.f8506d = bArr4;
                    System.arraycopy(bArr, 0, bArr4, 0, 20);
                } else {
                    this.f8506d = null;
                    this.f8505c = 0;
                    return bArr;
                }
            }
        } else {
            int length = bArr.length;
            System.arraycopy(bArr, 0, bArr2, bArr2.length - i8, length);
            int i10 = this.f8505c - length;
            this.f8505c = i10;
            if (i10 == 0) {
                return this.f8506d;
            }
        }
        return null;
    }
}
