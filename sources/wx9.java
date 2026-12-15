// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s89 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ wx9(s89 s89Var, Exception exc, byte b) {
        this.a = b;
        this.b = s89Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        s89 s89Var = this.b;
        switch (b) {
            case 0:
                ((gy9) s89Var.b).h(exc);
                break;
            default:
                gy9 gy9Var = (gy9) s89Var.b;
                gy9Var.m.a("recording segment interrupted in state=".concat(qs9.A(gy9Var.b0)), exc);
                int i = gy9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        gy9Var.E = true;
                        break;
                    }
                } else {
                    gy9Var.q();
                    break;
                }
                break;
        }
    }
}
