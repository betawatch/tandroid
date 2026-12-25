// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr9 b;

    public /* synthetic */ zq9(fr9 fr9Var, byte b) {
        this.a = b;
        this.b = fr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fr9 fr9Var = this.b;
        switch (b) {
            case 0:
                er9 er9Var = fr9Var.a;
                if (er9Var != null) {
                    er9Var.D();
                    break;
                }
                break;
            case 1:
                fr9Var.c.a(fr9Var.r);
                dr9 dr9Var = fr9Var.d;
                dr9Var.getClass();
                dr9Var.postRunnable(new cr9(dr9Var, (byte) 1));
                fr9Var.d = null;
                break;
            default:
                fr9Var.c.q(fr9Var.y);
                break;
        }
    }
}
