// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wg2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public wg2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, vg2 vg2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (nl5.t5 || vg2Var.f.size() % 2 != 1) {
                return;
            }
            vg2Var.D();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wg2.class == obj.getClass()) {
            wg2 wg2Var = (wg2) obj;
            if (this.b == wg2Var.b && hh7.F1(this.a.peer) == hh7.F1(wg2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
