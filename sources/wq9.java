// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr9 b;
    public final /* synthetic */ ts9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ wq9(gr9 gr9Var, ts9 ts9Var, long j, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = ts9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gr9 gr9Var = this.b;
                gr9Var.c.post(new wq9(gr9Var, this.c, this.d, (byte) 1));
                break;
            default:
                gr9 gr9Var2 = this.b;
                ts9 ts9Var = this.c;
                long j = this.d;
                if (gr9Var2.U && gr9Var2.F == ts9Var) {
                    gr9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + gr9.x(j));
                    at9 at9Var = (at9) gr9Var2.k.b;
                    Handler handler = at9Var.i;
                    bj4 bj4Var = at9Var.d;
                    Objects.requireNonNull(bj4Var);
                    handler.post(new j99(bj4Var, (byte) 18));
                    break;
                }
                break;
        }
    }
}
