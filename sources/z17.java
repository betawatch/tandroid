// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class z17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g27 b;
    public final /* synthetic */ yl8 c;

    public /* synthetic */ z17(g27 g27Var, yl8 yl8Var, byte b) {
        this.a = b;
        this.b = g27Var;
        this.c = yl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yl8 yl8Var = this.c;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                g27Var.p.D(g27Var.f0(yl8Var));
                g27Var.l.S(yl8Var.q().a(17) ? yl8Var.y0() : zye.a);
                break;
            default:
                g27Var.p.D(g27Var.f0(yl8Var));
                break;
        }
    }
}
