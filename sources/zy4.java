// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz4 b;

    public /* synthetic */ zy4(bz4 bz4Var, byte b) {
        this.a = b;
        this.b = bz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bz4 bz4Var = this.b;
        switch (b) {
            case 0:
                bz4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + bz4Var.h;
                sl3 sl3Var = new sl3(en4.j(3, "onlySelect", "dialogsType", true));
                sl3Var.E2 = new y54(bz4Var, str, (byte) 4);
                bz4Var.e.presentFragment(sl3Var);
                ((cz4) bz4Var).r.dismiss();
                break;
        }
    }
}
