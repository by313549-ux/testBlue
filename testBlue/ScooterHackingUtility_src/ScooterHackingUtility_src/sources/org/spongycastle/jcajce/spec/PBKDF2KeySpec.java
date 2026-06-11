package org.spongycastle.jcajce.spec;

import d5.a;
import javax.crypto.spec.PBEKeySpec;
import l4.u0;
import y4.b;

/* loaded from: classes.dex */
public class PBKDF2KeySpec extends PBEKeySpec {
    private static final a defaultPRF = new a(b.f11295f0, u0.f7666a);
    private a prf;

    public PBKDF2KeySpec(char[] cArr, byte[] bArr, int i8, int i9, a aVar) {
        super(cArr, bArr, i8, i9);
        this.prf = aVar;
    }

    public a getPrf() {
        return this.prf;
    }

    public boolean isDefaultPrf() {
        return defaultPRF.equals(this.prf);
    }
}
