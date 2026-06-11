package q5;

import d5.a;
import d5.d;
import java.io.IOException;
import java.math.BigInteger;
import l4.t;
import l4.w0;
import org.spongycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p4.e;
import v6.i;
import w5.h;
import w5.j;
import y5.l;
import y5.n;
import y5.o;

/* loaded from: classes.dex */
public class b implements j {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f9521a;

    /* renamed from: c  reason: collision with root package name */
    private transient h f9522c;

    /* INFO: Access modifiers changed from: package-private */
    public b(d dVar) {
        e eVar = new e((t) dVar.g().h());
        try {
            byte[] o8 = ((w0) dVar.j()).o();
            byte[] bArr = new byte[o8.length];
            for (int i8 = 0; i8 != o8.length; i8++) {
                bArr[i8] = o8[(o8.length - 1) - i8];
            }
            this.f9521a = new BigInteger(1, bArr);
            this.f9522c = l.e(eVar);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in GOST3410 public key");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(j jVar) {
        this.f9521a = jVar.getY();
        this.f9522c = jVar.getParameters();
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(o oVar) {
        this.f9521a = oVar.d();
        this.f9522c = new l(new n(oVar.b(), oVar.c(), oVar.a()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9521a.equals(bVar.f9521a) && this.f9522c.equals(bVar.f9522c);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GOST3410";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        byte[] byteArray = getY().toByteArray();
        byte[] bArr = new byte[byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length];
        for (int i8 = 0; i8 != bArr.length; i8++) {
            bArr[i8] = byteArray[(byteArray.length - 1) - i8];
        }
        try {
            h hVar = this.f9522c;
            return KeyUtil.getEncodedSubjectPublicKeyInfo(hVar instanceof l ? hVar.d() != null ? new d(new a(p4.a.f9348l, new e(new l4.n(this.f9522c.b()), new l4.n(this.f9522c.c()), new l4.n(this.f9522c.d()))), new w0(bArr)) : new d(new a(p4.a.f9348l, new e(new l4.n(this.f9522c.b()), new l4.n(this.f9522c.c()))), new w0(bArr)) : new d(new a(p4.a.f9348l), new w0(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // w5.g
    public h getParameters() {
        return this.f9522c;
    }

    @Override // w5.j
    public BigInteger getY() {
        return this.f9521a;
    }

    public int hashCode() {
        return this.f9521a.hashCode() ^ this.f9522c.hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String d8 = i.d();
        stringBuffer.append("GOST3410 Public Key");
        stringBuffer.append(d8);
        stringBuffer.append("            y: ");
        stringBuffer.append(getY().toString(16));
        stringBuffer.append(d8);
        return stringBuffer.toString();
    }
}
