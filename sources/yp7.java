// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp7 implements pb9, lw7 {
    public final /* synthetic */ xq7 a;

    public /* synthetic */ yp7(xq7 xq7Var) {
        this.a = xq7Var;
    }

    @Override // pb9
    public final void e() {
        this.a.x1();
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        fu5 I0 = ol.I0(e9dVar, false);
        int i = I0.d;
        xq7 xq7Var = this.a;
        xq7Var.H = i;
        xq7Var.Q = e9dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        xq7Var.s1(false);
        view.post(new aq7(xq7Var, (byte) 2));
        return e9d.b;
    }
}
