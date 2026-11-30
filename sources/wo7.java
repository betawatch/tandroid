// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wo7 extends kb9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ap7 b;
    public final /* synthetic */ bp7 c;
    public final /* synthetic */ ep7 d;

    public wo7(ep7 ep7Var, int i, ap7 ap7Var, bp7 bp7Var) {
        this.d = ep7Var;
        this.a = i;
        this.b = ap7Var;
        this.c = bp7Var;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            ep7 ep7Var = this.d;
            yo7[] yo7VarArr = ep7Var.X;
            int i2 = this.a;
            yo7VarArr[i2] = null;
            if (i2 == 2) {
                if (ep7Var.getParentActivity() != null) {
                    hl.u1(ep7Var.getParentActivity().getCurrentFocus());
                }
            } else if (ep7Var.M && TextUtils.isEmpty(ep7Var.Q)) {
                ep7Var.k0();
            }
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ep7 ep7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            ep7Var.e1();
        }
        bp7 bp7Var = this.c;
        if (i2 >= 0) {
            if (this.b.f3.M0() >= r1.g3.E.size() - 5 && !bp7Var.n) {
                ep7Var.I0(i3, false);
            }
        }
        if (i3 == 1) {
            ep7Var.J0(bp7Var);
        }
        if (ep7Var.z0()) {
            return;
        }
        ep7Var.d1(i3);
        ep7Var.O0(i3);
        ep7Var.M0(i3);
    }
}
