// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x12 implements t32 {
    public final /* synthetic */ o22 a;

    public x12(o22 o22Var) {
        this.a = o22Var;
    }

    @Override // t32
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((zv1) this.a.Z1).Bb(arrayList, str, z, i, j, z2);
    }

    @Override // t32
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        zv1 zv1Var = (zv1) this.a.Z1;
        if (zv1Var.r5()) {
            haa g = haa.g(tL_userContact_old2, zv1Var.l6, zv1Var.F5, zv1Var.m4, null, null, z, i, 0);
            g.K = zv1Var.X6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = zv1Var.k7();
            g.T = zv1Var.y5;
            zv1Var.getSendMessagesHelper().q0(g);
            zv1Var.E4();
        }
    }
}
