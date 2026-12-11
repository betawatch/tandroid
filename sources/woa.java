// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class woa extends d4a {
    public final /* synthetic */ era J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public woa(era eraVar, Context context, e eVar, int i, long j, ewb ewbVar) {
        super(context, eVar, i, j, ewbVar);
        this.J = eraVar;
    }

    @Override // d4a
    public final void b(boolean z) {
        zoa zoaVar = this.J.L0;
        zoaVar.setAlpha(1.0f - this.F);
        zoaVar.setPivotX(zoaVar.getWidth() / 2.0f);
        zoaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        zoaVar.setPivotY(am.M(48.0f));
        zoaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // d4a
    public final boolean f(sc9 sc9Var) {
        kpa kpaVar;
        era eraVar = this.J;
        t7 t7Var = eraVar.q0;
        if (t7Var == null) {
            return false;
        }
        eraVar.Z0 = sc9Var;
        String obj = t7Var.getSearchField().getText().toString();
        eraVar.X0 = (obj.length() == 0 && eraVar.Z0 == null) ? false : true;
        eraVar.E1(false);
        int i = eraVar.n0[0].F;
        if (i == 11) {
            qqa qqaVar = eraVar.V;
            if (qqaVar != null) {
                qqaVar.E(eraVar.Z0, obj);
            }
            am.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (kpaVar = eraVar.W) != null) {
            ow1 ow1Var = kpaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(sc9Var, true);
            }
            boolean z = (TextUtils.isEmpty(ow1Var.I3) && ow1Var.F3 == null) ? false : true;
            ow1Var.H3 = z;
            ow1Var.r0 = z;
            ow1Var.Rc(false);
            ow1Var.td();
        }
        return true;
    }

    @Override // d4a
    public final void h(boolean z) {
        super.h(z);
        era eraVar = this.J;
        woa woaVar = eraVar.M0;
        g(eraVar.Y0 && (eraVar.getSelectedTab() == 11 || eraVar.getSelectedTab() == 12) && woaVar.a());
        t7 t7Var = eraVar.p0;
        if (t7Var != null) {
            int i = (a() && eraVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            ca9 ca9Var = t7Var.y;
            if (ca9Var != null && t7Var.E != i) {
                if (z) {
                    t7Var.E = i;
                    am.O3(ca9Var, i);
                } else {
                    t7Var.E = i;
                    ca9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = eraVar.q0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(jh6.M0((woaVar != null && woaVar.a() && eraVar.getSelectedTab() == 11) ? 2131745524 : 2131745492, null));
        }
    }
}
