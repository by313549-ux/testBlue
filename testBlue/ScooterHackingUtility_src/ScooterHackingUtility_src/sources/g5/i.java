package g5;

import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.DerivationFunction;
import org.spongycastle.crypto.DerivationParameters;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.macs.HMac;
import org.spongycastle.crypto.params.HKDFParameters;
import org.spongycastle.crypto.params.KeyParameter;

/* loaded from: classes.dex */
public class i implements DerivationFunction {

    /* renamed from: a  reason: collision with root package name */
    private HMac f6735a;

    /* renamed from: b  reason: collision with root package name */
    private int f6736b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f6737c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f6738d;

    /* renamed from: e  reason: collision with root package name */
    private int f6739e;

    public i(Digest digest) {
        this.f6735a = new HMac(digest);
        this.f6736b = digest.getDigestSize();
    }

    private void a() {
        int i8 = this.f6739e;
        int i9 = this.f6736b;
        int i10 = (i8 / i9) + 1;
        if (i10 < 256) {
            if (i8 != 0) {
                this.f6735a.update(this.f6738d, 0, i9);
            }
            HMac hMac = this.f6735a;
            byte[] bArr = this.f6737c;
            hMac.update(bArr, 0, bArr.length);
            this.f6735a.update((byte) i10);
            this.f6735a.doFinal(this.f6738d, 0);
            return;
        }
        throw new DataLengthException("HKDF cannot generate more than 255 blocks of HashLen size");
    }

    private KeyParameter b(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            this.f6735a.init(new KeyParameter(new byte[this.f6736b]));
        } else {
            this.f6735a.init(new KeyParameter(bArr));
        }
        this.f6735a.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[this.f6736b];
        this.f6735a.doFinal(bArr3, 0);
        return new KeyParameter(bArr3);
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i8, int i9) {
        int i10 = this.f6739e;
        int i11 = i10 + i9;
        int i12 = this.f6736b;
        if (i11 <= i12 * 255) {
            if (i10 % i12 == 0) {
                a();
            }
            int i13 = this.f6739e;
            int i14 = this.f6736b;
            int i15 = i13 % i14;
            int min = Math.min(i14 - (i13 % i14), i9);
            System.arraycopy(this.f6738d, i15, bArr, i8, min);
            this.f6739e += min;
            int i16 = i9 - min;
            while (true) {
                i8 += min;
                if (i16 <= 0) {
                    return i9;
                }
                a();
                min = Math.min(this.f6736b, i16);
                System.arraycopy(this.f6738d, 0, bArr, i8, min);
                this.f6739e += min;
                i16 -= min;
            }
        } else {
            throw new DataLengthException("HKDF may only be used for 255 * HashLen bytes of output");
        }
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        KeyParameter keyParameter;
        HMac hMac;
        if (derivationParameters instanceof HKDFParameters) {
            HKDFParameters hKDFParameters = (HKDFParameters) derivationParameters;
            if (hKDFParameters.skipExtract()) {
                hMac = this.f6735a;
                keyParameter = new KeyParameter(hKDFParameters.getIKM());
            } else {
                hMac = this.f6735a;
                keyParameter = b(hKDFParameters.getSalt(), hKDFParameters.getIKM());
            }
            hMac.init(keyParameter);
            this.f6737c = hKDFParameters.getInfo();
            this.f6739e = 0;
            this.f6738d = new byte[this.f6736b];
            return;
        }
        throw new IllegalArgumentException("HKDF parameters required for HKDFBytesGenerator");
    }
}
