package org.spongycastle.crypto.params;

/* loaded from: classes.dex */
public class DHKeyParameters extends AsymmetricKeyParameter {
    private DHParameters params;

    /* INFO: Access modifiers changed from: protected */
    public DHKeyParameters(boolean z7, DHParameters dHParameters) {
        super(z7);
        this.params = dHParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHKeyParameters)) {
            return false;
        }
        DHParameters dHParameters = this.params;
        DHParameters parameters = ((DHKeyParameters) obj).getParameters();
        return dHParameters == null ? parameters == null : dHParameters.equals(parameters);
    }

    public DHParameters getParameters() {
        return this.params;
    }

    public int hashCode() {
        int i8 = !isPrivate();
        DHParameters dHParameters = this.params;
        return dHParameters != null ? i8 ^ dHParameters.hashCode() : i8;
    }
}
