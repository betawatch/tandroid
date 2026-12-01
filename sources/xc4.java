// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xc4(fd4 fd4Var, int i, byte b) {
        this.a = b;
        this.b = fd4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                td4 td4Var = fd4Var.g0;
                if (td4Var != null) {
                    td4Var.b(fd4Var, i);
                }
                fd4Var.g();
                break;
            case 1:
                fd4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                fd4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                fd4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
