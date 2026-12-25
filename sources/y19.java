// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class y19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a29 b;

    public /* synthetic */ y19(a29 a29Var, byte b) {
        this.a = b;
        this.b = a29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a29 a29Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + a29Var.L2;
                eq3 eq3Var = new eq3(pl4.k(3, "onlySelect", "dialogsType", true));
                eq3Var.H2 = new nk8(a29Var, str, (byte) 13);
                a29Var.q1.presentFragment(eq3Var);
                a29Var.dismiss();
                break;
            default:
                n19 n19Var = new n19(a29Var.q1, yuc.w0, null, null, null, a29Var.K0);
                n19Var.D2 = true;
                n19Var.E2 = true;
                n19Var.W1 = true;
                a29Var.q1.showDialog(n19Var);
                break;
        }
    }
}
