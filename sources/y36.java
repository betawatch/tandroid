// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class y36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z36 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ y36(z36 z36Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = z36Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hl.d3(new y36(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                ef7 s1 = ef7.s1(i);
                long j = this.d;
                long j2 = -j;
                ed2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(j2));
                ef7.s1(i).j1(j);
                yoc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
