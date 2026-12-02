// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz b;

    public /* synthetic */ zo1(bz bzVar, byte b) {
        this.a = b;
        this.b = bzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bz bzVar = this.b;
        switch (b) {
            case 0:
                gl.F3(bzVar);
                break;
            default:
                nl8 nl8Var = (nl8) bzVar.g2;
                yc2 yc2Var = nl8Var.n;
                if (yc2Var != null && yc2Var.getDelegate() != null) {
                    nl8Var.n.getDelegate().o1(nl8Var.n, false);
                    break;
                }
                break;
        }
    }
}
