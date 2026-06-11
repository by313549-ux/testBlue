package w5;

import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;

/* loaded from: classes.dex */
public interface k extends Key {
    PublicKey p();

    PrivateKey s();
}
