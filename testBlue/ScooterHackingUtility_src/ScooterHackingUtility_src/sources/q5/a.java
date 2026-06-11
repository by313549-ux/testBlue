package q5;

import java.io.IOException;
import java.math.BigInteger;
import l4.o;
import l4.t;
import l4.w0;
import org.spongycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p4.e;
import w5.h;
import w5.i;
import w5.n;
import y4.c;
import y5.l;
import y5.m;

/* loaded from: classes.dex */
public class a implements i, n {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f9518a;

    /* renamed from: c  reason: collision with root package name */
    private transient h f9519c;

    /* renamed from: d  reason: collision with root package name */
    private transient n f9520d = new PKCS12BagAttributeCarrierImpl();

    /* INFO: Access modifiers changed from: package-private */
    public a(i iVar) {
        this.f9518a = iVar.getX();
        this.f9519c = iVar.getParameters();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        e eVar = new e((t) cVar.f().h());
        byte[] o8 = o.m(cVar.i()).o();
        byte[] bArr = new byte[o8.length];
        for (int i8 = 0; i8 != o8.length; i8++) {
            bArr[i8] = o8[(o8.length - 1) - i8];
        }
        this.f9518a = new BigInteger(1, bArr);
        this.f9519c = l.e(eVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(m mVar) {
        this.f9518a = mVar.d();
        this.f9519c = new l(new y5.n(mVar.b(), mVar.c(), mVar.a()));
    }

    private boolean a(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return getX().equals(iVar.getX()) && getParameters().a().equals(iVar.getParameters().a()) && getParameters().c().equals(iVar.getParameters().c()) && a(getParameters().d(), iVar.getParameters().d());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GOST3410";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        byte[] byteArray = getX().toByteArray();
        byte[] bArr = new byte[byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length];
        for (int i8 = 0; i8 != bArr.length; i8++) {
            bArr[i8] = byteArray[(byteArray.length - 1) - i8];
        }
        try {
            return (this.f9519c instanceof l ? new c(new d5.a(p4.a.f9348l, new e(new l4.n(this.f9519c.b()), new l4.n(this.f9519c.c()))), new w0(bArr)) : new c(new d5.a(p4.a.f9348l), new w0(bArr))).e("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // w5.g
    public h getParameters() {
        return this.f9519c;
    }

    @Override // w5.i
    public BigInteger getX() {
        return this.f9518a;
    }

    public int hashCode() {
        return getX().hashCode() ^ this.f9519c.hashCode();
    }
}
