package v6;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static String f10828a;

    /* loaded from: classes.dex */
    static class a implements PrivilegedAction<String> {
        a() {
        }

        /* renamed from: a */
        public String run() {
            return System.getProperty("line.separator");
        }
    }

    static {
        try {
            try {
                f10828a = (String) AccessController.doPrivileged(new a());
            } catch (Exception unused) {
                f10828a = String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
            f10828a = "\n";
        }
    }

    public static char[] a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i8 = 0; i8 != length; i8++) {
            cArr[i8] = (char) (bArr[i8] & 255);
        }
        return cArr;
    }

    public static String b(byte[] bArr) {
        return new String(a(bArr));
    }

    public static String c(byte[] bArr) {
        char c8;
        int i8;
        byte b8;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length) {
            i11++;
            if ((bArr[i10] & 240) == 240) {
                i11++;
                i10 += 4;
            } else {
                i10 = (bArr[i10] & 224) == 224 ? i10 + 3 : (bArr[i10] & 192) == 192 ? i10 + 2 : i10 + 1;
            }
        }
        char[] cArr = new char[i11];
        int i12 = 0;
        while (i9 < bArr.length) {
            if ((bArr[i9] & 240) == 240) {
                int i13 = (((((bArr[i9] & 3) << 18) | ((bArr[i9 + 1] & 63) << 12)) | ((bArr[i9 + 2] & 63) << 6)) | (bArr[i9 + 3] & 63)) - 65536;
                c8 = (char) ((i13 & 1023) | 56320);
                i12++;
                cArr[i12] = (char) (55296 | (i13 >> 10));
                i9 += 4;
            } else if ((bArr[i9] & 224) == 224) {
                c8 = (char) (((bArr[i9] & 15) << 12) | ((bArr[i9 + 1] & 63) << 6) | (bArr[i9 + 2] & 63));
                i9 += 3;
            } else {
                if ((bArr[i9] & 208) == 208) {
                    i8 = (bArr[i9] & 31) << 6;
                    b8 = bArr[i9 + 1];
                } else if ((bArr[i9] & 192) == 192) {
                    i8 = (bArr[i9] & 31) << 6;
                    b8 = bArr[i9 + 1];
                } else {
                    c8 = (char) (bArr[i9] & 255);
                    i9++;
                }
                c8 = (char) (i8 | (b8 & 63));
                i9 += 2;
            }
            i12++;
            cArr[i12] = c8;
        }
        return new String(cArr);
    }

    public static String d() {
        return f10828a;
    }

    public static byte[] e(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i8 = 0; i8 != length; i8++) {
            bArr[i8] = (byte) str.charAt(i8);
        }
        return bArr;
    }

    public static String f(String str) {
        char[] charArray = str.toCharArray();
        boolean z7 = false;
        for (int i8 = 0; i8 != charArray.length; i8++) {
            char c8 = charArray[i8];
            if ('A' <= c8 && 'Z' >= c8) {
                charArray[i8] = (char) ((c8 - 'A') + 97);
                z7 = true;
            }
        }
        return z7 ? new String(charArray) : str;
    }

    public static void g(char[] cArr, OutputStream outputStream) {
        char c8;
        int i8;
        int i9 = 0;
        while (i9 < cArr.length) {
            char c9 = cArr[i9];
            char c10 = c9;
            if (c9 >= 128) {
                if (c9 < 2048) {
                    i8 = (c9 >> 6) | 192;
                } else if (c9 < 55296 || c9 > 57343) {
                    outputStream.write((c9 >> '\f') | 224);
                    i8 = ((c9 >> 6) & 63) | 128;
                } else {
                    i9++;
                    if (i9 < cArr.length) {
                        char c11 = cArr[i9];
                        if (c9 <= 56319) {
                            int i10 = (((c9 & 1023) << 10) | (c11 & 1023)) + 65536;
                            outputStream.write((i10 >> 18) | 240);
                            outputStream.write(((i10 >> 12) & 63) | 128);
                            outputStream.write(((i10 >> 6) & 63) | 128);
                            c8 = i10;
                            c10 = ((c8 == 1 ? 1 : 0) & 63) | 128;
                        } else {
                            throw new IllegalStateException("invalid UTF-16 codepoint");
                        }
                    } else {
                        throw new IllegalStateException("invalid UTF-16 codepoint");
                    }
                }
                outputStream.write(i8);
                c8 = c9;
                c10 = ((c8 == 1 ? 1 : 0) & 63) | 128;
            }
            outputStream.write(c10 == 1 ? 1 : 0);
            i9++;
        }
    }

    public static byte[] h(char[] cArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            g(cArr, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException("cannot encode string to byte array!");
        }
    }

    public static String i(String str) {
        char[] charArray = str.toCharArray();
        boolean z7 = false;
        for (int i8 = 0; i8 != charArray.length; i8++) {
            char c8 = charArray[i8];
            if ('a' <= c8 && 'z' >= c8) {
                charArray[i8] = (char) ((c8 - 'a') + 65);
                z7 = true;
            }
        }
        return z7 ? new String(charArray) : str;
    }
}
