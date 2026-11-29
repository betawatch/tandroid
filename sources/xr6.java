// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class xr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ xr6(iu6 iu6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                iu6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                iu6Var.x0[z ? 1 : 0] = false;
                iu6Var.y0[z ? 1 : 0] = true;
                iu6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
