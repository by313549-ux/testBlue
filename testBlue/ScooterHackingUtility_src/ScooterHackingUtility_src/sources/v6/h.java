package v6;

import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Map;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal f10826a = new ThreadLocal();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements PrivilegedAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f10827a;

        a(String str) {
            this.f10827a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            Map map = (Map) h.f10826a.get();
            return map != null ? map.get(this.f10827a) : System.getProperty(this.f10827a);
        }
    }

    private static String b(String str) {
        return (String) AccessController.doPrivileged(new a(str));
    }

    public static boolean c(String str) {
        try {
            String b8 = b(str);
            if (b8 != null) {
                return "true".equals(i.f(b8));
            }
        } catch (AccessControlException unused) {
        }
        return false;
    }
}
