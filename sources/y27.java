// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class y27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e37 b;
    public final /* synthetic */ in8 c;

    public /* synthetic */ y27(e37 e37Var, in8 in8Var, byte b) {
        this.a = b;
        this.b = e37Var;
        this.c = in8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        in8 in8Var = this.c;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                e37Var.p.S(e37Var.f0(in8Var));
                e37Var.l.w(in8Var.q().a(17) ? in8Var.y0() : uzb.a);
                break;
            default:
                e37Var.p.S(e37Var.f0(in8Var));
                break;
        }
    }
}
