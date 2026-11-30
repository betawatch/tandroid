// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xf1 extends v1f {
    public a77 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ yf1 f;

    public xf1(yf1 yf1Var) {
        this.f = yf1Var;
    }

    @Override // v1f
    public final void a() {
        a77 a77Var = this.a;
        yf1 yf1Var = this.f;
        if (a77Var != null) {
            int indexOf = yf1Var.q0.indexOf(a77Var) + yf1Var.F.f;
            if (indexOf >= 0) {
                yf1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            yf1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        yf1Var.W = true;
        yf1Var.h1();
        hl.d3(new fv0(this, (byte) 25));
    }

    @Override // v1f
    public final void c() {
        yf1 yf1Var = this.f;
        yf1Var.L0 = yf1Var.getNotificationCenter().p(yf1.S0, yf1Var.L0, true);
    }

    @Override // v1f
    public final void d(View view) {
        if (view instanceof fc2) {
            this.f.h.add((fc2) view);
        }
    }
}
