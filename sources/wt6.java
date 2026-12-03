// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class wt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ wt6(hw6 hw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = hw6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        hw6 hw6Var = this.b;
        switch (b) {
            case 0:
                hw6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                hw6Var.x0[z ? 1 : 0] = false;
                hw6Var.y0[z ? 1 : 0] = true;
                hw6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
