// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;
    public final /* synthetic */ qt7 c;

    public /* synthetic */ zs7(pt7 pt7Var, qt7 qt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
        this.c = qt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt7 qt7Var = this.c;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.z0(qt7Var.g);
                break;
            case 1:
                pt7Var.z0(qt7Var.h);
                break;
            case 2:
                pt7Var.z0(qt7Var.d);
                break;
            default:
                pt7Var.getClass();
                if (!qt7Var.j) {
                    qt7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        kt7 kt7Var = pt7Var.b[i].g;
                        if (kt7Var != null) {
                            kt7Var.h3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
