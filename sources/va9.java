// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp0 b;
    public final /* synthetic */ la9 c;

    public /* synthetic */ va9(rp0 rp0Var, la9 la9Var, byte b) {
        this.a = b;
        this.b = rp0Var;
        this.c = la9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        la9 la9Var = this.c;
        rp0 rp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new va9(rp0Var, la9Var, (byte) 1));
                break;
            default:
                rp0Var.removeView(la9Var);
                break;
        }
    }
}
