package l5;

import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import l4.n;
import org.spongycastle.asn1.x9.m;
import org.spongycastle.crypto.params.DSAParameters;
import v6.a;
import x4.b;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final n[] f7693a = {m.f9128o0, b.f11111j};

    /* INFO: Access modifiers changed from: package-private */
    public static String a(BigInteger bigInteger, DSAParams dSAParams) {
        return new v6.c(a.n(bigInteger.toByteArray(), dSAParams.getP().toByteArray(), dSAParams.getQ().toByteArray(), dSAParams.getG().toByteArray())).toString();
    }

    public static boolean b(n nVar) {
        int i8 = 0;
        while (true) {
            n[] nVarArr = f7693a;
            if (i8 == nVarArr.length) {
                return false;
            }
            if (nVar.equals(nVarArr[i8])) {
                return true;
            }
            i8++;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static DSAParameters c(DSAParams dSAParams) {
        if (dSAParams != null) {
            return new DSAParameters(dSAParams.getP(), dSAParams.getQ(), dSAParams.getG());
        }
        return null;
    }
}
