// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class wc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ wc7(yg7 yg7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.D(j, tL_error.text);
                ds7.f(yg7Var.currentAccount).k(ds7.H5, Long.valueOf(j));
                break;
            default:
                yg7Var.D(j, tL_error.text);
                yg7Var.l1.remove(Long.valueOf(j));
                break;
        }
    }
}
