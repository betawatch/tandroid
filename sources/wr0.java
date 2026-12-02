// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cs0 b;

    public /* synthetic */ wr0(cs0 cs0Var, byte b) {
        this.a = b;
        this.b = cs0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cs0 cs0Var = this.b;
        switch (b) {
            case 0:
                cs0Var.l0();
                break;
            default:
                cs0Var.getSendMessagesHelper().q0(mca.b("/start", cs0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
