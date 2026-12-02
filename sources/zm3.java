// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dn3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zm3(dn3 dn3Var, int i, byte b) {
        this.a = b;
        this.b = dn3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                dn3 dn3Var = this.b;
                dn3Var.postOnAnimation(new zm3(dn3Var, this.c, b));
                break;
            default:
                dn3 dn3Var2 = this.b;
                int i = this.c;
                if (dn3Var2.e && !dn3Var2.r && i == dn3Var2.F) {
                    dn3Var2.y = true;
                    dn3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
