// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class w30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni2 b;
    public final /* synthetic */ qi5 c;

    public /* synthetic */ w30(ni2 ni2Var, qi5 qi5Var, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = qi5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qi5 qi5Var = this.c;
        ni2 ni2Var = this.b;
        switch (b) {
            case 0:
                y30 y30Var = (y30) ni2Var.c;
                String str = jhc.a;
                kb3 kb3Var = ((u74) y30Var).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1032, new jb3(U, qi5Var, (byte) 7));
                break;
            default:
                y30 y30Var2 = (y30) ni2Var.c;
                String str2 = jhc.a;
                kb3 kb3Var2 = ((u74) y30Var2).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1031, new gb3(U2, qi5Var, (byte) 20));
                break;
        }
    }
}
