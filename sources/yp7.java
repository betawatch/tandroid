// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
