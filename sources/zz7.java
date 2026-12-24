// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz7 implements yn9, x78 {
    public final /* synthetic */ c18 a;

    public /* synthetic */ zz7(c18 c18Var) {
        this.a = c18Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        int i = J0.d;
        c18 c18Var = this.a;
        c18Var.K = i;
        c18Var.T = rqdVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        c18Var.h2(false);
        view.post(new c08(c18Var, (byte) 2));
        return rqd.b;
    }

    @Override // yn9
    public final void e() {
        this.a.m2();
    }
}
