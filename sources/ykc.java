// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ykc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ whb b;
    public final /* synthetic */ va3 c;

    public /* synthetic */ ykc(whb whbVar, va3 va3Var, byte b) {
        this.a = b;
        this.b = whbVar;
        this.c = va3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                whb whbVar = this.b;
                va3 va3Var = this.c;
                zkc zkcVar = (zkc) whbVar.c;
                String str = jhc.a;
                kb3 kb3Var = ((u74) zkcVar).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1015, new gb3(U, va3Var, (byte) 24));
                break;
            default:
                whb whbVar2 = this.b;
                va3 va3Var2 = this.c;
                synchronized (va3Var2) {
                }
                zkc zkcVar2 = (zkc) whbVar2.c;
                String str2 = jhc.a;
                z74 z74Var = ((u74) zkcVar2).a;
                kb3 kb3Var2 = z74Var.s;
                tj R = kb3Var2.R((z27) kb3Var2.d.e);
                kb3Var2.V(R, 1020, new ku2(R, va3Var2, (byte) 17));
                z74Var.S = null;
                break;
        }
    }
}
