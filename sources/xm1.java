// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xm1(cw1 cw1Var, int i, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.a9(i);
                break;
            case 1:
                cw1Var.b9(i);
                break;
            case 2:
                cw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                cw1Var.C8(i);
                break;
            case 5:
                cw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 6:
                cw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 7:
                cw1Var.B8(i);
                break;
            case 8:
                cw1Var.G9(i);
                break;
            default:
                cw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
