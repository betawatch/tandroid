// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zm1(zv1 zv1Var, int i, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Z8(i);
                break;
            case 1:
                zv1Var.a9(i);
                break;
            case 2:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                zv1Var.B8(i);
                break;
            case 6:
                zv1Var.A8(i);
                break;
            case 7:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                zv1Var.F9(i);
                break;
            default:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
