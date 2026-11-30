// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class va5 extends kb9 {
    public final /* synthetic */ lb5 a;

    public va5(lb5 lb5Var) {
        this.a = lb5Var;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        ba9 ba9Var;
        lb5 lb5Var = this.a;
        ua5 ua5Var = lb5Var.J1;
        if (i != 0) {
            oi5 oi5Var = lb5Var.f2;
            if (oi5Var != null) {
                oi5Var.a();
            }
            oi5 oi5Var2 = lb5Var.g2;
            if (oi5Var2 != null) {
                oi5Var2.a();
                return;
            }
            return;
        }
        float M = lb5Var.s2 - hl.M(74.0f);
        ua5Var.getChildAt(0);
        if (M + lb5Var.t0 >= a.getCurrentActionBarHeight() || !ua5Var.canScrollVertically(1) || (ba9Var = (ba9) ua5Var.L(0)) == null) {
            return;
        }
        View view = ba9Var.a;
        if (view.getTop() > 0) {
            ua5Var.z0(0, view.getTop(), null);
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ed2 ed2Var;
        lb5 lb5Var = this.a;
        if (lb5Var.J1.getChildCount() <= 0 || (ed2Var = lb5Var.T2) == null) {
            return;
        }
        if (!ed2Var.u && !ed2Var.t && lb5Var.R1.M0() > lb5Var.I1.G - 5) {
            lb5Var.T2.l(false);
        }
        lb5Var.G1();
        lb5Var.b.invalidate();
    }
}
