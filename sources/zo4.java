// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class zo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp4 b;

    public /* synthetic */ zo4(gp4 gp4Var, byte b) {
        this.a = b;
        this.b = gp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gp4 gp4Var = this.b;
        switch (b) {
            case 0:
                gp4Var.t();
                if (gp4Var.b.g()) {
                    bm.g3(this, 500L);
                    break;
                }
                break;
            default:
                if (!gp4Var.b.K()) {
                    gp4Var.x = false;
                    gp4Var.q(false);
                    gp4Var.z = false;
                    break;
                } else {
                    bm.g3(this, 1500L);
                    break;
                }
        }
    }
}
