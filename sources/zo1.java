// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz5 b;

    public /* synthetic */ zo1(wz5 wz5Var, byte b) {
        this.a = b;
        this.b = wz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                wz5Var.s();
                break;
            case 1:
                wz5Var.s();
                break;
            case 2:
                wz5Var.s();
                break;
            case 3:
                pz5 pz5Var = wz5Var.m;
                if (pz5Var != null) {
                    bm.w1(pz5Var.getContentView());
                    break;
                }
                break;
            case 4:
                pz5 pz5Var2 = wz5Var.m;
                if (pz5Var2 != null) {
                    bm.w1(pz5Var2.getContentView());
                    break;
                }
                break;
            case 5:
                pz5 pz5Var3 = wz5Var.m;
                if (pz5Var3 != null) {
                    bm.w1(pz5Var3.getContentView());
                    break;
                }
                break;
            case 6:
                wz5Var.s();
                break;
            case 7:
                wz5Var.s();
                break;
            default:
                wz5Var.v();
                break;
        }
    }
}
