// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ av1 b;

    public /* synthetic */ zu1(av1 av1Var, byte b) {
        this.a = b;
        this.b = av1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        av1 av1Var = this.b;
        switch (b) {
            case 0:
                eu1 eu1Var = av1Var.L.e0;
                if (eu1Var != null) {
                    eu1Var.X0 = false;
                    j12 j12Var = eu1Var.Y0;
                    if (j12Var != null) {
                        j12Var.s(false);
                        break;
                    }
                }
                break;
            default:
                eu1 eu1Var2 = av1Var.L.e0;
                if (eu1Var2 != null) {
                    eu1Var2.u1();
                    break;
                }
                break;
        }
    }
}
