// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xt3 b;
    public final /* synthetic */ yt3 c;

    public /* synthetic */ vt3(xt3 xt3Var, yt3 yt3Var, byte b) {
        this.a = b;
        this.b = xt3Var;
        this.c = yt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yt3 yt3Var = this.c;
        xt3 xt3Var = this.b;
        switch (b) {
            case 0:
                yt3Var.I(xt3Var.a, xt3Var.b);
                break;
            default:
                yt3Var.y(xt3Var.a, xt3Var.b);
                break;
        }
    }
}
