// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z18 implements ea6, jc1 {
    public final z96 a;
    public final uu4 b;
    public a28 c;
    public final /* synthetic */ b28 d;

    public z18(b28 b28Var, z96 z96Var, uu4 uu4Var) {
        uu4Var.getClass();
        this.d = b28Var;
        this.a = z96Var;
        this.b = uu4Var;
        z96Var.a(this);
    }

    @Override // ea6
    public final void b(ha6 ha6Var, x96 x96Var) {
        if (x96Var == x96.ON_START) {
            b28 b28Var = this.d;
            vt vtVar = b28Var.b;
            uu4 uu4Var = this.b;
            vtVar.addLast(uu4Var);
            a28 a28Var = new a28(b28Var, uu4Var);
            uu4Var.b.add(a28Var);
            b28Var.c();
            uu4Var.c = new f23(0, b28Var, b28.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = a28Var;
            return;
        }
        if (x96Var != x96.ON_STOP) {
            if (x96Var == x96.ON_DESTROY) {
                cancel();
            }
        } else {
            a28 a28Var2 = this.c;
            if (a28Var2 != null) {
                a28Var2.cancel();
            }
        }
    }

    @Override // jc1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        a28 a28Var = this.c;
        if (a28Var != null) {
            a28Var.cancel();
        }
        this.c = null;
    }
}
