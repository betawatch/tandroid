// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
