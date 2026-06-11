package b7;

import t3.a0;
import t3.c0;
import t3.e0;
import t3.z;

/* loaded from: classes.dex */
public class t {
    public static byte[] a(String str, String str2, String str3) {
        try {
            e0 g8 = new a0().u(new c0.a().g("https://apps-distrib.cfw.sh/v5/releases/fetch").e(new z.a().d(z.f10397k).a("uid", str).a("dev", str2).a("package", str3).c()).a()).g();
            byte[] a8 = g8.a().a();
            g8.close();
            return a8;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(String str, String str2, String str3) {
        try {
            e0 g8 = new a0().u(new c0.a().g("https://apps-distrib.cfw.sh/v5/releases/changelog").e(new z.a().d(z.f10397k).a("uid", str).a("dev", str2).a("package", str3).c()).a()).g();
            String k8 = g8.a().k();
            g8.close();
            return k8;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c(String str, String str2) {
        try {
            e0 g8 = new a0().u(new c0.a().g("https://apps-distrib.cfw.sh/v5/version/app").e(new z.a().d(z.f10397k).a("uid", str).a("dev", str2).c()).a()).g();
            String k8 = g8.a().k();
            g8.close();
            return k8;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String d(String str, String str2) {
        try {
            e0 g8 = new a0().u(new c0.a().g("https://apps-distrib.cfw.sh/v5/version/firmware").e(new z.a().d(z.f10397k).a("uid", str).a("dev", str2).c()).a()).g();
            String k8 = g8.a().k();
            g8.close();
            return k8;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String e(String str) {
        try {
            e0 g8 = new a0().u(new c0.a().g("https://apps-distrib.cfw.sh/v5/list-platforms").e(new z.a().d(z.f10397k).a("uid", str).c()).a()).g();
            String k8 = g8.a().k();
            g8.close();
            return k8;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String f(String str, String str2) {
        try {
            e0 g8 = new a0().u(new c0.a().g("https://apps-distrib.cfw.sh/v5/releases/list").e(new z.a().d(z.f10397k).a("uid", str).a("dev", str2).c()).a()).g();
            String k8 = g8.a().k();
            g8.close();
            return k8;
        } catch (Exception unused) {
            return null;
        }
    }
}
