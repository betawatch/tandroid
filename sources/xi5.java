// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi5 implements jv4, re, c08 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj5 b;

    public /* synthetic */ xi5(jj5 jj5Var, byte b) {
        this.a = b;
        this.b = jj5Var;
    }

    @Override // jv4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.g0));
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        int i = nm.J0(g0gVar, false).d;
        jj5 jj5Var = this.b;
        jj5Var.q0 = i;
        u91 u91Var = jj5Var.J;
        if (u91Var != null) {
            u91Var.setPadding(0, 0, 0, i);
        }
        jj5Var.t0();
        jj5Var.r0();
        return g0g.b;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        jj5 jj5Var = this.b;
        switch (b) {
            case 1:
                jj5Var.A0();
                break;
            default:
                jj5Var.finishFragment();
                break;
        }
    }
}
