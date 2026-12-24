// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ym7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ ym7(pq7 pq7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.D(j, tL_error.text);
                j38.f(pq7Var.currentAccount).k(j38.N5, Long.valueOf(j));
                break;
            default:
                pq7Var.D(j, tL_error.text);
                pq7Var.q1.remove(Long.valueOf(j));
                break;
        }
    }
}
