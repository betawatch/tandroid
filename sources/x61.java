// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class x61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e71 b;

    public /* synthetic */ x61(e71 e71Var, byte b) {
        this.a = b;
        this.b = e71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e71 e71Var = this.b;
        switch (b) {
            case 0:
                e71Var.q0();
                break;
            case 1:
                e71Var.v0();
                break;
            default:
                x61 x61Var = e71Var.e;
                cn.r(x61Var);
                cn.h3(x61Var, 5000L);
                break;
        }
    }
}
