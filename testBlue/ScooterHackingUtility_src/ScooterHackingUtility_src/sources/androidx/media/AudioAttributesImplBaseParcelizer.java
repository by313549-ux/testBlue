package androidx.media;

import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f2766a = aVar.p(audioAttributesImplBase.f2766a, 1);
        audioAttributesImplBase.f2767b = aVar.p(audioAttributesImplBase.f2767b, 2);
        audioAttributesImplBase.f2768c = aVar.p(audioAttributesImplBase.f2768c, 3);
        audioAttributesImplBase.f2769d = aVar.p(audioAttributesImplBase.f2769d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f2766a, 1);
        aVar.F(audioAttributesImplBase.f2767b, 2);
        aVar.F(audioAttributesImplBase.f2768c, 3);
        aVar.F(audioAttributesImplBase.f2769d, 4);
    }
}
