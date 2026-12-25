// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wya extends uda {
    public final /* synthetic */ a1b M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wya(a1b a1bVar, Context context, e eVar, int i, long j, z6c z6cVar) {
        super(context, eVar, i, j, z6cVar);
        this.M = a1bVar;
    }

    @Override // uda
    public final void b(boolean z) {
        yya yyaVar = this.M.z0;
        yyaVar.setAlpha(1.0f - this.I);
        yyaVar.setPivotX(yyaVar.getWidth() / 2.0f);
        yyaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
        yyaVar.setPivotY(cn.M(48.0f));
        yyaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
    }

    @Override // uda
    public final boolean f(pl9 pl9Var) {
        iza izaVar;
        a1b a1bVar = this.M;
        t7 t7Var = a1bVar.e0;
        if (t7Var == null) {
            return false;
        }
        a1bVar.N0 = pl9Var;
        String obj = t7Var.getSearchField().getText().toString();
        a1bVar.L0 = (obj.length() == 0 && a1bVar.N0 == null) ? false : true;
        a1bVar.D1(false);
        int i = a1bVar.b0[0].y;
        if (i == 11) {
            m0b m0bVar = a1bVar.L;
            if (m0bVar != null) {
                m0bVar.E(a1bVar.N0, obj);
            }
            cn.x1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (izaVar = a1bVar.M) != null) {
            ey1 ey1Var = izaVar.a;
            uu1 uu1Var = ey1Var.H1;
            if (uu1Var != null) {
                uu1Var.e(pl9Var, true);
            }
            boolean z = (TextUtils.isEmpty(ey1Var.M3) && ey1Var.J3 == null) ? false : true;
            ey1Var.L3 = z;
            ey1Var.v0 = z;
            ey1Var.cd(false);
            ey1Var.Fd();
        }
        return true;
    }

    @Override // uda
    public final void h(boolean z) {
        super.h(z);
        a1b a1bVar = this.M;
        wya wyaVar = a1bVar.A0;
        g(a1bVar.M0 && (a1bVar.getSelectedTab() == 11 || a1bVar.getSelectedTab() == 12) && wyaVar.a());
        t7 t7Var = a1bVar.d0;
        if (t7Var != null) {
            int i = (a() && a1bVar.k1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            yi9 yi9Var = t7Var.y;
            if (yi9Var != null && t7Var.H != i) {
                if (z) {
                    t7Var.H = i;
                    cn.P3(yi9Var, i);
                } else {
                    t7Var.H = i;
                    yi9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = a1bVar.e0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(uo6.M0((wyaVar != null && wyaVar.a() && a1bVar.getSelectedTab() == 11) ? 2131745430 : 2131745398, null));
        }
    }
}
