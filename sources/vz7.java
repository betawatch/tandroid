// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz7 implements sn9, s78 {
    public final /* synthetic */ y08 a;

    public /* synthetic */ vz7(y08 y08Var) {
        this.a = y08Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        int i = J0.d;
        y08 y08Var = this.a;
        y08Var.K = i;
        y08Var.T = w9fVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        y08Var.h2(false);
        view.post(new yz7(y08Var, (byte) 2));
        return w9f.b;
    }

    @Override // sn9
    public final void f() {
        this.a.m2();
    }
}
