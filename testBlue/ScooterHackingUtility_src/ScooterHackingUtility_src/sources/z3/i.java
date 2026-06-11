package z3;

import f3.j;
import java.net.Proxy;
import t3.c0;
import t3.w;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f11471a = new i();

    private i() {
    }

    private final boolean b(c0 c0Var, Proxy.Type type) {
        return !c0Var.f() && type == Proxy.Type.HTTP;
    }

    public final String a(c0 c0Var, Proxy.Type type) {
        j.d(c0Var, "request");
        j.d(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(c0Var.g());
        sb.append(' ');
        i iVar = f11471a;
        boolean b8 = iVar.b(c0Var, type);
        w i8 = c0Var.i();
        if (b8) {
            sb.append(i8);
        } else {
            sb.append(iVar.c(i8));
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        j.c(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public final String c(w wVar) {
        j.d(wVar, "url");
        String d8 = wVar.d();
        String f8 = wVar.f();
        if (f8 == null) {
            return d8;
        }
        return d8 + '?' + f8;
    }
}
