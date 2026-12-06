// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class w29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c39 b;

    public /* synthetic */ w29(c39 c39Var, byte b) {
        this.a = b;
        this.b = c39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c39 c39Var = this.b;
        switch (b) {
            case 0:
                c39Var.e0 = true;
                break;
            case 1:
                c39Var.u();
                break;
            default:
                if (!c39Var.k0) {
                    ky6 ky6Var = c39Var.J;
                    ky6Var.getClass();
                    ky6Var.q(c39Var);
                    break;
                }
                break;
        }
    }
}
