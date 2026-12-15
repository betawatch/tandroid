// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
