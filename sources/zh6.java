// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zh6(ki6 ki6Var, int i, byte b) {
        this.a = b;
        this.b = ki6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ki6 ki6Var = this.b;
        switch (b) {
            case 0:
                ki6Var.P = false;
                ki6Var.j(i);
                break;
            case 1:
                ki6Var.P = false;
                ki6Var.j(i);
                break;
            case 2:
                ki6Var.Z0(i, null, true, null);
                break;
            default:
                ki6Var.Z0(i, null, true, null);
                break;
        }
    }
}
