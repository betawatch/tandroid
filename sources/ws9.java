// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ ws9(kt9 kt9Var, Exception exc, byte b) {
        this.a = b;
        this.b = kt9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        kt9 kt9Var = this.b;
        switch (b) {
            case 0:
                kt9Var.l(exc);
                break;
            case 1:
                kt9Var.l(exc);
                break;
            case 2:
                kt9Var.l(exc);
                break;
            default:
                kt9Var.l(exc);
                break;
        }
    }
}
