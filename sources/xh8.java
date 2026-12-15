// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xh8 implements tg8 {
    public final /* synthetic */ t82 a;

    public xh8(t82 t82Var) {
        this.a = t82Var;
    }

    public final void a() {
        gw1 gw1Var;
        TLRPC.Chat chat;
        ai8 ai8Var = (ai8) this.a.e;
        if (!ai8Var.J || (gw1Var = ai8Var.V) == null || (chat = gw1Var.e) == null || bf2.N(chat) || !chat.slowmode_enabled || ai8Var.X == 2) {
            return;
        }
        dk.r0(ai8Var, ii6.M0(2131744944, null), ii6.M0(2131744937, null), null);
        if (ai8Var.X == 1) {
            ai8Var.X = (byte) 2;
        }
    }

    @Override // tg8
    public final void d(ug8 ug8Var) {
        boolean z;
        int intValue = ((Integer) ug8Var.getTag()).intValue();
        ai8 ai8Var = (ai8) this.a.e;
        ju6 ju6Var = ai8Var.K;
        int i = -1;
        if (ju6Var != null) {
            uu6 uu6Var = (uu6) ju6Var.e.get(intValue);
            boolean containsKey = ai8Var.b.containsKey(Integer.valueOf(uu6Var.C));
            z = !containsKey;
            if (!containsKey && ai8Var.I > 0 && ai8Var.b.size() >= ai8Var.I) {
                a();
                return;
            }
            if (ai8Var.e && !containsKey) {
                i = ai8Var.c.size();
            }
            ug8Var.d(i, z, true);
            ai8Var.c0(intValue, uu6Var);
        } else {
            bm.w1(ai8Var.getParentActivity().getCurrentFocus());
            yu6 yu6Var = (yu6) ai8Var.f.get(intValue);
            boolean containsKey2 = ai8Var.b.containsKey(yu6Var.B);
            z = !containsKey2;
            if (!containsKey2 && ai8Var.I > 0 && ai8Var.b.size() >= ai8Var.I) {
                a();
                return;
            }
            if (ai8Var.e && !containsKey2) {
                i = ai8Var.c.size();
            }
            ug8Var.d(i, z, true);
            ai8Var.c0(intValue, yu6Var);
        }
        ai8Var.o0(z ? 1 : 2);
        ai8Var.t0.h();
    }
}
