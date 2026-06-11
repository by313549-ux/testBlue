package b7;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import t7.a;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    private static HashMap<String, byte[]> f3956a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private static HashMap<String, byte[]> f3957b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private static HashMap<String, byte[]> f3958c = new HashMap<>();

    /* WARN: Removed duplicated region for block: B:29:0x00a2  */
    /* WARN: Removed duplicated region for block: B:48:0x00b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(java.lang.String r9, android.content.Context r10) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: IOException | SecurityException -> 0x00d4
            r0.<init>()     // Catch: IOException | SecurityException -> 0x00d4
            java.lang.String r1 = "firmware-package-"
            r0.append(r1)     // Catch: IOException | SecurityException -> 0x00d4
            r0.append(r9)     // Catch: IOException | SecurityException -> 0x00d4
            java.lang.String r9 = ".zip"
            r0.append(r9)     // Catch: IOException | SecurityException -> 0x00d4
            java.lang.String r9 = r0.toString()     // Catch: IOException | SecurityException -> 0x00d4
            java.io.FileInputStream r9 = r10.openFileInput(r9)     // Catch: IOException | SecurityException -> 0x00d4
            java.util.zip.ZipInputStream r10 = new java.util.zip.ZipInputStream     // Catch: IOException | SecurityException -> 0x00d4
            r10.<init>(r9)     // Catch: IOException | SecurityException -> 0x00d4
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch: IOException | SecurityException -> 0x00d4
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: IOException | SecurityException -> 0x00d4
            r0.<init>(r10)     // Catch: IOException | SecurityException -> 0x00d4
            r9.<init>(r0)     // Catch: IOException | SecurityException -> 0x00d4
            java.util.HashMap r0 = new java.util.HashMap     // Catch: all -> 0x00c1, IOException -> 0x00c3
            r0.<init>()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            b7.s.f3956a = r0     // Catch: all -> 0x00c1, IOException -> 0x00c3
            java.util.HashMap r0 = new java.util.HashMap     // Catch: all -> 0x00c1, IOException -> 0x00c3
            r0.<init>()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            b7.s.f3957b = r0     // Catch: all -> 0x00c1, IOException -> 0x00c3
            java.util.HashMap r0 = new java.util.HashMap     // Catch: all -> 0x00c1, IOException -> 0x00c3
            r0.<init>()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            b7.s.f3958c = r0     // Catch: all -> 0x00c1, IOException -> 0x00c3
        L_0x003e:
            java.util.zip.ZipEntry r0 = r10.getNextEntry()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            if (r0 == 0) goto L_0x00b3
            java.lang.String r1 = r0.getName()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            r2 = 7
            long r3 = r0.getSize()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            int r4 = (int) r3     // Catch: all -> 0x00c1, IOException -> 0x00c3
            if (r4 < r2) goto L_0x003e
            long r2 = r0.getSize()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            int r0 = (int) r2     // Catch: all -> 0x00c1, IOException -> 0x00c3
            byte[] r0 = new byte[r0]     // Catch: all -> 0x00c1, IOException -> 0x00c3
            r2 = 0
            r3 = 0
        L_0x0059:
            if (r3 >= r4) goto L_0x0063
            int r5 = r4 - r3
            int r5 = r10.read(r0, r3, r5)     // Catch: all -> 0x00c1, IOException -> 0x00c3
            int r3 = r3 + r5
            goto L_0x0059
        L_0x0063:
            java.lang.String r3 = g(r1)     // Catch: all -> 0x00c1, IOException -> 0x00c3
            java.lang.String r1 = f(r1)     // Catch: all -> 0x00c1, IOException -> 0x00c3
            r4 = -1
            int r5 = r1.hashCode()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            r6 = 65851(0x1013b, float:9.2277E-41)
            r7 = 2
            r8 = 1
            if (r5 == r6) goto L_0x0095
            r6 = 65896(0x10168, float:9.234E-41)
            if (r5 == r6) goto L_0x008b
            r6 = 67976(0x10988, float:9.5255E-41)
            if (r5 == r6) goto L_0x0082
            goto L_0x009f
        L_0x0082:
            java.lang.String r5 = "DRV"
            boolean r1 = r1.equals(r5)     // Catch: all -> 0x00c1, IOException -> 0x00c3
            if (r1 == 0) goto L_0x009f
            goto L_0x00a0
        L_0x008b:
            java.lang.String r2 = "BMS"
            boolean r1 = r1.equals(r2)     // Catch: all -> 0x00c1, IOException -> 0x00c3
            if (r1 == 0) goto L_0x009f
            r2 = 2
            goto L_0x00a0
        L_0x0095:
            java.lang.String r2 = "BLE"
            boolean r1 = r1.equals(r2)     // Catch: all -> 0x00c1, IOException -> 0x00c3
            if (r1 == 0) goto L_0x009f
            r2 = 1
            goto L_0x00a0
        L_0x009f:
            r2 = -1
        L_0x00a0:
            if (r2 == 0) goto L_0x00b0
            if (r2 == r8) goto L_0x00ad
            if (r2 == r7) goto L_0x00a7
            goto L_0x003e
        L_0x00a7:
            java.util.HashMap<java.lang.String, byte[]> r1 = b7.s.f3958c     // Catch: all -> 0x00c1, IOException -> 0x00c3
        L_0x00a9:
            r1.put(r3, r0)     // Catch: all -> 0x00c1, IOException -> 0x00c3
            goto L_0x003e
        L_0x00ad:
            java.util.HashMap<java.lang.String, byte[]> r1 = b7.s.f3957b     // Catch: all -> 0x00c1, IOException -> 0x00c3
            goto L_0x00a9
        L_0x00b0:
            java.util.HashMap<java.lang.String, byte[]> r1 = b7.s.f3956a     // Catch: all -> 0x00c1, IOException -> 0x00c3
            goto L_0x00a9
        L_0x00b3:
            p7.b r10 = y6.a.b()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            androidx.lifecycle.r r10 = r10.Q()     // Catch: all -> 0x00c1, IOException -> 0x00c3
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: all -> 0x00c1, IOException -> 0x00c3
            r10.j(r0)     // Catch: all -> 0x00c1, IOException -> 0x00c3
            goto L_0x00c7
        L_0x00c1:
            r10 = move-exception
            goto L_0x00cb
        L_0x00c3:
            r10 = move-exception
            r10.printStackTrace()     // Catch: all -> 0x00c1
        L_0x00c7:
            r9.close()     // Catch: IOException | SecurityException -> 0x00d4
            goto L_0x00d4
        L_0x00cb:
            r9.close()     // Catch: all -> 0x00cf
            goto L_0x00d3
        L_0x00cf:
            r9 = move-exception
            r10.addSuppressed(r9)     // Catch: IOException | SecurityException -> 0x00d4
        L_0x00d3:
            throw r10     // Catch: IOException | SecurityException -> 0x00d4
        L_0x00d4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.s.b(java.lang.String, android.content.Context):void");
    }

    public static HashMap<String, byte[]> c() {
        return f3957b;
    }

    public static HashMap<String, byte[]> d() {
        return f3958c;
    }

    public static HashMap<String, byte[]> e() {
        return f3956a;
    }

    private static String f(String str) {
        return str.split("/")[0];
    }

    private static String g(String str) {
        String str2 = str.split("/")[1];
        return str2.substring(0, str2.length() - 4);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(String str, Context context) {
        try {
            byte[] v7 = a.v(new URL("https://apps-content.cfw.sh/repo/v2/" + str + ".zip").openStream());
            if (v7.length > 1024) {
                FileOutputStream openFileOutput = context.openFileOutput("firmware-package-" + str + ".zip", 0);
                openFileOutput.write(v7);
                openFileOutput.close();
            }
            y6.a.b().R().j(Boolean.TRUE);
        } catch (FileNotFoundException e8) {
            e8.printStackTrace();
        } catch (IOException e9) {
            e9.printStackTrace();
        }
    }

    public static void i(final Context context, final String str) {
        new Thread(new Runnable() { // from class: b7.r
            @Override // java.lang.Runnable
            public final void run() {
                s.h(str, context);
            }
        }).start();
    }
}
