// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg2 implements rl7, re, ze9, af9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh2 b;

    public /* synthetic */ xg2(uh2 uh2Var, byte b) {
        this.a = b;
        this.b = uh2Var;
    }

    @Override // ze9
    public final void e(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override // af9
    public final boolean f(int i, View view) {
        uh2 uh2Var = this.b;
        if (uh2Var.getParentActivity() != null) {
            of9 adapter = uh2Var.c.getAdapter();
            qh2 qh2Var = uh2Var.a;
            if (adapter == qh2Var) {
                return uh2Var.q0(qh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // rl7
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        uh2 uh2Var = this.b;
        switch (b) {
            case 1:
                uh2Var.G0();
                break;
            default:
                uh2Var.finishFragment();
                break;
        }
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }
}
