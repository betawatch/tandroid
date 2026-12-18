// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi6 b;

    public /* synthetic */ xh6(bi6 bi6Var, byte b) {
        this.a = b;
        this.b = bi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi6 bi6Var = this.b;
        switch (b) {
            case 0:
                bi6Var.b();
                break;
            case 1:
                bi6Var.v(new vbd(), false);
                break;
            default:
                bi6Var.c();
                break;
        }
    }
}
