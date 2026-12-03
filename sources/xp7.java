// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp7 implements ob9, kw7 {
    public final /* synthetic */ wq7 a;

    public /* synthetic */ xp7(wq7 wq7Var) {
        this.a = wq7Var;
    }

    @Override // ob9
    public final void e() {
        this.a.x1();
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        eu5 I0 = ol.I0(d9dVar, false);
        int i = I0.d;
        wq7 wq7Var = this.a;
        wq7Var.H = i;
        wq7Var.Q = d9dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        wq7Var.s1(false);
        view.post(new zp7(wq7Var, (byte) 2));
        return d9d.b;
    }
}
