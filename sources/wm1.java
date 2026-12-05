// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wm1(bw1 bw1Var, int i, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.a9(i);
                break;
            case 1:
                bw1Var.b9(i);
                break;
            case 2:
                bw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                bw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                bw1Var.C8(i);
                break;
            case 6:
                bw1Var.B8(i);
                break;
            case 7:
                bw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                bw1Var.G9(i);
                break;
            default:
                bw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
