// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class z78 implements qd1 {
    public final ty4 a;
    public final /* synthetic */ a88 b;

    public z78(a88 a88Var, ty4 ty4Var) {
        this.b = a88Var;
        this.a = ty4Var;
    }

    @Override // qd1
    public final void cancel() {
        a88 a88Var = this.b;
        ju juVar = a88Var.b;
        ty4 ty4Var = this.a;
        juVar.remove(ty4Var);
        if (i46.a(a88Var.c, ty4Var)) {
            ty4Var.a();
            a88Var.c = null;
        }
        ty4Var.b.remove(this);
        u05 u05Var = ty4Var.c;
        if (u05Var != null) {
            u05Var.invoke();
        }
        ty4Var.c = null;
    }
}
