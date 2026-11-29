// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class xa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ xa7(ye7 ye7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.D(j, tL_error.text);
                op7.f(ye7Var.currentAccount).k(op7.H5, Long.valueOf(j));
                break;
            default:
                ye7Var.D(j, tL_error.text);
                ye7Var.l1.remove(Long.valueOf(j));
                break;
        }
    }
}
