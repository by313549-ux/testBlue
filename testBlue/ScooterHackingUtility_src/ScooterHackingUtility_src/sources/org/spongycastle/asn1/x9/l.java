package org.spongycastle.asn1.x9;

import java.math.BigInteger;
import z5.d;
import z5.e;

/* loaded from: classes.dex */
public class l {
    public int a(d dVar) {
        return (dVar.t() + 7) / 8;
    }

    public int b(e eVar) {
        return (eVar.f() + 7) / 8;
    }

    public byte[] c(BigInteger bigInteger, int i8) {
        byte[] byteArray = bigInteger.toByteArray();
        if (i8 < byteArray.length) {
            byte[] bArr = new byte[i8];
            System.arraycopy(byteArray, byteArray.length - i8, bArr, 0, i8);
            return bArr;
        } else if (i8 <= byteArray.length) {
            return byteArray;
        } else {
            byte[] bArr2 = new byte[i8];
            System.arraycopy(byteArray, 0, bArr2, i8 - byteArray.length, byteArray.length);
            return bArr2;
        }
    }
}
