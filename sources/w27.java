// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class w27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i57 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ w27(i57 i57Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                i57Var.u0[z ? 1 : 0] = i;
                break;
            default:
                i57Var.A0[z ? 1 : 0] = false;
                i57Var.B0[z ? 1 : 0] = true;
                i57Var.u0[z ? 1 : 0] = i;
                break;
        }
    }
}
