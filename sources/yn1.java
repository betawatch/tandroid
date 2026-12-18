// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yn1(zw1 zw1Var, int i, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.e9(i);
                break;
            case 1:
                zw1Var.f9(i);
                break;
            case 2:
                zw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                zw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                zw1Var.G8(i);
                break;
            case 6:
                zw1Var.F8(i);
                break;
            case 7:
                zw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                zw1Var.K9(i);
                break;
            default:
                zw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
