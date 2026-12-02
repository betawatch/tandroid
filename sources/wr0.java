// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
