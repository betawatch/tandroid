// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bxa b;

    public /* synthetic */ xva(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 0:
                bxaVar.u2 = true;
                iz4 iz4Var = bxaVar.s2;
                iz4Var.r.setText("");
                an.J3(iz4Var.r);
                break;
            default:
                w07 w07Var = new w07((byte) 22);
                if (!bxaVar.d) {
                    w07Var.run();
                    break;
                } else {
                    iz4 iz4Var2 = bxaVar.s2;
                    if (iz4Var2 != null) {
                        an.x1(iz4Var2.r);
                    }
                    an.i3(w07Var, 300L);
                    break;
                }
        }
    }
}
