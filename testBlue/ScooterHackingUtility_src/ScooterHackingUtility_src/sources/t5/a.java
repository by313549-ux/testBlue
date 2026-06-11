package t5;

import java.security.AccessController;
import java.security.PrivilegedAction;

/* loaded from: classes.dex */
public class a {

    /* renamed from: t5.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0148a implements PrivilegedAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f10418a;

        C0148a(String str) {
            this.f10418a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName(this.f10418a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static Class a(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new C0148a(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
