// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class xd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ xd7(qh7 qh7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.D(j, tL_error.text);
                yt7.f(qh7Var.currentAccount).k(yt7.J5, Long.valueOf(j));
                break;
            default:
                qh7Var.D(j, tL_error.text);
                qh7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
