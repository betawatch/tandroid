// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vu0(cw0 cw0Var, String str, byte b) {
        this.a = b;
        this.b = cw0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                yv0 yv0Var = cw0Var.a;
                if (yv0Var != null) {
                    yv0Var.c(str);
                    break;
                }
                break;
            default:
                cw0Var.O = false;
                cw0Var.Q = 0L;
                cw0Var.U = false;
                cw0Var.b = str;
                cw0Var.a();
                yv0 yv0Var2 = cw0Var.a;
                if (yv0Var2 != null) {
                    yv0Var2.onResume();
                    cw0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}
