// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yp8 implements to8 {
    public final /* synthetic */ ma2 a;

    public yp8(ma2 ma2Var) {
        this.a = ma2Var;
    }

    public final void a() {
        rx1 rx1Var;
        TLRPC.Chat chat;
        bq8 bq8Var = (bq8) this.a.e;
        if (!bq8Var.M || (rx1Var = bq8Var.Y) == null || (chat = rx1Var.e) == null || yg2.N(chat) || !chat.slowmode_enabled || bq8Var.a0 == 2) {
            return;
        }
        dl.r0(bq8Var, qo6.M0(2131744837, null), qo6.M0(2131744830, null), null);
        if (bq8Var.a0 == 1) {
            bq8Var.a0 = (byte) 2;
        }
    }

    @Override // to8
    public final void c(uo8 uo8Var) {
        boolean z;
        int intValue = ((Integer) uo8Var.getTag()).intValue();
        bq8 bq8Var = (bq8) this.a.e;
        j17 j17Var = bq8Var.N;
        int i = -1;
        if (j17Var != null) {
            t17 t17Var = (t17) j17Var.e.get(intValue);
            boolean containsKey = bq8Var.b.containsKey(Integer.valueOf(t17Var.C));
            z = !containsKey;
            if (!containsKey && bq8Var.L > 0 && bq8Var.b.size() >= bq8Var.L) {
                a();
                return;
            }
            if (bq8Var.e && !containsKey) {
                i = bq8Var.c.size();
            }
            uo8Var.e(i, z, true);
            bq8Var.j0(intValue, t17Var);
        } else {
            an.x1(bq8Var.getParentActivity().getCurrentFocus());
            x17 x17Var = (x17) bq8Var.f.get(intValue);
            boolean containsKey2 = bq8Var.b.containsKey(x17Var.B);
            z = !containsKey2;
            if (!containsKey2 && bq8Var.L > 0 && bq8Var.b.size() >= bq8Var.L) {
                a();
                return;
            }
            if (bq8Var.e && !containsKey2) {
                i = bq8Var.c.size();
            }
            uo8Var.e(i, z, true);
            bq8Var.j0(intValue, x17Var);
        }
        bq8Var.v0(z ? 1 : 2);
        bq8Var.w0.u();
    }
}
