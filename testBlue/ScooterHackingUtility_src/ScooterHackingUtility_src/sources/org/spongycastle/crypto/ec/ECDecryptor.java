package org.spongycastle.crypto.ec;

import org.spongycastle.crypto.CipherParameters;
import z5.g;

/* loaded from: classes.dex */
public interface ECDecryptor {
    g decrypt(ECPair eCPair);

    void init(CipherParameters cipherParameters);
}
