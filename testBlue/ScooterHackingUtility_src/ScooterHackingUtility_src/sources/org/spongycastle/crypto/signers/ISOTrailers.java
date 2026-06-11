package org.spongycastle.crypto.signers;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.spongycastle.crypto.Digest;
import v6.d;

/* loaded from: classes.dex */
public class ISOTrailers {
    public static final int TRAILER_IMPLICIT = 188;
    public static final int TRAILER_RIPEMD128 = 13004;
    public static final int TRAILER_RIPEMD160 = 12748;
    public static final int TRAILER_SHA1 = 13260;
    public static final int TRAILER_SHA224 = 14540;
    public static final int TRAILER_SHA256 = 13516;
    public static final int TRAILER_SHA384 = 14028;
    public static final int TRAILER_SHA512 = 13772;
    public static final int TRAILER_SHA512_224 = 14796;
    public static final int TRAILER_SHA512_256 = 16588;
    public static final int TRAILER_WHIRLPOOL = 14284;
    private static final Map<String, Integer> trailerMap;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("RIPEMD128", d.b(13004));
        hashMap.put("RIPEMD160", d.b(12748));
        hashMap.put("SHA-1", d.b(13260));
        hashMap.put("SHA-224", d.b(14540));
        hashMap.put("SHA-256", d.b(13516));
        hashMap.put("SHA-384", d.b(14028));
        hashMap.put("SHA-512", d.b(13772));
        hashMap.put("SHA-512/224", d.b(TRAILER_SHA512_224));
        hashMap.put("SHA-512/256", d.b(TRAILER_SHA512_256));
        hashMap.put("Whirlpool", d.b(14284));
        trailerMap = Collections.unmodifiableMap(hashMap);
    }

    public static Integer getTrailer(Digest digest) {
        return trailerMap.get(digest.getAlgorithmName());
    }

    public static boolean noTrailerAvailable(Digest digest) {
        return !trailerMap.containsKey(digest.getAlgorithmName());
    }
}
