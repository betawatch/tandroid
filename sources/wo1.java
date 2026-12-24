// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wo1(yx1 yx1Var, int i, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.h9(i);
                break;
            case 1:
                yx1Var.i9(i);
                break;
            case 2:
                yx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                yx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                yx1Var.J8(i);
                break;
            case 6:
                yx1Var.I8(i);
                break;
            case 7:
                yx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                yx1Var.N9(i);
                break;
            default:
                yx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
