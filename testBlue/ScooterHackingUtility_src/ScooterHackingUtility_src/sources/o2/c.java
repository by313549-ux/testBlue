package o2;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.d;
import androidx.fragment.app.e;
import androidx.recyclerview.widget.RecyclerView;
import l2.b;
import l2.f;
import l2.g;
import l2.i;
import l2.j;

/* loaded from: classes.dex */
public class c extends d {
    private b K1;
    private e L1 = null;

    public static c e2(b bVar, boolean z7) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("builder", bVar);
        c cVar = new c();
        cVar.Z1(0, z7 ? j.a_res_0x7f13011c : j.b_res_0x7f13011d);
        cVar.y1(bundle);
        return cVar;
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void g2(DialogInterface dialogInterface, int i8) {
        Fragment S = S();
        boolean h22 = S != null ? h2(S) : false;
        if (!h22) {
            e i9 = i();
            if (i9 != null) {
                h22 = h2(i9);
            }
            if (!h22) {
                i.a(i());
            }
        }
    }

    private boolean h2(Object obj) {
        if (obj instanceof n2.d) {
            return ((n2.d) obj).a();
        }
        return false;
    }

    @Override // androidx.fragment.app.d
    public Dialog U1(Bundle bundle) {
        String w7 = this.K1.w();
        if (w7 == null) {
            w7 = p().getString(i.e_res_0x7f120044, l2.e.e(p()));
        }
        String u8 = this.K1.u();
        String v7 = this.K1.v();
        if (u8 == null) {
            u8 = p().getString(i.c_res_0x7f120042);
        }
        if (v7 == null) {
            v7 = p().getString(i.d_res_0x7f120043);
        }
        m1.b E = new m1.b(i()).o(w7).E(u8, b.f8970a);
        if (this.K1.B()) {
            E.C(v7, new DialogInterface.OnClickListener() { // from class: o2.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    c.this.g2(dialogInterface, i8);
                }
            });
        }
        View inflate = i().getLayoutInflater().inflate(g.b_res_0x7f0d0024, (ViewGroup) null, false);
        e eVar = new e(p(), (ProgressBar) inflate.findViewById(f.b_res_0x7f0a021f), this.K1.C((RecyclerView) inflate.findViewById(f.c_res_0x7f0a0244)), this.K1);
        this.L1 = eVar;
        eVar.execute(new Void[0]);
        E.I(inflate);
        return E.a();
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.Fragment
    public void q0(Bundle bundle) {
        super.q0(bundle);
        this.K1 = (b) n().getParcelable("builder");
    }

    @Override // androidx.fragment.app.Fragment
    public void v0() {
        e eVar = this.L1;
        if (eVar != null) {
            eVar.cancel(true);
        }
        super.v0();
    }
}
