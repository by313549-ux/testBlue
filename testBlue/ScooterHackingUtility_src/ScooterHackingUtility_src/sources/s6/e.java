package s6;

import l4.n;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.digests.SHA256Digest;
import org.spongycastle.crypto.digests.SHA512Digest;
import org.spongycastle.crypto.digests.SHAKEDigest;
import v4.b;

/* loaded from: classes.dex */
class e {
    /* INFO: Access modifiers changed from: package-private */
    public static Digest a(n nVar) {
        if (nVar.equals(b.f10790c)) {
            return new SHA256Digest();
        }
        if (nVar.equals(b.f10794e)) {
            return new SHA512Digest();
        }
        if (nVar.equals(b.f10807m)) {
            return new SHAKEDigest(128);
        }
        if (nVar.equals(b.f10808n)) {
            return new SHAKEDigest(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + nVar);
    }
}
