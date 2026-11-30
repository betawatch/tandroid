// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                cv1Var.a9(i);
                break;
            case 1:
                cv1Var.b9(i);
                break;
            case 2:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.I(this.c, 0, 0, 0, false, true);
                break;
            case 4:
                cv1Var.C8(i);
                break;
            case 5:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 6:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 7:
                cv1Var.B8(i);
                break;
            case 8:
                cv1Var.G9(i);
                break;
            default:
                cv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
