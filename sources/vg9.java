// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg9 b;

    public /* synthetic */ vg9(xg9 xg9Var, byte b) {
        this.a = b;
        this.b = xg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg9 xg9Var = this.b;
        switch (b) {
            case 0:
                int i = xg9Var.a;
                yg9 yg9Var = xg9Var.w;
                if (i != 0) {
                    yg9Var.onBackPressed();
                    break;
                } else {
                    yg9Var.dismiss();
                    break;
                }
            default:
                ol.F3(xg9Var.n.d);
                break;
        }
    }
}
