// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class x57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d67 b;
    public final /* synthetic */ sq8 c;

    public /* synthetic */ x57(d67 d67Var, sq8 sq8Var, byte b) {
        this.a = b;
        this.b = d67Var;
        this.c = sq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sq8 sq8Var = this.c;
        d67 d67Var = this.b;
        switch (b) {
            case 0:
                d67Var.p.J(d67Var.f0(sq8Var));
                d67Var.l.I(sq8Var.q().a(17) ? sq8Var.y0() : dqe.a);
                break;
            default:
                d67Var.p.J(d67Var.f0(sq8Var));
                break;
        }
    }
}
