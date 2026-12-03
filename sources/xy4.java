// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy4 b;

    public /* synthetic */ xy4(zy4 zy4Var, byte b) {
        this.a = b;
        this.b = zy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zy4 zy4Var = this.b;
        switch (b) {
            case 0:
                zy4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + zy4Var.h;
                rl3 rl3Var = new rl3(ig4.j(3, "onlySelect", "dialogsType", true));
                rl3Var.E2 = new x54(zy4Var, str, (byte) 4);
                zy4Var.e.presentFragment(rl3Var);
                ((az4) zy4Var).r.dismiss();
                break;
        }
    }
}
