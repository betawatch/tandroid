// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zd2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public zd2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, yd2 yd2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (jc5.q5 || yd2Var.f.size() % 2 != 1) {
                return;
            }
            yd2Var.D();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zd2.class == obj.getClass()) {
            zd2 zd2Var = (zd2) obj;
            if (this.b == zd2Var.b && z77.B1(this.a.peer) == z77.B1(zd2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
