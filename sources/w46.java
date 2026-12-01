// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class w46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x46 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ w46(x46 x46Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = x46Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new w46(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                fg7 s1 = fg7.s1(i);
                long j = this.d;
                long j2 = -j;
                yd2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(j2));
                fg7.s1(i).j1(j);
                dqc.l(M0, null, false, Boolean.valueOf(g1 == null || !g1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
