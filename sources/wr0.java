// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
