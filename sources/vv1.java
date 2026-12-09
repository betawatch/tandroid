// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vv1 extends t6f {
    public pa7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final /* synthetic */ kw1 h;

    public vv1(kw1 kw1Var) {
        this.h = kw1Var;
    }

    @Override // t6f
    public final void a() {
        pa7 pa7Var = this.a;
        kw1 kw1Var = this.h;
        tu1 tu1Var = kw1Var.D0;
        if (pa7Var != null) {
            tu1Var.O();
            int indexOf = kw1Var.M6.indexOf(this.a) + kw1Var.D0.K;
            if (indexOf >= 0) {
                kw1Var.C0.h1(indexOf, (int) ((this.e + this.g) - kw1Var.R9), this.f);
            }
        } else {
            tu1Var.O();
            kw1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        kw1Var.B3 = true;
        kw1Var.Id(false);
        bm.f3(new wj1(this, (byte) 13));
    }

    @Override // t6f
    public final void c() {
        kw1 kw1Var = this.h;
        kw1Var.ha = kw1Var.getNotificationCenter().p(kw1.Sd, kw1Var.ha, true);
        ht1 ht1Var = kw1Var.Va;
        if (ht1Var.n) {
            ht1Var.e();
        }
    }

    @Override // t6f
    public final void d(View view) {
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            vd2Var.setDelegate(null);
            vd2Var.setResourcesProvider(null);
        }
    }
}
