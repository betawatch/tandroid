// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yla extends k1a {
    public final /* synthetic */ foa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yla(foa foaVar, Context context, e eVar, int i, long j, atb atbVar) {
        super(context, eVar, i, j, atbVar);
        this.J = foaVar;
    }

    @Override // k1a
    public final void b(boolean z) {
        bma bmaVar = this.J.L0;
        bmaVar.setAlpha(1.0f - this.F);
        bmaVar.setPivotX(bmaVar.getWidth() / 2.0f);
        bmaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        bmaVar.setPivotY(gl.M(48.0f));
        bmaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // k1a
    public final boolean f(o99 o99Var) {
        mma mmaVar;
        foa foaVar = this.J;
        r7 r7Var = foaVar.q0;
        if (r7Var == null) {
            return false;
        }
        foaVar.Z0 = o99Var;
        String obj = r7Var.getSearchField().getText().toString();
        foaVar.X0 = (obj.length() == 0 && foaVar.Z0 == null) ? false : true;
        foaVar.z1(false);
        int i = foaVar.n0[0].F;
        if (i == 11) {
            rna rnaVar = foaVar.V;
            if (rnaVar != null) {
                rnaVar.E(foaVar.Z0, obj);
            }
            gl.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (mmaVar = foaVar.W) != null) {
            vv1 vv1Var = mmaVar.a;
            ms1 ms1Var = vv1Var.D1;
            if (ms1Var != null) {
                ms1Var.e(o99Var, true);
            }
            boolean z = (TextUtils.isEmpty(vv1Var.I3) && vv1Var.F3 == null) ? false : true;
            vv1Var.H3 = z;
            vv1Var.r0 = z;
            vv1Var.Oc(false);
            vv1Var.pd();
        }
        return true;
    }

    @Override // k1a
    public final void h(boolean z) {
        super.h(z);
        foa foaVar = this.J;
        yla ylaVar = foaVar.M0;
        g(foaVar.Y0 && (foaVar.getSelectedTab() == 11 || foaVar.getSelectedTab() == 12) && ylaVar.a());
        r7 r7Var = foaVar.p0;
        if (r7Var != null) {
            int i = (a() && foaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            w69 w69Var = r7Var.y;
            if (w69Var != null && r7Var.E != i) {
                if (z) {
                    r7Var.E = i;
                    gl.M3(w69Var, i);
                } else {
                    r7Var.E = i;
                    w69Var.setImageResource(i);
                }
            }
        }
        r7 r7Var2 = foaVar.q0;
        if (r7Var2 != null) {
            r7Var2.setSearchFieldHint(ue6.M0((ylaVar != null && ylaVar.a() && foaVar.getSelectedTab() == 11) ? 2131745583 : 2131745551, null));
        }
    }
}
