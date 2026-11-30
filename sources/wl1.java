// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wl1(cv1 cv1Var, int i, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.Z8(i);
                break;
            case 1:
                cv1Var.a9(i);
                break;
            case 2:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.I(this.c, 0, 0, 0, false, true);
                break;
            case 4:
                cv1Var.B8(i);
                break;
            case 5:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 6:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 7:
                cv1Var.A8(i);
                break;
            case 8:
                cv1Var.F9(i);
                break;
            default:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
