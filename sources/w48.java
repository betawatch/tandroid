// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;

    public /* synthetic */ w48(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                o58 o58Var = bjbVar.U1;
                if (o58Var != null) {
                    o58Var.E0();
                    break;
                }
                break;
            default:
                bjbVar.k2.t1.setVisibility(8);
                break;
        }
    }
}
