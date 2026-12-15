// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xp8 extends tp8 {
    public final tu6 b;
    public final pga c;

    public xp8(pga pgaVar) {
        st5 st5Var;
        this.c = pgaVar;
        tu6 tu6Var = pgaVar.y;
        this.b = tu6Var;
        this.a.q0(bm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = tu6Var.g;
        int i = tu6Var.C;
        if (str != null) {
            st5Var = st5.g(str);
        } else {
            String str2 = tu6Var.c;
            if (str2 != null) {
                st5Var = st5.g(str2);
            } else if (tu6Var.I == null) {
                imageReceiver.f();
                st5Var = null;
            } else if (!tu6Var.b || tu6Var.d()) {
                StringBuilder l = ps9.l(i, "thumb://", ":");
                l.append(tu6Var.I);
                st5Var = st5.g(l.toString());
                imageReceiver.o0(tu6Var.J, tu6Var.K, true);
            } else {
                StringBuilder l2 = ps9.l(i, "vthumb://", ":");
                l2.append(tu6Var.I);
                st5Var = st5.g(l2.toString());
            }
        }
        st5 st5Var2 = st5Var;
        if (st5Var2 != null) {
            imageReceiver.d0(st5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
