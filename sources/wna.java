// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wna extends g3a {
    public final /* synthetic */ bqa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wna(bqa bqaVar, Context context, e eVar, int i, long j, hvb hvbVar) {
        super(context, eVar, i, j, hvbVar);
        this.J = bqaVar;
    }

    @Override // g3a
    public final void b(boolean z) {
        zna znaVar = this.J.L0;
        znaVar.setAlpha(1.0f - this.F);
        znaVar.setPivotX(znaVar.getWidth() / 2.0f);
        znaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        znaVar.setPivotY(pl.M(48.0f));
        znaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // g3a
    public final boolean f(nb9 nb9Var) {
        koa koaVar;
        bqa bqaVar = this.J;
        s7 s7Var = bqaVar.q0;
        if (s7Var == null) {
            return false;
        }
        bqaVar.Z0 = nb9Var;
        String obj = s7Var.getSearchField().getText().toString();
        bqaVar.X0 = (obj.length() == 0 && bqaVar.Z0 == null) ? false : true;
        bqaVar.E1(false);
        int i = bqaVar.n0[0].F;
        if (i == 11) {
            npa npaVar = bqaVar.V;
            if (npaVar != null) {
                npaVar.E(bqaVar.Z0, obj);
            }
            pl.v1(s7Var.getSearchField());
            return true;
        }
        if (i == 12 && (koaVar = bqaVar.W) != null) {
            iw1 iw1Var = koaVar.a;
            zs1 zs1Var = iw1Var.D1;
            if (zs1Var != null) {
                zs1Var.e(nb9Var, true);
            }
            boolean z = (TextUtils.isEmpty(iw1Var.I3) && iw1Var.F3 == null) ? false : true;
            iw1Var.H3 = z;
            iw1Var.r0 = z;
            iw1Var.Pc(false);
            iw1Var.rd();
        }
        return true;
    }

    @Override // g3a
    public final void h(boolean z) {
        super.h(z);
        bqa bqaVar = this.J;
        wna wnaVar = bqaVar.M0;
        g(bqaVar.Y0 && (bqaVar.getSelectedTab() == 11 || bqaVar.getSelectedTab() == 12) && wnaVar.a());
        s7 s7Var = bqaVar.p0;
        if (s7Var != null) {
            int i = (a() && bqaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            x89 x89Var = s7Var.y;
            if (x89Var != null && s7Var.E != i) {
                if (z) {
                    s7Var.E = i;
                    pl.N3(x89Var, i);
                } else {
                    s7Var.E = i;
                    x89Var.setImageResource(i);
                }
            }
        }
        s7 s7Var2 = bqaVar.q0;
        if (s7Var2 != null) {
            s7Var2.setSearchFieldHint(ag6.M0((wnaVar != null && wnaVar.a() && bqaVar.getSelectedTab() == 11) ? 2131745540 : 2131745508, null));
        }
    }
}
