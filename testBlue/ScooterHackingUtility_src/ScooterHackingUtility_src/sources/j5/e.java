package j5;

import java.util.Hashtable;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.Mac;
import v6.d;

/* loaded from: classes.dex */
class e {

    /* renamed from: a  reason: collision with root package name */
    static final Hashtable f7219a;

    static {
        Hashtable hashtable = new Hashtable();
        f7219a = hashtable;
        hashtable.put("SHA-1", d.b(128));
        hashtable.put("SHA-224", d.b(192));
        hashtable.put("SHA-256", d.b(256));
        hashtable.put("SHA-384", d.b(256));
        hashtable.put("SHA-512", d.b(256));
        hashtable.put("SHA-512/224", d.b(192));
        hashtable.put("SHA-512/256", d.b(256));
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int a(Digest digest) {
        return ((Integer) f7219a.get(digest.getAlgorithmName())).intValue();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int b(Mac mac) {
        String algorithmName = mac.getAlgorithmName();
        return ((Integer) f7219a.get(algorithmName.substring(0, algorithmName.indexOf("/")))).intValue();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static byte[] c(Digest digest, byte[] bArr, int i8) {
        int i9 = (i8 + 7) / 8;
        byte[] bArr2 = new byte[i9];
        int digestSize = i9 / digest.getDigestSize();
        int digestSize2 = digest.getDigestSize();
        byte[] bArr3 = new byte[digestSize2];
        int i10 = 1;
        int i11 = 0;
        for (int i12 = 0; i12 <= digestSize; i12++) {
            digest.update((byte) i10);
            digest.update((byte) (i8 >> 24));
            digest.update((byte) (i8 >> 16));
            digest.update((byte) (i8 >> 8));
            digest.update((byte) i8);
            digest.update(bArr, 0, bArr.length);
            digest.doFinal(bArr3, 0);
            int i13 = i12 * digestSize2;
            int i14 = i9 - i13;
            if (i14 > digestSize2) {
                i14 = digestSize2;
            }
            System.arraycopy(bArr3, 0, bArr2, i13, i14);
            i10++;
        }
        int i15 = i8 % 8;
        if (i15 != 0) {
            int i16 = 8 - i15;
            int i17 = 0;
            while (i11 != i9) {
                int i18 = bArr2[i11] & 255;
                bArr2[i11] = (byte) ((i17 << (8 - i16)) | (i18 >>> i16));
                i11++;
                i17 = i18;
            }
        }
        return bArr2;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static boolean d(byte[] bArr, int i8) {
        return bArr != null && bArr.length > i8;
    }
}
