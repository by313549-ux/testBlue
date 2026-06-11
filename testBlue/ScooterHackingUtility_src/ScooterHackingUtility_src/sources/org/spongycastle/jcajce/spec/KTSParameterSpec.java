package org.spongycastle.jcajce.spec;

import d5.a;
import java.security.spec.AlgorithmParameterSpec;
import org.spongycastle.asn1.x9.m;
import v4.b;

/* loaded from: classes.dex */
public class KTSParameterSpec implements AlgorithmParameterSpec {
    private final a kdfAlgorithm;
    private final int keySizeInBits;
    private byte[] otherInfo;
    private final AlgorithmParameterSpec parameterSpec;
    private final String wrappingKeyAlgorithm;

    /* loaded from: classes.dex */
    public static final class Builder {
        private final String algorithmName;
        private a kdfAlgorithm;
        private final int keySizeInBits;
        private byte[] otherInfo;
        private AlgorithmParameterSpec parameterSpec;

        public Builder(String str, int i8) {
            this(str, i8, null);
        }

        public Builder(String str, int i8, byte[] bArr) {
            this.algorithmName = str;
            this.keySizeInBits = i8;
            this.kdfAlgorithm = new a(m.I0, new a(b.f10790c));
            this.otherInfo = bArr == null ? new byte[0] : v6.a.e(bArr);
        }

        public KTSParameterSpec build() {
            return new KTSParameterSpec(this.algorithmName, this.keySizeInBits, this.parameterSpec, this.kdfAlgorithm, this.otherInfo);
        }

        public Builder withKdfAlgorithm(a aVar) {
            this.kdfAlgorithm = aVar;
            return this;
        }

        public Builder withParameterSpec(AlgorithmParameterSpec algorithmParameterSpec) {
            this.parameterSpec = algorithmParameterSpec;
            return this;
        }
    }

    private KTSParameterSpec(String str, int i8, AlgorithmParameterSpec algorithmParameterSpec, a aVar, byte[] bArr) {
        this.wrappingKeyAlgorithm = str;
        this.keySizeInBits = i8;
        this.parameterSpec = algorithmParameterSpec;
        this.kdfAlgorithm = aVar;
        this.otherInfo = bArr;
    }

    public a getKdfAlgorithm() {
        return this.kdfAlgorithm;
    }

    public String getKeyAlgorithmName() {
        return this.wrappingKeyAlgorithm;
    }

    public int getKeySize() {
        return this.keySizeInBits;
    }

    public byte[] getOtherInfo() {
        return v6.a.e(this.otherInfo);
    }

    public AlgorithmParameterSpec getParameterSpec() {
        return this.parameterSpec;
    }
}
