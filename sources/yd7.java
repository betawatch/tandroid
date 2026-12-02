// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
