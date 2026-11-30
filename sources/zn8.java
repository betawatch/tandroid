// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bo8 b;

    public /* synthetic */ zn8(bo8 bo8Var, byte b) {
        this.a = b;
        this.b = bo8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bo8 bo8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + bo8Var.M2;
                dk3 dk3Var = new dk3(me4.j(3, "onlySelect", "dialogsType", true));
                dk3Var.E2 = new ka8(bo8Var, str, (byte) 9);
                bo8Var.r1.presentFragment(dk3Var);
                bo8Var.dismiss();
                break;
            default:
                on8 on8Var = new on8(bo8Var.r1, pdc.t0, null, null, null, bo8Var.J0);
                on8Var.E2 = true;
                on8Var.F2 = true;
                on8Var.X1 = true;
                bo8Var.r1.showDialog(on8Var);
                break;
        }
    }
}
