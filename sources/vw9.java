// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ vw9(dk9 dk9Var, Exception exc, byte b) {
        this.a = b;
        this.b = dk9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        dk9 dk9Var = this.b;
        switch (b) {
            case 0:
                ((fx9) dk9Var.b).h(exc);
                break;
            default:
                fx9 fx9Var = (fx9) dk9Var.b;
                fx9Var.m.a("recording segment interrupted in state=".concat(op9.A(fx9Var.b0)), exc);
                int i = fx9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        fx9Var.E = true;
                        break;
                    }
                } else {
                    fx9Var.q();
                    break;
                }
                break;
        }
    }
}
