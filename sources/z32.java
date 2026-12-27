// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z32 implements w52 {
    public final /* synthetic */ s42 a;

    public z32(s42 s42Var) {
        this.a = s42Var;
    }

    @Override // w52
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((qx1) this.a.n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override // w52
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        qx1 qx1Var = (qx1) this.a.n1;
        if (qx1Var.y5()) {
            voa g = voa.g(tL_userContact_old2, qx1Var.q6, qx1Var.K5, qx1Var.q4, null, null, z, i, 0);
            g.K = qx1Var.h7();
            g.Q = 0L;
            g.L = false;
            g.S = j;
            g.T = qx1Var.t7();
            g.V = qx1Var.D5;
            qx1Var.getSendMessagesHelper().q0(g);
            qx1Var.K4();
        }
    }
}
