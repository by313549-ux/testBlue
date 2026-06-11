package org.spongycastle.crypto.ec;

import org.spongycastle.crypto.CipherParameters;
import z5.g;

/* loaded from: classes.dex */
public interface ECEncryptor {
    ECPair encrypt(g gVar);

    void init(CipherParameters cipherParameters);
}
