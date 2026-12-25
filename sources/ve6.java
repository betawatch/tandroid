// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ve6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we6 b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ ve6(we6 we6Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = we6Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new ve6(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                cq7 w1 = cq7.w1(i);
                long j = this.d;
                long j2 = -j;
                dh2 i1 = w1.i1(j2, false, null);
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(j2));
                cq7.w1(i).n1(j);
                t6d.l(O0, null, false, Boolean.valueOf(i1 == null || !i1.b.rtmp_stream), this.b.h, this.e, k5Var);
                break;
        }
    }
}
