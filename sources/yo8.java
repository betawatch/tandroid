// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yo8 implements tn8 {
    public final /* synthetic */ la2 a;

    public yo8(la2 la2Var) {
        this.a = la2Var;
    }

    public final void a() {
        qx1 qx1Var;
        TLRPC.Chat chat;
        bp8 bp8Var = (bp8) this.a.e;
        if (!bp8Var.M || (qx1Var = bp8Var.Y) == null || (chat = qx1Var.e) == null || xg2.N(chat) || !chat.slowmode_enabled || bp8Var.a0 == 2) {
            return;
        }
        dl.r0(bp8Var, oo6.M0(2131744837, null), oo6.M0(2131744830, null), null);
        if (bp8Var.a0 == 1) {
            bp8Var.a0 = (byte) 2;
        }
    }

    @Override // tn8
    public final void c(un8 un8Var) {
        boolean z;
        int intValue = ((Integer) un8Var.getTag()).intValue();
        bp8 bp8Var = (bp8) this.a.e;
        v07 v07Var = bp8Var.N;
        int i = -1;
        if (v07Var != null) {
            f17 f17Var = (f17) v07Var.e.get(intValue);
            boolean containsKey = bp8Var.b.containsKey(Integer.valueOf(f17Var.C));
            z = !containsKey;
            if (!containsKey && bp8Var.L > 0 && bp8Var.b.size() >= bp8Var.L) {
                a();
                return;
            }
            if (bp8Var.e && !containsKey) {
                i = bp8Var.c.size();
            }
            un8Var.e(i, z, true);
            bp8Var.j0(intValue, f17Var);
        } else {
            an.x1(bp8Var.getParentActivity().getCurrentFocus());
            j17 j17Var = (j17) bp8Var.f.get(intValue);
            boolean containsKey2 = bp8Var.b.containsKey(j17Var.B);
            z = !containsKey2;
            if (!containsKey2 && bp8Var.L > 0 && bp8Var.b.size() >= bp8Var.L) {
                a();
                return;
            }
            if (bp8Var.e && !containsKey2) {
                i = bp8Var.c.size();
            }
            un8Var.e(i, z, true);
            bp8Var.j0(intValue, j17Var);
        }
        bp8Var.v0(z ? 1 : 2);
        bp8Var.w0.u();
    }
}
