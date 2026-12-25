// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class x29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c39 b;

    public /* synthetic */ x29(c39 c39Var, byte b) {
        this.a = b;
        this.b = c39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c39 c39Var = this.b;
        switch (b) {
            case 0:
                ro2 ro2Var = c39Var.h;
                if (ro2Var != null) {
                    ro2Var.close();
                    break;
                }
                break;
            default:
                c39Var.a();
                break;
        }
    }
}
