package v6;

import org.spongycastle.crypto.digests.SHA512tDigest;

/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    private static char[] f10824b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f10825a;

    public c(byte[] bArr) {
        this.f10825a = a(bArr);
    }

    public static byte[] a(byte[] bArr) {
        SHA512tDigest sHA512tDigest = new SHA512tDigest(160);
        sHA512tDigest.update(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[sHA512tDigest.getDigestSize()];
        sHA512tDigest.doFinal(bArr2, 0);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return a.a(((c) obj).f10825a, this.f10825a);
        }
        return false;
    }

    public int hashCode() {
        return a.w(this.f10825a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i8 = 0; i8 != this.f10825a.length; i8++) {
            if (i8 > 0) {
                stringBuffer.append(":");
            }
            stringBuffer.append(f10824b[(this.f10825a[i8] >>> 4) & 15]);
            stringBuffer.append(f10824b[this.f10825a[i8] & 15]);
        }
        return stringBuffer.toString();
    }
}
