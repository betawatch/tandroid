// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zt7 implements ub1 {
    public final er4 a;
    public final /* synthetic */ au7 b;

    public zt7(au7 au7Var, er4 er4Var) {
        this.b = au7Var;
        this.a = er4Var;
    }

    @Override // ub1
    public final void cancel() {
        au7 au7Var = this.b;
        lt ltVar = au7Var.b;
        er4 er4Var = this.a;
        ltVar.remove(er4Var);
        if (pt5.a(au7Var.c, er4Var)) {
            er4Var.a();
            au7Var.c = null;
        }
        er4Var.b.remove(this);
        us4 us4Var = er4Var.c;
        if (us4Var != null) {
            us4Var.invoke();
        }
        er4Var.c = null;
    }
}
