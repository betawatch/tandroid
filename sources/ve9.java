// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg9 b;

    public /* synthetic */ ve9(hg9 hg9Var, byte b) {
        this.a = b;
        this.b = hg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hg9 hg9Var = this.b;
        switch (b) {
            case 0:
                yf9 yf9Var = hg9Var.e;
                if (yf9Var != null) {
                    yf9Var.s(hg9Var.K);
                    break;
                }
                break;
            case 1:
                hg9Var.e.t(xf9.a);
                break;
            case 2:
                hg9Var.e.t(xf9.b);
                break;
            default:
                hg9Var.e.t(xf9.c);
                break;
        }
    }
}
