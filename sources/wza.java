// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wza extends uea {
    public final /* synthetic */ a2b M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wza(a2b a2bVar, Context context, e eVar, int i, long j, h8c h8cVar) {
        super(context, eVar, i, j, h8cVar);
        this.M = a2bVar;
    }

    @Override // uea
    public final void b(boolean z) {
        yza yzaVar = this.M.z0;
        yzaVar.setAlpha(1.0f - this.I);
        yzaVar.setPivotX(yzaVar.getWidth() / 2.0f);
        yzaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
        yzaVar.setPivotY(cn.M(48.0f));
        yzaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
    }

    @Override // uea
    public final boolean f(pm9 pm9Var) {
        i0b i0bVar;
        a2b a2bVar = this.M;
        t7 t7Var = a2bVar.e0;
        if (t7Var == null) {
            return false;
        }
        a2bVar.N0 = pm9Var;
        String obj = t7Var.getSearchField().getText().toString();
        a2bVar.L0 = (obj.length() == 0 && a2bVar.N0 == null) ? false : true;
        a2bVar.D1(false);
        int i = a2bVar.b0[0].y;
        if (i == 11) {
            m1b m1bVar = a2bVar.L;
            if (m1bVar != null) {
                m1bVar.E(a2bVar.N0, obj);
            }
            cn.x1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (i0bVar = a2bVar.M) != null) {
            gy1 gy1Var = i0bVar.a;
            wu1 wu1Var = gy1Var.H1;
            if (wu1Var != null) {
                wu1Var.e(pm9Var, true);
            }
            boolean z = (TextUtils.isEmpty(gy1Var.M3) && gy1Var.J3 == null) ? false : true;
            gy1Var.L3 = z;
            gy1Var.v0 = z;
            gy1Var.bd(false);
            gy1Var.Ed();
        }
        return true;
    }

    @Override // uea
    public final void h(boolean z) {
        super.h(z);
        a2b a2bVar = this.M;
        wza wzaVar = a2bVar.A0;
        g(a2bVar.M0 && (a2bVar.getSelectedTab() == 11 || a2bVar.getSelectedTab() == 12) && wzaVar.a());
        t7 t7Var = a2bVar.d0;
        if (t7Var != null) {
            int i = (a() && a2bVar.k1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            yj9 yj9Var = t7Var.y;
            if (yj9Var != null && t7Var.H != i) {
                if (z) {
                    t7Var.H = i;
                    cn.P3(yj9Var, i);
                } else {
                    t7Var.H = i;
                    yj9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = a2bVar.e0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(xo6.M0((wzaVar != null && wzaVar.a() && a2bVar.getSelectedTab() == 11) ? 2131745427 : 2131745395, null));
        }
    }
}
