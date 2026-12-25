// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class vod extends yod {
    public final WindowInsets.Builder c;

    public vod(ipd ipdVar) {
        super(ipdVar);
        WindowInsets g = ipdVar.g();
        this.c = g != null ? yx1.i(g) : yx1.h();
    }

    @Override // yod
    public ipd b() {
        a();
        ipd h = ipd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // yod
    public void e(x26 x26Var) {
        this.c.setMandatorySystemGestureInsets(x26Var.d());
    }

    @Override // yod
    public void f(x26 x26Var) {
        this.c.setStableInsets(x26Var.d());
    }

    @Override // yod
    public void g(x26 x26Var) {
        this.c.setSystemGestureInsets(x26Var.d());
    }

    @Override // yod
    public void h(x26 x26Var) {
        this.c.setSystemWindowInsets(x26Var.d());
    }

    @Override // yod
    public void i(x26 x26Var) {
        this.c.setTappableElementInsets(x26Var.d());
    }

    public vod() {
        this.c = yx1.h();
    }
}
