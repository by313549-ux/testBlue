package r5;

import java.math.BigInteger;
import l4.n;
import v6.a;
import v6.c;
import y4.b;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final n[] f9765a = {b.f11334w, d5.e.f5796m, b.C, b.F};

    /* INFO: Access modifiers changed from: package-private */
    public static String a(BigInteger bigInteger, BigInteger bigInteger2) {
        return new c(a.l(bigInteger.toByteArray(), bigInteger2.toByteArray())).toString();
    }

    public static boolean b(n nVar) {
        int i8 = 0;
        while (true) {
            n[] nVarArr = f9765a;
            if (i8 == nVarArr.length) {
                return false;
            }
            if (nVar.equals(nVarArr[i8])) {
                return true;
            }
            i8++;
        }
    }
}
