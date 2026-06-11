package l4;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import v6.a;

/* loaded from: classes.dex */
public abstract class b extends s {

    /* renamed from: d  reason: collision with root package name */
    private static final char[] f7589d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    protected final byte[] f7590a;

    /* renamed from: c  reason: collision with root package name */
    protected final int f7591c;

    public b(byte[] bArr, int i8) {
        Objects.requireNonNull(bArr, "data cannot be null");
        if (bArr.length == 0 && i8 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        } else if (i8 > 7 || i8 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        } else {
            this.f7590a = a.e(bArr);
            this.f7591c = i8;
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public static byte[] m(byte[] bArr, int i8) {
        byte[] e8 = a.e(bArr);
        if (i8 > 0) {
            int length = bArr.length - 1;
            e8[length] = (byte) ((255 << i8) & e8[length]);
        }
        return e8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static b n(int i8, InputStream inputStream) {
        if (i8 >= 1) {
            int read = inputStream.read();
            int i9 = i8 - 1;
            byte[] bArr = new byte[i9];
            if (i9 != 0) {
                if (x6.a.c(inputStream, bArr) != i9) {
                    throw new EOFException("EOF encountered in middle of BIT STRING");
                } else if (read > 0 && read < 8) {
                    int i10 = i9 - 1;
                    if (bArr[i10] != ((byte) (bArr[i10] & (255 << read)))) {
                        return new k1(bArr, read);
                    }
                }
            }
            return new n0(bArr, read);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }

    @Override // l4.s
    protected boolean f(s sVar) {
        if (!(sVar instanceof b)) {
            return false;
        }
        b bVar = (b) sVar;
        return this.f7591c == bVar.f7591c && a.a(o(), bVar.o());
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return this.f7591c ^ a.w(o());
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public s k() {
        return new n0(this.f7590a, this.f7591c);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public s l() {
        return new k1(this.f7590a, this.f7591c);
    }

    public byte[] o() {
        return m(this.f7590a, this.f7591c);
    }

    public byte[] p() {
        if (this.f7591c == 0) {
            return a.e(this.f7590a);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    public int q() {
        return this.f7591c;
    }

    public String r() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new q(byteArrayOutputStream).j(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i8 = 0; i8 != byteArray.length; i8++) {
                char[] cArr = f7589d;
                stringBuffer.append(cArr[(byteArray[i8] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i8] & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e8) {
            throw new r("Internal error encoding BitString: " + e8.getMessage(), e8);
        }
    }

    public String toString() {
        return r();
    }
}
