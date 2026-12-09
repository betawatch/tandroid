// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta1 b;

    public /* synthetic */ x91(ta1 ta1Var, byte b) {
        this.a = b;
        this.b = ta1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ta1 ta1Var = this.b;
        switch (b) {
            case 0:
                ta1Var.l0(false);
                break;
            default:
                ta1Var.c0();
                break;
        }
    }
}
