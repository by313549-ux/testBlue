package l3;

import e3.l;
import f3.j;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h {
    /* WARN: Multi-variable type inference failed */
    /* WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* WARN: Type inference failed for: r2v5 */
    /* WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    public static <T> void a(Appendable appendable, T t8, l<? super T, ? extends CharSequence> lVar) {
        CharSequence valueOf;
        j.d(appendable, "$this$appendElement");
        if (lVar != null) {
            t8 = (T) lVar.t(t8);
        } else {
            if (!(t8 != 0 ? t8 instanceof CharSequence : true)) {
                if (t8 instanceof Character) {
                    appendable.append(((Character) t8).charValue());
                    return;
                }
                valueOf = String.valueOf((Object) t8);
                appendable.append(valueOf);
            }
        }
        valueOf = (CharSequence) t8;
        appendable.append(valueOf);
    }
}
