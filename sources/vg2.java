// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg2 implements jj7, nd, bc9, cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh2 b;

    public /* synthetic */ vg2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        sh2 sh2Var = this.b;
        if (sh2Var.getParentActivity() != null) {
            sc9 adapter = sh2Var.c.getAdapter();
            oh2 oh2Var = sh2Var.a;
            if (adapter == oh2Var) {
                return sh2Var.i0(oh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        sh2 sh2Var = this.b;
        switch (b) {
            case 1:
                sh2Var.y0();
                break;
            default:
                sh2Var.finishFragment();
                break;
        }
    }

    @Override // jj7
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
