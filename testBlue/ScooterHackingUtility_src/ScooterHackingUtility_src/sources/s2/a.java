package s2;

import android.graphics.Color;

/* loaded from: classes.dex */
public enum a {
    _50("#E8F5E9", r2.a.e_res_0x7f06027a),
    _100("#C8E6C9", r2.a.a_res_0x7f060276),
    _200("#A5D6A7", r2.a.b_res_0x7f060277),
    _300("#81C784", r2.a.c_res_0x7f060278),
    _400("#66BB6A", r2.a.d_res_0x7f060279),
    _500("#4CAF50", r2.a.f_res_0x7f06027b),
    _600("#43A047", r2.a.g_res_0x7f06027c),
    _700("#388E3C", r2.a.h_res_0x7f06027d),
    _800("#2E7D32", r2.a.i_res_0x7f06027e),
    _900("#1B5E20", r2.a.j_res_0x7f06027f),
    _A100("#B9F6CA", r2.a.k_res_0x7f060280),
    _A200("#69F0AE", r2.a.l_res_0x7f060281),
    _A400("#00E676", r2.a.m_res_0x7f060282),
    _A700("#00C853", r2.a.n_res_0x7f060283);
    

    /* renamed from: a  reason: collision with root package name */
    String f9905a;

    /* renamed from: c  reason: collision with root package name */
    int f9906c;

    a(String str, int i8) {
        this.f9905a = str;
        this.f9906c = i8;
    }

    public int a() {
        return Color.parseColor(this.f9905a);
    }
}
