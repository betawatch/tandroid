// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class yl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ yl7(wp7 wp7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                wp7Var.D(j, tL_error.text);
                q28.f(wp7Var.currentAccount).k(q28.N5, Long.valueOf(j));
                break;
            default:
                wp7Var.D(j, tL_error.text);
                wp7Var.q1.remove(Long.valueOf(j));
                break;
        }
    }
}
