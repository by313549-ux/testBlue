package m7;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public String f8490a;

    /* renamed from: b  reason: collision with root package name */
    public String f8491b;

    /* renamed from: c  reason: collision with root package name */
    public String f8492c;

    /* renamed from: d  reason: collision with root package name */
    public String f8493d;

    /* renamed from: e  reason: collision with root package name */
    public String f8494e;

    /* renamed from: f  reason: collision with root package name */
    public String f8495f;

    /* renamed from: g  reason: collision with root package name */
    public String f8496g;

    /* renamed from: h  reason: collision with root package name */
    public byte[] f8497h;

    /* renamed from: i  reason: collision with root package name */
    public byte[] f8498i;

    /* renamed from: j  reason: collision with root package name */
    public int f8499j;

    /* renamed from: k  reason: collision with root package name */
    private final char[] f8500k = "0123456789ABCDEF".toCharArray();

    /* WARN: Removed duplicated region for block: B:101:0x0216 A[Catch: all -> 0x0245, NoSuchAlgorithmException -> 0x0248, IOException | NoSuchAlgorithmException -> 0x024a, TryCatch #7 {IOException | NoSuchAlgorithmException -> 0x024a, blocks: (B:7:0x0029, B:10:0x0036, B:13:0x004b, B:15:0x0055, B:16:0x005c, B:18:0x0062, B:20:0x0068, B:21:0x006e, B:22:0x0077, B:24:0x0085, B:25:0x0098, B:27:0x009b, B:28:0x00a9, B:30:0x00d0, B:31:0x00d3, B:33:0x00e0, B:34:0x00e8, B:35:0x00eb, B:37:0x00f3, B:38:0x00f7, B:40:0x00ff, B:41:0x0105, B:42:0x0109, B:44:0x0113, B:45:0x0115, B:47:0x0119, B:49:0x0121, B:51:0x012b, B:52:0x012e, B:54:0x013a, B:56:0x0146, B:57:0x0150, B:59:0x015c, B:61:0x0168, B:63:0x0177, B:65:0x017b, B:67:0x0183, B:71:0x018e, B:73:0x0192, B:75:0x019a, B:78:0x01a3, B:79:0x01a5, B:82:0x01ab, B:84:0x01b3, B:86:0x01bb, B:88:0x01c0, B:90:0x01dd, B:91:0x01e0, B:93:0x01e4, B:95:0x01ec, B:97:0x01f4, B:99:0x01f9, B:101:0x0216, B:102:0x0219, B:111:0x0229), top: B:125:0x0029 }] */
    /* WARN: Removed duplicated region for block: B:110:0x0228  */
    /* WARN: Removed duplicated region for block: B:122:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* WARN: Removed duplicated region for block: B:90:0x01dd A[Catch: all -> 0x0245, NoSuchAlgorithmException -> 0x0248, IOException | NoSuchAlgorithmException -> 0x024a, TryCatch #7 {IOException | NoSuchAlgorithmException -> 0x024a, blocks: (B:7:0x0029, B:10:0x0036, B:13:0x004b, B:15:0x0055, B:16:0x005c, B:18:0x0062, B:20:0x0068, B:21:0x006e, B:22:0x0077, B:24:0x0085, B:25:0x0098, B:27:0x009b, B:28:0x00a9, B:30:0x00d0, B:31:0x00d3, B:33:0x00e0, B:34:0x00e8, B:35:0x00eb, B:37:0x00f3, B:38:0x00f7, B:40:0x00ff, B:41:0x0105, B:42:0x0109, B:44:0x0113, B:45:0x0115, B:47:0x0119, B:49:0x0121, B:51:0x012b, B:52:0x012e, B:54:0x013a, B:56:0x0146, B:57:0x0150, B:59:0x015c, B:61:0x0168, B:63:0x0177, B:65:0x017b, B:67:0x0183, B:71:0x018e, B:73:0x0192, B:75:0x019a, B:78:0x01a3, B:79:0x01a5, B:82:0x01ab, B:84:0x01b3, B:86:0x01bb, B:88:0x01c0, B:90:0x01dd, B:91:0x01e0, B:93:0x01e4, B:95:0x01ec, B:97:0x01f4, B:99:0x01f9, B:101:0x0216, B:102:0x0219, B:111:0x0229), top: B:125:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public l(java.util.zip.ZipInputStream r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m7.l.<init>(java.util.zip.ZipInputStream, java.lang.String):void");
    }

    private boolean b(String str, String str2, String str3) {
        List asList = Arrays.asList("pro", "pro2", "1s", "lite", "mi", "mi3");
        List asList2 = Arrays.asList("m365", "pro", "pro2", "1s", "lite");
        if (str2.equals(str3)) {
            return true;
        }
        if (str.equals("DRV") && asList.contains(str2) && asList.contains(str3)) {
            return true;
        }
        if (!str.equals("BMS") || !asList2.contains(str2) || !asList2.contains(str3)) {
            return str2.equals("esx") && str3.equals("ES/SNSC");
        }
        return true;
    }

    public String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i8 = 0; i8 < bArr.length; i8++) {
            int i9 = bArr[i8] & 255;
            int i10 = i8 * 2;
            char[] cArr2 = this.f8500k;
            cArr[i10] = cArr2[i9 >>> 4];
            cArr[i10 + 1] = cArr2[i9 & 15];
        }
        return new String(cArr);
    }

    public String c(String str) {
        return str.substring(0, str.length() - 1);
    }

    public String d(String str, String str2) {
        return str.substring(str.indexOf(str2) + 2);
    }
}
