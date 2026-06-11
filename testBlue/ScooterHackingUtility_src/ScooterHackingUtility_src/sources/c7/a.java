package c7;

import android.util.Log;
import b7.v;
import d7.f;
import m7.d;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final t7.a f4208a;

    /* renamed from: b  reason: collision with root package name */
    public c f4209b;

    /* renamed from: c  reason: collision with root package name */
    public f f4210c;

    /* renamed from: d  reason: collision with root package name */
    private final String f4211d;

    /* renamed from: e  reason: collision with root package name */
    v.a f4212e;

    /* renamed from: c7.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0063a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4213a;

        static {
            int[] iArr = new int[v.a.values().length];
            f4213a = iArr;
            try {
                iArr[v.a.XiaomiCrypto.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4213a[v.a.NinebotCrypto.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4213a[v.a.Ninebot.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4213a[v.a.Xiaomi.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public a(t7.a aVar, String str, v.a aVar2) {
        this.f4208a = aVar;
        this.f4211d = str;
        this.f4212e = aVar2;
    }

    public byte[] a(byte[] bArr) {
        Log.d("Making packet", d.b(bArr));
        this.f4208a.c("out > " + d.b(bArr));
        int i8 = C0063a.f4213a[this.f4212e.ordinal()];
        int i9 = 2;
        int i10 = 0;
        if (i8 == 1) {
            byte[] bArr2 = new byte[bArr.length - 1];
            if (bArr[1] == 32) {
                bArr2[0] = 32;
            } else if (bArr[1] == 33) {
                bArr2[0] = 33;
            } else if (bArr[1] == 34) {
                bArr2[0] = 34;
            } else if (bArr[0] == 32) {
                bArr2[0] = 35;
            } else if (bArr[0] == 33) {
                bArr2[0] = 36;
            } else if (bArr[0] == 34) {
                bArr2[0] = 37;
            }
            bArr2[1] = bArr[2];
            bArr2[2] = bArr[3];
            if (bArr.length - 3 > 0) {
                System.arraycopy(bArr, 4, bArr2, 3, bArr.length - 4);
            }
            Log.e("xiaomi data", d.b(bArr2));
            return this.f4210c.i(bArr2);
        } else if (i8 == 2) {
            byte[] bArr3 = new byte[bArr.length + 3];
            bArr3[0] = 90;
            bArr3[1] = -91;
            bArr3[2] = (byte) ((bArr.length - 4) & (-1));
            System.arraycopy(bArr, 0, bArr3, 3, bArr.length);
            return this.f4209b.i(bArr3);
        } else if (i8 == 3) {
            int length = bArr.length + 5;
            byte[] bArr4 = new byte[length];
            bArr4[2] = (byte) (bArr.length - 4);
            bArr4[0] = 90;
            bArr4[1] = -91;
            System.arraycopy(bArr, 0, bArr4, 3, bArr.length);
            while (true) {
                int i11 = length - 2;
                if (i9 < i11) {
                    i10 += bArr4[i9] & 255;
                    i9++;
                } else {
                    int i12 = i10 ^ 65535;
                    bArr4[i11] = (byte) (i12 & 255);
                    bArr4[length - 1] = (byte) (i12 >> 8);
                    return bArr4;
                }
            }
        } else if (i8 != 4) {
            return null;
        } else {
            int length2 = bArr.length + 4;
            byte[] bArr5 = new byte[length2];
            bArr5[2] = (byte) (bArr.length - 2);
            bArr5[0] = 85;
            bArr5[1] = -86;
            if (bArr[1] == 32) {
                bArr5[3] = 32;
            } else if (bArr[1] == 33) {
                bArr5[3] = 33;
            } else if (bArr[1] == 34) {
                bArr5[3] = 34;
            } else if (bArr[0] == 32) {
                bArr5[3] = 35;
            } else if (bArr[0] == 33) {
                bArr5[3] = 36;
            } else if (bArr[0] == 34) {
                bArr5[3] = 37;
            }
            if (this.f4211d.equals("z10")) {
                bArr5[3] = 17;
            }
            bArr5[4] = bArr[2];
            bArr5[5] = bArr[3];
            if ((bArr5[2] & 255) > 2) {
                System.arraycopy(bArr, 4, bArr5, 6, bArr.length - 4);
            }
            while (true) {
                int i13 = length2 - 2;
                if (i9 < i13) {
                    i10 += bArr5[i9] & 255;
                    i9++;
                } else {
                    int i14 = i10 ^ 65535;
                    bArr5[i13] = (byte) (i14 & 255);
                    bArr5[length2 - 1] = (byte) (i14 >> 8);
                    return bArr5;
                }
            }
        }
    }
}
