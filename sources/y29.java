// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a39 b;

    public /* synthetic */ y29(a39 a39Var, byte b) {
        this.a = b;
        this.b = a39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a39 a39Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + a39Var.L2;
                gq3 gq3Var = new gq3(rl4.k(3, "onlySelect", "dialogsType", true));
                gq3Var.H2 = new ol8(a39Var, str, (byte) 13);
                a39Var.q1.presentFragment(gq3Var);
                a39Var.dismiss();
                break;
            default:
                n29 n29Var = new n29(a39Var.q1, hwc.w0, null, null, null, a39Var.K0);
                n29Var.D2 = true;
                n29Var.E2 = true;
                n29Var.W1 = true;
                a39Var.q1.showDialog(n29Var);
                break;
        }
    }
}
