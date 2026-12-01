// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yla extends j1a {
    public final /* synthetic */ eoa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yla(eoa eoaVar, Context context, e eVar, int i, long j, ysb ysbVar) {
        super(context, eVar, i, j, ysbVar);
        this.J = eoaVar;
    }

    @Override // j1a
    public final void b(boolean z) {
        bma bmaVar = this.J.L0;
        bmaVar.setAlpha(1.0f - this.F);
        bmaVar.setPivotX(bmaVar.getWidth() / 2.0f);
        bmaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        bmaVar.setPivotY(gl.M(48.0f));
        bmaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // j1a
    public final boolean f(m99 m99Var) {
        mma mmaVar;
        eoa eoaVar = this.J;
        r7 r7Var = eoaVar.q0;
        if (r7Var == null) {
            return false;
        }
        eoaVar.Z0 = m99Var;
        String obj = r7Var.getSearchField().getText().toString();
        eoaVar.X0 = (obj.length() == 0 && eoaVar.Z0 == null) ? false : true;
        eoaVar.z1(false);
        int i = eoaVar.n0[0].F;
        if (i == 11) {
            qna qnaVar = eoaVar.V;
            if (qnaVar != null) {
                qnaVar.E(eoaVar.Z0, obj);
            }
            gl.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (mmaVar = eoaVar.W) != null) {
            vv1 vv1Var = mmaVar.a;
            ms1 ms1Var = vv1Var.D1;
            if (ms1Var != null) {
                ms1Var.e(m99Var, true);
            }
            boolean z = (TextUtils.isEmpty(vv1Var.I3) && vv1Var.F3 == null) ? false : true;
            vv1Var.H3 = z;
            vv1Var.r0 = z;
            vv1Var.Nc(false);
            vv1Var.od();
        }
        return true;
    }

    @Override // j1a
    public final void h(boolean z) {
        super.h(z);
        eoa eoaVar = this.J;
        yla ylaVar = eoaVar.M0;
        g(eoaVar.Y0 && (eoaVar.getSelectedTab() == 11 || eoaVar.getSelectedTab() == 12) && ylaVar.a());
        r7 r7Var = eoaVar.p0;
        if (r7Var != null) {
            int i = (a() && eoaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            u69 u69Var = r7Var.y;
            if (u69Var != null && r7Var.E != i) {
                if (z) {
                    r7Var.E = i;
                    gl.M3(u69Var, i);
                } else {
                    r7Var.E = i;
                    u69Var.setImageResource(i);
                }
            }
        }
        r7 r7Var2 = eoaVar.q0;
        if (r7Var2 != null) {
            r7Var2.setSearchFieldHint(ve6.M0((ylaVar != null && ylaVar.a() && eoaVar.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
        }
    }
}
