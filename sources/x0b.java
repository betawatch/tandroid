// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x0b {
    public final long a;
    public final int b;

    public x0b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static x0b a(int i, long j) {
        return new x0b(j, i);
    }

    public static x0b b(a77 a77Var) {
        if (a77Var == null) {
            return null;
        }
        TLRPC.Message message = a77Var.k;
        return (message == null || !(message.isThreadMessage || a77Var.k3()) || a77Var.k.fwd_from == null) ? new x0b(a77.B0(a77Var.k), a77Var.e1()) : new x0b(a77Var.Z0(), a77Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x0b) {
            x0b x0bVar = (x0b) obj;
            if (x0bVar.a == this.a && x0bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
