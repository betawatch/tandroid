// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class zag extends cbg {
    public final WindowInsets.Builder c;

    public zag(mbg mbgVar) {
        super(mbgVar);
        WindowInsets g = mbgVar.g();
        this.c = g != null ? mu1.i(g) : mu1.h();
    }

    @Override // cbg
    public mbg b() {
        a();
        mbg h = mbg.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // cbg
    public void e(wr5 wr5Var) {
        this.c.setMandatorySystemGestureInsets(wr5Var.d());
    }

    @Override // cbg
    public void f(wr5 wr5Var) {
        this.c.setStableInsets(wr5Var.d());
    }

    @Override // cbg
    public void g(wr5 wr5Var) {
        this.c.setSystemGestureInsets(wr5Var.d());
    }

    @Override // cbg
    public void h(wr5 wr5Var) {
        this.c.setSystemWindowInsets(wr5Var.d());
    }

    @Override // cbg
    public void i(wr5 wr5Var) {
        this.c.setTappableElementInsets(wr5Var.d());
    }

    public zag() {
        this.c = mu1.h();
    }
}
