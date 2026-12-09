// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt8 b;

    public /* synthetic */ wt8(yt8 yt8Var, byte b) {
        this.a = b;
        this.b = yt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yt8 yt8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + yt8Var.I2;
                bm3 bm3Var = new bm3(bh4.j(3, "onlySelect", "dialogsType", true));
                bm3Var.E2 = new gg8(yt8Var, str, (byte) 9);
                yt8Var.n1.presentFragment(bm3Var);
                yt8Var.dismiss();
                break;
            default:
                lt8 lt8Var = new lt8(yt8Var.n1, njc.t0, null, null, null, yt8Var.H0);
                lt8Var.A2 = true;
                lt8Var.B2 = true;
                lt8Var.T1 = true;
                yt8Var.n1.showDialog(lt8Var);
                break;
        }
    }
}
