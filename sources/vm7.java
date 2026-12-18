// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ vm7(qo7 qo7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qo7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                qo7Var.b(tL_error);
                break;
            default:
                qo7Var.b(tL_error);
                break;
        }
    }
}
