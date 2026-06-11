package org.spongycastle.crypto.params;

import java.security.SecureRandom;
import org.spongycastle.crypto.KeyGenerationParameters;

/* loaded from: classes.dex */
public class NaccacheSternKeyGenerationParameters extends KeyGenerationParameters {
    private int certainty;
    private int cntSmallPrimes;
    private boolean debug;

    public NaccacheSternKeyGenerationParameters(SecureRandom secureRandom, int i8, int i9, int i10) {
        this(secureRandom, i8, i9, i10, false);
    }

    public NaccacheSternKeyGenerationParameters(SecureRandom secureRandom, int i8, int i9, int i10, boolean z7) {
        super(secureRandom, i8);
        this.debug = false;
        this.certainty = i9;
        if (i10 % 2 == 1) {
            throw new IllegalArgumentException("cntSmallPrimes must be a multiple of 2");
        } else if (i10 >= 30) {
            this.cntSmallPrimes = i10;
            this.debug = z7;
        } else {
            throw new IllegalArgumentException("cntSmallPrimes must be >= 30 for security reasons");
        }
    }

    public int getCertainty() {
        return this.certainty;
    }

    public int getCntSmallPrimes() {
        return this.cntSmallPrimes;
    }

    public boolean isDebug() {
        return this.debug;
    }
}
