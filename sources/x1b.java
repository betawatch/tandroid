// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x1b implements o7, fg7 {
    public final /* synthetic */ i2b a;

    public /* synthetic */ x1b(i2b i2bVar) {
        this.a = i2bVar;
    }

    @Override // fg7
    public final void a(String str) {
        i2b i2bVar = this.a;
        new mq5(i2bVar.getContext(), i2bVar.h2, null, i2bVar.K0).show();
    }

    @Override // o7
    public final void o(int i) {
        String str;
        i2b i2bVar = this.a;
        e eVar = i2bVar.E1;
        jpd jpdVar = i2bVar.L1;
        if (jpdVar != null) {
            uzc uzcVar = jpdVar.set;
            if (uzcVar == null || !uzcVar.emojis) {
                str = "https://" + rd7.w1(i2bVar.a).S2 + "/addstickers/" + i2bVar.L1.set.short_name;
            } else {
                str = "https://" + rd7.w1(i2bVar.a).S2 + "/addemoji/" + i2bVar.L1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = i2bVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = i2bVar.getContext();
                }
                v vVar = new v(i2bVar, context, str2, str2, i2bVar.K0, (byte) 13);
                if (eVar == null) {
                    vVar.show();
                    return;
                }
                eVar.showDialog(vVar);
                if (eVar instanceof ku1) {
                    boolean g8 = ((ku1) eVar).g8();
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
                    new d41((FrameLayout) i2bVar.b, i2bVar.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (i2bVar.K1) {
                    i2bVar.B0();
                    return;
                } else {
                    i2bVar.D0();
                    return;
                }
            }
            if (i == 4) {
                hbi.c(i2bVar.L1.set, i2bVar.K0, i2bVar.getContext(), new kxa(i2bVar, b));
            } else if (i == 5) {
                hbi.b(i2bVar.L1.set, i2bVar.K0, i2bVar.getContext(), new y1b(i2bVar, b2));
            }
        }
    }
}
