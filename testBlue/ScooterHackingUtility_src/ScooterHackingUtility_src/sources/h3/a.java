package h3;

import f3.j;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class a extends c {
    @Override // h3.c
    public byte[] d(byte[] bArr) {
        j.d(bArr, "array");
        h().nextBytes(bArr);
        return bArr;
    }

    @Override // h3.c
    public int e() {
        return h().nextInt();
    }

    @Override // h3.c
    public int g(int i8) {
        return h().nextInt(i8);
    }

    public abstract Random h();
}
