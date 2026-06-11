package q2;

import android.content.Context;
import l2.i;

/* loaded from: classes.dex */
public class c implements d {
    @Override // q2.d
    public String a(Context context, String str) {
        String replaceAll = context.getResources().getString(i.a_res_0x7f12003f).replaceAll("\\[", "<").replaceAll("\\]", ">");
        return replaceAll + str;
    }

    @Override // q2.d
    public String b() {
        return "new";
    }
}
