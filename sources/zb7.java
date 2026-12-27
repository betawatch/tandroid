// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class zb7 implements oc7, pc7, fy2 {
    public final /* synthetic */ uc7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ zb7(uc7 uc7Var, int i, int i2) {
        this.a = uc7Var;
        this.b = i;
        this.c = i2;
    }

    @Override // pc7
    public final void a(kx8 kx8Var, z97 z97Var, List list) {
        uc7 uc7Var = this.a;
        kx8Var.r0(list, uc7Var.f(z97Var, kx8Var, this.b), uc7Var.f(z97Var, kx8Var, this.c));
    }

    @Override // fy2
    public final void accept(Object obj) {
        uc7 uc7Var = this.a;
        ((ab7) uc7Var.a.get()).getClass();
        sc7 sc7Var = uc7Var.n;
        if (sc7Var != null) {
            sc7Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // oc7
    public final void g(kx8 kx8Var, z97 z97Var) {
        uc7 uc7Var = this.a;
        kx8Var.P(uc7Var.f(z97Var, kx8Var, this.b), uc7Var.f(z97Var, kx8Var, this.c));
    }
}
