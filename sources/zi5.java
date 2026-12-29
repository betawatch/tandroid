// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi5 implements kv4, re, t18 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj5 b;

    public /* synthetic */ zi5(lj5 lj5Var, byte b) {
        this.a = b;
        this.b = lj5Var;
    }

    @Override // kv4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.g0));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        lj5 lj5Var = this.b;
        switch (b) {
            case 1:
                lj5Var.A0();
                break;
            default:
                lj5Var.finishFragment();
                break;
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        int i = nm.J0(b4gVar, false).d;
        lj5 lj5Var = this.b;
        lj5Var.q0 = i;
        v91 v91Var = lj5Var.J;
        if (v91Var != null) {
            v91Var.setPadding(0, 0, 0, i);
        }
        lj5Var.t0();
        lj5Var.r0();
        return b4g.b;
    }
}
