// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zh8 implements vg8 {
    public final /* synthetic */ t82 a;

    public zh8(t82 t82Var) {
        this.a = t82Var;
    }

    public final void a() {
        gw1 gw1Var;
        TLRPC.Chat chat;
        ci8 ci8Var = (ci8) this.a.e;
        if (!ci8Var.J || (gw1Var = ci8Var.V) == null || (chat = gw1Var.e) == null || bf2.N(chat) || !chat.slowmode_enabled || ci8Var.X == 2) {
            return;
        }
        dk.r0(ci8Var, ki6.M0(2131744944, null), ki6.M0(2131744937, null), null);
        if (ci8Var.X == 1) {
            ci8Var.X = (byte) 2;
        }
    }

    @Override // vg8
    public final void d(wg8 wg8Var) {
        boolean z;
        int intValue = ((Integer) wg8Var.getTag()).intValue();
        ci8 ci8Var = (ci8) this.a.e;
        lu6 lu6Var = ci8Var.K;
        int i = -1;
        if (lu6Var != null) {
            wu6 wu6Var = (wu6) lu6Var.e.get(intValue);
            boolean containsKey = ci8Var.b.containsKey(Integer.valueOf(wu6Var.C));
            z = !containsKey;
            if (!containsKey && ci8Var.I > 0 && ci8Var.b.size() >= ci8Var.I) {
                a();
                return;
            }
            if (ci8Var.e && !containsKey) {
                i = ci8Var.c.size();
            }
            wg8Var.d(i, z, true);
            ci8Var.c0(intValue, wu6Var);
        } else {
            bm.w1(ci8Var.getParentActivity().getCurrentFocus());
            av6 av6Var = (av6) ci8Var.f.get(intValue);
            boolean containsKey2 = ci8Var.b.containsKey(av6Var.B);
            z = !containsKey2;
            if (!containsKey2 && ci8Var.I > 0 && ci8Var.b.size() >= ci8Var.I) {
                a();
                return;
            }
            if (ci8Var.e && !containsKey2) {
                i = ci8Var.c.size();
            }
            wg8Var.d(i, z, true);
            ci8Var.c0(intValue, av6Var);
        }
        ci8Var.o0(z ? 1 : 2);
        ci8Var.t0.h();
    }
}
