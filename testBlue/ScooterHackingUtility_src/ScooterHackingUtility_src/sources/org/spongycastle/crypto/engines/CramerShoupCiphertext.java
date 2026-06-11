package org.spongycastle.crypto.engines;

import java.math.BigInteger;
import v6.a;
import v6.g;

/* loaded from: classes.dex */
public class CramerShoupCiphertext {

    /* renamed from: e  reason: collision with root package name */
    BigInteger f9179e;

    /* renamed from: u1  reason: collision with root package name */
    BigInteger f9180u1;

    /* renamed from: u2  reason: collision with root package name */
    BigInteger f9181u2;

    /* renamed from: v  reason: collision with root package name */
    BigInteger f9182v;

    public CramerShoupCiphertext() {
    }

    public CramerShoupCiphertext(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f9180u1 = bigInteger;
        this.f9181u2 = bigInteger2;
        this.f9179e = bigInteger3;
        this.f9182v = bigInteger4;
    }

    public CramerShoupCiphertext(byte[] bArr) {
        int a8 = g.a(bArr, 0) + 4;
        this.f9180u1 = new BigInteger(a.q(bArr, 4, a8));
        int a9 = g.a(bArr, a8);
        int i8 = a8 + 4;
        int i9 = a9 + i8;
        this.f9181u2 = new BigInteger(a.q(bArr, i8, i9));
        int a10 = g.a(bArr, i9);
        int i10 = i9 + 4;
        int i11 = a10 + i10;
        this.f9179e = new BigInteger(a.q(bArr, i10, i11));
        int a11 = g.a(bArr, i11);
        int i12 = i11 + 4;
        this.f9182v = new BigInteger(a.q(bArr, i12, a11 + i12));
    }

    public BigInteger getE() {
        return this.f9179e;
    }

    public BigInteger getU1() {
        return this.f9180u1;
    }

    public BigInteger getU2() {
        return this.f9181u2;
    }

    public BigInteger getV() {
        return this.f9182v;
    }

    public void setE(BigInteger bigInteger) {
        this.f9179e = bigInteger;
    }

    public void setU1(BigInteger bigInteger) {
        this.f9180u1 = bigInteger;
    }

    public void setU2(BigInteger bigInteger) {
        this.f9181u2 = bigInteger;
    }

    public void setV(BigInteger bigInteger) {
        this.f9182v = bigInteger;
    }

    public byte[] toByteArray() {
        byte[] byteArray = this.f9180u1.toByteArray();
        int length = byteArray.length;
        byte[] byteArray2 = this.f9181u2.toByteArray();
        int length2 = byteArray2.length;
        byte[] byteArray3 = this.f9179e.toByteArray();
        int length3 = byteArray3.length;
        byte[] byteArray4 = this.f9182v.toByteArray();
        int length4 = byteArray4.length;
        byte[] bArr = new byte[length + length2 + length3 + length4 + 16];
        g.d(length, bArr, 0);
        System.arraycopy(byteArray, 0, bArr, 4, length);
        int i8 = length + 4;
        g.d(length2, bArr, i8);
        int i9 = i8 + 4;
        System.arraycopy(byteArray2, 0, bArr, i9, length2);
        int i10 = i9 + length2;
        g.d(length3, bArr, i10);
        int i11 = i10 + 4;
        System.arraycopy(byteArray3, 0, bArr, i11, length3);
        int i12 = i11 + length3;
        g.d(length4, bArr, i12);
        System.arraycopy(byteArray4, 0, bArr, i12 + 4, length4);
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("u1: " + this.f9180u1.toString());
        stringBuffer.append("\nu2: " + this.f9181u2.toString());
        stringBuffer.append("\ne: " + this.f9179e.toString());
        stringBuffer.append("\nv: " + this.f9182v.toString());
        return stringBuffer.toString();
    }
}
