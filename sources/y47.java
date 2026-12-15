// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class y47 implements n57, o57, ew2 {
    public final /* synthetic */ t57 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ y47(t57 t57Var, int i, int i2) {
        this.a = t57Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ew2
    public final void accept(Object obj) {
        t57 t57Var = this.a;
        ((a47) t57Var.a.get()).getClass();
        r57 r57Var = t57Var.n;
        if (r57Var != null) {
            r57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // o57
    public final void b(fp8 fp8Var, x27 x27Var, List list) {
        t57 t57Var = this.a;
        fp8Var.r0(list, t57Var.f(x27Var, fp8Var, this.b), t57Var.f(x27Var, fp8Var, this.c));
    }

    @Override // n57
    public final void f(fp8 fp8Var, x27 x27Var) {
        t57 t57Var = this.a;
        fp8Var.P(t57Var.f(x27Var, fp8Var, this.b), t57Var.f(x27Var, fp8Var, this.c));
    }
}
