// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g51 b;

    public /* synthetic */ z41(g51 g51Var, byte b) {
        this.a = b;
        this.b = g51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g51 g51Var = this.b;
        switch (b) {
            case 0:
                g51Var.r0();
                break;
            case 1:
                g51Var.v0();
                break;
            default:
                z41 z41Var = g51Var.e;
                pm.r(z41Var);
                pm.i3(z41Var, 5000L);
                break;
        }
    }
}
