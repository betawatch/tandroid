// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class yg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ yg7(pk7 pk7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.D(j, tL_error.text);
                xw7.f(pk7Var.currentAccount).k(xw7.M5, Long.valueOf(j));
                break;
            default:
                pk7Var.D(j, tL_error.text);
                pk7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
