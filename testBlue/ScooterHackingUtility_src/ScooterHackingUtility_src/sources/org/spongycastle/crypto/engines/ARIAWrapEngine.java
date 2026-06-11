package org.spongycastle.crypto.engines;

/* loaded from: classes.dex */
public class ARIAWrapEngine extends RFC3394WrapEngine {
    public ARIAWrapEngine() {
        super(new ARIAEngine());
    }

    public ARIAWrapEngine(boolean z7) {
        super(new ARIAEngine(), z7);
    }
}
