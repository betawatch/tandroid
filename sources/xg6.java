// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class xg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry5 b;
    public final /* synthetic */ gh6 c;

    public /* synthetic */ xg6(ry5 ry5Var, gh6 gh6Var, byte b) {
        this.a = b;
        this.b = ry5Var;
        this.c = gh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gh6 gh6Var = this.c;
        ry5 ry5Var = this.b;
        switch (b) {
            case 0:
                ry5Var.run();
                gh6Var.a();
                break;
            default:
                ry5Var.run();
                gh6Var.a();
                break;
        }
    }
}
