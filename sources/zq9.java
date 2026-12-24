// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr9 b;

    public /* synthetic */ zq9(sr9 sr9Var, byte b) {
        this.a = b;
        this.b = sr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sr9 sr9Var = this.b;
        switch (b) {
            case 0:
                sr9Var.H0();
                break;
            case 1:
                if (sr9Var.L0 != 0) {
                    sr9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (sr9Var.L0 != 1) {
                    sr9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (sr9Var.L0 != 2) {
                    sr9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                sr9Var.n0();
                break;
            case 5:
                sr9Var.x0(2147483646, 0, true);
                fe7 fe7Var = sr9Var.P0;
                if (fe7Var != null) {
                    fe7Var.f(false);
                    sr9Var.P0 = null;
                    break;
                }
                break;
            default:
                sr9Var.x0(0, 0, false);
                fe7 fe7Var2 = sr9Var.P0;
                if (fe7Var2 != null) {
                    fe7Var2.f(true);
                    sr9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
