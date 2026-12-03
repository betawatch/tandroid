// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class vt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ vt6(gw6 gw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = gw6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        gw6 gw6Var = this.b;
        switch (b) {
            case 0:
                gw6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                gw6Var.x0[z ? 1 : 0] = false;
                gw6Var.y0[z ? 1 : 0] = true;
                gw6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
