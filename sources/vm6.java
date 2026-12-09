// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm3 b;

    public /* synthetic */ vm6(gm3 gm3Var, byte b) {
        this.a = b;
        this.b = gm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gm3 gm3Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new vm6(gm3Var, (byte) 1));
                break;
            default:
                gm3Var.a("CANCELLED");
                break;
        }
    }
}
