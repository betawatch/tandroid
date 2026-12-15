// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zz7 implements gc1 {
    public final xt4 a;
    public final /* synthetic */ a08 b;

    public zz7(a08 a08Var, xt4 xt4Var) {
        this.b = a08Var;
        this.a = xt4Var;
    }

    @Override // gc1
    public final void cancel() {
        a08 a08Var = this.b;
        kt ktVar = a08Var.b;
        xt4 xt4Var = this.a;
        ktVar.remove(xt4Var);
        if (by5.a(a08Var.c, xt4Var)) {
            xt4Var.a();
            a08Var.c = null;
        }
        xt4Var.b.remove(this);
        ov4 ov4Var = xt4Var.c;
        if (ov4Var != null) {
            ov4Var.invoke();
        }
        xt4Var.c = null;
    }
}
