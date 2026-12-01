// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
