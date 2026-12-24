// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ye6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze6 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ ye6(ze6 ze6Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = ze6Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new ye6(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                pq7 v1 = pq7.v1(i);
                long j = this.d;
                long j2 = -j;
                fh2 h1 = v1.h1(j2, false, null);
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(j2));
                pq7.v1(i).m1(j);
                d8d.l(N0, null, false, Boolean.valueOf(h1 == null || !h1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
