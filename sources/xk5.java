// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xk5 extends go9 {
    public final /* synthetic */ nl5 a;

    public xk5(nl5 nl5Var) {
        this.a = nl5Var;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        zm9 zm9Var;
        nl5 nl5Var = this.a;
        wk5 wk5Var = nl5Var.I1;
        if (i != 0) {
            ms5 ms5Var = nl5Var.e2;
            if (ms5Var != null) {
                ms5Var.a();
            }
            ms5 ms5Var2 = nl5Var.f2;
            if (ms5Var2 != null) {
                ms5Var2.a();
                return;
            }
            return;
        }
        float M = nl5Var.r2 - an.M(74.0f);
        wk5Var.getChildAt(0);
        if (M + nl5Var.u0 >= a.getCurrentActionBarHeight() || !wk5Var.canScrollVertically(1) || (zm9Var = (zm9) wk5Var.N(0)) == null) {
            return;
        }
        View view = zm9Var.a;
        if (view.getTop() > 0) {
            wk5Var.C0(0, view.getTop(), null);
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vg2 vg2Var;
        nl5 nl5Var = this.a;
        if (nl5Var.I1.getChildCount() <= 0 || (vg2Var = nl5Var.S2) == null) {
            return;
        }
        if (!vg2Var.u && !vg2Var.t && nl5Var.Q1.M0() > nl5Var.H1.J - 5) {
            nl5Var.S2.l(false);
        }
        nl5Var.B1();
        nl5Var.b.invalidate();
    }
}
