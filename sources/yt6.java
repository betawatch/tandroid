// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yt6(fu6 fu6Var, int i, byte b) {
        this.a = b;
        this.b = fu6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fu6 fu6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new yt6(fu6Var, i, (byte) 1));
                break;
            case 1:
                fu6Var.z(i);
                break;
            default:
                fu6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
