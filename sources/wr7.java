// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr7 implements ke9, gz7 {
    public final /* synthetic */ zs7 a;

    public /* synthetic */ wr7(zs7 zs7Var) {
        this.a = zs7Var;
    }

    @Override // ke9
    public final void e() {
        this.a.e2();
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        yv5 I0 = bm.I0(sbdVar, false);
        int i = I0.d;
        zs7 zs7Var = this.a;
        zs7Var.H = i;
        zs7Var.Q = sbdVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        zs7Var.Z1(false);
        view.post(new zr7(zs7Var, (byte) 2));
        return sbd.b;
    }
}
