// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za1 b;

    public /* synthetic */ xa1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                za1Var.x = false;
                za1Var.c();
                break;
            default:
                za1Var.a.setVisibility(4);
                break;
        }
    }
}
