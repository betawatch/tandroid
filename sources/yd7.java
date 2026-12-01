// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class yd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ yd7(rf7 rf7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = rf7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        rf7 rf7Var = this.b;
        switch (b) {
            case 0:
                rf7Var.b(tL_error);
                break;
            default:
                rf7Var.b(tL_error);
                break;
        }
    }
}
