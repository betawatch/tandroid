// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en3 b;

    public /* synthetic */ yn6(en3 en3Var, byte b) {
        this.a = b;
        this.b = en3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        en3 en3Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new yn6(en3Var, (byte) 1));
                break;
            default:
                en3Var.a("CANCELLED");
                break;
        }
    }
}
