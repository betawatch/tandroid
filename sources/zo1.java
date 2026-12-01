// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                ml8 ml8Var = (ml8) bzVar.g2;
                yc2 yc2Var = ml8Var.n;
                if (yc2Var != null && yc2Var.getDelegate() != null) {
                    ml8Var.n.getDelegate().o1(ml8Var.n, false);
                    break;
                }
                break;
        }
    }
}
