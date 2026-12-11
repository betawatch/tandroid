// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz5 b;

    public /* synthetic */ vo1(uz5 uz5Var, byte b) {
        this.a = b;
        this.b = uz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                uz5Var.s();
                break;
            case 1:
                uz5Var.s();
                break;
            case 2:
                uz5Var.s();
                break;
            case 3:
                nz5 nz5Var = uz5Var.m;
                if (nz5Var != null) {
                    am.w1(nz5Var.getContentView());
                    break;
                }
                break;
            case 4:
                nz5 nz5Var2 = uz5Var.m;
                if (nz5Var2 != null) {
                    am.w1(nz5Var2.getContentView());
                    break;
                }
                break;
            case 5:
                nz5 nz5Var3 = uz5Var.m;
                if (nz5Var3 != null) {
                    am.w1(nz5Var3.getContentView());
                    break;
                }
                break;
            case 6:
                uz5Var.s();
                break;
            case 7:
                uz5Var.s();
                break;
            default:
                uz5Var.v();
                break;
        }
    }
}
