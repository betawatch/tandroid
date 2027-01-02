// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xt1 extends x7i {
    public n57 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final /* synthetic */ ku1 h;

    public xt1(ku1 ku1Var) {
        this.h = ku1Var;
    }

    @Override // x7i
    public final void a() {
        n57 n57Var = this.a;
        ku1 ku1Var = this.h;
        et1 et1Var = ku1Var.H0;
        if (n57Var != null) {
            et1Var.O();
            int indexOf = ku1Var.R6.indexOf(this.a) + ku1Var.H0.N;
            if (indexOf >= 0) {
                ku1Var.G0.h1(indexOf, (int) ((this.e + this.g) - ku1Var.Y9), this.f);
            }
        } else {
            et1Var.O();
            ku1Var.G0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        ku1Var.F3 = true;
        ku1Var.be(false);
        pm.h3(new ko1(this, (byte) 12));
    }

    @Override // x7i
    public final void c() {
        ku1 ku1Var = this.h;
        ku1Var.ra = ku1Var.getNotificationCenter().p(ku1.ee, ku1Var.ra, true);
        wr1 wr1Var = ku1Var.fb;
        if (wr1Var.n) {
            wr1Var.e();
        }
    }

    @Override // x7i
    public final void d(View view) {
        if (view instanceof nb2) {
            nb2 nb2Var = (nb2) view;
            nb2Var.setDelegate(null);
            nb2Var.setResourcesProvider(null);
        }
    }
}
