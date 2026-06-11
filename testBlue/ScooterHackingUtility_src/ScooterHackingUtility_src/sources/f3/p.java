package f3;

import j3.a;

/* loaded from: classes.dex */
public class p {
    public a a(Class cls) {
        return new f(cls);
    }

    public String b(i iVar) {
        String obj = iVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String c(k kVar) {
        return b(kVar);
    }
}
