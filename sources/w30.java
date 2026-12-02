// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class w30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni2 b;
    public final /* synthetic */ pi5 c;

    public /* synthetic */ w30(ni2 ni2Var, pi5 pi5Var, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = pi5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pi5 pi5Var = this.c;
        ni2 ni2Var = this.b;
        switch (b) {
            case 0:
                y30 y30Var = (y30) ni2Var.c;
                String str = mhc.a;
                kb3 kb3Var = ((t74) y30Var).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1032, new jb3(U, pi5Var, (byte) 7));
                break;
            default:
                y30 y30Var2 = (y30) ni2Var.c;
                String str2 = mhc.a;
                kb3 kb3Var2 = ((t74) y30Var2).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1031, new gb3(U2, pi5Var, (byte) 20));
                break;
        }
    }
}
