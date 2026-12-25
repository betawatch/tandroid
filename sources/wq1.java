// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d76 b;

    public /* synthetic */ wq1(d76 d76Var, byte b) {
        this.a = b;
        this.b = d76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d76 d76Var = this.b;
        switch (b) {
            case 0:
                d76Var.s();
                break;
            case 1:
                d76Var.s();
                break;
            case 2:
                d76Var.I0 = false;
                Runnable runnable = d76Var.p;
                if (runnable != null) {
                    d76Var.p = null;
                    runnable.run();
                    break;
                }
                break;
            case 3:
                d76Var.s();
                break;
            case 4:
                w66 w66Var = d76Var.m;
                if (w66Var != null) {
                    cn.x1(w66Var.getContentView());
                    break;
                }
                break;
            case 5:
                w66 w66Var2 = d76Var.m;
                if (w66Var2 != null) {
                    cn.x1(w66Var2.getContentView());
                    break;
                }
                break;
            case 6:
                w66 w66Var3 = d76Var.m;
                if (w66Var3 != null) {
                    cn.x1(w66Var3.getContentView());
                    break;
                }
                break;
            case 7:
                d76Var.s();
                break;
            case 8:
                d76Var.s();
                break;
            default:
                d76Var.v();
                break;
        }
    }
}
