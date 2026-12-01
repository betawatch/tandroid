// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xp7 extends oc9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ dq7 c;
    public final /* synthetic */ gq7 d;

    public xp7(gq7 gq7Var, int i, cq7 cq7Var, dq7 dq7Var) {
        this.d = gq7Var;
        this.a = i;
        this.b = cq7Var;
        this.c = dq7Var;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            gq7 gq7Var = this.d;
            zp7[] zp7VarArr = gq7Var.X;
            int i2 = this.a;
            zp7VarArr[i2] = null;
            if (i2 == 2) {
                if (gq7Var.getParentActivity() != null) {
                    gl.u1(gq7Var.getParentActivity().getCurrentFocus());
                }
            } else if (gq7Var.M && TextUtils.isEmpty(gq7Var.Q)) {
                gq7Var.k0();
            }
        }
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gq7 gq7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            gq7Var.g1();
        }
        dq7 dq7Var = this.c;
        if (i2 >= 0) {
            if (this.b.f3.M0() >= r1.g3.E.size() - 5 && !dq7Var.o) {
                gq7Var.K0(i3, false);
            }
        }
        if (i3 == 1) {
            gq7Var.L0(dq7Var);
        }
        if (gq7Var.A0()) {
            return;
        }
        gq7Var.f1(i3);
        gq7Var.Q0(i3);
        gq7Var.O0(i3);
    }
}
