// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6b implements o7, ui7 {
    public final /* synthetic */ l7b a;

    public /* synthetic */ y6b(l7b l7bVar) {
        this.a = l7bVar;
    }

    @Override // ui7
    public final void a(String str) {
        l7b l7bVar = this.a;
        new ks5(l7bVar.getContext(), l7bVar.h2, null, l7bVar.K0).show();
    }

    @Override // o7
    public final void l(int i) {
        String str;
        l7b l7bVar = this.a;
        e eVar = l7bVar.E1;
        dpd dpdVar = l7bVar.L1;
        if (dpdVar != null) {
            rzc rzcVar = dpdVar.set;
            if (rzcVar == null || !rzcVar.emojis) {
                str = "https://" + gg7.w1(l7bVar.a).S2 + "/addstickers/" + l7bVar.L1.set.short_name;
            } else {
                str = "https://" + gg7.w1(l7bVar.a).S2 + "/addemoji/" + l7bVar.L1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = l7bVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = l7bVar.getContext();
                }
                v vVar = new v(l7bVar, context, str2, str2, l7bVar.K0, (byte) 13);
                if (eVar == null) {
                    vVar.show();
                    return;
                }
                eVar.showDialog(vVar);
                if (eVar instanceof wu1) {
                    boolean g8 = ((wu1) eVar).g8();
                    vVar.j0 = g8;
                    vVar.h = g8;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    pm.g(str2);
                    new j41((FrameLayout) l7bVar.b, l7bVar.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (l7bVar.K1) {
                    l7bVar.A0();
                    return;
                } else {
                    l7bVar.C0();
                    return;
                }
            }
            if (i == 4) {
                n7b.c(l7bVar.L1.set, l7bVar.K0, l7bVar.getContext(), new j2b(l7bVar, b));
            } else if (i == 5) {
                n7b.b(l7bVar.L1.set, l7bVar.K0, l7bVar.getContext(), new z6b(l7bVar, b2));
            }
        }
    }
}
