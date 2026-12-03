// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wg1 extends y3f {
    public t87 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ xg1 f;

    public wg1(xg1 xg1Var) {
        this.f = xg1Var;
    }

    @Override // y3f
    public final void a() {
        t87 t87Var = this.a;
        xg1 xg1Var = this.f;
        if (t87Var != null) {
            int indexOf = xg1Var.q0.indexOf(t87Var) + xg1Var.F.f;
            if (indexOf >= 0) {
                xg1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            xg1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        xg1Var.W = true;
        xg1Var.i1();
        ol.d3(new ss0(this, (byte) 27));
    }

    @Override // y3f
    public final void c() {
        xg1 xg1Var = this.f;
        xg1Var.L0 = xg1Var.getNotificationCenter().p(xg1.S0, xg1Var.L0, true);
    }

    @Override // y3f
    public final void d(View view) {
        if (view instanceof ld2) {
            this.f.h.add((ld2) view);
        }
    }
}
