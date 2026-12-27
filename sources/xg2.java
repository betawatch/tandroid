// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xg2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public xg2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, wg2 wg2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (pl5.t5 || wg2Var.f.size() % 2 != 1) {
                return;
            }
            wg2Var.D();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xg2.class == obj.getClass()) {
            xg2 xg2Var = (xg2) obj;
            if (this.b == xg2Var.b && vh7.F1(this.a.peer) == vh7.F1(xg2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
